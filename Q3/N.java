package Q3;

import android.os.Handler;

public final class n {
    public final Handler a;
    public final Runnable b;

    public n(Handler handler0, Runnable runnable0) {
        super();
        this.a = handler0;
        this.b = runnable0;
    }

    public void dispatch() {
        this.a.post(this.b);
    }
}

