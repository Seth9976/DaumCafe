package D0;

import android.os.Handler;

public final class w implements Runnable {
    public k b;
    public l c;
    public Handler d;

    @Override
    public void run() {
        Object object0 = null;
        try {
            object0 = this.b.call();
        }
        catch(Exception unused_ex) {
        }
        v v0 = new v(this.c, object0);
        this.d.post(v0);
    }
}

