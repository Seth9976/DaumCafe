package okhttp3;

import Zd.a;
import Zd.c;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.i0;
import kotlin.jvm.internal.A;
import kotlin.text.N;
import kotlin.text.Regex;
import kotlin.text.T;
import kotlin.text.Y;
import net.daum.android.cafe.widget.errorlayout.d;

public final class b0 {
    public static final a0 Companion = null;
    public static final String INVALID_HOST = "Invalid URL host";
    public String a;
    public String b;
    public String c;
    public String d;
    public int e;
    public final ArrayList f;
    public List g;
    public String h;

    static {
        b0.Companion = new a0(null);
    }

    public b0() {
        super();
        this.b = "";
        this.c = "";
        this.e = -1;
        ArrayList arrayList0 = new ArrayList();
        this.f = arrayList0;
        arrayList0.add("");
    }

    public final void a(String s, boolean z) {
        int v = 0;
        do {
            int v1 = c.delimiterOffset(s, "/\\", v, s.length());
            this.d(s, v, v1, v1 < s.length(), z);
            v = v1 + 1;
        }
        while(v <= s.length());
    }

    public final b0 addEncodedPathSegment(String s) {
        A.checkNotNullParameter(s, "encodedPathSegment");
        this.d(s, 0, s.length(), false, true);
        return this;
    }

    public final b0 addEncodedPathSegments(String s) {
        A.checkNotNullParameter(s, "encodedPathSegments");
        this.a(s, true);
        return this;
    }

    public final b0 addEncodedQueryParameter(String s, String s1) {
        A.checkNotNullParameter(s, "encodedName");
        if(this.g == null) {
            this.g = new ArrayList();
        }
        List list0 = this.g;
        A.checkNotNull(list0);
        list0.add(c0.canonicalize$okhttp$default(d0.Companion, s, 0, 0, " \"\'<>#&=", true, false, true, false, null, 0xD3, null));
        List list1 = this.g;
        A.checkNotNull(list1);
        list1.add((s1 == null ? null : c0.canonicalize$okhttp$default(d0.Companion, s1, 0, 0, " \"\'<>#&=", true, false, true, false, null, 0xD3, null)));
        return this;
    }

    public final b0 addPathSegment(String s) {
        A.checkNotNullParameter(s, "pathSegment");
        this.d(s, 0, s.length(), false, false);
        return this;
    }

    public final b0 addPathSegments(String s) {
        A.checkNotNullParameter(s, "pathSegments");
        this.a(s, false);
        return this;
    }

    public final b0 addQueryParameter(String s, String s1) {
        A.checkNotNullParameter(s, "name");
        if(this.g == null) {
            this.g = new ArrayList();
        }
        List list0 = this.g;
        A.checkNotNull(list0);
        list0.add(c0.canonicalize$okhttp$default(d0.Companion, s, 0, 0, " !\"#$&\'(),/:;<=>?@[]\\^`{|}~", false, false, true, false, null, 0xDB, null));
        List list1 = this.g;
        A.checkNotNull(list1);
        list1.add((s1 == null ? null : c0.canonicalize$okhttp$default(d0.Companion, s1, 0, 0, " !\"#$&\'(),/:;<=>?@[]\\^`{|}~", false, false, true, false, null, 0xDB, null)));
        return this;
    }

    // 去混淆评级： 低(20)
    public static boolean b(String s) {
        return A.areEqual(s, ".") || N.equals(s, "%2e", true);
    }

    public final d0 build() {
        ArrayList arrayList1;
        int v1;
        String s = this.a;
        if(s == null) {
            throw new IllegalStateException("scheme == null");
        }
        c0 c00 = d0.Companion;
        String s1 = c0.percentDecode$okhttp$default(c00, this.b, 0, 0, false, 7, null);
        String s2 = c0.percentDecode$okhttp$default(c00, this.c, 0, 0, false, 7, null);
        String s3 = this.d;
        if(s3 == null) {
            throw new IllegalStateException("host == null");
        }
        int v = this.e;
        if(v == -1) {
            String s4 = this.a;
            A.checkNotNull(s4);
            v1 = c00.defaultPort(s4);
        }
        else {
            v1 = v;
        }
        ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(this.f, 10));
        for(Object object0: this.f) {
            arrayList0.add(c0.percentDecode$okhttp$default(d0.Companion, ((String)object0), 0, 0, false, 7, null));
        }
        List list0 = this.g;
        if(list0 == null) {
            arrayList1 = null;
        }
        else {
            arrayList1 = new ArrayList(i0.collectionSizeOrDefault(list0, 10));
            for(Object object1: list0) {
                String s5 = (String)object1;
                arrayList1.add((s5 == null ? null : c0.percentDecode$okhttp$default(d0.Companion, s5, 0, 0, true, 3, null)));
            }
        }
        String s6 = this.h;
        return s6 == null ? new d0(s, s1, s2, s3, v1, arrayList0, arrayList1, null, this.toString()) : new d0(s, s1, s2, s3, v1, arrayList0, arrayList1, c0.percentDecode$okhttp$default(d0.Companion, s6, 0, 0, false, 7, null), this.toString());
    }

    // 去混淆评级： 低(40)
    public static boolean c(String s) {
        return A.areEqual(s, "..") || N.equals(s, "%2e.", true) || N.equals(s, ".%2e", true) || N.equals(s, "%2e%2e", true);
    }

    public final void d(String s, int v, int v1, boolean z, boolean z1) {
        String s1 = c0.canonicalize$okhttp$default(d0.Companion, s, v, v1, " \"<>^`{}|/\\?#", z1, false, false, false, null, 0xF0, null);
        if(b0.b(s1)) {
            return;
        }
        boolean z2 = b0.c(s1);
        ArrayList arrayList0 = this.f;
        if(z2) {
            if(((String)arrayList0.remove(arrayList0.size() - 1)).length() == 0 && !arrayList0.isEmpty()) {
                arrayList0.set(arrayList0.size() - 1, "");
                return;
            }
            arrayList0.add("");
            return;
        }
        if(((CharSequence)d.b(arrayList0, 1)).length() == 0) {
            arrayList0.set(arrayList0.size() - 1, s1);
        }
        else {
            arrayList0.add(s1);
        }
        if(z) {
            arrayList0.add("");
        }
    }

    public final void e(String s) {
        List list0 = this.g;
        A.checkNotNull(list0);
        int v = list0.size() - 2;
        int v1 = P7.d.getProgressionLastElement(v, 0, -2);
        if(v1 <= v) {
            while(true) {
                List list1 = this.g;
                A.checkNotNull(list1);
                if(A.areEqual(s, list1.get(v))) {
                    List list2 = this.g;
                    A.checkNotNull(list2);
                    list2.remove(v + 1);
                    List list3 = this.g;
                    A.checkNotNull(list3);
                    list3.remove(v);
                    List list4 = this.g;
                    A.checkNotNull(list4);
                    if(list4.isEmpty()) {
                        this.g = null;
                        return;
                    }
                }
                if(v == v1) {
                    break;
                }
                v -= 2;
            }
        }
    }

    public final b0 encodedFragment(String s) {
        this.h = s == null ? null : c0.canonicalize$okhttp$default(d0.Companion, s, 0, 0, "", true, false, false, true, null, 0xB3, null);
        return this;
    }

    public final b0 encodedPassword(String s) {
        A.checkNotNullParameter(s, "encodedPassword");
        this.c = c0.canonicalize$okhttp$default(d0.Companion, s, 0, 0, " \"\':;<=>@[]^`{}|/\\?#", true, false, false, false, null, 0xF3, null);
        return this;
    }

    public final b0 encodedPath(String s) {
        A.checkNotNullParameter(s, "encodedPath");
        if(!N.startsWith$default(s, "/", false, 2, null)) {
            throw new IllegalArgumentException(("unexpected encodedPath: " + s).toString());
        }
        this.f(0, s.length(), s);
        return this;
    }

    public final b0 encodedQuery(String s) {
        List list0;
        if(s == null) {
            list0 = null;
        }
        else {
            c0 c00 = d0.Companion;
            String s1 = c0.canonicalize$okhttp$default(c00, s, 0, 0, " \"\'<>#", true, false, true, false, null, 0xD3, null);
            list0 = s1 == null ? null : c00.toQueryNamesAndValues$okhttp(s1);
        }
        this.g = list0;
        return this;
    }

    public final b0 encodedUsername(String s) {
        A.checkNotNullParameter(s, "encodedUsername");
        this.b = c0.canonicalize$okhttp$default(d0.Companion, s, 0, 0, " \"\':;<=>@[]^`{}|/\\?#", true, false, false, false, null, 0xF3, null);
        return this;
    }

    public final void f(int v, int v1, String s) {
        if(v == v1) {
            return;
        }
        ArrayList arrayList0 = this.f;
        switch(s.charAt(v)) {
            case 0x2F: 
            case 92: {
                arrayList0.clear();
                arrayList0.add("");
                ++v;
                break;
            }
            default: {
                arrayList0.set(arrayList0.size() - 1, "");
            }
        }
    alab1:
        while(true) {
            for(int v2 = v; true; v2 = v + 1) {
                if(v2 >= v1) {
                    break alab1;
                }
                v = c.delimiterOffset(s, "/\\", v2, v1);
                boolean z = v < v1;
                this.d(s, v2, v, z, true);
                if(!z) {
                    break;
                }
            }
        }
    }

    public final b0 fragment(String s) {
        this.h = s == null ? null : c0.canonicalize$okhttp$default(d0.Companion, s, 0, 0, "", false, false, false, true, null, 0xBB, null);
        return this;
    }

    public final String getEncodedFragment$okhttp() {
        return this.h;
    }

    public final String getEncodedPassword$okhttp() {
        return this.c;
    }

    public final List getEncodedPathSegments$okhttp() {
        return this.f;
    }

    public final List getEncodedQueryNamesAndValues$okhttp() {
        return this.g;
    }

    public final String getEncodedUsername$okhttp() {
        return this.b;
    }

    public final String getHost$okhttp() {
        return this.d;
    }

    public final int getPort$okhttp() {
        return this.e;
    }

    public final String getScheme$okhttp() {
        return this.a;
    }

    public final b0 host(String s) {
        A.checkNotNullParameter(s, "host");
        String s1 = a.toCanonicalHost(c0.percentDecode$okhttp$default(d0.Companion, s, 0, 0, false, 7, null));
        if(s1 == null) {
            throw new IllegalArgumentException("unexpected host: " + s);
        }
        this.d = s1;
        return this;
    }

    public final b0 parse$okhttp(d0 d00, String s) {
        int v12;
        int v11;
        int v10;
        int v7;
        int v4;
        String s1 = s;
        A.checkNotNullParameter(s1, "input");
        int v = c.indexOfFirstNonAsciiWhitespace$default(s1, 0, 0, 3, null);
        int v1 = c.indexOfLastNonAsciiWhitespace$default(s1, v, 0, 2, null);
        a0 a00 = b0.Companion;
        int v2 = a0.access$schemeDelimiterOffset(a00, s1, v, v1);
        if(v2 != -1) {
            if(N.startsWith(s1, "https:", v, true)) {
                this.a = "https";
                v += 6;
                goto label_20;
            }
            if(N.startsWith(s1, "http:", v, true)) {
                this.a = "http";
                v += 5;
                goto label_20;
            }
            String s2 = s1.substring(0, v2);
            A.checkNotNullExpressionValue(s2, "this as java.lang.String…ing(startIndex, endIndex)");
            throw new IllegalArgumentException("Expected URL scheme \'http\' or \'https\' but was \'" + s2 + '\'');
        }
        if(d00 != null) {
            this.a = d00.scheme();
        label_20:
            int v3 = a0.access$slashCount(a00, s1, v, v1);
            if(v3 < 2 && d00 != null && A.areEqual(d00.scheme(), this.a)) {
                this.b = d00.encodedUsername();
                this.c = d00.encodedPassword();
                this.d = d00.host();
                this.e = d00.port();
                this.f.clear();
                Collection collection0 = d00.encodedPathSegments();
                this.f.addAll(collection0);
                if(v == v1 || s1.charAt(v) == 35) {
                    this.encodedQuery(d00.encodedQuery());
                }
                v4 = v1;
                goto label_81;
            }
            int v5 = 0;
            boolean z = false;
            int v6 = v + v3;
            while(true) {
                v7 = c.delimiterOffset(s1, "@/\\?#", v6, v1);
                int v8 = v7 == v1 ? -1 : s1.charAt(v7);
                if(v8 == -1 || v8 == 35 || v8 == 0x2F || (v8 == 0x3F || v8 == 92)) {
                    break;
                }
                if(v8 == 0x40) {
                    if(v5 == 0) {
                        int v9 = c.delimiterOffset(s1, ':', v6, v7);
                        c0 c00 = d0.Companion;
                        String s3 = c0.canonicalize$okhttp$default(c00, s, v6, v9, " \"\':;<=>@[]^`{}|/\\?#", true, false, false, false, null, 0xF0, null);
                        if(z) {
                            s3 = androidx.compose.ui.contentcapture.a.s(new StringBuilder(), this.b, "%40", s3);
                        }
                        this.b = s3;
                        if(v9 == v7) {
                            v10 = v7;
                            v11 = 0;
                        }
                        else {
                            v10 = v7;
                            this.c = c0.canonicalize$okhttp$default(c00, s, v9 + 1, v7, " \"\':;<=>@[]^`{}|/\\?#", true, false, false, false, null, 0xF0, null);
                            v11 = 1;
                        }
                        v5 = v11;
                        v12 = v1;
                        z = true;
                    }
                    else {
                        v10 = v7;
                        v12 = v1;
                        this.c = this.c + "%40" + c0.canonicalize$okhttp$default(d0.Companion, s, v6, v10, " \"\':;<=>@[]^`{}|/\\?#", true, false, false, false, null, 0xF0, null);
                    }
                    v6 = v10 + 1;
                    v1 = v12;
                }
            }
            v4 = v1;
            a0 a01 = b0.Companion;
            int v13 = a0.access$portColonOffset(a01, s1, v6, v7);
            if(v13 + 1 < v7) {
                this.d = a.toCanonicalHost(c0.percentDecode$okhttp$default(d0.Companion, s, v6, v13, false, 4, null));
                int v14 = a0.access$parsePort(a01, s1, v13 + 1, v7);
                this.e = v14;
                if(v14 == -1) {
                    String s4 = s1.substring(v13 + 1, v7);
                    A.checkNotNullExpressionValue(s4, "this as java.lang.String…ing(startIndex, endIndex)");
                    throw new IllegalArgumentException(("Invalid URL port: \"" + s4 + '\"').toString());
                }
            }
            else {
                this.d = a.toCanonicalHost(c0.percentDecode$okhttp$default(d0.Companion, s, v6, v13, false, 4, null));
                String s5 = this.a;
                A.checkNotNull(s5);
                this.e = d0.Companion.defaultPort(s5);
            }
            if(this.d != null) {
                v = v7;
            label_81:
                int v15 = c.delimiterOffset(s1, "?#", v, v4);
                this.f(v, v15, s1);
                if(v15 < v4 && s1.charAt(v15) == 0x3F) {
                    int v16 = c.delimiterOffset(s1, '#', v15, v4);
                    String s6 = c0.canonicalize$okhttp$default(d0.Companion, s, v15 + 1, v16, " \"\'<>#", true, false, true, false, null, 0xD0, null);
                    this.g = d0.Companion.toQueryNamesAndValues$okhttp(s6);
                    v15 = v16;
                }
                if(v15 < v4 && s1.charAt(v15) == 35) {
                    this.h = c0.canonicalize$okhttp$default(d0.Companion, s, v15 + 1, v4, "", true, false, false, true, null, 0xB0, null);
                }
                return this;
            }
            String s7 = s1.substring(v6, v13);
            A.checkNotNullExpressionValue(s7, "this as java.lang.String…ing(startIndex, endIndex)");
            throw new IllegalArgumentException(("Invalid URL host: \"" + s7 + '\"').toString());
        }
        if(s.length() > 6) {
            s1 = Y.take(s1, 6) + "...";
        }
        throw new IllegalArgumentException("Expected URL scheme \'http\' or \'https\' but no scheme was found for " + s1);
    }

    public final b0 password(String s) {
        A.checkNotNullParameter(s, "password");
        this.c = c0.canonicalize$okhttp$default(d0.Companion, s, 0, 0, " \"\':;<=>@[]^`{}|/\\?#", false, false, false, false, null, 0xFB, null);
        return this;
    }

    public final b0 port(int v) {
        if(1 > v || v >= 0x10000) {
            throw new IllegalArgumentException(("unexpected port: " + v).toString());
        }
        this.e = v;
        return this;
    }

    public final b0 query(String s) {
        List list0;
        if(s == null) {
            list0 = null;
        }
        else {
            c0 c00 = d0.Companion;
            String s1 = c0.canonicalize$okhttp$default(c00, s, 0, 0, " \"\'<>#", false, false, true, false, null, 0xDB, null);
            list0 = s1 == null ? null : c00.toQueryNamesAndValues$okhttp(s1);
        }
        this.g = list0;
        return this;
    }

    public final b0 reencodeForUri$okhttp() {
        String s = this.d;
        String s1 = null;
        this.d = s == null ? null : new Regex("[\"<>^`{|}]").replace(s, "");
        ArrayList arrayList0 = this.f;
        int v = arrayList0.size();
        for(int v2 = 0; v2 < v; ++v2) {
            String s2 = (String)arrayList0.get(v2);
            arrayList0.set(v2, c0.canonicalize$okhttp$default(d0.Companion, s2, 0, 0, "[]", true, true, false, false, null, 0xE3, null));
        }
        List list0 = this.g;
        if(list0 != null) {
            int v3 = list0.size();
            for(int v1 = 0; v1 < v3; ++v1) {
                String s3 = (String)list0.get(v1);
                list0.set(v1, (s3 == null ? null : c0.canonicalize$okhttp$default(d0.Companion, s3, 0, 0, "\\^`{|}", true, true, true, false, null, 0xC3, null)));
            }
        }
        String s4 = this.h;
        if(s4 != null) {
            s1 = c0.canonicalize$okhttp$default(d0.Companion, s4, 0, 0, " \"#<>\\^`{|}", true, true, false, true, null, 0xA3, null);
        }
        this.h = s1;
        return this;
    }

    public final b0 removeAllEncodedQueryParameters(String s) {
        A.checkNotNullParameter(s, "encodedName");
        if(this.g == null) {
            return this;
        }
        this.e(c0.canonicalize$okhttp$default(d0.Companion, s, 0, 0, " \"\'<>#&=", true, false, true, false, null, 0xD3, null));
        return this;
    }

    public final b0 removeAllQueryParameters(String s) {
        A.checkNotNullParameter(s, "name");
        if(this.g == null) {
            return this;
        }
        this.e(c0.canonicalize$okhttp$default(d0.Companion, s, 0, 0, " !\"#$&\'(),/:;<=>?@[]\\^`{|}~", false, false, true, false, null, 0xDB, null));
        return this;
    }

    public final b0 removePathSegment(int v) {
        ArrayList arrayList0 = this.f;
        arrayList0.remove(v);
        if(arrayList0.isEmpty()) {
            arrayList0.add("");
        }
        return this;
    }

    public final b0 scheme(String s) {
        A.checkNotNullParameter(s, "scheme");
        if(N.equals(s, "http", true)) {
            this.a = "http";
            return this;
        }
        if(!N.equals(s, "https", true)) {
            throw new IllegalArgumentException("unexpected scheme: " + s);
        }
        this.a = "https";
        return this;
    }

    public final void setEncodedFragment$okhttp(String s) {
        this.h = s;
    }

    public final void setEncodedPassword$okhttp(String s) {
        A.checkNotNullParameter(s, "<set-?>");
        this.c = s;
    }

    public final b0 setEncodedPathSegment(int v, String s) {
        A.checkNotNullParameter(s, "encodedPathSegment");
        String s1 = c0.canonicalize$okhttp$default(d0.Companion, s, 0, 0, " \"<>^`{}|/\\?#", true, false, false, false, null, 0xF3, null);
        this.f.set(v, s1);
        if(b0.b(s1) || b0.c(s1)) {
            throw new IllegalArgumentException(("unexpected path segment: " + s).toString());
        }
        return this;
    }

    public final void setEncodedQueryNamesAndValues$okhttp(List list0) {
        this.g = list0;
    }

    public final b0 setEncodedQueryParameter(String s, String s1) {
        A.checkNotNullParameter(s, "encodedName");
        this.removeAllEncodedQueryParameters(s);
        this.addEncodedQueryParameter(s, s1);
        return this;
    }

    public final void setEncodedUsername$okhttp(String s) {
        A.checkNotNullParameter(s, "<set-?>");
        this.b = s;
    }

    public final void setHost$okhttp(String s) {
        this.d = s;
    }

    public final b0 setPathSegment(int v, String s) {
        A.checkNotNullParameter(s, "pathSegment");
        String s1 = c0.canonicalize$okhttp$default(d0.Companion, s, 0, 0, " \"<>^`{}|/\\?#", false, false, false, false, null, 0xFB, null);
        if(b0.b(s1) || b0.c(s1)) {
            throw new IllegalArgumentException(("unexpected path segment: " + s).toString());
        }
        this.f.set(v, s1);
        return this;
    }

    public final void setPort$okhttp(int v) {
        this.e = v;
    }

    public final b0 setQueryParameter(String s, String s1) {
        A.checkNotNullParameter(s, "name");
        this.removeAllQueryParameters(s);
        this.addQueryParameter(s, s1);
        return this;
    }

    public final void setScheme$okhttp(String s) {
        this.a = s;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder();
        String s = this.a;
        if(s == null) {
            stringBuilder0.append("//");
        }
        else {
            stringBuilder0.append(s);
            stringBuilder0.append("://");
        }
        if(this.b.length() > 0 || this.c.length() > 0) {
            stringBuilder0.append(this.b);
            if(this.c.length() > 0) {
                stringBuilder0.append(':');
                stringBuilder0.append(this.c);
            }
            stringBuilder0.append('@');
        }
        String s1 = this.d;
        if(s1 != null) {
            A.checkNotNull(s1);
            if(T.contains$default(s1, ':', false, 2, null)) {
                stringBuilder0.append('[');
                stringBuilder0.append(this.d);
                stringBuilder0.append(']');
            }
            else {
                stringBuilder0.append(this.d);
            }
        }
        int v = this.e;
        if(v != -1 || this.a != null) {
            if(v == -1) {
                String s2 = this.a;
                A.checkNotNull(s2);
                v = d0.Companion.defaultPort(s2);
            }
            String s3 = this.a;
            if(s3 == null) {
                stringBuilder0.append(':');
                stringBuilder0.append(v);
            }
            else {
                A.checkNotNull(s3);
                if(v != d0.Companion.defaultPort(s3)) {
                    stringBuilder0.append(':');
                    stringBuilder0.append(v);
                }
            }
        }
        c0 c00 = d0.Companion;
        c00.toPathString$okhttp(this.f, stringBuilder0);
        if(this.g != null) {
            stringBuilder0.append('?');
            List list0 = this.g;
            A.checkNotNull(list0);
            c00.toQueryString$okhttp(list0, stringBuilder0);
        }
        if(this.h != null) {
            stringBuilder0.append('#');
            stringBuilder0.append(this.h);
        }
        String s4 = stringBuilder0.toString();
        A.checkNotNullExpressionValue(s4, "StringBuilder().apply(builderAction).toString()");
        return s4;
    }

    public final b0 username(String s) {
        A.checkNotNullParameter(s, "username");
        this.b = c0.canonicalize$okhttp$default(d0.Companion, s, 0, 0, " \"\':;<=>@[]^`{}|/\\?#", false, false, false, false, null, 0xFB, null);
        return this;
    }
}

