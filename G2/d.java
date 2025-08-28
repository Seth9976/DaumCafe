package G2;

import android.os.StrictMode.ThreadPolicy.Builder;
import android.os.StrictMode;

public final class d implements Runnable {
    public final Runnable b;
    public final e c;

    public d(e e0, Runnable runnable0) {
        super();
        this.c = e0;
        this.b = runnable0;
    }

    @Override
    public void run() {
        e e0 = this.c;
        if(e0.e) {
            StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder().detectNetwork().penaltyDeath().build());
        }
        try {
            this.b.run();
        }
        catch(Throwable throwable0) {
            e0.d.handle(throwable0);
        }
    }
}

