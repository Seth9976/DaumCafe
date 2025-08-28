package kotlin.reflect.jvm.internal.impl.descriptors;

import kotlin.jvm.internal.A;

public final class InvalidModuleException extends IllegalStateException {
    public InvalidModuleException(String s) {
        A.checkNotNullParameter(s, "message");
        super(s);
    }
}

