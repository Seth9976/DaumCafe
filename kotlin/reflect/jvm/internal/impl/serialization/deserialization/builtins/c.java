package kotlin.reflect.jvm.internal.impl.serialization.deserialization.builtins;

import kotlin.jvm.internal.s;
import kotlin.reflect.jvm.internal.impl.descriptors.U;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.PackageFragment;
import kotlin.reflect.jvm.internal.impl.name.d;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.DeserializedPackageFragmentImpl;
import kotlin.reflect.jvm.internal.impl.storage.E;

public final class c extends DeserializedPackageFragmentImpl implements kotlin.reflect.jvm.internal.impl.builtins.c {
    public static final b Companion;

    static {
        c.Companion = new b(null);
    }

    public c(d d0, E e0, U u0, ProtoBuf.PackageFragment protoBuf$PackageFragment0, l8.b b0, boolean z, s s0) {
        super(d0, e0, u0, protoBuf$PackageFragment0, b0, null);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.Q
    public String toString() {
        return "builtins package fragment for " + this.getFqName() + " from " + DescriptorUtilsKt.getModule(this);
    }
}

