package kotlin.reflect.jvm.internal.impl.resolve.constants;

import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.descriptors.U;
import kotlin.reflect.jvm.internal.impl.types.L;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import v8.g;
import v8.i;

public final class l extends m {
    public final String b;

    public l(String s) {
        A.checkNotNullParameter(s, "message");
        super();
        this.b = s;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.resolve.constants.g
    public L getType(U u0) {
        return this.getType(u0);
    }

    public g getType(U u0) {
        A.checkNotNullParameter(u0, "module");
        return i.createErrorType(ErrorTypeKind.ERROR_CONSTANT_VALUE, new String[]{this.b});
    }

    @Override  // kotlin.reflect.jvm.internal.impl.resolve.constants.g
    public String toString() {
        return this.b;
    }
}

