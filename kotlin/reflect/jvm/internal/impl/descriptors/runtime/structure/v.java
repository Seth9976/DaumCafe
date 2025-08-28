package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import d8.b;
import d8.c;
import i8.a;
import i8.q;
import java.lang.annotation.Annotation;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.Member;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.b0;
import kotlin.collections.h0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.descriptors.H0;
import kotlin.reflect.jvm.internal.impl.descriptors.K0;
import kotlin.reflect.jvm.internal.impl.descriptors.N0;
import kotlin.reflect.jvm.internal.impl.name.d;
import kotlin.reflect.jvm.internal.impl.name.i;

public abstract class v extends r implements q, k, x {
    public v() {
        super();
    }

    public final ArrayList a(Type[] arr_type, Annotation[][] arr2_annotation, boolean z) {
        String s;
        A.checkNotNullParameter(arr_type, "parameterTypes");
        A.checkNotNullParameter(arr2_annotation, "parameterAnnotations");
        ArrayList arrayList0 = new ArrayList(arr_type.length);
        Member member0 = this.getMember();
        List list0 = f.INSTANCE.loadParameterNames(member0);
        int v = list0 == null ? 0 : list0.size() - arr_type.length;
        for(int v1 = 0; v1 < arr_type.length; ++v1) {
            C c0 = C.Factory.create(arr_type[v1]);
            if(list0 == null) {
                s = null;
            }
            else {
                s = (String)s0.getOrNull(list0, v1 + v);
                if(s == null) {
                    throw new IllegalStateException(("No parameter with index " + v1 + '+' + v + " (name=" + this.getName() + " type=" + c0 + ") in " + this).toString());
                }
            }
            boolean z1 = z && v1 == b0.getLastIndex(arr_type);
            arrayList0.add(new E(c0, arr2_annotation[v1], s, z1));
        }
        return arrayList0;
    }

    // 去混淆评级： 低(20)
    @Override
    public boolean equals(Object object0) {
        return object0 instanceof v && A.areEqual(this.getMember(), ((v)object0).getMember());
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.k, i8.q
    public a findAnnotation(d d0) {
        return this.findAnnotation(d0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.k
    public g findAnnotation(d d0) {
        A.checkNotNullParameter(d0, "fqName");
        AnnotatedElement annotatedElement0 = this.getElement();
        if(annotatedElement0 != null) {
            Annotation[] arr_annotation = annotatedElement0.getDeclaredAnnotations();
            return arr_annotation == null ? null : l.findAnnotation(arr_annotation, d0);
        }
        return null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.k, i8.q
    public Collection getAnnotations() {
        return this.getAnnotations();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.k
    public List getAnnotations() {
        AnnotatedElement annotatedElement0 = this.getElement();
        if(annotatedElement0 != null) {
            Annotation[] arr_annotation = annotatedElement0.getDeclaredAnnotations();
            if(arr_annotation != null) {
                List list0 = l.getAnnotations(arr_annotation);
                return list0 == null ? h0.emptyList() : list0;
            }
        }
        return h0.emptyList();
    }

    @Override  // i8.q
    public i8.g getContainingClass() {
        return this.getContainingClass();
    }

    public ReflectJavaClass getContainingClass() {
        Class class0 = this.getMember().getDeclaringClass();
        A.checkNotNullExpressionValue(class0, "member.declaringClass");
        return new ReflectJavaClass(class0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.k
    public AnnotatedElement getElement() {
        Member member0 = this.getMember();
        A.checkNotNull(member0, "null cannot be cast to non-null type java.lang.reflect.AnnotatedElement");
        return (AnnotatedElement)member0;
    }

    public abstract Member getMember();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.x
    public int getModifiers() {
        return this.getMember().getModifiers();
    }

    @Override  // i8.q
    public i getName() {
        String s = this.getMember().getName();
        i i0 = s == null ? null : i.identifier(s);
        return i0 == null ? kotlin.reflect.jvm.internal.impl.name.k.NO_NAME_PROVIDED : i0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.x, i8.q
    public N0 getVisibility() {
        int v = this.getModifiers();
        if(Modifier.isPublic(v)) {
            return K0.INSTANCE;
        }
        if(Modifier.isPrivate(v)) {
            return H0.INSTANCE;
        }
        if(Modifier.isProtected(v)) {
            return Modifier.isStatic(v) ? c.INSTANCE : b.INSTANCE;
        }
        return d8.a.INSTANCE;
    }

    @Override
    public int hashCode() {
        return this.getMember().hashCode();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.x, i8.q
    public boolean isAbstract() {
        return Modifier.isAbstract(this.getModifiers());
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.k, i8.q
    public boolean isDeprecatedInJavaDoc() {
        return false;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.x, i8.q
    public boolean isFinal() {
        return Modifier.isFinal(this.getModifiers());
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.x, i8.q
    public boolean isStatic() {
        return Modifier.isStatic(this.getModifiers());
    }

    @Override
    public String toString() {
        return this.getClass().getName() + ": " + this.getMember();
    }
}

