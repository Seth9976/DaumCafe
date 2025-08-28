package kotlinx.coroutines.rx2;

import io.reactivex.disposables.b;
import kotlinx.coroutines.l0;

public final class k implements l0 {
    public final b b;

    public k(b b0) {
        super();
        this.b = b0;
    }

    @Override  // kotlinx.coroutines.l0
    public final void dispose() {
        this.b.dispose();
    }
}

