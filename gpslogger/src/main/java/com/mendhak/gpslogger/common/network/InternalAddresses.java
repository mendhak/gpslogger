package com.mendhak.gpslogger.common.network;

import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.URI;
import java.net.UnknownHostException;

/**
 * Checks whether a URL points at the local machine or a private network, based
 * only on the literal host text. Hostnames such as example.com are not resolved
 * via DNS and therefore return false.
 * <p>
 * Used by CustomUrlManager to decide whether WorkManager needs network
 * connectivity (internal URLs can run offline). Internal means localhost,
 * IPv4 loopback (127.0.0.0/8) or the three private ranges from
 * <a href="https://datatracker.ietf.org/doc/html/rfc1918">RFC 1918</a>
 * (10.0.0.0/8, 172.16.0.0/12 and 192.168.0.0/16).
 * Link-local 169.254.0.0/16 is not included.
 */
public final class InternalAddresses {

    private InternalAddresses() {
    }

    /**
     * Returns true if the host component of the URL is an internal address.
     * Placeholders such as %LAT are ignored so a custom URL template can be checked
     * before its values are substituted.
     */
    public static boolean isInternalUrl(String url) {
        if (url == null || url.isEmpty()) {
            return false;
        }

        String host = hostOf(url);
        if (host == null || host.isEmpty()) {
            return false;
        }
        if (host.equalsIgnoreCase("localhost")) {
            return true;
        }

        InetAddress address = numericIpv4(host);
        if (!(address instanceof Inet4Address)) {
            return false;
        }
        return address.isLoopbackAddress() || address.isSiteLocalAddress();
    }

    /**
     * java.net.URI rejects custom URL templates because %LAT is not a valid escape.
     * Replacing % does not change the host when the placeholder is in the path or query.
     */
    private static String hostOf(String url) {
        try {
            return new URI(url.replace("%", "_")).getHost();
        } catch (Exception e) {
            return null;
        }
    }

    /**
     * Accepts four decimal octets and nothing else, so a hostname is never passed to DNS.
     * Leading zeros are rejected. The range itself is decided by {@link InetAddress}.
     */
    private static InetAddress numericIpv4(String host) {
        String[] parts = host.split("\\.", -1);
        if (parts.length != 4) {
            return null;
        }
        byte[] bytes = new byte[4];
        for (int i = 0; i < 4; i++) {
            String part = parts[i];
            if (part.isEmpty() || part.length() > 3 || (part.length() > 1 && part.charAt(0) == '0')) {
                return null;
            }
            int value = 0;
            for (int c = 0; c < part.length(); c++) {
                char ch = part.charAt(c);
                if (ch < '0' || ch > '9') {
                    return null;
                }
                value = value * 10 + (ch - '0');
            }
            if (value > 255) {
                return null;
            }
            bytes[i] = (byte) value;
        }
        try {
            return InetAddress.getByAddress(bytes);
        } catch (UnknownHostException ignored) {
            return null;
        }
    }
}
