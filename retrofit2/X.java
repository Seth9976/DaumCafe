package retrofit2;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.net.URI;
import java.util.Map;
import okhttp3.D0;
import okhttp3.X;
import okhttp3.Z;
import okhttp3.d0;
import okhttp3.j0;
import okhttp3.n0;
import okhttp3.q;
import re.a;
import re.b;
import re.c;
import re.d;
import re.e;
import re.f;
import re.g;
import re.h;
import re.i;
import re.k;
import re.l;
import re.m;
import re.n;
import re.o;
import re.p;
import re.r;
import re.t;
import re.u;
import re.v;
import re.y;

public final class x {
    public final c0 a;
    public final q b;
    public final s c;
    public final int d;
    public final j e;

    public x(c0 c00, q q0, s s0, j j0, int v) {
        this.d = v;
        super();
        this.a = c00;
        this.b = q0;
        this.c = s0;
        this.e = j0;
    }

    public static x a(g0 g00, Method method0) {
        q q0;
        s s11;
        j j0;
        Type type15;
        boolean z7;
        Method method3;
        m0[] arr_m02;
        Type type12;
        int v13;
        int v12;
        Annotation[][] arr2_annotation1;
        s s10;
        U u0;
        Type type1;
        Annotation[] arr_annotation2;
        K k0;
        Method method2;
        m0[] arr_m01;
        int v10;
        int v9;
        M m0;
        m0 m00;
        Method method1;
        int v = 0;
        b0 b00 = new b0(g00, method0);
        Annotation[] arr_annotation = b00.c;
        for(int v1 = 0; true; ++v1) {
            method1 = b00.b;
            if(v1 >= arr_annotation.length) {
                break;
            }
            Annotation annotation0 = arr_annotation[v1];
            if(annotation0 instanceof b) {
                b00.b("DELETE", ((b)annotation0).value(), false);
            }
            else if(annotation0 instanceof f) {
                b00.b("GET", ((f)annotation0).value(), false);
            }
            else if(annotation0 instanceof g) {
                b00.b("HEAD", ((g)annotation0).value(), false);
            }
            else if(annotation0 instanceof n) {
                b00.b("PATCH", ((n)annotation0).value(), true);
            }
            else if(annotation0 instanceof o) {
                b00.b("POST", ((o)annotation0).value(), true);
            }
            else if(annotation0 instanceof p) {
                b00.b("PUT", ((p)annotation0).value(), true);
            }
            else if(annotation0 instanceof m) {
                b00.b("OPTIONS", ((m)annotation0).value(), false);
            }
            else if(annotation0 instanceof h) {
                b00.b(((h)annotation0).method(), ((h)annotation0).path(), ((h)annotation0).hasBody());
            }
            else if(annotation0 instanceof k) {
                String[] arr_s = ((k)annotation0).value();
                if(arr_s.length == 0) {
                    throw m0.j(method1, null, "@Headers annotation is empty.", new Object[0]);
                }
                X x0 = new X();
                int v2 = arr_s.length;
                for(int v3 = 0; v3 < v2; ++v3) {
                    String s = arr_s[v3];
                    int v4 = s.indexOf(58);
                    if(v4 == -1 || v4 == 0 || v4 == s.length() - 1) {
                        throw m0.j(method1, null, "@Headers value must be in the form \"Name: Value\". Found: \"%s\"", new Object[]{s});
                    }
                    String s1 = s.substring(0, v4);
                    String s2 = s.substring(v4 + 1).trim();
                    if("Content-Type".equalsIgnoreCase(s1)) {
                        try {
                            b00.t = j0.get(s2);
                        }
                        catch(IllegalArgumentException illegalArgumentException0) {
                            throw m0.j(method1, illegalArgumentException0, "Malformed content type: %s", new Object[]{s2});
                        }
                    }
                    else {
                        x0.add(s1, s2);
                    }
                }
                b00.s = x0.build();
            }
            else if(annotation0 instanceof l) {
                if(b00.p) {
                    throw m0.j(method1, null, "Only one encoding annotation is allowed.", new Object[0]);
                }
                b00.q = true;
            }
            else if(annotation0 instanceof e) {
                if(b00.q) {
                    throw m0.j(method1, null, "Only one encoding annotation is allowed.", new Object[0]);
                }
                b00.p = true;
            }
        }
        if(b00.n == null) {
            throw m0.j(method1, null, "HTTP method annotation is required (e.g., @GET, @POST, etc.).", new Object[0]);
        }
        if(!b00.o) {
            if(b00.q) {
                throw m0.j(method1, null, "Multipart can only be specified on HTTP methods with request body (e.g., @POST).", new Object[0]);
            }
            if(b00.p) {
                throw m0.j(method1, null, "FormUrlEncoded can only be specified on HTTP methods with request body (e.g., @POST).", new Object[0]);
            }
        }
        Annotation[][] arr2_annotation = b00.d;
        int v5 = arr2_annotation.length;
        b00.v = new m0[v5];
        int v6 = v5 - 1;
        int v7 = 0;
        while(v7 < v5) {
            m0[] arr_m0 = b00.v;
            Type type0 = b00.e[v7];
            Annotation[] arr_annotation1 = arr2_annotation[v7];
            if(arr_annotation1 == null) {
                arr2_annotation1 = arr2_annotation;
                v12 = v5;
                v13 = v6;
                type12 = type0;
                arr_m02 = arr_m0;
                method3 = method1;
                m00 = null;
            }
            else {
                int v8 = arr_annotation1.length;
                m00 = null;
                while(v < v8) {
                    Annotation annotation1 = arr_annotation1[v];
                    Class class0 = String.class;
                    if(annotation1 instanceof y) {
                        b00.c(v7, type0);
                        if(b00.m) {
                            throw m0.k(method1, v7, "Multiple @Url method annotations found.", new Object[0]);
                        }
                        if(b00.i) {
                            throw m0.k(method1, v7, "@Path parameters may not be used with @Url.", new Object[0]);
                        }
                        if(b00.j) {
                            throw m0.k(method1, v7, "A @Url parameter must not come after a @Query.", new Object[0]);
                        }
                        if(b00.k) {
                            throw m0.k(method1, v7, "A @Url parameter must not come after a @QueryName.", new Object[0]);
                        }
                        if(b00.l) {
                            throw m0.k(method1, v7, "A @Url parameter must not come after a @QueryMap.", new Object[0]);
                        }
                        if(b00.r != null) {
                            throw m0.k(method1, v7, "@Url cannot be used with @%s URL", new Object[]{b00.n});
                        }
                        b00.m = true;
                        if(type0 != d0.class && type0 != class0 && type0 != URI.class && (!(type0 instanceof Class) || !"android.net.Uri".equals(((Class)type0).getName()))) {
                            throw m0.k(method1, v7, "@Url must be okhttp3.HttpUrl, String, java.net.URI, or android.net.Uri type.", new Object[0]);
                        }
                        m0 = new P(method1, v7, 1);
                        v9 = v;
                        v10 = v8;
                        arr_m01 = arr_m0;
                        method2 = method1;
                        goto label_171;
                    }
                    else {
                        g0 g01 = b00.a;
                        if(annotation1 instanceof re.s) {
                            b00.c(v7, type0);
                            if(b00.j) {
                                throw m0.k(method1, v7, "A @Path parameter must not come after a @Query.", new Object[0]);
                            }
                            if(b00.k) {
                                throw m0.k(method1, v7, "A @Path parameter must not come after a @QueryName.", new Object[0]);
                            }
                            if(b00.l) {
                                throw m0.k(method1, v7, "A @Path parameter must not come after a @QueryMap.", new Object[0]);
                            }
                            if(b00.m) {
                                throw m0.k(method1, v7, "@Path parameters may not be used with @Url.", new Object[0]);
                            }
                            if(b00.r == null) {
                                throw m0.k(method1, v7, "@Path can only be used with relative url on @%s", new Object[]{b00.n});
                            }
                            b00.i = true;
                            String s3 = ((re.s)annotation1).value();
                            if(!b0.y.matcher(s3).matches()) {
                                throw m0.k(method1, v7, "@Path parameter name must match %s. Found: %s", new Object[]{b0.x.pattern(), s3});
                            }
                            if(!b00.u.contains(s3)) {
                                throw m0.k(method1, v7, "URL \"%s\" does not contain \"{%s}\".", new Object[]{b00.r, s3});
                            }
                            s s4 = g01.stringConverter(type0, arr_annotation1);
                            boolean z = ((re.s)annotation1).encoded();
                            m0 = new S(b00.b, v7, s3, s4, z);
                            arr_m01 = arr_m0;
                            goto label_168;
                        }
                        else {
                            arr_m01 = arr_m0;
                            Class class1 = Iterable.class;
                            if(annotation1 instanceof t) {
                                b00.c(v7, type0);
                                String s5 = ((t)annotation1).value();
                                boolean z1 = ((t)annotation1).encoded();
                                Class class2 = m0.f(type0);
                                b00.j = true;
                                if(class1.isAssignableFrom(class2)) {
                                    if(!(type0 instanceof ParameterizedType)) {
                                        throw m0.k(method1, v7, class2.getSimpleName() + " must include generic type (e.g., " + class2.getSimpleName() + "<String>)", new Object[0]);
                                    }
                                    k0 = new K(new M(s5, g01.stringConverter(m0.e(0, ((ParameterizedType)type0)), arr_annotation1), z1, 1), 0);
                                    goto label_161;
                                }
                                else if(class2.isArray()) {
                                    k0 = new K(new M(s5, g01.stringConverter(b0.a(class2.getComponentType()), arr_annotation1), z1, 1), 1);
                                    goto label_161;
                                }
                                else {
                                    m0 = new M(s5, g01.stringConverter(type0, arr_annotation1), z1, 1);
                                    goto label_168;
                                }
                                goto label_153;
                            }
                            else {
                            label_153:
                                if(annotation1 instanceof v) {
                                    b00.c(v7, type0);
                                    boolean z2 = ((v)annotation1).encoded();
                                    Class class3 = m0.f(type0);
                                    b00.k = true;
                                    if(class1.isAssignableFrom(class3)) {
                                        if(!(type0 instanceof ParameterizedType)) {
                                            throw m0.k(method1, v7, class3.getSimpleName() + " must include generic type (e.g., " + class3.getSimpleName() + "<String>)", new Object[0]);
                                        }
                                        k0 = new K(new T(g01.stringConverter(m0.e(0, ((ParameterizedType)type0)), arr_annotation1), z2), 0);
                                    label_161:
                                        m0 = k0;
                                    }
                                    else if(class3.isArray()) {
                                        m0 = new K(new T(g01.stringConverter(b0.a(class3.getComponentType()), arr_annotation1), z2), 1);
                                    }
                                    else {
                                        m0 = new T(g01.stringConverter(type0, arr_annotation1), z2);
                                    }
                                label_168:
                                    method2 = method1;
                                    v10 = v8;
                                    v9 = v;
                                label_171:
                                    arr_annotation2 = arr_annotation1;
                                    type1 = type0;
                                }
                                else {
                                    Class class4 = Map.class;
                                    if(annotation1 instanceof u) {
                                        b00.c(v7, type0);
                                        Class class5 = m0.f(type0);
                                        b00.l = true;
                                        if(!class4.isAssignableFrom(class5)) {
                                            throw m0.k(method1, v7, "@QueryMap parameter type must be Map.", new Object[0]);
                                        }
                                        Type type2 = m0.g(type0, class5);
                                        if(!(type2 instanceof ParameterizedType)) {
                                            throw m0.k(method1, v7, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                                        }
                                        Type type3 = m0.e(0, ((ParameterizedType)type2));
                                        if(class0 != type3) {
                                            throw m0.k(method1, v7, "@QueryMap keys must be of type String: " + type3, new Object[0]);
                                        }
                                        v10 = v8;
                                        m0 = new N(method1, v7, g01.stringConverter(m0.e(1, ((ParameterizedType)type2)), arr_annotation1), ((u)annotation1).encoded(), 1);
                                        v9 = v;
                                        arr_annotation2 = arr_annotation1;
                                        type1 = type0;
                                        method2 = method1;
                                    }
                                    else {
                                        method2 = method1;
                                        v10 = v8;
                                        arr_annotation2 = arr_annotation1;
                                        if(annotation1 instanceof i) {
                                            b00.c(v7, type0);
                                            String s6 = ((i)annotation1).value();
                                            Class class6 = m0.f(type0);
                                            if(class1.isAssignableFrom(class6)) {
                                                if(!(type0 instanceof ParameterizedType)) {
                                                    throw m0.k(method2, v7, class6.getSimpleName() + " must include generic type (e.g., " + class6.getSimpleName() + "<String>)", new Object[0]);
                                                }
                                                m0 = new K(new O(s6, g01.stringConverter(m0.e(0, ((ParameterizedType)type0)), arr_annotation2)), 0);
                                                goto label_239;
                                            }
                                            else if(class6.isArray()) {
                                                m0 = new K(new O(s6, g01.stringConverter(b0.a(class6.getComponentType()), arr_annotation2)), 1);
                                                goto label_239;
                                            }
                                            else {
                                                v9 = v;
                                                m0 = new O(s6, g01.stringConverter(type0, arr_annotation2));
                                                goto label_248;
                                            }
                                            goto label_212;
                                        }
                                        else {
                                        label_212:
                                            if(annotation1 instanceof re.j) {
                                                if(type0 == Z.class) {
                                                    m0 = new P(method2, v7, 0);
                                                    goto label_239;
                                                }
                                                else {
                                                    b00.c(v7, type0);
                                                    Class class7 = m0.f(type0);
                                                    if(!class4.isAssignableFrom(class7)) {
                                                        throw m0.k(method2, v7, "@HeaderMap parameter type must be Map.", new Object[0]);
                                                    }
                                                    Type type4 = m0.g(type0, class7);
                                                    if(!(type4 instanceof ParameterizedType)) {
                                                        throw m0.k(method2, v7, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                                                    }
                                                    Type type5 = m0.e(0, ((ParameterizedType)type4));
                                                    if(class0 != type5) {
                                                        throw m0.k(method2, v7, "@HeaderMap keys must be of type String: " + type5, new Object[0]);
                                                    }
                                                    v9 = v;
                                                    m0 = new L(method2, v7, g01.stringConverter(m0.e(1, ((ParameterizedType)type4)), arr_annotation2), 1);
                                                    goto label_248;
                                                }
                                                goto label_229;
                                            }
                                            else {
                                            label_229:
                                                if(annotation1 instanceof c) {
                                                    b00.c(v7, type0);
                                                    if(!b00.p) {
                                                        throw m0.k(method2, v7, "@Field parameters can only be used with form encoding.", new Object[0]);
                                                    }
                                                    String s7 = ((c)annotation1).value();
                                                    boolean z3 = ((c)annotation1).encoded();
                                                    b00.f = true;
                                                    Class class8 = m0.f(type0);
                                                    if(class1.isAssignableFrom(class8)) {
                                                        if(!(type0 instanceof ParameterizedType)) {
                                                            throw m0.k(method2, v7, class8.getSimpleName() + " must include generic type (e.g., " + class8.getSimpleName() + "<String>)", new Object[0]);
                                                        }
                                                        m0 = new K(new M(s7, g01.stringConverter(m0.e(0, ((ParameterizedType)type0)), arr_annotation2), z3, 0), 0);
                                                    label_239:
                                                        v9 = v;
                                                    }
                                                    else if(class8.isArray()) {
                                                        m0 = new K(new M(s7, g01.stringConverter(b0.a(class8.getComponentType()), arr_annotation2), z3, 0), 1);
                                                        v9 = v;
                                                    }
                                                    else {
                                                        v9 = v;
                                                        m0 = new M(s7, g01.stringConverter(type0, arr_annotation2), z3, 0);
                                                    }
                                                label_248:
                                                    type1 = type0;
                                                }
                                                else if(annotation1 instanceof d) {
                                                    b00.c(v7, type0);
                                                    if(!b00.p) {
                                                        throw m0.k(method2, v7, "@FieldMap parameters can only be used with form encoding.", new Object[0]);
                                                    }
                                                    Class class9 = m0.f(type0);
                                                    if(!class4.isAssignableFrom(class9)) {
                                                        throw m0.k(method2, v7, "@FieldMap parameter type must be Map.", new Object[0]);
                                                    }
                                                    Type type6 = m0.g(type0, class9);
                                                    if(!(type6 instanceof ParameterizedType)) {
                                                        throw m0.k(method2, v7, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                                                    }
                                                    Type type7 = m0.e(0, ((ParameterizedType)type6));
                                                    if(class0 != type7) {
                                                        throw m0.k(method2, v7, "@FieldMap keys must be of type String: " + type7, new Object[0]);
                                                    }
                                                    s s8 = g01.stringConverter(m0.e(1, ((ParameterizedType)type6)), arr_annotation2);
                                                    b00.f = true;
                                                    m0 = new N(method2, v7, s8, ((d)annotation1).encoded(), 0);
                                                    v9 = v;
                                                    type1 = type0;
                                                }
                                                else {
                                                    type1 = type0;
                                                    v9 = v;
                                                    Class class10 = n0.class;
                                                    if(annotation1 instanceof re.q) {
                                                        b00.c(v7, type1);
                                                        if(b00.q) {
                                                            b00.g = true;
                                                            String s9 = ((re.q)annotation1).value();
                                                            Class class11 = m0.f(type1);
                                                            if(s9.isEmpty()) {
                                                                u0 = U.b;
                                                                if(class1.isAssignableFrom(class11)) {
                                                                    if(!(type1 instanceof ParameterizedType)) {
                                                                        throw m0.k(method2, v7, class11.getSimpleName() + " must include generic type (e.g., " + class11.getSimpleName() + "<String>)", new Object[0]);
                                                                    }
                                                                    if(!class10.isAssignableFrom(m0.f(m0.e(0, ((ParameterizedType)type1))))) {
                                                                        throw m0.k(method2, v7, "@Part annotation must supply a name or use MultipartBody.Part parameter type.", new Object[0]);
                                                                    }
                                                                    m0 = new K(u0, 0);
                                                                    goto label_361;
                                                                }
                                                                else {
                                                                    if(!class11.isArray()) {
                                                                        if(class10.isAssignableFrom(class11)) {
                                                                            goto label_328;
                                                                        }
                                                                    }
                                                                    else if(class10.isAssignableFrom(class11.getComponentType())) {
                                                                        m0 = new K(u0, 1);
                                                                        goto label_361;
                                                                    }
                                                                    throw m0.k(method2, v7, "@Part annotation must supply a name or use MultipartBody.Part parameter type.", new Object[0]);
                                                                }
                                                                goto label_295;
                                                            }
                                                            else {
                                                            label_295:
                                                                Z z4 = Z.of(new String[]{"Content-Disposition", "form-data; name=\"" + s9 + "\"", "Content-Transfer-Encoding", ((re.q)annotation1).encoding()});
                                                                if(class1.isAssignableFrom(class11)) {
                                                                    if(!(type1 instanceof ParameterizedType)) {
                                                                        throw m0.k(method2, v7, class11.getSimpleName() + " must include generic type (e.g., " + class11.getSimpleName() + "<String>)", new Object[0]);
                                                                    }
                                                                    Type type8 = m0.e(0, ((ParameterizedType)type1));
                                                                    if(class10.isAssignableFrom(m0.f(type8))) {
                                                                        throw m0.k(method2, v7, "@Part parameters using the MultipartBody.Part must not include a part name in the annotation.", new Object[0]);
                                                                    }
                                                                    m0 = new K(new Q(method2, v7, z4, g01.requestBodyConverter(type8, arr_annotation2, arr_annotation)), 0);
                                                                    goto label_361;
                                                                }
                                                                else {
                                                                    if(class11.isArray()) {
                                                                        Class class12 = b0.a(class11.getComponentType());
                                                                        if(!class10.isAssignableFrom(class12)) {
                                                                            m0 = new K(new Q(method2, v7, z4, g01.requestBodyConverter(class12, arr_annotation2, arr_annotation)), 1);
                                                                            goto label_361;
                                                                        }
                                                                    }
                                                                    else if(!class10.isAssignableFrom(class11)) {
                                                                        m0 = new Q(method2, v7, z4, g01.requestBodyConverter(type1, arr_annotation2, arr_annotation));
                                                                        goto label_361;
                                                                    }
                                                                    throw m0.k(method2, v7, "@Part parameters using the MultipartBody.Part must not include a part name in the annotation.", new Object[0]);
                                                                }
                                                            }
                                                        }
                                                        throw m0.k(method2, v7, "@Part parameters can only be used with multipart encoding.", new Object[0]);
                                                    }
                                                    else if(annotation1 instanceof r) {
                                                        b00.c(v7, type1);
                                                        if(!b00.q) {
                                                            throw m0.k(method2, v7, "@PartMap parameters can only be used with multipart encoding.", new Object[0]);
                                                        }
                                                        b00.g = true;
                                                        Class class13 = m0.f(type1);
                                                        if(!class4.isAssignableFrom(class13)) {
                                                            throw m0.k(method2, v7, "@PartMap parameter type must be Map.", new Object[0]);
                                                        }
                                                        Type type9 = m0.g(type1, class13);
                                                        if(!(type9 instanceof ParameterizedType)) {
                                                            throw m0.k(method2, v7, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                                                        }
                                                        Type type10 = m0.e(0, ((ParameterizedType)type9));
                                                        if(class0 != type10) {
                                                            throw m0.k(method2, v7, "@PartMap keys must be of type String: " + type10, new Object[0]);
                                                        }
                                                        Type type11 = m0.e(1, ((ParameterizedType)type9));
                                                        if(class10.isAssignableFrom(m0.f(type11))) {
                                                            throw m0.k(method2, v7, "@PartMap values cannot be MultipartBody.Part. Use @Part List<Part> or a different value type instead.", new Object[0]);
                                                        }
                                                        u0 = new Q(method2, v7, g01.requestBodyConverter(type11, arr_annotation2, arr_annotation), ((r)annotation1).encoding());
                                                    label_328:
                                                        m0 = u0;
                                                    }
                                                    else if(annotation1 instanceof a) {
                                                        b00.c(v7, type1);
                                                        if(b00.p || b00.q) {
                                                            throw m0.k(method2, v7, "@Body parameters cannot be used with form or multi-part encoding.", new Object[0]);
                                                        }
                                                        if(b00.h) {
                                                            throw m0.k(method2, v7, "Multiple @Body method annotations found.", new Object[0]);
                                                        }
                                                        try {
                                                            s10 = g01.requestBodyConverter(type1, arr_annotation2, arr_annotation);
                                                        }
                                                        catch(RuntimeException runtimeException0) {
                                                            throw m0.l(method2, runtimeException0, v7, "Unable to create @Body converter for %s", new Object[]{type1});
                                                        }
                                                        b00.h = true;
                                                        m0 = new L(method2, v7, s10, 0);
                                                    }
                                                    else if(annotation1 instanceof re.x) {
                                                        b00.c(v7, type1);
                                                        Class class14 = m0.f(type1);
                                                        for(int v11 = v7 - 1; v11 >= 0; --v11) {
                                                            m0 m01 = b00.v[v11];
                                                            if(m01 instanceof V && ((V)m01).b.equals(class14)) {
                                                                throw m0.k(method2, v7, "@Tag type " + class14.getName() + " is duplicate of parameter #" + (v11 + 1) + " and would always overwrite its value.", new Object[0]);
                                                            }
                                                        }
                                                        m0 = new V(class14);
                                                    }
                                                    else {
                                                        m0 = null;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                label_361:
                    if(m0 != null) {
                        if(m00 != null) {
                            throw m0.k(method2, v7, "Multiple Retrofit annotations found, only one allowed.", new Object[0]);
                        }
                        m00 = m0;
                    }
                    v = v9 + 1;
                    method1 = method2;
                    arr_m0 = arr_m01;
                    v8 = v10;
                    type0 = type1;
                    arr_annotation1 = arr_annotation2;
                }
                arr2_annotation1 = arr2_annotation;
                v12 = v5;
                v13 = v6;
                type12 = type0;
                arr_m02 = arr_m0;
                method3 = method1;
            }
            if(m00 == null) {
                if(v7 == v6) {
                    try {
                        if(m0.f(type12) == kotlin.coroutines.d.class) {
                            b00.w = true;
                            m00 = null;
                            goto label_394;
                        }
                    }
                    catch(NoClassDefFoundError unused_ex) {
                    }
                }
                throw m0.k(method3, v7, "No Retrofit annotation found.", new Object[0]);
            }
        label_394:
            arr_m02[v7] = m00;
            ++v7;
            method1 = method3;
            arr2_annotation = arr2_annotation1;
            v5 = v12;
            v6 = v13;
            v = 0;
        }
        if(b00.r == null && !b00.m) {
            throw m0.j(method1, null, "Missing either @%s URL or @Url parameter.", new Object[]{b00.n});
        }
        boolean z5 = b00.p;
        if(!z5 && !b00.q && !b00.o && b00.h) {
            throw m0.j(method1, null, "Non-body HTTP method cannot contain @Body.", new Object[0]);
        }
        if(z5 && !b00.f) {
            throw m0.j(method1, null, "Form-encoded method must contain at least one @Field.", new Object[0]);
        }
        if(b00.q && !b00.g) {
            throw m0.j(method1, null, "Multipart method must contain at least one @Part.", new Object[0]);
        }
        c0 c00 = new c0(b00);
        Type type13 = method0.getGenericReturnType();
        if(m0.h(type13)) {
            throw m0.j(method0, null, "Method return type must not include a type variable or wildcard: %s", new Object[]{type13});
        }
        if(type13 == Void.TYPE) {
            throw m0.j(method0, null, "Service methods cannot return void.", new Object[0]);
        }
        Annotation[] arr_annotation3 = method0.getAnnotations();
        boolean z6 = c00.k;
        Class class15 = retrofit2.d0.class;
        if(z6) {
            Type[] arr_type = method0.getGenericParameterTypes();
            Type type14 = ((ParameterizedType)arr_type[arr_type.length - 1]).getActualTypeArguments()[0];
            if(type14 instanceof WildcardType) {
                type14 = ((WildcardType)type14).getLowerBounds()[0];
            }
            if(m0.f(type14) != class15 || !(type14 instanceof ParameterizedType)) {
                z7 = false;
            }
            else {
                type14 = m0.e(0, ((ParameterizedType)type14));
                z7 = true;
            }
            type15 = new k0(null, retrofit2.h.class, new Type[]{type14});
            if(!m0.i(arr_annotation3, h0.class)) {
                Annotation[] arr_annotation4 = new Annotation[arr_annotation3.length + 1];
                arr_annotation4[0] = i0.a;
                System.arraycopy(arr_annotation3, 0, arr_annotation4, 1, arr_annotation3.length);
                arr_annotation3 = arr_annotation4;
            }
        }
        else {
            type15 = method0.getGenericReturnType();
            z7 = false;
        }
        try {
            j0 = g00.callAdapter(type15, arr_annotation3);
        }
        catch(RuntimeException runtimeException1) {
            throw m0.j(method0, runtimeException1, "Unable to create call adapter for %s", new Object[]{type15});
        }
        Type type16 = j0.responseType();
        if(type16 == D0.class) {
            throw m0.j(method0, null, "\'" + m0.f(type16).getName() + "\' is not a valid response body type. Did you mean ResponseBody?", new Object[0]);
        }
        if(type16 == class15) {
            throw m0.j(method0, null, "Response must include generic type (e.g., Response<String>)", new Object[0]);
        }
        if(c00.c.equals("HEAD") && !Void.class.equals(type16)) {
            throw m0.j(method0, null, "HEAD method must use Void as response type.", new Object[0]);
        }
        Annotation[] arr_annotation5 = method0.getAnnotations();
        try {
            s11 = g00.responseBodyConverter(type16, arr_annotation5);
            q0 = g00.b;
        }
        catch(RuntimeException runtimeException2) {
            throw m0.j(method0, runtimeException2, "Unable to create converter for %s", new Object[]{type16});
        }
        if(!z6) {
            return new x(c00, q0, s11, j0, 0);
        }
        return z7 ? new x(c00, q0, s11, j0, 2) : new x(c00, q0, s11, j0, 1);
    }
}

