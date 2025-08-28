package okhttp3;

import Z7.B;
import Z7.n;
import Zd.c;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.collections.T0;
import kotlin.collections.h0;
import kotlin.f;
import kotlin.jvm.internal.A;
import kotlin.text.Regex;
import kotlin.text.T;
import okhttp3.internal.publicsuffix.PublicSuffixDatabase;

public final class d0 {
    public static final c0 Companion = null;
    public static final String FORM_ENCODE_SET = " \"\':;<=>@[]^`{}|/\\?#&!$(),~";
    public static final String FRAGMENT_ENCODE_SET = "";
    public static final String FRAGMENT_ENCODE_SET_URI = " \"#<>\\^`{|}";
    public static final String PASSWORD_ENCODE_SET = " \"\':;<=>@[]^`{}|/\\?#";
    public static final String PATH_SEGMENT_ENCODE_SET = " \"<>^`{}|/\\?#";
    public static final String PATH_SEGMENT_ENCODE_SET_URI = "[]";
    public static final String QUERY_COMPONENT_ENCODE_SET = " !\"#$&\'(),/:;<=>?@[]\\^`{|}~";
    public static final String QUERY_COMPONENT_ENCODE_SET_URI = "\\^`{|}";
    public static final String QUERY_COMPONENT_REENCODE_SET = " \"\'<>#&=";
    public static final String QUERY_ENCODE_SET = " \"\'<>#";
    public static final String USERNAME_ENCODE_SET = " \"\':;<=>@[]^`{}|/\\?#";
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final int e;
    public final List f;
    public final List g;
    public final String h;
    public final String i;
    public final boolean j;
    public static final char[] k;

    @f
    public final String -deprecated_encodedFragment() {
        return this.encodedFragment();
    }

    @f
    public final String -deprecated_encodedPassword() {
        return this.encodedPassword();
    }

    @f
    public final String -deprecated_encodedPath() {
        return this.encodedPath();
    }

    @f
    public final List -deprecated_encodedPathSegments() {
        return this.encodedPathSegments();
    }

    @f
    public final String -deprecated_encodedQuery() {
        return this.encodedQuery();
    }

    @f
    public final String -deprecated_encodedUsername() {
        return this.encodedUsername();
    }

    @f
    public final String -deprecated_fragment() {
        return this.h;
    }

    @f
    public final String -deprecated_host() {
        return this.d;
    }

    @f
    public final String -deprecated_password() {
        return this.c;
    }

    @f
    public final List -deprecated_pathSegments() {
        return this.f;
    }

    @f
    public final int -deprecated_pathSize() {
        return this.pathSize();
    }

    @f
    public final int -deprecated_port() {
        return this.e;
    }

    @f
    public final String -deprecated_query() {
        return this.query();
    }

    @f
    public final Set -deprecated_queryParameterNames() {
        return this.queryParameterNames();
    }

    @f
    public final int -deprecated_querySize() {
        return this.querySize();
    }

    @f
    public final String -deprecated_scheme() {
        return this.a;
    }

    @f
    public final URI -deprecated_uri() {
        return this.uri();
    }

    @f
    public final URL -deprecated_url() {
        return this.url();
    }

    @f
    public final String -deprecated_username() {
        return this.b;
    }

    static {
        d0.Companion = new c0(null);
        d0.k = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    }

    public d0(String s, String s1, String s2, String s3, int v, List list0, List list1, String s4, String s5) {
        A.checkNotNullParameter(s, "scheme");
        A.checkNotNullParameter(s1, "username");
        A.checkNotNullParameter(s2, "password");
        A.checkNotNullParameter(s3, "host");
        A.checkNotNullParameter(list0, "pathSegments");
        A.checkNotNullParameter(s5, "url");
        super();
        this.a = s;
        this.b = s1;
        this.c = s2;
        this.d = s3;
        this.e = v;
        this.f = list0;
        this.g = list1;
        this.h = s4;
        this.i = s5;
        this.j = A.areEqual(s, "https");
    }

    public static final char[] access$getHEX_DIGITS$cp() {
        return d0.k;
    }

    public static final int defaultPort(String s) {
        return d0.Companion.defaultPort(s);
    }

    public final String encodedFragment() {
        if(this.h == null) {
            return null;
        }
        int v = T.indexOf$default(this.i, '#', 0, false, 6, null);
        String s = this.i.substring(v + 1);
        A.checkNotNullExpressionValue(s, "this as java.lang.String).substring(startIndex)");
        return s;
    }

    public final String encodedPassword() {
        if(this.c.length() == 0) {
            return "";
        }
        int v = T.indexOf$default(this.i, ':', this.a.length() + 3, false, 4, null);
        int v1 = T.indexOf$default(this.i, '@', 0, false, 6, null);
        String s = this.i.substring(v + 1, v1);
        A.checkNotNullExpressionValue(s, "this as java.lang.String…ing(startIndex, endIndex)");
        return s;
    }

    public final String encodedPath() {
        int v = T.indexOf$default(this.i, '/', this.a.length() + 3, false, 4, null);
        int v1 = c.delimiterOffset(this.i, "?#", v, this.i.length());
        String s = this.i.substring(v, v1);
        A.checkNotNullExpressionValue(s, "this as java.lang.String…ing(startIndex, endIndex)");
        return s;
    }

    public final List encodedPathSegments() {
        int v = T.indexOf$default(this.i, '/', this.a.length() + 3, false, 4, null);
        String s = this.i;
        int v1 = c.delimiterOffset(s, "?#", v, s.length());
        List list0 = new ArrayList();
        while(v < v1) {
            int v2 = c.delimiterOffset(s, '/', v + 1, v1);
            String s1 = s.substring(v + 1, v2);
            A.checkNotNullExpressionValue(s1, "this as java.lang.String…ing(startIndex, endIndex)");
            list0.add(s1);
            v = v2;
        }
        return list0;
    }

    public final String encodedQuery() {
        if(this.g == null) {
            return null;
        }
        int v = T.indexOf$default(this.i, '?', 0, false, 6, null);
        int v1 = c.delimiterOffset(this.i, '#', v + 1, this.i.length());
        String s = this.i.substring(v + 1, v1);
        A.checkNotNullExpressionValue(s, "this as java.lang.String…ing(startIndex, endIndex)");
        return s;
    }

    public final String encodedUsername() {
        if(this.b.length() == 0) {
            return "";
        }
        int v = this.a.length();
        int v1 = c.delimiterOffset(this.i, ":@", v + 3, this.i.length());
        String s = this.i.substring(v + 3, v1);
        A.checkNotNullExpressionValue(s, "this as java.lang.String…ing(startIndex, endIndex)");
        return s;
    }

    // 去混淆评级： 低(20)
    @Override
    public boolean equals(Object object0) {
        return object0 instanceof d0 && A.areEqual(((d0)object0).i, this.i);
    }

    public final String fragment() {
        return this.h;
    }

    public static final d0 get(String s) {
        return d0.Companion.get(s);
    }

    public static final d0 get(URI uRI0) {
        return d0.Companion.get(uRI0);
    }

    public static final d0 get(URL uRL0) {
        return d0.Companion.get(uRL0);
    }

    @Override
    public int hashCode() {
        return this.i.hashCode();
    }

    public final String host() {
        return this.d;
    }

    public final boolean isHttps() {
        return this.j;
    }

    public final b0 newBuilder() {
        b0 b00 = new b0();
        b00.setScheme$okhttp(this.a);
        b00.setEncodedUsername$okhttp(this.encodedUsername());
        b00.setEncodedPassword$okhttp(this.encodedPassword());
        b00.setHost$okhttp(this.d);
        int v = d0.Companion.defaultPort(this.a);
        b00.setPort$okhttp((this.e == v ? -1 : this.e));
        b00.getEncodedPathSegments$okhttp().clear();
        b00.getEncodedPathSegments$okhttp().addAll(this.encodedPathSegments());
        b00.encodedQuery(this.encodedQuery());
        b00.setEncodedFragment$okhttp(this.encodedFragment());
        return b00;
    }

    public final b0 newBuilder(String s) {
        A.checkNotNullParameter(s, "link");
        try {
            return new b0().parse$okhttp(this, s);
        }
        catch(IllegalArgumentException unused_ex) {
            return null;
        }
    }

    public static final d0 parse(String s) {
        return d0.Companion.parse(s);
    }

    public final String password() {
        return this.c;
    }

    public final List pathSegments() {
        return this.f;
    }

    public final int pathSize() {
        return this.f.size();
    }

    public final int port() {
        return this.e;
    }

    public final String query() {
        List list0 = this.g;
        if(list0 == null) {
            return null;
        }
        StringBuilder stringBuilder0 = new StringBuilder();
        d0.Companion.toQueryString$okhttp(list0, stringBuilder0);
        return stringBuilder0.toString();
    }

    public final String queryParameter(String s) {
        A.checkNotNullParameter(s, "name");
        List list0 = this.g;
        if(list0 == null) {
            return null;
        }
        n n0 = B.step(B.until(0, list0.size()), 2);
        int v = n0.getFirst();
        int v1 = n0.getLast();
        int v2 = n0.getStep();
        if(v2 > 0 && v <= v1 || v2 < 0 && v1 <= v) {
            while(true) {
                if(A.areEqual(s, list0.get(v))) {
                    return (String)list0.get(v + 1);
                }
                if(v == v1) {
                    break;
                }
                v += v2;
            }
        }
        return null;
    }

    public final String queryParameterName(int v) {
        List list0 = this.g;
        if(list0 == null) {
            throw new IndexOutOfBoundsException();
        }
        Object object0 = list0.get(v * 2);
        A.checkNotNull(object0);
        return (String)object0;
    }

    public final Set queryParameterNames() {
        List list0 = this.g;
        if(list0 == null) {
            return T0.emptySet();
        }
        LinkedHashSet linkedHashSet0 = new LinkedHashSet();
        n n0 = B.step(B.until(0, list0.size()), 2);
        int v = n0.getFirst();
        int v1 = n0.getLast();
        int v2 = n0.getStep();
        if(v2 > 0 && v <= v1 || v2 < 0 && v1 <= v) {
            while(true) {
                Object object0 = list0.get(v);
                A.checkNotNull(object0);
                linkedHashSet0.add(object0);
                if(v == v1) {
                    break;
                }
                v += v2;
            }
        }
        Set set0 = Collections.unmodifiableSet(linkedHashSet0);
        A.checkNotNullExpressionValue(set0, "unmodifiableSet(result)");
        return set0;
    }

    public final String queryParameterValue(int v) {
        List list0 = this.g;
        if(list0 == null) {
            throw new IndexOutOfBoundsException();
        }
        return (String)list0.get(v * 2 + 1);
    }

    public final List queryParameterValues(String s) {
        A.checkNotNullParameter(s, "name");
        List list0 = this.g;
        if(list0 == null) {
            return h0.emptyList();
        }
        ArrayList arrayList0 = new ArrayList();
        n n0 = B.step(B.until(0, list0.size()), 2);
        int v = n0.getFirst();
        int v1 = n0.getLast();
        int v2 = n0.getStep();
        if(v2 > 0 && v <= v1 || v2 < 0 && v1 <= v) {
            while(true) {
                if(A.areEqual(s, list0.get(v))) {
                    arrayList0.add(list0.get(v + 1));
                }
                if(v == v1) {
                    break;
                }
                v += v2;
            }
        }
        List list1 = Collections.unmodifiableList(arrayList0);
        A.checkNotNullExpressionValue(list1, "unmodifiableList(result)");
        return list1;
    }

    public final int querySize() {
        return this.g == null ? 0 : this.g.size() / 2;
    }

    public final String redact() {
        b0 b00 = this.newBuilder("/...");
        A.checkNotNull(b00);
        return b00.username("").password("").build().toString();
    }

    public final d0 resolve(String s) {
        A.checkNotNullParameter(s, "link");
        b0 b00 = this.newBuilder(s);
        return b00 == null ? null : b00.build();
    }

    public final String scheme() {
        return this.a;
    }

    @Override
    public String toString() {
        return this.i;
    }

    // 去混淆评级： 低(20)
    public final String topPrivateDomain() {
        return c.canParseAsIpAddress(this.d) ? null : PublicSuffixDatabase.Companion.get().getEffectiveTldPlusOne(this.d);
    }

    public final URI uri() {
        URI uRI0;
        String s = this.newBuilder().reencodeForUri$okhttp().toString();
        try {
            return new URI(s);
        }
        catch(URISyntaxException uRISyntaxException0) {
            try {
                uRI0 = URI.create(new Regex("[\\u0000-\\u001F\\u007F-\\u009F\\p{javaWhitespace}]").replace(s, ""));
            }
            catch(Exception unused_ex) {
                throw new RuntimeException(uRISyntaxException0);
            }
            A.checkNotNullExpressionValue(uRI0, "{\n      // Unlikely edge…Unexpected!\n      }\n    }");
            return uRI0;
        }
    }

    public final URL url() {
        try {
            return new URL(this.i);
        }
        catch(MalformedURLException malformedURLException0) {
            throw new RuntimeException(malformedURLException0);
        }
    }

    public final String username() {
        return this.b;
    }
}

