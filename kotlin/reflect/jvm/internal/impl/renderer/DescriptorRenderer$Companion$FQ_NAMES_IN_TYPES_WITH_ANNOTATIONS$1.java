package kotlin.reflect.jvm.internal.impl.renderer;

import U7.l;
import kotlin.L;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

final class DescriptorRenderer.Companion.FQ_NAMES_IN_TYPES_WITH_ANNOTATIONS.1 extends Lambda implements l {
    public static final DescriptorRenderer.Companion.FQ_NAMES_IN_TYPES_WITH_ANNOTATIONS.1 INSTANCE;

    static {
        DescriptorRenderer.Companion.FQ_NAMES_IN_TYPES_WITH_ANNOTATIONS.1.INSTANCE = new DescriptorRenderer.Companion.FQ_NAMES_IN_TYPES_WITH_ANNOTATIONS.1();
    }

    public DescriptorRenderer.Companion.FQ_NAMES_IN_TYPES_WITH_ANNOTATIONS.1() {
        super(1);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        this.invoke(((o)object0));
        return L.INSTANCE;
    }

    public final void invoke(o o0) {
        A.checkNotNullParameter(o0, "$this$withOptions");
        o0.setModifiers(DescriptorRendererModifier.ALL);
    }
}

