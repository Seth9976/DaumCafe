package kotlin.reflect.jvm.internal;

import U7.a;
import e8.m;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.z;

public abstract class KDeclarationContainerImpl.Data {
    public final N a;
    public static final z[] b;

    static {
        KDeclarationContainerImpl.Data.b = new z[]{G.property1(new PropertyReference1Impl(G.getOrCreateKotlinClass(KDeclarationContainerImpl.Data.class), "moduleData", "getModuleData()Lorg/jetbrains/kotlin/descriptors/runtime/components/RuntimeModuleData;"))};
    }

    public KDeclarationContainerImpl.Data(KDeclarationContainerImpl kDeclarationContainerImpl0) {
        super();
        this.a = Q.lazySoft(new a() {
            {
                KDeclarationContainerImpl.this = kDeclarationContainerImpl0;
                super(0);
            }

            public final m invoke() {
                return M.getOrCreateModule(KDeclarationContainerImpl.this.getJClass());
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        });
    }

    public final m getModuleData() {
        Object object0 = this.a.getValue(this, KDeclarationContainerImpl.Data.b[0]);
        A.checkNotNullExpressionValue(object0, "<get-moduleData>(...)");
        return (m)object0;
    }
}

