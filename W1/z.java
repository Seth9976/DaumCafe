package W1;

import androidx.work.f0;
import androidx.work.impl.s;
import androidx.work.impl.x;
import kotlin.jvm.internal.A;

public final class z implements Runnable {
    public final s b;
    public final x c;
    public final f0 d;

    public z(s s0, x x0, f0 f00) {
        A.checkNotNullParameter(s0, "processor");
        A.checkNotNullParameter(x0, "startStopToken");
        super();
        this.b = s0;
        this.c = x0;
        this.d = f00;
    }

    @Override
    public void run() {
        this.b.startWork(this.c, this.d);
    }
}

