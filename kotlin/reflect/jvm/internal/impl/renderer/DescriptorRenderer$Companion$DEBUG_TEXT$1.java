package kotlin.reflect.jvm.internal.impl.renderer;

import U7.l;
import kotlin.L;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

final class DescriptorRenderer.Companion.DEBUG_TEXT.1 extends Lambda implements l {
    public static final DescriptorRenderer.Companion.DEBUG_TEXT.1 INSTANCE;

    static {
        DescriptorRenderer.Companion.DEBUG_TEXT.1.INSTANCE = new DescriptorRenderer.Companion.DEBUG_TEXT.1();
    }

    public DescriptorRenderer.Companion.DEBUG_TEXT.1() {
        super(1);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        this.invoke(((o)object0));
        return L.INSTANCE;
    }

    public final void invoke(o o0) {
        A.checkNotNullParameter(o0, "$this$withOptions");
        o0.setDebugMode(true);
        o0.setClassifierNamePolicy(a.INSTANCE);
        o0.setModifiers(DescriptorRendererModifier.ALL);
    }
}

