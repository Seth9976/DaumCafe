package kotlin.reflect.jvm.internal.impl.load.java;

import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.descriptors.b;
import kotlin.reflect.jvm.internal.impl.descriptors.f;
import kotlin.reflect.jvm.internal.impl.descriptors.h0;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.c;
import kotlin.reflect.jvm.internal.impl.resolve.ExternalOverridabilityCondition.Contract;
import kotlin.reflect.jvm.internal.impl.resolve.ExternalOverridabilityCondition.Result;
import kotlin.reflect.jvm.internal.impl.resolve.g;

public final class k implements g {
    public k() {
        super();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.resolve.g
    public ExternalOverridabilityCondition.Contract getContract() {
        return ExternalOverridabilityCondition.Contract.BOTH;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.resolve.g
    public ExternalOverridabilityCondition.Result isOverridable(b b0, b b1, f f0) {
        A.checkNotNullParameter(b0, "superDescriptor");
        A.checkNotNullParameter(b1, "subDescriptor");
        if(!(b1 instanceof h0) || !(b0 instanceof h0) || !A.areEqual(((h0)b1).getName(), ((h0)b0).getName())) {
            return ExternalOverridabilityCondition.Result.UNKNOWN;
        }
        if(c.isJavaField(((h0)b1)) && c.isJavaField(((h0)b0))) {
            return ExternalOverridabilityCondition.Result.OVERRIDABLE;
        }
        return c.isJavaField(((h0)b1)) || c.isJavaField(((h0)b0)) ? ExternalOverridabilityCondition.Result.INCOMPATIBLE : ExternalOverridabilityCondition.Result.UNKNOWN;
    }
}

