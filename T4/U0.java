package t4;

import android.content.Context;
import android.os.Looper;
import com.google.android.gms.common.api.n;

public final class u0 extends H {
    public final n c;

    public u0(n n0) {
        super("Method is not supported by connectionless client. APIs supporting connectionless client must not call this method.");
        this.c = n0;
    }

    @Override  // com.google.android.gms.common.api.r
    public final e enqueue(e e0) {
        return this.c.doRead(e0);
    }

    @Override  // com.google.android.gms.common.api.r
    public final e execute(e e0) {
        return this.c.doWrite(e0);
    }

    @Override  // com.google.android.gms.common.api.r
    public final Context getContext() {
        return this.c.getApplicationContext();
    }

    @Override  // com.google.android.gms.common.api.r
    public final Looper getLooper() {
        return this.c.getLooper();
    }

    @Override  // com.google.android.gms.common.api.r
    public final void zao(W0 w00) {
    }

    @Override  // com.google.android.gms.common.api.r
    public final void zap(W0 w00) {
    }
}

