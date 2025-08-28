package W1;

import java.util.concurrent.Callable;
import kotlin.jvm.internal.A;

public final class j implements Callable {
    public final k b;
    public final int c;
    public final int d;

    public j(k k0, int v, int v1) {
        super();
        this.b = k0;
        this.c = v;
        this.d = v1;
    }

    @Override
    public final Object call() {
        k k0 = this.b;
        A.checkNotNullParameter(k0, "this$0");
        int v = l.access$nextId(k0.a, "next_job_scheduler_id");
        int v1 = this.c;
        if(v1 > v || v > this.d) {
            l.access$updatePreference(k0.a, "next_job_scheduler_id", v1 + 1);
            v = v1;
        }
        return v;
    }
}

