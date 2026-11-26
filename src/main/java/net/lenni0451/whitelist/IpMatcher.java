package net.lenni0451.whitelist;

import java.net.InetAddress;
import java.util.List;

public class IpMatcher {

    public static boolean matches(final InetAddress address, final List<String> entries) {
        byte[] addr = normalize(address.getAddress());
        for (String entry : entries) {
            try {
                String e = entry.trim();
                int slash = e.indexOf('/');
                byte[] net = normalize(InetAddress.getByName(slash < 0 ? e : e.substring(0, slash)).getAddress());
                if (net.length != addr.length) continue;
                int bits = slash < 0 ? net.length * 8 : Integer.parseInt(e.substring(slash + 1));
                if (prefixMatch(addr, net, bits)) return true;
            } catch (Throwable ignored) {
            }
        }
        return false;
    }

    private static boolean prefixMatch(final byte[] a, final byte[] b, int bits) {
        bits = Math.max(0, Math.min(bits, a.length * 8));
        int full = bits / 8;
        for (int i = 0; i < full; i++) if (a[i] != b[i]) return false;
        int rem = bits % 8;
        if (rem == 0) return true;
        int mask = (0xFF << (8 - rem)) & 0xFF;
        return (a[full] & mask) == (b[full] & mask);
    }

    // Map IPv4-mapped IPv6 (::ffff:a.b.c.d) to plain IPv4 so both forms match
    private static byte[] normalize(final byte[] addr) {
        if (addr.length == 16) {
            boolean mapped = addr[10] == (byte) 0xFF && addr[11] == (byte) 0xFF;
            for (int i = 0; i < 10 && mapped; i++) if (addr[i] != 0) mapped = false;
            if (mapped) return new byte[]{addr[12], addr[13], addr[14], addr[15]};
        }
        return addr;
    }

}
