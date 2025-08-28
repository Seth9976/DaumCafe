package kotlin.reflect.jvm.internal;

import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.descriptors.L;
import kotlin.reflect.jvm.internal.impl.descriptors.h0;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.t;

public class e extends t {
    public final KDeclarationContainerImpl a;

    public e(KDeclarationContainerImpl kDeclarationContainerImpl0) {
        A.checkNotNullParameter(kDeclarationContainerImpl0, "container");
        super();
        this.a = kDeclarationContainerImpl0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.t
    public Object visitFunctionDescriptor(L l0, Object object0) {
        return this.visitFunctionDescriptor(l0, ((kotlin.L)object0));
    }

    public KCallableImpl visitFunctionDescriptor(L l0, kotlin.L l1) {
        A.checkNotNullParameter(l0, "descriptor");
        A.checkNotNullParameter(l1, "data");
        return new y(this.a, l0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.t
    public Object visitPropertyDescriptor(h0 h00, Object object0) {
        return this.visitPropertyDescriptor(h00, ((kotlin.L)object0));
    }

    public KCallableImpl visitPropertyDescriptor(h0 h00, kotlin.L l0) {
        A.checkNotNullParameter(h00, "descriptor");
        A.checkNotNullParameter(l0, "data");
        int v = 0;
        int v1 = h00.getDispatchReceiverParameter() == null ? 0 : 1;
        if(h00.getExtensionReceiverParameter() != null) {
            v = 1;
        }
        int v2 = v1 + v;
        boolean z = h00.isVar();
        KDeclarationContainerImpl kDeclarationContainerImpl0 = this.a;
        if(z) {
            switch(v2) {
                case 0: {
                    return new KMutableProperty0Impl(kDeclarationContainerImpl0, h00);
                }
                case 1: {
                    return new KMutableProperty1Impl(kDeclarationContainerImpl0, h00);
                }
                case 2: {
                    return new KMutableProperty2Impl(kDeclarationContainerImpl0, h00);
                }
            }
        }
        else {
            switch(v2) {
                case 0: {
                    return new KProperty0Impl(kDeclarationContainerImpl0, h00);
                }
                case 1: {
                    return new KProperty1Impl(kDeclarationContainerImpl0, h00);
                }
                case 2: {
                    return new KProperty2Impl(kDeclarationContainerImpl0, h00);
                }
            }
        }
        throw new KotlinReflectionInternalError("Unsupported property: " + h00);
    }
}

