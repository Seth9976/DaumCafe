package androidx.lifecycle;

import android.app.Application;
import kotlin.jvm.internal.A;

public final class b extends D0 {
    public final Application e;

    public b(Application application0) {
        A.checkNotNullParameter(application0, "application");
        super();
        this.e = application0;
    }

    public Application getApplication() {
        A.checkNotNull(this.e, "null cannot be cast to non-null type T of androidx.lifecycle.AndroidViewModel.getApplication");
        return this.e;
    }
}

