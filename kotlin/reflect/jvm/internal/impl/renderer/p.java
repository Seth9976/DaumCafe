package kotlin.reflect.jvm.internal.impl.renderer;

import X7.e;
import kotlin.jvm.internal.A;
import kotlin.reflect.z;

public final class p extends e {
    public final DescriptorRendererOptionsImpl b;

    public p(Object object0, DescriptorRendererOptionsImpl descriptorRendererOptionsImpl0) {
        this.b = descriptorRendererOptionsImpl0;
        super(object0);
    }

    @Override  // X7.e
    public final boolean beforeChange(z z0, Object object0, Object object1) {
        A.checkNotNullParameter(z0, "property");
        if(this.b.isLocked()) {
            throw new IllegalStateException("Cannot modify readonly DescriptorRendererOptions");
        }
        return true;
    }
}

