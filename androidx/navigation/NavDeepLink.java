package androidx.navigation;

import U7.a;
import android.net.Uri;
import android.os.Bundle;
import androidx.core.os.f;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map.Entry;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.L;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.collections.f0;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.collections.n0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.l;
import kotlin.n;
import kotlin.t;
import kotlin.text.N;
import kotlin.text.T;

public final class NavDeepLink {
    public final String a;
    public final String b;
    public final String c;
    public final ArrayList d;
    public final String e;
    public final l f;
    public final l g;
    public final l h;
    public boolean i;
    public final l j;
    public final l k;
    public final l l;
    public final l m;
    public final String n;
    public final l o;
    public boolean p;
    public static final Pattern q;
    public static final Pattern r;

    static {
        new E(null);
        NavDeepLink.q = Pattern.compile("^[a-zA-Z]+[+\\w\\-.]*:");
        NavDeepLink.r = Pattern.compile("\\{(.+?)\\}");
    }

    public NavDeepLink(String s) {
        A.checkNotNullParameter(s, "uri");
        this(s, null, null);
    }

    public NavDeepLink(String s, String s1, String s2) {
        super();
        this.a = s;
        this.b = s1;
        this.c = s2;
        ArrayList arrayList0 = new ArrayList();
        this.d = arrayList0;
        this.f = n.lazy(new a() {
            {
                NavDeepLink.this = navDeepLink0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final Pattern invoke() {
                String s = NavDeepLink.access$getPathRegex$p(NavDeepLink.this);
                return s == null ? null : Pattern.compile(s, 2);
            }
        });
        this.g = n.lazy(new a() {
            {
                NavDeepLink.this = navDeepLink0;
                super(0);
            }

            public final Boolean invoke() {
                return NavDeepLink.this.getUriPattern() == null || Uri.parse(NavDeepLink.this.getUriPattern()).getQuery() == null ? false : true;
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        });
        androidx.navigation.NavDeepLink.queryArgsMap.2 navDeepLink$queryArgsMap$20 = new a() {
            {
                NavDeepLink.this = navDeepLink0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final Map invoke() {
                return NavDeepLink.access$parseQuery(NavDeepLink.this);
            }
        };
        this.h = n.lazy(LazyThreadSafetyMode.NONE, navDeepLink$queryArgsMap$20);
        androidx.navigation.NavDeepLink.fragArgsAndRegex.2 navDeepLink$fragArgsAndRegex$20 = new a() {
            {
                NavDeepLink.this = navDeepLink0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final Pair invoke() {
                return NavDeepLink.access$parseFragment(NavDeepLink.this);
            }
        };
        this.j = n.lazy(LazyThreadSafetyMode.NONE, navDeepLink$fragArgsAndRegex$20);
        androidx.navigation.NavDeepLink.fragArgs.2 navDeepLink$fragArgs$20 = new a() {
            {
                NavDeepLink.this = navDeepLink0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final List invoke() {
                Pair pair0 = NavDeepLink.access$getFragArgsAndRegex(NavDeepLink.this);
                if(pair0 != null) {
                    List list0 = (List)pair0.getFirst();
                    if(list0 != null) {
                        return list0;
                    }
                }
                return new ArrayList();
            }
        };
        this.k = n.lazy(LazyThreadSafetyMode.NONE, navDeepLink$fragArgs$20);
        androidx.navigation.NavDeepLink.fragRegex.2 navDeepLink$fragRegex$20 = new a() {
            {
                NavDeepLink.this = navDeepLink0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final String invoke() {
                Pair pair0 = NavDeepLink.access$getFragArgsAndRegex(NavDeepLink.this);
                return pair0 == null ? null : ((String)pair0.getSecond());
            }
        };
        this.l = n.lazy(LazyThreadSafetyMode.NONE, navDeepLink$fragRegex$20);
        this.m = n.lazy(new a() {
            {
                NavDeepLink.this = navDeepLink0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final Pattern invoke() {
                String s = NavDeepLink.access$getFragRegex(NavDeepLink.this);
                return s == null ? null : Pattern.compile(s, 2);
            }
        });
        this.o = n.lazy(new a() {
            {
                NavDeepLink.this = navDeepLink0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final Pattern invoke() {
                String s = NavDeepLink.access$getMimeTypeRegex$p(NavDeepLink.this);
                return s == null ? null : Pattern.compile(s);
            }
        });
        if(s != null) {
            StringBuilder stringBuilder0 = new StringBuilder("^");
            if(!NavDeepLink.q.matcher(s).find()) {
                stringBuilder0.append("http[s]?://");
            }
            Matcher matcher0 = Pattern.compile("(\\?|\\#|$)").matcher(s);
            matcher0.find();
            boolean z = false;
            String s3 = s.substring(0, matcher0.start());
            A.checkNotNullExpressionValue(s3, "substring(...)");
            NavDeepLink.a(s3, arrayList0, stringBuilder0);
            if(!T.contains$default(stringBuilder0, ".*", false, 2, null) && !T.contains$default(stringBuilder0, "([^/]+?)", false, 2, null)) {
                z = true;
            }
            this.p = z;
            stringBuilder0.append("($|(\\?(.)*)|(\\#(.)*))");
            String s4 = stringBuilder0.toString();
            A.checkNotNullExpressionValue(s4, "uriRegex.toString()");
            this.e = N.replace$default(s4, ".*", "\\E.*\\Q", false, 4, null);
        }
        if(s2 != null) {
            if(!Pattern.compile("^[\\s\\S]+/[\\s\\S]+$").matcher(s2).matches()) {
                throw new IllegalArgumentException(("The given mimeType " + s2 + " does not match to required \"type/subtype\" format").toString());
            }
            F f0 = new F(s2);
            this.n = N.replace$default(("^(" + f0.getType() + "|[*]+)/(" + f0.getSubType() + "|[*]+)$"), "*|[*]", "[\\s\\S]", false, 4, null);
        }
    }

    public static void a(String s, ArrayList arrayList0, StringBuilder stringBuilder0) {
        Matcher matcher0 = NavDeepLink.r.matcher(s);
        int v;
        for(v = 0; matcher0.find(); v = matcher0.end()) {
            String s1 = matcher0.group(1);
            A.checkNotNull(s1, "null cannot be cast to non-null type kotlin.String");
            arrayList0.add(s1);
            if(matcher0.start() > v) {
                String s2 = s.substring(v, matcher0.start());
                A.checkNotNullExpressionValue(s2, "substring(...)");
                stringBuilder0.append(Pattern.quote(s2));
            }
            stringBuilder0.append("([^/]*?|)");
        }
        if(v < s.length()) {
            String s3 = s.substring(v);
            A.checkNotNullExpressionValue(s3, "substring(...)");
            stringBuilder0.append(Pattern.quote(s3));
        }
    }

    public static final Pair access$getFragArgsAndRegex(NavDeepLink navDeepLink0) {
        return (Pair)navDeepLink0.j.getValue();
    }

    public static final String access$getFragRegex(NavDeepLink navDeepLink0) {
        return (String)navDeepLink0.l.getValue();
    }

    public static final String access$getMimeTypeRegex$p(NavDeepLink navDeepLink0) {
        return navDeepLink0.n;
    }

    public static final String access$getPathRegex$p(NavDeepLink navDeepLink0) {
        return navDeepLink0.e;
    }

    public static final Pair access$parseFragment(NavDeepLink navDeepLink0) {
        String s = navDeepLink0.a;
        if(s != null && Uri.parse(s).getFragment() != null) {
            ArrayList arrayList0 = new ArrayList();
            String s1 = Uri.parse(s).getFragment();
            StringBuilder stringBuilder0 = new StringBuilder();
            A.checkNotNull(s1);
            NavDeepLink.a(s1, arrayList0, stringBuilder0);
            String s2 = stringBuilder0.toString();
            A.checkNotNullExpressionValue(s2, "fragRegex.toString()");
            return t.to(arrayList0, s2);
        }
        return null;
    }

    public static final Map access$parseQuery(NavDeepLink navDeepLink0) {
        navDeepLink0.getClass();
        Map map0 = new LinkedHashMap();
        if(((Boolean)navDeepLink0.g.getValue()).booleanValue()) {
            String s = navDeepLink0.a;
            Uri uri0 = Uri.parse(s);
            for(Object object0: uri0.getQueryParameterNames()) {
                String s1 = (String)object0;
                StringBuilder stringBuilder0 = new StringBuilder();
                List list0 = uri0.getQueryParameters(s1);
                if(list0.size() > 1) {
                    throw new IllegalArgumentException(("Query parameter " + s1 + " must only be present once in " + s + ". To support repeated query parameters, use an array type for your argument and the pattern provided in your URI will be used to parse each query parameter instance.").toString());
                }
                A.checkNotNullExpressionValue(list0, "queryParams");
                String s2 = (String)s0.firstOrNull(list0);
                if(s2 == null) {
                    navDeepLink0.i = true;
                    s2 = s1;
                }
                Matcher matcher0 = NavDeepLink.r.matcher(s2);
                G g0 = new G();
                int v;
                for(v = 0; matcher0.find(); v = matcher0.end()) {
                    String s3 = matcher0.group(1);
                    A.checkNotNull(s3, "null cannot be cast to non-null type kotlin.String");
                    g0.addArgumentName(s3);
                    A.checkNotNullExpressionValue(s2, "queryParam");
                    String s4 = s2.substring(v, matcher0.start());
                    A.checkNotNullExpressionValue(s4, "substring(...)");
                    stringBuilder0.append(Pattern.quote(s4));
                    stringBuilder0.append("(.+?)?");
                }
                if(v < s2.length()) {
                    A.checkNotNullExpressionValue(s2, "queryParam");
                    String s5 = s2.substring(v);
                    A.checkNotNullExpressionValue(s5, "substring(...)");
                    stringBuilder0.append(Pattern.quote(s5));
                }
                String s6 = stringBuilder0.toString();
                A.checkNotNullExpressionValue(s6, "argRegex.toString()");
                g0.setParamRegex(N.replace$default(s6, ".*", "\\E.*\\Q", false, 4, null));
                A.checkNotNullExpressionValue(s1, "paramName");
                map0.put(s1, g0);
            }
        }
        return map0;
    }

    public final boolean b(Matcher matcher0, Bundle bundle0, Map map0) {
        ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(this.d, 10));
        int v = 0;
        for(Object object0: this.d) {
            if(v < 0) {
                h0.throwIndexOverflow();
            }
            String s = (String)object0;
            String s1 = Uri.decode(matcher0.group(v + 1));
            m m0 = (m)map0.get(s);
            try {
                A.checkNotNullExpressionValue(s1, "value");
                if(m0 == null) {
                    bundle0.putString(s, s1);
                }
                else {
                    m0.getType().parseAndPut(bundle0, s, s1);
                }
            }
            catch(IllegalArgumentException unused_ex) {
                return false;
            }
            arrayList0.add(L.INSTANCE);
            ++v;
        }
        return true;
    }

    public final boolean c(Uri uri0, Bundle bundle0, Map map0) {
        L l0;
        boolean z;
        for(Object object0: ((Map)this.h.getValue()).entrySet()) {
            String s = (String)((Map.Entry)object0).getKey();
            G g0 = (G)((Map.Entry)object0).getValue();
            List list0 = uri0.getQueryParameters(s);
            if(this.i) {
                String s1 = uri0.getQuery();
                if(s1 != null && !A.areEqual(s1, uri0.toString())) {
                    list0 = f0.listOf(s1);
                }
            }
            A.checkNotNullExpressionValue(list0, "inputParams");
            Bundle bundle1 = f.bundleOf(new Pair[0]);
            for(Object object1: g0.getArguments()) {
                String s2 = (String)object1;
                m m0 = (m)map0.get(s2);
                t0 t00 = m0 == null ? null : m0.getType();
                if(t00 instanceof androidx.navigation.f && !m0.isDefaultValuePresent()) {
                    t00.put(bundle1, s2, ((androidx.navigation.f)t00).emptyCollection());
                }
            }
            for(Object object2: list0) {
                String s3 = g0.getParamRegex();
                Matcher matcher0 = s3 == null ? null : Pattern.compile(s3, 0x20).matcher(((String)object2));
                if(matcher0 != null && matcher0.matches()) {
                    Iterable iterable0 = g0.getArguments();
                    ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
                    int v = 0;
                    for(Object object3: iterable0) {
                        if(v < 0) {
                            h0.throwIndexOverflow();
                        }
                        String s4 = (String)object3;
                        String s5 = matcher0.group(v + 1);
                        if(s5 == null) {
                            s5 = "";
                        }
                        else {
                            A.checkNotNullExpressionValue(s5, "argMatcher.group(index + 1) ?: \"\"");
                        }
                        m m1 = (m)map0.get(s4);
                        try {
                            if(bundle1.containsKey(s4)) {
                                if(bundle1.containsKey(s4)) {
                                    if(m1 != null) {
                                        t0 t01 = m1.getType();
                                        t01.parseAndPut(bundle1, s4, s5, t01.get(bundle1, s4));
                                    }
                                    z = false;
                                }
                                else {
                                    z = true;
                                }
                                l0 = Boolean.valueOf(z);
                            }
                            else {
                                if(m1 == null) {
                                    bundle1.putString(s4, s5);
                                }
                                else {
                                    m1.getType().parseAndPut(bundle1, s4, s5);
                                }
                                l0 = L.INSTANCE;
                            }
                        }
                        catch(IllegalArgumentException unused_ex) {
                            l0 = L.INSTANCE;
                        }
                        arrayList0.add(l0);
                        ++v;
                    }
                    continue;
                }
                return false;
            }
            bundle0.putAll(bundle1);
        }
        return true;
    }

    public final int calculateMatchingPathSegments$navigation_common_release(Uri uri0) {
        if(uri0 != null) {
            String s = this.a;
            if(s != null) {
                List list0 = uri0.getPathSegments();
                List list1 = Uri.parse(s).getPathSegments();
                A.checkNotNullExpressionValue(list0, "requestedPathSegments");
                A.checkNotNullExpressionValue(list1, "uriPathSegments");
                return s0.intersect(list0, list1).size();
            }
        }
        return 0;
    }

    // 去混淆评级： 低(40)
    @Override
    public boolean equals(Object object0) {
        return object0 != null && object0 instanceof NavDeepLink && A.areEqual(this.a, ((NavDeepLink)object0).a) && A.areEqual(this.b, ((NavDeepLink)object0).b) && A.areEqual(this.c, ((NavDeepLink)object0).c);
    }

    public final String getAction() {
        return this.b;
    }

    public final List getArgumentsNames$navigation_common_release() {
        ArrayList arrayList0 = this.d;
        Iterable iterable0 = ((Map)this.h.getValue()).values();
        ArrayList arrayList1 = new ArrayList();
        for(Object object0: iterable0) {
            n0.addAll(arrayList1, ((G)object0).getArguments());
        }
        return s0.plus(s0.plus(arrayList0, arrayList1), ((List)this.k.getValue()));
    }

    public final Bundle getMatchingArguments(Uri uri0, Map map0) {
        A.checkNotNullParameter(uri0, "deepLink");
        A.checkNotNullParameter(map0, "arguments");
        Pattern pattern0 = (Pattern)this.f.getValue();
        Matcher matcher0 = pattern0 == null ? null : pattern0.matcher(uri0.toString());
        if(matcher0 == null) {
            return null;
        }
        if(!matcher0.matches()) {
            return null;
        }
        Bundle bundle0 = new Bundle();
        if(!this.b(matcher0, bundle0, map0)) {
            return null;
        }
        if(((Boolean)this.g.getValue()).booleanValue() && !this.c(uri0, bundle0, map0)) {
            return null;
        }
        String s = uri0.getFragment();
        Pattern pattern1 = (Pattern)this.m.getValue();
        Matcher matcher1 = pattern1 == null ? null : pattern1.matcher(String.valueOf(s));
        if(matcher1 != null && matcher1.matches()) {
            Iterable iterable0 = (List)this.k.getValue();
            ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
            int v = 0;
            for(Object object0: iterable0) {
                if(v < 0) {
                    h0.throwIndexOverflow();
                }
                String s1 = (String)object0;
                String s2 = Uri.decode(matcher1.group(v + 1));
                m m0 = (m)map0.get(s1);
                try {
                    A.checkNotNullExpressionValue(s2, "value");
                    if(m0 == null) {
                        bundle0.putString(s1, s2);
                    }
                    else {
                        m0.getType().parseAndPut(bundle0, s1, s2);
                    }
                }
                catch(IllegalArgumentException unused_ex) {
                    break;
                }
                arrayList0.add(L.INSTANCE);
                ++v;
            }
        }
        return o.missingRequiredArguments(map0, new U7.l() {
            final Bundle $bundle;

            {
                this.$bundle = bundle0;
                super(1);
            }

            public final Boolean invoke(String s) {
                A.checkNotNullParameter(s, "argName");
                return Boolean.valueOf(!this.$bundle.containsKey(s));
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((String)object0));
            }
        }).isEmpty() ? bundle0 : null;
    }

    public final Bundle getMatchingPathAndQueryArgs$navigation_common_release(Uri uri0, Map map0) {
        A.checkNotNullParameter(map0, "arguments");
        Bundle bundle0 = new Bundle();
        if(uri0 == null) {
            return bundle0;
        }
        Pattern pattern0 = (Pattern)this.f.getValue();
        Matcher matcher0 = pattern0 == null ? null : pattern0.matcher(uri0.toString());
        if(matcher0 == null) {
            return bundle0;
        }
        if(!matcher0.matches()) {
            return bundle0;
        }
        this.b(matcher0, bundle0, map0);
        if(((Boolean)this.g.getValue()).booleanValue()) {
            this.c(uri0, bundle0, map0);
        }
        return bundle0;
    }

    public final String getMimeType() {
        return this.c;
    }

    public final int getMimeTypeMatchRating(String s) {
        A.checkNotNullParameter(s, "mimeType");
        String s1 = this.c;
        if(s1 != null) {
            Pattern pattern0 = (Pattern)this.o.getValue();
            A.checkNotNull(pattern0);
            return pattern0.matcher(s).matches() ? new F(s1).compareTo(new F(s)) : -1;
        }
        return -1;
    }

    public final String getUriPattern() {
        return this.a;
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = this.a == null ? 0 : this.a.hashCode();
        int v2 = this.b == null ? 0 : this.b.hashCode();
        String s = this.c;
        if(s != null) {
            v = s.hashCode();
        }
        return (v1 * 0x1F + v2) * 0x1F + v;
    }

    public final boolean isExactDeepLink() {
        return this.p;
    }

    public final boolean matches$navigation_common_release(Uri uri0) {
        A.checkNotNullParameter(uri0, "uri");
        return this.matches$navigation_common_release(new K(uri0, null, null));
    }

    public final boolean matches$navigation_common_release(K k0) {
        A.checkNotNullParameter(k0, "deepLinkRequest");
        Uri uri0 = k0.getUri();
        l l0 = this.f;
        if((uri0 == null ? 1 : 0) != (((Pattern)l0.getValue()) == null ? 0 : 1)) {
            if(uri0 == null) {
                goto label_8;
            }
            Pattern pattern0 = (Pattern)l0.getValue();
            A.checkNotNull(pattern0);
            if(pattern0.matcher(uri0.toString()).matches()) {
            label_8:
                String s = k0.getAction();
                if((s == null ? 1 : 0) != (this.b == null ? 0 : 1) && (s == null || A.areEqual(this.b, s))) {
                    String s1 = k0.getMimeType();
                    if((s1 == null ? 1 : 0) == (this.c == null ? 0 : 1)) {
                        return false;
                    }
                    if(s1 != null) {
                        Pattern pattern1 = (Pattern)this.o.getValue();
                        A.checkNotNull(pattern1);
                        return pattern1.matcher(s1).matches();
                    }
                    return true;
                }
                return false;
            }
        }
        return false;
    }

    public final void setExactDeepLink$navigation_common_release(boolean z) {
        this.p = z;
    }
}

