package kotlinx.coroutines.internal;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.ServiceConfigurationError;
import kotlin.sequences.SequencesKt__SequencesKt;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlinx.coroutines.N;
import kotlinx.coroutines.android.b;

public abstract class j {
    public static final Collection a;

    static {
        Iterator iterator0;
        try {
            iterator0 = Arrays.asList(new N[]{new b()}).iterator();
        }
        catch(Throwable throwable0) {
            throw new ServiceConfigurationError(throwable0.getMessage(), throwable0);
        }
        j.a = SequencesKt___SequencesKt.toList(SequencesKt__SequencesKt.asSequence(iterator0));
    }

    public static final void ensurePlatformExceptionHandlerLoaded(N n0) {
        if(!j.a.contains(n0)) {
            throw new IllegalStateException("Exception handler was not found via a ServiceLoader");
        }
    }

    public static final Collection getPlatformExceptionHandlers() {
        return j.a;
    }

    public static final void propagateExceptionFinalResort(Throwable throwable0) {
        Thread thread0 = Thread.currentThread();
        thread0.getUncaughtExceptionHandler().uncaughtException(thread0, throwable0);
    }
}

