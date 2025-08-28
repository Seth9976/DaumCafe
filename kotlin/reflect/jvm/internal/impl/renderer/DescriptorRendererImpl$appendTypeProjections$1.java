package kotlin.reflect.jvm.internal.impl.renderer;

import U7.l;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.jvm.internal.impl.types.E0;
import kotlin.reflect.jvm.internal.impl.types.L;
import kotlin.reflect.jvm.internal.impl.types.Variance;

final class DescriptorRendererImpl.appendTypeProjections.1 extends Lambda implements l {
    public DescriptorRendererImpl.appendTypeProjections.1(DescriptorRendererImpl descriptorRendererImpl0) {
        DescriptorRendererImpl.this = descriptorRendererImpl0;
        super(1);
    }

    public final CharSequence invoke(E0 e00) {
        A.checkNotNullParameter(e00, "it");
        if(e00.isStarProjection()) {
            return "*";
        }
        L l0 = e00.getType();
        A.checkNotNullExpressionValue(l0, "it.type");
        String s = DescriptorRendererImpl.this.renderType(l0);
        return e00.getProjectionKind() == Variance.INVARIANT ? s : e00.getProjectionKind() + ' ' + s;
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(((E0)object0));
    }
}

