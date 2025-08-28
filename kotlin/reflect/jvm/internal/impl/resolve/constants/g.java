package kotlin.reflect.jvm.internal.impl.resolve.constants;

import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.builtins.r;
import kotlin.reflect.jvm.internal.impl.descriptors.FindClassInModuleKt;
import kotlin.reflect.jvm.internal.impl.descriptors.U;
import kotlin.reflect.jvm.internal.impl.descriptors.f;
import kotlin.reflect.jvm.internal.impl.types.L;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import v8.i;

public final class G extends s {
    public G(short v) {
        super(v);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.resolve.constants.g
    public L getType(U u0) {
        A.checkNotNullParameter(u0, "module");
        f f0 = FindClassInModuleKt.findClassAcrossModuleDependencies(u0, r.uShort);
        L l0 = f0 == null ? null : f0.getDefaultType();
        return l0 == null ? i.createErrorType(ErrorTypeKind.NOT_FOUND_UNSIGNED_TYPE, new String[]{"UShort"}) : l0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.resolve.constants.g
    public String toString() {
        return ((Number)this.getValue()).intValue() + ".toUShort()";
    }
}

