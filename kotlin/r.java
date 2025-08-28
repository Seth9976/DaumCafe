package kotlin;

import kotlin.jvm.internal.A;

public abstract class r {
    public static final Object createFailure(Throwable throwable0) {
        A.checkNotNullParameter(throwable0, "exception");
        return new Failure(throwable0);
    }

    public static final void throwOnFailure(Object object0) {
        if(object0 instanceof Failure) {
            throw ((Failure)object0).exception;
        }
    }
}

