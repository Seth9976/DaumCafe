package kotlin.reflect.jvm.internal.impl.renderer;

import U7.l;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.jvm.internal.impl.resolve.constants.g;

final class DescriptorRendererImpl.renderConstant.1 extends Lambda implements l {
    public DescriptorRendererImpl.renderConstant.1(DescriptorRendererImpl descriptorRendererImpl0) {
        DescriptorRendererImpl.this = descriptorRendererImpl0;
        super(1);
    }

    public final CharSequence invoke(g g0) {
        A.checkNotNullParameter(g0, "it");
        return DescriptorRendererImpl.access$renderConstant(DescriptorRendererImpl.this, g0);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(((g)object0));
    }
}

