package com.mendhak.gpslogger.common.network;

import java.net.URI;

/**
 * Checks whether a URL points at the local machine or a private network, based
 * only on the literal host text. Hostnames such as example.com are not resolved
 * via DNS and therefore return false.
 *
 * Used by CustomUrlManager to decide whether WorkManager needs network
 * connectivity (internal URLs can run offline).
 *
 * Internal means localhost, IPv4 loopback (127.0.0.0/8, not part of RFC 1918)
 * or the three private ranges from RFC 1918:
 * https://datatracker.ietf.org/doc/html/rfc1918
 * (10.0.0.0/8, 172.16.0.0/12 and 192.168.0.0/16).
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

        int[] octets = ipv4(host);
        if (octets == null) {
            return false;
        }
        int first = octets[0];
        int second = octets[1];
        return first == 127
                || first == 10
                || (first == 172 && second >= 16 && second <= 31)
                || (first == 192 && second == 168);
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

    private static int[] ipv4(String host) {
        String[] parts = host.split("\\.", -1);
        if (parts.length != 4) {
            return null;
        }
        int[] octets = new int[4];
        for (int i = 0; i < 4; i++) {
            String part = parts[i];
            if (part.isEmpty() || part.length() > 3 || (part.length() > 1 && part.charAt(0) == '0')) {
                return null;
            }
            for (int c = 0; c < part.length(); c++) {
                char ch = part.charAt(c);
                if (ch < '0' || ch > '9') {
                    return null;
                }
            }
            octets[i] = Integer.parseInt(part);
            if (octets[i] > 255) {
                return null;
            }
        }
        return octets;
    }
}
