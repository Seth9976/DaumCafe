package kotlin.reflect.jvm.internal.impl.descriptors;

import kotlin.jvm.internal.A;

public abstract class r extends G {
    public final N0 a;

    public r(N0 n00) {
        A.checkNotNullParameter(n00, "delegate");
        super();
        this.a = n00;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.G
    public N0 getDelegate() {
        return this.a;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.G
    public String getInternalDisplayName() {
        return this.getDelegate().getInternalDisplayName();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.G
    public G normalize() {
        G g0 = F.toDescriptorVisibility(this.getDelegate().normalize());
        A.checkNotNullExpressionValue(g0, "toDescriptorVisibility(delegate.normalize())");
        return g0;
    }
}

