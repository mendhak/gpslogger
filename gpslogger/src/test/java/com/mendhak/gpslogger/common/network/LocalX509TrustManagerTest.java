package com.mendhak.gpslogger.common.network;

import androidx.test.filters.SmallTest;

import org.junit.After;
import org.junit.Before;
import org.junit.Rule;
import org.junit.Test;
import org.junit.rules.TemporaryFolder;
import org.junit.runner.RunWith;
import org.mockito.junit.MockitoJUnitRunner;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.security.KeyStore;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;

import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.MatcherAssert.assertThat;

@SmallTest
@RunWith(MockitoJUnitRunner.class)
public class LocalX509TrustManagerTest {

    // Test CA, and two certificates it issued. All valid until 2126.
    private static final String CA =
            "MIIBejCCASGgAwIBAgIUZiCM6cvKrHAuqxscdHGipxByH9gwCgYIKoZIzj0EAwIw" +
            "EjEQMA4GA1UEAwwHVGVzdCBDQTAgFw0yNjEyMjcwMDQ1MDZaGA8yMTI2MTIwMzAw" +
            "NDUwNlowEjEQMA4GA1UEAwwHVGVzdCBDQTBZMBMGByqGSM49AgEGCCqGSM49AwEH" +
            "A0IABHLLk4lvTEnchVHj/nyyHnYMxY9sSKd7aM3nYHw69MuYiKTsTVePRvnW7MAR" +
            "/Z3u9TwVUs8uPyJb87vsUu2/oF6jUzBRMB0GA1UdDgQWBBT3mz58kiQxSnfQrhOI" +
            "LhkxeAxdBTAfBgNVHSMEGDAWgBT3mz58kiQxSnfQrhOILhkxeAxdBTAPBgNVHRMB" +
            "Af8EBTADAQH/MAoGCCqGSM49BAMCA0cAMEQCIEhr9f1nYbjGlixPQP47hL0jSSHH" +
            "2vSK8NxhlS9LMg9kAiA1eWLQzcQ1NHt9Php5HdCRh0Wfts++qsaDYcOLDQFOpg==";
    private static final String ONE_EXAMPLE_COM =
            "MIIBgzCCASmgAwIBAgIJAK0PkvgDuxKHMAoGCCqGSM49BAMCMBIxEDAOBgNVBAMM" +
            "B1Rlc3QgQ0EwIBcNMjYxMjI3MDA0NTA2WhgPMjEyNjEyMDMwMDQ1MDZaMBoxGDAW" +
            "BgNVBAMMD29uZS5leGFtcGxlLmNvbTBZMBMGByqGSM49AgEGCCqGSM49AwEHA0IA" +
            "BKa9JI+kWVeeFVQPfhthRkFsC3YGkdooFqqiZOO94DuOj8sfUiv/XqZyAfvQQby0" +
            "Fw/Sz8IWa2p/A3Kb3RpbnUOjXjBcMBoGA1UdEQQTMBGCD29uZS5leGFtcGxlLmNv" +
            "bTAdBgNVHQ4EFgQUCGGv6UnNOS8VVTNAstc3ZYoZ3mUwHwYDVR0jBBgwFoAU95s+" +
            "fJIkMUp30K4TiC4ZMXgMXQUwCgYIKoZIzj0EAwIDSAAwRQIhAMcocwkJynuIvUqu" +
            "Fg+1tlsUllRmeKM3FYZMDB6vSPH7AiBId1JLKuJuFvRaeSAxiEU0v0NOyVyY2O6L" +
            "JIgoyTiFiA==";
    private static final String TWO_EXAMPLE_COM =
            "MIIBgjCCASigAwIBAgIIMOlcNl4huxAwCgYIKoZIzj0EAwIwEjEQMA4GA1UEAwwH" +
            "VGVzdCBDQTAgFw0yNjEyMjcwMDQ1MDZaGA8yMTI2MTIwMzAwNDUwNlowGjEYMBYG" +
            "A1UEAwwPdHdvLmV4YW1wbGUuY29tMFkwEwYHKoZIzj0CAQYIKoZIzj0DAQcDQgAE" +
            "vFDTTkoxpCgONKPwRigz0g9Eg3te5sPLD3wx/CADVQ/R/7MeqTYcA2040LOTRKna" +
            "aLwf1yqkTFp4jvjU7/w4aaNeMFwwGgYDVR0RBBMwEYIPdHdvLmV4YW1wbGUuY29t" +
            "MB0GA1UdDgQWBBTdYK1l202zt00Op37A/VgU5EYrgjAfBgNVHSMEGDAWgBT3mz58" +
            "kiQxSnfQrhOILhkxeAxdBTAKBggqhkjOPQQDAgNIADBFAiAEmv9bbkDCLUGy0kDk" +
            "BPc93RjSFkKNdy05Joi7nn61OwIhALWC01Ay+73yRaHxdntog691/8b0vKA+bFOH" +
            "KPlvlOFo";

    @Rule
    public TemporaryFolder folder = new TemporaryFolder();

    private String originalTrustStore;
    private String originalTrustStorePassword;
    private KeyStore knownServers;
    private X509Certificate one;
    private X509Certificate two;

    @Before
    public void setUp() throws Exception {
        one = certificate(ONE_EXAMPLE_COM);
        two = certificate(TWO_EXAMPLE_COM);

        knownServers = KeyStore.getInstance(KeyStore.getDefaultType());
        knownServers.load(null, null);

        // Make the test CA the only one the 'system' trusts
        KeyStore system = KeyStore.getInstance(KeyStore.getDefaultType());
        system.load(null, null);
        system.setCertificateEntry("ca", certificate(CA));
        File trustStore = folder.newFile();
        try (FileOutputStream out = new FileOutputStream(trustStore)) {
            system.store(out, "password".toCharArray());
        }
        originalTrustStore = System.getProperty("javax.net.ssl.trustStore");
        originalTrustStorePassword = System.getProperty("javax.net.ssl.trustStorePassword");
        System.setProperty("javax.net.ssl.trustStore", trustStore.getPath());
        System.setProperty("javax.net.ssl.trustStorePassword", "password");
    }

    @After
    public void tearDown() {
        restore("javax.net.ssl.trustStore", originalTrustStore);
        restore("javax.net.ssl.trustStorePassword", originalTrustStorePassword);
    }

    @Test
    public void isKnownServer_WhenCertificateAccepted_ReturnsTrue() throws Exception {
        accept(one, one.hashCode());
        assertThat("Accepted certificate is known", new LocalX509TrustManager(knownServers).isKnownServer(one), is(true));
        assertThat("Other certificate is not known", new LocalX509TrustManager(knownServers).isKnownServer(two), is(false));
    }

    @Test
    public void isKnownServer_WhenOnlyHashCodeMatches_ReturnsFalse() throws Exception {
        accept(one, two.hashCode());
        assertThat("Same hash code but different certificate is not known", new LocalX509TrustManager(knownServers).isKnownServer(two), is(false));
    }

    @Test
    public void checkServerTrusted_WithHost_ChecksCertificateName() throws Exception {
        LocalX509TrustManager trustManager = new LocalX509TrustManager(knownServers, "one.example.com");
        assertThat("Certificate for this host is trusted", isTrusted(trustManager, one), is(true));
        assertThat("Certificate for another host is not trusted", isTrusted(trustManager, two), is(false));
    }

    @Test
    public void checkServerTrusted_WithHost_TrustsAcceptedCertificateWithAnyName() throws Exception {
        accept(two, two.hashCode());
        LocalX509TrustManager trustManager = new LocalX509TrustManager(knownServers, "one.example.com");
        assertThat("Accepted certificate is trusted", isTrusted(trustManager, two), is(true));
    }

    @Test
    public void checkServerTrusted_WithoutHost_LeavesNameToTheClient() throws Exception {
        LocalX509TrustManager trustManager = new LocalX509TrustManager(knownServers);
        assertThat("Name is not checked", isTrusted(trustManager, two), is(true));
    }

    private void accept(X509Certificate certificate, int hashCode) throws Exception {
        knownServers.setCertificateEntry(Integer.toString(hashCode), certificate);
    }

    private static boolean isTrusted(LocalX509TrustManager trustManager, X509Certificate certificate) throws Exception {
        try {
            trustManager.checkServerTrusted(new X509Certificate[]{certificate}, "ECDHE_ECDSA");
            return true;
        } catch (CertificateValidationException e) {
            return false;
        }
    }

    private static X509Certificate certificate(String base64) throws Exception {
        String pem = "-----BEGIN CERTIFICATE-----\n" + base64 + "\n-----END CERTIFICATE-----\n";
        return (X509Certificate) CertificateFactory.getInstance("X.509").generateCertificate(new ByteArrayInputStream(pem.getBytes("US-ASCII")));
    }

    private static void restore(String property, String value) {
        if (value == null) {
            System.clearProperty(property);
        } else {
            System.setProperty(property, value);
        }
    }
}
