package kotlin.jvm.internal;

import U7.a;
import U7.b;
import U7.c;
import U7.e;
import U7.f;
import U7.g;
import U7.h;
import U7.i;
import U7.j;
import U7.k;
import U7.l;
import U7.m;
import U7.n;
import U7.r;
import U7.s;
import U7.t;
import U7.u;
import U7.v;
import U7.w;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.collections.G0;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.jvm.KotlinReflectionNotSupportedError;
import kotlin.reflect.KVisibility;
import kotlin.reflect.d;

public final class q implements o, d {
    public static final p Companion;
    public final Class b;
    public static final Map c;

    static {
        q.Companion = new p(null);
        Iterable iterable0 = h0.listOf(new Class[]{a.class, l.class, U7.p.class, U7.q.class, r.class, s.class, t.class, u.class, v.class, w.class, b.class, c.class, U7.d.class, e.class, f.class, g.class, h.class, i.class, j.class, k.class, m.class, n.class, U7.o.class});
        ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
        int v = 0;
        for(Object object0: iterable0) {
            if(v < 0) {
                h0.throwIndexOverflow();
            }
            arrayList0.add(kotlin.t.to(((Class)object0), v));
            ++v;
        }
        q.c = G0.toMap(arrayList0);
    }

    public q(Class class0) {
        A.checkNotNullParameter(class0, "jClass");
        super();
        this.b = class0;
    }

    public static void a() {
        throw new KotlinReflectionNotSupportedError();
    }

    public static final Map access$getFUNCTION_CLASSES$cp() {
        return q.c;
    }

    // 去混淆评级： 低(20)
    @Override  // kotlin.reflect.d
    public boolean equals(Object object0) {
        return object0 instanceof q && A.areEqual(T7.a.getJavaObjectType(this), T7.a.getJavaObjectType(((d)object0)));
    }

    @Override  // kotlin.reflect.d
    public List getAnnotations() {
        q.a();
        throw null;
    }

    @Override  // kotlin.reflect.d
    public Collection getConstructors() {
        q.a();
        throw null;
    }

    @Override  // kotlin.jvm.internal.o
    public Class getJClass() {
        return this.b;
    }

    @Override  // kotlin.reflect.d, kotlin.jvm.internal.o
    public Collection getMembers() {
        q.a();
        throw null;
    }

    @Override  // kotlin.reflect.d
    public Collection getNestedClasses() {
        q.a();
        throw null;
    }

    @Override  // kotlin.reflect.d
    public Object getObjectInstance() {
        q.a();
        throw null;
    }

    @Override  // kotlin.reflect.d
    public String getQualifiedName() {
        return q.Companion.getClassQualifiedName(this.getJClass());
    }

    @Override  // kotlin.reflect.d
    public List getSealedSubclasses() {
        q.a();
        throw null;
    }

    public static void getSealedSubclasses$annotations() {
    }

    @Override  // kotlin.reflect.d
    public String getSimpleName() {
        return q.Companion.getClassSimpleName(this.getJClass());
    }

    @Override  // kotlin.reflect.d
    public List getSupertypes() {
        q.a();
        throw null;
    }

    public static void getSupertypes$annotations() {
    }

    @Override  // kotlin.reflect.d
    public List getTypeParameters() {
        q.a();
        throw null;
    }

    public static void getTypeParameters$annotations() {
    }

    @Override  // kotlin.reflect.d
    public KVisibility getVisibility() {
        q.a();
        throw null;
    }

    public static void getVisibility$annotations() {
    }

    @Override  // kotlin.reflect.d
    public int hashCode() {
        return T7.a.getJavaObjectType(this).hashCode();
    }

    @Override  // kotlin.reflect.d
    public boolean isAbstract() {
        q.a();
        throw null;
    }

    public static void isAbstract$annotations() {
    }

    @Override  // kotlin.reflect.d
    public boolean isCompanion() {
        q.a();
        throw null;
    }

    public static void isCompanion$annotations() {
    }

    @Override  // kotlin.reflect.d
    public boolean isData() {
        q.a();
        throw null;
    }

    public static void isData$annotations() {
    }

    @Override  // kotlin.reflect.d
    public boolean isFinal() {
        q.a();
        throw null;
    }

    public static void isFinal$annotations() {
    }

    @Override  // kotlin.reflect.d
    public boolean isFun() {
        q.a();
        throw null;
    }

    public static void isFun$annotations() {
    }

    @Override  // kotlin.reflect.d
    public boolean isInner() {
        q.a();
        throw null;
    }

    public static void isInner$annotations() {
    }

    @Override  // kotlin.reflect.d
    public boolean isInstance(Object object0) {
        return q.Companion.isInstance(object0, this.getJClass());
    }

    @Override  // kotlin.reflect.d
    public boolean isOpen() {
        q.a();
        throw null;
    }

    public static void isOpen$annotations() {
    }

    @Override  // kotlin.reflect.d
    public boolean isSealed() {
        q.a();
        throw null;
    }

    public static void isSealed$annotations() {
    }

    @Override  // kotlin.reflect.d
    public boolean isValue() {
        q.a();
        throw null;
    }

    public static void isValue$annotations() {
    }

    @Override
    public String toString() {
        return this.getJClass() + " (Kotlin reflection is not available)";
    }
}

