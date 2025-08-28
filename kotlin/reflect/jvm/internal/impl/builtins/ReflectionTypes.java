package kotlin.reflect.jvm.internal.impl.builtins;

import U7.a;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.f0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.l;
import kotlin.n;
import kotlin.reflect.jvm.internal.impl.descriptors.NotFoundClasses;
import kotlin.reflect.jvm.internal.impl.descriptors.U;
import kotlin.reflect.jvm.internal.impl.descriptors.f;
import kotlin.reflect.jvm.internal.impl.descriptors.h;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.LazyPackageViewDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.name.c;
import kotlin.reflect.jvm.internal.impl.name.i;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.o;
import kotlin.reflect.z;

public final class ReflectionTypes {
    public static final q Companion;
    public final NotFoundClasses a;
    public final l b;
    public final p c;
    public static final z[] d;

    static {
        ReflectionTypes.d = new z[]{G.property1(new PropertyReference1Impl(G.getOrCreateKotlinClass(ReflectionTypes.class), "kClass", "getKClass()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;")), G.property1(new PropertyReference1Impl(G.getOrCreateKotlinClass(ReflectionTypes.class), "kProperty", "getKProperty()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;")), G.property1(new PropertyReference1Impl(G.getOrCreateKotlinClass(ReflectionTypes.class), "kProperty0", "getKProperty0()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;")), G.property1(new PropertyReference1Impl(G.getOrCreateKotlinClass(ReflectionTypes.class), "kProperty1", "getKProperty1()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;")), G.property1(new PropertyReference1Impl(G.getOrCreateKotlinClass(ReflectionTypes.class), "kProperty2", "getKProperty2()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;")), G.property1(new PropertyReference1Impl(G.getOrCreateKotlinClass(ReflectionTypes.class), "kMutableProperty0", "getKMutableProperty0()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;")), G.property1(new PropertyReference1Impl(G.getOrCreateKotlinClass(ReflectionTypes.class), "kMutableProperty1", "getKMutableProperty1()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;")), G.property1(new PropertyReference1Impl(G.getOrCreateKotlinClass(ReflectionTypes.class), "kMutableProperty2", "getKMutableProperty2()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;"))};
        ReflectionTypes.Companion = new q(null);
    }

    public ReflectionTypes(U u0, NotFoundClasses notFoundClasses0) {
        A.checkNotNullParameter(u0, "module");
        A.checkNotNullParameter(notFoundClasses0, "notFoundClasses");
        super();
        this.a = notFoundClasses0;
        kotlin.reflect.jvm.internal.impl.builtins.ReflectionTypes.kotlinReflectScope.2 reflectionTypes$kotlinReflectScope$20 = new a() {
            final U $module;

            {
                this.$module = u0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final o invoke() {
                return ((LazyPackageViewDescriptorImpl)this.$module.getPackage(s.KOTLIN_REFLECT_FQ_NAME)).getMemberScope();
            }
        };
        this.b = n.lazy(LazyThreadSafetyMode.PUBLICATION, reflectionTypes$kotlinReflectScope$20);
        this.c = new p(1);
        new p(1);
        new p(1);
        new p(2);
        new p(3);
        new p(1);
        new p(2);
        new p(3);
    }

    public static final f access$find(ReflectionTypes reflectionTypes0, String s, int v) {
        reflectionTypes0.getClass();
        i i0 = i.identifier(s);
        A.checkNotNullExpressionValue(i0, "identifier(className)");
        h h0 = ((o)reflectionTypes0.b.getValue()).getContributedClassifier(i0, NoLookupLocation.FROM_REFLECTION);
        f f0 = h0 instanceof f ? ((f)h0) : null;
        if(f0 == null) {
            c c0 = new c(s.KOTLIN_REFLECT_FQ_NAME, i0);
            List list0 = f0.listOf(v);
            return reflectionTypes0.a.getClass(c0, list0);
        }
        return f0;
    }

    public final f getKClass() {
        return this.c.getValue(this, ReflectionTypes.d[0]);
    }
}

