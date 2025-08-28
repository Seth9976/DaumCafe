package kotlin.reflect.jvm.internal.impl.renderer;

import U7.l;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.jvm.internal.impl.types.L;

final class DescriptorRendererImpl.renderSuperTypes.1 extends Lambda implements l {
    public DescriptorRendererImpl.renderSuperTypes.1(DescriptorRendererImpl descriptorRendererImpl0) {
        DescriptorRendererImpl.this = descriptorRendererImpl0;
        super(1);
    }

    public final CharSequence invoke(L l0) {
        A.checkNotNullExpressionValue(l0, "it");
        return DescriptorRendererImpl.this.renderType(l0);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(((L)object0));
    }
}

