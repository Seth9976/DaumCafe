package retrofit2;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.LinkedHashSet;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import okhttp3.Z;
import okhttp3.j0;

public final class b0 {
    public final g0 a;
    public final Method b;
    public final Annotation[] c;
    public final Annotation[][] d;
    public final Type[] e;
    public boolean f;
    public boolean g;
    public boolean h;
    public boolean i;
    public boolean j;
    public boolean k;
    public boolean l;
    public boolean m;
    public String n;
    public boolean o;
    public boolean p;
    public boolean q;
    public String r;
    public Z s;
    public j0 t;
    public LinkedHashSet u;
    public m0[] v;
    public boolean w;
    public static final Pattern x;
    public static final Pattern y;

    static {
        b0.x = Pattern.compile("\\{([a-zA-Z][a-zA-Z0-9_-]*)\\}");
        b0.y = Pattern.compile("[a-zA-Z][a-zA-Z0-9_-]*");
    }

    public b0(g0 g00, Method method0) {
        super();
        this.a = g00;
        this.b = method0;
        this.c = method0.getAnnotations();
        this.e = method0.getGenericParameterTypes();
        this.d = method0.getParameterAnnotations();
    }

    public static Class a(Class class0) {
        if(Boolean.TYPE == class0) {
            return Boolean.class;
        }
        if(Byte.TYPE == class0) {
            return Byte.class;
        }
        if(Character.TYPE == class0) {
            return Character.class;
        }
        if(Double.TYPE == class0) {
            return Double.class;
        }
        if(Float.TYPE == class0) {
            return Float.class;
        }
        if(Integer.TYPE == class0) {
            return Integer.class;
        }
        if(Long.TYPE == class0) {
            return Long.class;
        }
        return Short.TYPE == class0 ? Short.class : class0;
    }

    public final void b(String s, String s1, boolean z) {
        String s2 = this.n;
        Method method0 = this.b;
        if(s2 != null) {
            throw m0.j(method0, null, "Only one HTTP method is allowed. Found: %s and %s.", new Object[]{s2, s});
        }
        this.n = s;
        this.o = z;
        if(s1.isEmpty()) {
            return;
        }
        int v = s1.indexOf(0x3F);
        Pattern pattern0 = b0.x;
        if(v != -1 && v < s1.length() - 1) {
            String s3 = s1.substring(v + 1);
            if(pattern0.matcher(s3).find()) {
                throw m0.j(method0, null, "URL query string \"%s\" must not have replace block. For dynamic query parameters use @Query.", new Object[]{s3});
            }
        }
        this.r = s1;
        Matcher matcher0 = pattern0.matcher(s1);
        LinkedHashSet linkedHashSet0 = new LinkedHashSet();
        while(matcher0.find()) {
            linkedHashSet0.add(matcher0.group(1));
        }
        this.u = linkedHashSet0;
    }

    public final void c(int v, Type type0) {
        if(m0.h(type0)) {
            throw m0.k(this.b, v, "Parameter type must not include a type variable or wildcard: %s", new Object[]{type0});
        }
    }
}

