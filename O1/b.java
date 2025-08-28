package o1;

import kotlin.NotImplementedError;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.V;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.o1;

public abstract class b {
    public static final String VIEW_MODEL_SCOPE_KEY = "androidx.lifecycle.viewmodel.internal.ViewModelCoroutineScope.JOB_KEY";

    public static final a asCloseable(V v0) {
        A.checkNotNullParameter(v0, "<this>");
        return new a(v0);
    }

    public static final a createViewModelScope() {
        try {
            return new a(j0.getMain().getImmediate().plus(o1.SupervisorJob$default(null, 1, null)));
        }
        catch(NotImplementedError unused_ex) {
            return new a(EmptyCoroutineContext.INSTANCE.plus(o1.SupervisorJob$default(null, 1, null)));
        }
        catch(IllegalStateException unused_ex) {
            return new a(EmptyCoroutineContext.INSTANCE.plus(o1.SupervisorJob$default(null, 1, null)));
        }
    }
}

