package com.google.common.net;

import com.google.common.base.D0;
import com.google.common.base.H;
import com.google.common.base.d0;
import com.google.common.base.j0;
import java.io.Serializable;

public final class HostAndPort implements Serializable {
    private static final int NO_PORT = -1;
    private final boolean hasBracketlessColons;
    private final String host;
    private final int port;
    private static final long serialVersionUID;

    private HostAndPort(String s, int v, boolean z) {
        super();
        this.host = s;
        this.port = v;
        this.hasBracketlessColons = z;
    }

    // 去混淆评级： 低(30)
    @Override
    public boolean equals(Object object0) {
        return this == object0 ? true : object0 instanceof HostAndPort && (d0.equal(this.host, ((HostAndPort)object0).host) && this.port == ((HostAndPort)object0).port);
    }

    public static HostAndPort fromHost(String s) {
        HostAndPort hostAndPort0 = HostAndPort.fromString(s);
        j0.checkArgument(!hostAndPort0.hasPort(), "Host has a port: %s", s);
        return hostAndPort0;
    }

    public static HostAndPort fromParts(String s, int v) {
        j0.checkArgument(HostAndPort.isValidPort(v), "Port out of range: %s", v);
        HostAndPort hostAndPort0 = HostAndPort.fromString(s);
        j0.checkArgument(!hostAndPort0.hasPort(), "Host has a port: %s", s);
        return new HostAndPort(hostAndPort0.host, v, hostAndPort0.hasBracketlessColons);
    }

    public static HostAndPort fromString(String s) {
        int v1;
        boolean z1;
        String s3;
        String s2;
        j0.checkNotNull(s);
        boolean z = true;
        if(s.startsWith("[")) {
            String[] arr_s = HostAndPort.getHostAndPortFromBracketedHost(s);
            String s1 = arr_s[0];
            s2 = arr_s[1];
            s3 = s1;
            z1 = false;
        }
        else {
            int v = s.indexOf(58);
            if(v < 0 || s.indexOf(58, v + 1) != -1) {
                s3 = s;
                z1 = v >= 0;
                s2 = null;
            }
            else {
                s2 = s.substring(v + 1);
                s3 = s.substring(0, v);
                z1 = false;
            }
        }
        if(!D0.isNullOrEmpty(s2)) {
            if(s2.startsWith("+") || !H.ascii().matchesAllOf(s2)) {
                z = false;
            }
            j0.checkArgument(z, "Unparseable port number: %s", s);
            try {
                v1 = Integer.parseInt(s2);
            }
            catch(NumberFormatException unused_ex) {
                throw new IllegalArgumentException((s.length() == 0 ? new String("Unparseable port number: ") : "Unparseable port number: " + s));
            }
            j0.checkArgument(HostAndPort.isValidPort(v1), "Port number out of range: %s", s);
            return new HostAndPort(s3, v1, z1);
        }
        return new HostAndPort(s3, -1, z1);
    }

    public String getHost() {
        return this.host;
    }

    private static String[] getHostAndPortFromBracketedHost(String s) {
        boolean z = false;
        j0.checkArgument(s.charAt(0) == 91, "Bracketed host-port string must start with a bracket: %s", s);
        int v = s.indexOf(58);
        int v1 = s.lastIndexOf(93);
        j0.checkArgument(v > -1 && v1 > v, "Invalid bracketed host/port: %s", s);
        String s1 = s.substring(1, v1);
        if(v1 + 1 == s.length()) {
            return new String[]{s1, ""};
        }
        if(s.charAt(v1 + 1) == 58) {
            z = true;
        }
        j0.checkArgument(z, "Only a colon may follow a close bracket: %s", s);
        for(int v2 = v1 + 2; v2 < s.length(); ++v2) {
            j0.checkArgument(Character.isDigit(s.charAt(v2)), "Port must be numeric: %s", s);
        }
        return new String[]{s1, s.substring(v1 + 2)};
    }

    public int getPort() {
        j0.checkState(this.hasPort());
        return this.port;
    }

    // 去混淆评级： 低(20)
    public int getPortOrDefault(int v) {
        return this.hasPort() ? this.port : v;
    }

    public boolean hasPort() {
        return this.port >= 0;
    }

    @Override
    public int hashCode() {
        return d0.hashCode(new Object[]{this.host, this.port});
    }

    private static boolean isValidPort(int v) {
        return v >= 0 && v <= 0xFFFF;
    }

    public HostAndPort requireBracketsForIPv6() {
        j0.checkArgument(!this.hasBracketlessColons, "Possible bracketless IPv6 literal: %s", this.host);
        return this;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder(this.host.length() + 8);
        if(this.host.indexOf(58) >= 0) {
            stringBuilder0.append('[');
            stringBuilder0.append(this.host);
            stringBuilder0.append(']');
        }
        else {
            stringBuilder0.append(this.host);
        }
        if(this.hasPort()) {
            stringBuilder0.append(':');
            stringBuilder0.append(this.port);
        }
        return stringBuilder0.toString();
    }

    public HostAndPort withDefaultPort(int v) {
        j0.checkArgument(HostAndPort.isValidPort(v));
        return this.hasPort() ? this : new HostAndPort(this.host, v, this.hasBracketlessColons);
    }
}

