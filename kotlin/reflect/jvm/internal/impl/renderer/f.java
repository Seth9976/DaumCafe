package kotlin.reflect.jvm.internal.impl.renderer;

import U7.l;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.reflect.jvm.internal.impl.descriptors.i;
import kotlin.reflect.jvm.internal.impl.descriptors.u0;

public final class f {
    public f(s s0) {
        super();
    }

    public final String getClassifierKindPrefix(i i0) {
        A.checkNotNullParameter(i0, "classifier");
        if(i0 instanceof u0) {
            return "typealias";
        }
        if(i0 instanceof kotlin.reflect.jvm.internal.impl.descriptors.f) {
            if(((kotlin.reflect.jvm.internal.impl.descriptors.f)i0).isCompanionObject()) {
                return "companion object";
            }
            switch(e.$EnumSwitchMapping$0[((kotlin.reflect.jvm.internal.impl.descriptors.f)i0).getKind().ordinal()]) {
                case 1: {
                    return "class";
                }
                case 2: {
                    return "interface";
                }
                case 3: {
                    return "enum class";
                }
                case 4: {
                    return "object";
                }
                case 5: {
                    return "annotation class";
                }
                case 6: {
                    return "enum entry";
                }
                default: {
                    throw new NoWhenBranchMatchedException();
                }
            }
        }
        throw new AssertionError("Unexpected classifier: " + i0);
    }

    public final kotlin.reflect.jvm.internal.impl.renderer.i withOptions(l l0) {
        A.checkNotNullParameter(l0, "changeOptions");
        DescriptorRendererOptionsImpl descriptorRendererOptionsImpl0 = new DescriptorRendererOptionsImpl();
        l0.invoke(descriptorRendererOptionsImpl0);
        descriptorRendererOptionsImpl0.lock();
        return new DescriptorRendererImpl(descriptorRendererOptionsImpl0);
    }
}

