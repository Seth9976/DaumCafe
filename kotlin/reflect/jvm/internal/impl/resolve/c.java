package kotlin.reflect.jvm.internal.impl.resolve;

import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.descriptors.b;
import kotlin.reflect.jvm.internal.impl.descriptors.h;
import kotlin.reflect.jvm.internal.impl.descriptors.v0;
import kotlin.reflect.jvm.internal.impl.types.checker.g;
import kotlin.reflect.jvm.internal.impl.types.x0;

public final class c implements g {
    public final boolean a;
    public final b b;
    public final b c;

    public c(boolean z, b b0, b b1) {
        super();
        this.a = z;
        this.b = b0;
        this.c = b1;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.checker.g
    public boolean equals(x0 x00, x0 x01) {
        b b0 = this.b;
        A.checkNotNullParameter(b0, "$a");
        b b1 = this.c;
        A.checkNotNullParameter(b1, "$b");
        A.checkNotNullParameter(x00, "c1");
        A.checkNotNullParameter(x01, "c2");
        if(A.areEqual(x00, x01)) {
            return true;
        }
        h h0 = x00.getDeclarationDescriptor();
        h h1 = x01.getDeclarationDescriptor();
        if(h0 instanceof v0 && h1 instanceof v0) {
            kotlin.reflect.jvm.internal.impl.resolve.DescriptorEquivalenceForOverrides.areCallableDescriptorsEquivalent.overridingUtil.1.1 descriptorEquivalenceForOverrides$areCallableDescriptorsEquivalent$overridingUtil$1$10 = new kotlin.reflect.jvm.internal.impl.resolve.DescriptorEquivalenceForOverrides.areCallableDescriptorsEquivalent.overridingUtil.1.1(b0, b1);
            return DescriptorEquivalenceForOverrides.INSTANCE.areTypeParametersEquivalent(((v0)h0), ((v0)h1), this.a, descriptorEquivalenceForOverrides$areCallableDescriptorsEquivalent$overridingUtil$1$10);
        }
        return false;
    }
}

