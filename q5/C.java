package Q5;

import I5.g;
import N4.k;
import com.google.firebase.crashlytics.internal.common.L;
import java.util.Locale;

public final class c implements Runnable {
    public final L b;
    public final k c;
    public final d d;

    public c(d d0, L l0, k k0) {
        super();
        this.d = d0;
        this.b = l0;
        this.c = k0;
    }

    @Override
    public void run() {
        this.d.b(this.b, this.c);
        this.d.i.resetDroppedOnDemandExceptions();
        double f = (double)this.d.a();
        double f1 = Math.min(3600000.0, Math.pow(this.d.b, f) * (60000.0 / this.d.a));
        g.getLogger().d("Delay for: " + String.format(Locale.US, "%.2f", ((double)(f1 / 1000.0))) + " s for report: " + this.b.getSessionId());
        try {
            Thread.sleep(((long)f1));
        }
        catch(InterruptedException unused_ex) {
        }
    }
}

