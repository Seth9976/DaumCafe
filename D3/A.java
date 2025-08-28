package d3;

import c3.c;
import f3.r;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.regex.Pattern;

public final class a implements r {
    public static final a INSTANCE;
    public static final a LEGACY_INSTANCE;
    public final String a;
    public final String b;
    public static final String c;
    public static final Set d;

    static {
        String s = e.a("hts/frbslgiggolai.o/0clgbthfra=snpoo", "tp:/ieaeogn.ogepscmvc/o/ac?omtjo_rt3");
        a.c = s;
        String s1 = e.a("hts/frbslgigp.ogepscmv/ieo/eaybtho", "tp:/ieaeogn-agolai.o/1frlglgc/aclg");
        String s2 = e.a("AzSCki82AwsLzKd5O8zo", "IayckHiZRO1EFl1aGoK");
        a.d = Collections.unmodifiableSet(new HashSet(Arrays.asList(new c[]{c.of("proto"), c.of("json")})));
        a.INSTANCE = new a(s, null);
        a.LEGACY_INSTANCE = new a(s1, s2);
    }

    public a(String s, String s1) {
        super();
        this.a = s;
        this.b = s1;
    }

    public byte[] asByteArray() {
        String s = this.a;
        String s1 = this.b;
        if(s1 == null && s == null) {
            return null;
        }
        if(s1 == null) {
            s1 = "";
        }
        return ("1$" + s + "\\" + s1).getBytes(Charset.forName("UTF-8"));
    }

    public static a fromByteArray(byte[] arr_b) {
        String s = new String(arr_b, Charset.forName("UTF-8"));
        if(!s.startsWith("1$")) {
            throw new IllegalArgumentException("Version marker missing from extras");
        }
        String[] arr_s = s.substring(2).split(Pattern.quote("\\"), 2);
        if(arr_s.length != 2) {
            throw new IllegalArgumentException("Extra is not a valid encoded LegacyFlgDestination");
        }
        String s1 = arr_s[0];
        if(s1.isEmpty()) {
            throw new IllegalArgumentException("Missing endpoint in CCTDestination extras");
        }
        String s2 = arr_s[1];
        if(s2.isEmpty()) {
            s2 = null;
        }
        return new a(s1, s2);
    }

    public String getAPIKey() {
        return this.b;
    }

    public String getEndPoint() {
        return this.a;
    }

    @Override  // f3.r
    public byte[] getExtras() {
        return this.asByteArray();
    }

    @Override  // f3.r
    public String getName() {
        return "cct";
    }

    @Override  // f3.r
    public Set getSupportedEncodings() {
        return a.d;
    }
}

