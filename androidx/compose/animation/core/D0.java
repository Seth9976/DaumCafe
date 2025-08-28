package androidx.compose.animation.core;

import U7.a;
import kotlin.KotlinNothingValueException;

public abstract class d0 {
    public static final void checkPrecondition(boolean z, a a0) {
        if(!z) {
            d0.throwIllegalStateException(((String)a0.invoke()));
        }
    }

    public static final Object checkPreconditionNotNull(Object object0, a a0) {
        if(object0 != null) {
            return object0;
        }
        d0.throwIllegalStateExceptionForNullCheck(((String)a0.invoke()));
        throw new KotlinNothingValueException();
    }

    public static final void requirePrecondition(boolean z, a a0) {
        if(!z) {
            d0.throwIllegalArgumentException(((String)a0.invoke()));
        }
    }

    public static final void throwIllegalArgumentException(String s) {
        throw new IllegalArgumentException(s);
    }

    public static final void throwIllegalStateException(String s) {
        throw new IllegalStateException(s);
    }

    public static final Void throwIllegalStateExceptionForNullCheck(String s) {
        throw new IllegalStateException(s);
    }
}

