package kotlin.reflect.jvm.internal.impl.builtins.jvm;

import U7.a;
import U7.l;
import c8.c;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.S0;
import kotlin.collections.T0;
import kotlin.collections.f0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.jvm.internal.impl.builtins.r;
import kotlin.reflect.jvm.internal.impl.builtins.s;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.U;
import kotlin.reflect.jvm.internal.impl.descriptors.f;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.LazyPackageViewDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.p;
import kotlin.reflect.jvm.internal.impl.descriptors.m;
import kotlin.reflect.jvm.internal.impl.descriptors.o0;
import kotlin.reflect.jvm.internal.impl.name.d;
import kotlin.reflect.jvm.internal.impl.name.i;
import kotlin.reflect.jvm.internal.impl.storage.D;
import kotlin.reflect.jvm.internal.impl.storage.E;
import kotlin.reflect.jvm.internal.impl.storage.v;
import kotlin.reflect.jvm.internal.impl.storage.y;
import kotlin.reflect.z;

public final class JvmBuiltInClassDescriptorFactory implements c {
    public static final h Companion;
    public final U a;
    public final l b;
    public final y c;
    public static final z[] d;
    public static final d e;
    public static final i f;
    public static final kotlin.reflect.jvm.internal.impl.name.c g;

    static {
        JvmBuiltInClassDescriptorFactory.d = new z[]{G.property1(new PropertyReference1Impl(G.getOrCreateKotlinClass(JvmBuiltInClassDescriptorFactory.class), "cloneable", "getCloneable()Lorg/jetbrains/kotlin/descriptors/impl/ClassDescriptorImpl;"))};
        JvmBuiltInClassDescriptorFactory.Companion = new h(null);
        JvmBuiltInClassDescriptorFactory.e = s.BUILT_INS_PACKAGE_FQ_NAME;
        i i0 = r.cloneable.shortName();
        A.checkNotNullExpressionValue(i0, "cloneable.shortName()");
        JvmBuiltInClassDescriptorFactory.f = i0;
        kotlin.reflect.jvm.internal.impl.name.c c0 = kotlin.reflect.jvm.internal.impl.name.c.topLevel(r.cloneable.toSafe());
        A.checkNotNullExpressionValue(c0, "topLevel(StandardNames.FqNames.cloneable.toSafe())");
        JvmBuiltInClassDescriptorFactory.g = c0;
    }

    public JvmBuiltInClassDescriptorFactory(E e0, U u0, l l0) {
        A.checkNotNullParameter(e0, "storageManager");
        A.checkNotNullParameter(u0, "moduleDescriptor");
        A.checkNotNullParameter(l0, "computeContainingDeclaration");
        super();
        this.a = u0;
        this.b = l0;
        this.c = ((v)e0).createLazyValue(new a(e0) {
            final E $storageManager;

            {
                JvmBuiltInClassDescriptorFactory.this = jvmBuiltInClassDescriptorFactory0;
                this.$storageManager = e0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final p invoke() {
                Object object0 = JvmBuiltInClassDescriptorFactory.access$getComputeContainingDeclaration$p(JvmBuiltInClassDescriptorFactory.this).invoke(JvmBuiltInClassDescriptorFactory.access$getModuleDescriptor$p(JvmBuiltInClassDescriptorFactory.this));
                List list0 = f0.listOf(JvmBuiltInClassDescriptorFactory.access$getModuleDescriptor$p(JvmBuiltInClassDescriptorFactory.this).getBuiltIns().getAnyType());
                p p0 = new p(((m)object0), JvmBuiltInClassDescriptorFactory.access$getCLONEABLE_NAME$cp(), Modality.ABSTRACT, ClassKind.INTERFACE, list0, o0.NO_SOURCE, false, this.$storageManager);
                p0.initialize(new b(this.$storageManager, p0), T0.emptySet(), null);
                return p0;
            }
        });
    }

    public JvmBuiltInClassDescriptorFactory(E e0, U u0, l l0, int v, kotlin.jvm.internal.s s0) {
        if((v & 4) != 0) {
            l0 = kotlin.reflect.jvm.internal.impl.builtins.jvm.JvmBuiltInClassDescriptorFactory.1.INSTANCE;
        }
        this(e0, u0, l0);

        final class kotlin.reflect.jvm.internal.impl.builtins.jvm.JvmBuiltInClassDescriptorFactory.1 extends Lambda implements l {
            public static final kotlin.reflect.jvm.internal.impl.builtins.jvm.JvmBuiltInClassDescriptorFactory.1 INSTANCE;

            static {
                kotlin.reflect.jvm.internal.impl.builtins.jvm.JvmBuiltInClassDescriptorFactory.1.INSTANCE = new kotlin.reflect.jvm.internal.impl.builtins.jvm.JvmBuiltInClassDescriptorFactory.1();
            }

            public kotlin.reflect.jvm.internal.impl.builtins.jvm.JvmBuiltInClassDescriptorFactory.1() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((U)object0));
            }

            public final kotlin.reflect.jvm.internal.impl.builtins.c invoke(U u0) {
                A.checkNotNullParameter(u0, "module");
                Iterable iterable0 = ((LazyPackageViewDescriptorImpl)u0.getPackage(JvmBuiltInClassDescriptorFactory.access$getKOTLIN_FQ_NAME$cp())).getFragments();
                ArrayList arrayList0 = new ArrayList();
                for(Object object0: iterable0) {
                    if(object0 instanceof kotlin.reflect.jvm.internal.impl.builtins.c) {
                        arrayList0.add(object0);
                    }
                }
                return (kotlin.reflect.jvm.internal.impl.builtins.c)s0.first(arrayList0);
            }
        }

    }

    public static final i access$getCLONEABLE_NAME$cp() {
        return JvmBuiltInClassDescriptorFactory.f;
    }

    public static final l access$getComputeContainingDeclaration$p(JvmBuiltInClassDescriptorFactory jvmBuiltInClassDescriptorFactory0) {
        return jvmBuiltInClassDescriptorFactory0.b;
    }

    public static final d access$getKOTLIN_FQ_NAME$cp() {
        return JvmBuiltInClassDescriptorFactory.e;
    }

    public static final U access$getModuleDescriptor$p(JvmBuiltInClassDescriptorFactory jvmBuiltInClassDescriptorFactory0) {
        return jvmBuiltInClassDescriptorFactory0.a;
    }

    @Override  // c8.c
    public f createClass(kotlin.reflect.jvm.internal.impl.name.c c0) {
        A.checkNotNullParameter(c0, "classId");
        return A.areEqual(c0, JvmBuiltInClassDescriptorFactory.g) ? ((p)D.getValue(this.c, this, JvmBuiltInClassDescriptorFactory.d[0])) : null;
    }

    @Override  // c8.c
    public Collection getAllContributedClassesIfPossible(d d0) {
        A.checkNotNullParameter(d0, "packageFqName");
        return A.areEqual(d0, JvmBuiltInClassDescriptorFactory.e) ? S0.setOf(((p)D.getValue(this.c, this, JvmBuiltInClassDescriptorFactory.d[0]))) : T0.emptySet();
    }

    @Override  // c8.c
    public boolean shouldCreateClass(d d0, i i0) {
        A.checkNotNullParameter(d0, "packageFqName");
        A.checkNotNullParameter(i0, "name");
        return A.areEqual(i0, JvmBuiltInClassDescriptorFactory.f) && A.areEqual(d0, JvmBuiltInClassDescriptorFactory.e);
    }
}

