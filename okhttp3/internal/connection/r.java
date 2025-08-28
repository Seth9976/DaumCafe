package okhttp3.internal.connection;

import java.util.LinkedHashSet;
import kotlin.jvm.internal.A;
import okhttp3.I0;

public final class r {
    public final LinkedHashSet a;

    public r() {
        super();
        this.a = new LinkedHashSet();
    }

    public final void connected(I0 i00) {
        __monitor_enter(this);
        try {
            A.checkNotNullParameter(i00, "route");
            this.a.remove(i00);
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }

    public final void failed(I0 i00) {
        __monitor_enter(this);
        try {
            A.checkNotNullParameter(i00, "failedRoute");
            this.a.add(i00);
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }

    public final boolean shouldPostpone(I0 i00) {
        boolean z;
        __monitor_enter(this);
        try {
            A.checkNotNullParameter(i00, "route");
            z = this.a.contains(i00);
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        return z;
    }
}

