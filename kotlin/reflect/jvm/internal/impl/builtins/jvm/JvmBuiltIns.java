package kotlin.reflect.jvm.internal.impl.builtins.jvm;

import U7.a;
import c8.b;
import c8.f;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.jvm.internal.impl.builtins.n;
import kotlin.reflect.jvm.internal.impl.descriptors.U;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ModuleDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.storage.D;
import kotlin.reflect.jvm.internal.impl.storage.E;
import kotlin.reflect.jvm.internal.impl.storage.v;
import kotlin.reflect.jvm.internal.impl.storage.y;
import kotlin.reflect.z;

public final class JvmBuiltIns extends n {
    public a e;
    public final y f;
    public static final z[] g;

    static {
        JvmBuiltIns.g = new z[]{G.property1(new PropertyReference1Impl(G.getOrCreateKotlinClass(JvmBuiltIns.class), "customizer", "getCustomizer()Lorg/jetbrains/kotlin/builtins/jvm/JvmBuiltInsCustomizer;"))};
    }

    public JvmBuiltIns(E e0, JvmBuiltIns.Kind jvmBuiltIns$Kind0) {
        A.checkNotNullParameter(e0, "storageManager");
        A.checkNotNullParameter(jvmBuiltIns$Kind0, "kind");
        super(e0);
        this.f = ((v)e0).createLazyValue(new a(e0) {
            final E $storageManager;

            {
                JvmBuiltIns.this = jvmBuiltIns0;
                this.$storageManager = e0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final JvmBuiltInsCustomizer invoke() {
                ModuleDescriptorImpl moduleDescriptorImpl0 = JvmBuiltIns.this.getBuiltInsModule();
                A.checkNotNullExpressionValue(moduleDescriptorImpl0, "builtInsModule");
                kotlin.reflect.jvm.internal.impl.builtins.jvm.JvmBuiltIns.customizer.2.1 jvmBuiltIns$customizer$2$10 = new a() {
                    {
                        JvmBuiltIns.this = jvmBuiltIns0;
                        super(0);
                    }

                    @Override  // U7.a
                    public Object invoke() {
                        return this.invoke();
                    }

                    public final i invoke() {
                        a a0 = JvmBuiltIns.access$getSettingsComputation$p(JvmBuiltIns.this);
                        if(a0 == null) {
                            throw new AssertionError("JvmBuiltins instance has not been initialized properly");
                        }
                        Object object0 = a0.invoke();
                        JvmBuiltIns.access$setSettingsComputation$p(JvmBuiltIns.this, null);
                        return (i)object0;
                    }
                };
                return new JvmBuiltInsCustomizer(moduleDescriptorImpl0, this.$storageManager, jvmBuiltIns$customizer$2$10);
            }
        });
        switch(j.$EnumSwitchMapping$0[jvmBuiltIns$Kind0.ordinal()]) {
            case 2: {
                this.c(false);
                return;
            }
            case 3: {
                this.c(true);
            }
        }
    }

    public static final a access$getSettingsComputation$p(JvmBuiltIns jvmBuiltIns0) {
        return jvmBuiltIns0.e;
    }

    public static final void access$setSettingsComputation$p(JvmBuiltIns jvmBuiltIns0, a a0) {
        jvmBuiltIns0.e = a0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.builtins.n
    public final b d() {
        return this.getCustomizer();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.builtins.n
    public Iterable getClassDescriptorFactories() {
        Iterable iterable0 = super.getClassDescriptorFactories();
        A.checkNotNullExpressionValue(iterable0, "super.getClassDescriptorFactories()");
        E e0 = this.d;
        if(e0 != null) {
            A.checkNotNullExpressionValue(e0, "storageManager");
            ModuleDescriptorImpl moduleDescriptorImpl0 = this.getBuiltInsModule();
            A.checkNotNullExpressionValue(moduleDescriptorImpl0, "builtInsModule");
            return s0.plus(iterable0, new JvmBuiltInClassDescriptorFactory(e0, moduleDescriptorImpl0, null, 4, null));
        }
        n.a(6);
        throw null;
    }

    public final JvmBuiltInsCustomizer getCustomizer() {
        return (JvmBuiltInsCustomizer)D.getValue(this.f, this, JvmBuiltIns.g[0]);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.builtins.n
    public final f getPlatformDependentDeclarationFilter() {
        return this.getCustomizer();
    }

    public final void initialize(U u0, boolean z) {
        A.checkNotNullParameter(u0, "moduleDescriptor");
        this.setPostponedSettingsComputation(new a(z) {
            final boolean $isAdditionalBuiltInsFeatureSupported;
            final U $moduleDescriptor;

            {
                this.$moduleDescriptor = u0;
                this.$isAdditionalBuiltInsFeatureSupported = z;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final i invoke() {
                return new i(this.$moduleDescriptor, this.$isAdditionalBuiltInsFeatureSupported);
            }
        });
    }

    public final void setPostponedSettingsComputation(a a0) {
        A.checkNotNullParameter(a0, "computation");
        this.e = a0;
    }
}

