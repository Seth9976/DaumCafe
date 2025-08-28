package okhttp3;

import Z7.B;
import Z7.n;
import Zd.c;
import java.net.URI;
import java.net.URL;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import kotlin.f;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.text.T;
import okio.l;

public final class c0 {
    @f
    public final d0 -deprecated_get(String s) {
        A.checkNotNullParameter(s, "url");
        return this.get(s);
    }

    @f
    public final d0 -deprecated_get(URI uRI0) {
        A.checkNotNullParameter(uRI0, "uri");
        return this.get(uRI0);
    }

    @f
    public final d0 -deprecated_get(URL uRL0) {
        A.checkNotNullParameter(uRL0, "url");
        return this.get(uRL0);
    }

    @f
    public final d0 -deprecated_parse(String s) {
        A.checkNotNullParameter(s, "url");
        return this.parse(s);
    }

    public c0(s s0) {
        super();
    }

    public static boolean a(int v, int v1, String s) {
        return v + 2 < v1 && s.charAt(v) == 37 && c.parseHexDigit(s.charAt(v + 1)) != -1 && c.parseHexDigit(s.charAt(v + 2)) != -1;
    }

    public final String canonicalize$okhttp(String s, int v, int v1, String s1, boolean z, boolean z1, boolean z2, boolean z3, Charset charset0) {
        A.checkNotNullParameter(s, "<this>");
        A.checkNotNullParameter(s1, "encodeSet");
        int v2 = v;
        while(v2 < v1) {
            int v3 = s.codePointAt(v2);
            if(v3 >= 0x20 && v3 != 0x7F && (v3 < 0x80 || z3) && !T.contains$default(s1, ((char)v3), false, 2, null) && (v3 != 37 || z && (!z1 || c0.a(v2, v1, s))) && (v3 != 43 || !z2)) {
                v2 += Character.charCount(v3);
                continue;
            }
            l l0 = new l();
            l0.writeUtf8(s, v, v2);
            l l1 = null;
            while(v2 < v1) {
                int v4 = s.codePointAt(v2);
                if(!z || v4 != 9 && v4 != 10 && v4 != 12 && v4 != 13) {
                    if(v4 == 43 && z2) {
                        l0.writeUtf8((z ? "+" : "%2B"));
                    }
                    else if(v4 < 0x20 || v4 == 0x7F || v4 >= 0x80 && !z3 || T.contains$default(s1, ((char)v4), false, 2, null) || v4 == 37 && (!z || z1 && !c0.a(v2, v1, s))) {
                        if(l1 == null) {
                            l1 = new l();
                        }
                        if(charset0 == null || A.areEqual(charset0, StandardCharsets.UTF_8)) {
                            l1.writeUtf8CodePoint(v4);
                        }
                        else {
                            l1.writeString(s, v2, Character.charCount(v4) + v2, charset0);
                        }
                        while(!l1.exhausted()) {
                            int v5 = l1.readByte();
                            l0.writeByte(37);
                            l0.writeByte(((int)d0.access$getHEX_DIGITS$cp()[(v5 & 0xFF) >> 4 & 15]));
                            l0.writeByte(((int)d0.access$getHEX_DIGITS$cp()[v5 & 15]));
                        }
                    }
                    else {
                        l0.writeUtf8CodePoint(v4);
                    }
                }
                v2 += Character.charCount(v4);
            }
            return l0.readUtf8();
        }
        String s2 = s.substring(v, v1);
        A.checkNotNullExpressionValue(s2, "this as java.lang.String…ing(startIndex, endIndex)");
        return s2;
    }

    public static String canonicalize$okhttp$default(c0 c00, String s, int v, int v1, String s1, boolean z, boolean z1, boolean z2, boolean z3, Charset charset0, int v2, Object object0) {
        int v3 = (v2 & 1) == 0 ? v : 0;
        int v4 = (v2 & 2) == 0 ? v1 : s.length();
        boolean z4 = (v2 & 8) == 0 ? z : false;
        boolean z5 = (v2 & 16) == 0 ? z1 : false;
        boolean z6 = (v2 & 0x20) == 0 ? z2 : false;
        boolean z7 = (v2 & 0x40) == 0 ? z3 : false;
        return (v2 & 0x80) == 0 ? c00.canonicalize$okhttp(s, v3, v4, s1, z4, z5, z6, z7, charset0) : c00.canonicalize$okhttp(s, v3, v4, s1, z4, z5, z6, z7, null);
    }

    public final int defaultPort(String s) {
        A.checkNotNullParameter(s, "scheme");
        if(A.areEqual(s, "http")) {
            return 80;
        }
        return A.areEqual(s, "https") ? 443 : -1;
    }

    public final d0 get(String s) {
        A.checkNotNullParameter(s, "<this>");
        return new b0().parse$okhttp(null, s).build();
    }

    public final d0 get(URI uRI0) {
        A.checkNotNullParameter(uRI0, "<this>");
        String s = uRI0.toString();
        A.checkNotNullExpressionValue(s, "toString()");
        return this.parse(s);
    }

    public final d0 get(URL uRL0) {
        A.checkNotNullParameter(uRL0, "<this>");
        String s = uRL0.toString();
        A.checkNotNullExpressionValue(s, "toString()");
        return this.parse(s);
    }

    public final d0 parse(String s) {
        A.checkNotNullParameter(s, "<this>");
        try {
            return this.get(s);
        }
        catch(IllegalArgumentException unused_ex) {
            return null;
        }
    }

    public final String percentDecode$okhttp(String s, int v, int v1, boolean z) {
        A.checkNotNullParameter(s, "<this>");
        int v2 = v;
        while(v2 < v1) {
            int v3 = s.charAt(v2);
            if(v3 != 37 && (v3 != 43 || !z)) {
                ++v2;
                continue;
            }
            l l0 = new l();
            l0.writeUtf8(s, v, v2);
            while(v2 < v1) {
                int v4 = s.codePointAt(v2);
                if(v4 == 37 && v2 + 2 < v1) {
                    int v5 = c.parseHexDigit(s.charAt(v2 + 1));
                    int v6 = c.parseHexDigit(s.charAt(v2 + 2));
                    if(v5 != -1 && v6 != -1) {
                        l0.writeByte((v5 << 4) + v6);
                        v2 += 3;
                        continue;
                    }
                }
                else if(v4 == 43 && z) {
                    l0.writeByte(0x20);
                    ++v2;
                    continue;
                }
                l0.writeUtf8CodePoint(v4);
                v2 += Character.charCount(v4);
            }
            return l0.readUtf8();
        }
        String s1 = s.substring(v, v1);
        A.checkNotNullExpressionValue(s1, "this as java.lang.String…ing(startIndex, endIndex)");
        return s1;
    }

    public static String percentDecode$okhttp$default(c0 c00, String s, int v, int v1, boolean z, int v2, Object object0) {
        if((v2 & 1) != 0) {
            v = 0;
        }
        if((v2 & 2) != 0) {
            v1 = s.length();
        }
        if((v2 & 4) != 0) {
            z = false;
        }
        return c00.percentDecode$okhttp(s, v, v1, z);
    }

    public final void toPathString$okhttp(List list0, StringBuilder stringBuilder0) {
        A.checkNotNullParameter(list0, "<this>");
        A.checkNotNullParameter(stringBuilder0, "out");
        int v = list0.size();
        for(int v1 = 0; v1 < v; ++v1) {
            stringBuilder0.append('/');
            stringBuilder0.append(((String)list0.get(v1)));
        }
    }

    public final List toQueryNamesAndValues$okhttp(String s) {
        A.checkNotNullParameter(s, "<this>");
        List list0 = new ArrayList();
        for(int v = 0; v <= s.length(); v = v1 + 1) {
            int v1 = T.indexOf$default(s, '&', v, false, 4, null);
            if(v1 == -1) {
                v1 = s.length();
            }
            int v2 = T.indexOf$default(s, '=', v, false, 4, null);
            if(v2 == -1 || v2 > v1) {
                String s3 = s.substring(v, v1);
                A.checkNotNullExpressionValue(s3, "this as java.lang.String…ing(startIndex, endIndex)");
                list0.add(s3);
                list0.add(null);
            }
            else {
                String s1 = s.substring(v, v2);
                A.checkNotNullExpressionValue(s1, "this as java.lang.String…ing(startIndex, endIndex)");
                list0.add(s1);
                String s2 = s.substring(v2 + 1, v1);
                A.checkNotNullExpressionValue(s2, "this as java.lang.String…ing(startIndex, endIndex)");
                list0.add(s2);
            }
        }
        return list0;
    }

    public final void toQueryString$okhttp(List list0, StringBuilder stringBuilder0) {
        A.checkNotNullParameter(list0, "<this>");
        A.checkNotNullParameter(stringBuilder0, "out");
        n n0 = B.step(B.until(0, list0.size()), 2);
        int v = n0.getFirst();
        int v1 = n0.getLast();
        int v2 = n0.getStep();
        if(v2 > 0 && v <= v1 || v2 < 0 && v1 <= v) {
            while(true) {
                String s = (String)list0.get(v);
                String s1 = (String)list0.get(v + 1);
                if(v > 0) {
                    stringBuilder0.append('&');
                }
                stringBuilder0.append(s);
                if(s1 != null) {
                    stringBuilder0.append('=');
                    stringBuilder0.append(s1);
                }
                if(v == v1) {
                    break;
                }
                v += v2;
            }
        }
    }
}

