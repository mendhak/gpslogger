package com.mendhak.gpslogger.common.network;

import androidx.test.filters.SmallTest;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.junit.MockitoJUnitRunner;

import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.MatcherAssert.assertThat;

@SmallTest
@RunWith(MockitoJUnitRunner.class)
public class InternalAddressesTest {

    @Test
    public void isInternalUrl_WhenNullOrEmpty_ReturnsFalse() {
        assertThat("Null URL is not internal", InternalAddresses.isInternalUrl(null), is(false));
        assertThat("Empty URL is not internal", InternalAddresses.isInternalUrl(""), is(false));
    }

    @Test
    public void isInternalUrl_WhenInternalAddress_ReturnsTrue() {
        assertThat("localhost is internal", InternalAddresses.isInternalUrl("http://localhost/test"), is(true));
        assertThat("127.0.0.1 is internal", InternalAddresses.isInternalUrl("http://127.0.0.1/test"), is(true));
        assertThat("10.0.0.0/8 is internal", InternalAddresses.isInternalUrl("http://10.0.0.1/test"), is(true));
        assertThat("172.16.5.2 is internal", InternalAddresses.isInternalUrl("http://172.16.5.2/test"), is(true));
        assertThat("172.16.0.0/12 is internal", InternalAddresses.isInternalUrl("http://172.31.255.255/test"), is(true));
        assertThat("192.168.0.0/16 is internal", InternalAddresses.isInternalUrl("http://192.168.1.65:8000/test"), is(true));
    }

    @Test
    public void isInternalUrl_WhenPublicAddressOrHostname_ReturnsFalse() {
        assertThat("Public address is not internal", InternalAddresses.isInternalUrl("http://8.8.8.8/test"), is(false));
        assertThat("Outside 172.16.0.0/12 is not internal", InternalAddresses.isInternalUrl("http://172.32.0.1/test"), is(false));
        assertThat("Hostname is not resolved, so not internal", InternalAddresses.isInternalUrl("http://example.com/test"), is(false));
        assertThat("Leading zeros are not an internal literal", InternalAddresses.isInternalUrl("http://0010.0.0.1/test"), is(false));
        assertThat("Link-local is not internal", InternalAddresses.isInternalUrl("http://169.254.1.1/test"), is(false));
    }

    @Test
    public void isInternalUrl_WhenTemplateContainsPlaceholder_UsesHost() {
        assertThat("Private host in a template is internal",
                InternalAddresses.isInternalUrl("http://192.168.1.65:8000/test?lat=%LAT"), is(true));
        assertThat("Public host in a template is not internal",
                InternalAddresses.isInternalUrl("http://example.com/test?lat=%LAT"), is(false));
    }
}
