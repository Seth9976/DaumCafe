package kotlin.reflect.jvm.internal.impl.resolve;

import kotlin.reflect.jvm.internal.impl.descriptors.b;
import kotlin.reflect.jvm.internal.impl.descriptors.f;

public interface g {
    ExternalOverridabilityCondition.Contract getContract();

    ExternalOverridabilityCondition.Result isOverridable(b arg1, b arg2, f arg3);
}

