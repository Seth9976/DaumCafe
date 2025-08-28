package okhttp3.internal.connection;

import java.lang.ref.WeakReference;
import kotlin.jvm.internal.A;

public final class h extends WeakReference {
    public final Object a;

    public h(j j0, Object object0) {
        A.checkNotNullParameter(j0, "referent");
        super(j0);
        this.a = object0;
    }

    public final Object getCallStackTrace() {
        return this.a;
    }
}

