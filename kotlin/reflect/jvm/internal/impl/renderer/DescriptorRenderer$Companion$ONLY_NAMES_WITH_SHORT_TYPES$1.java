package kotlin.reflect.jvm.internal.impl.renderer;

import U7.l;
import kotlin.L;
import kotlin.collections.T0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

final class DescriptorRenderer.Companion.ONLY_NAMES_WITH_SHORT_TYPES.1 extends Lambda implements l {
    public static final DescriptorRenderer.Companion.ONLY_NAMES_WITH_SHORT_TYPES.1 INSTANCE;

    static {
        DescriptorRenderer.Companion.ONLY_NAMES_WITH_SHORT_TYPES.1.INSTANCE = new DescriptorRenderer.Companion.ONLY_NAMES_WITH_SHORT_TYPES.1();
    }

    public DescriptorRenderer.Companion.ONLY_NAMES_WITH_SHORT_TYPES.1() {
        super(1);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        this.invoke(((o)object0));
        return L.INSTANCE;
    }

    public final void invoke(o o0) {
        A.checkNotNullParameter(o0, "$this$withOptions");
        o0.setWithDefinedIn(false);
        o0.setModifiers(T0.emptySet());
        o0.setClassifierNamePolicy(b.INSTANCE);
        o0.setWithoutTypeParameters(true);
        o0.setParameterNameRenderingPolicy(ParameterNameRenderingPolicy.NONE);
        o0.setReceiverAfterName(true);
        o0.setRenderCompanionObjectName(true);
        o0.setWithoutSuperTypes(true);
        o0.setStartFromName(true);
    }
}

