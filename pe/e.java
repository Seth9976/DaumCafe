package pe;

import io.reactivex.disposables.b;
import retrofit2.h;

public final class e implements b {
    public final h b;
    public volatile boolean c;

    public e(h h0) {
        super();
        this.b = h0;
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        this.c = true;
        this.b.cancel();
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return this.c;
    }
}

