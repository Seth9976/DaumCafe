package androidx.room;

import U7.l;
import android.os.CancellationSignal;
import kotlin.L;
import kotlinx.coroutines.L0;
import kotlinx.coroutines.N0;

public final class h implements l {
    public final CancellationSignal b;
    public final N0 c;

    public h(CancellationSignal cancellationSignal0, N0 n00) {
        super();
        this.b = cancellationSignal0;
        this.c = n00;
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        this.invoke(((Throwable)object0));
        return L.INSTANCE;
    }

    public final void invoke(Throwable throwable0) {
        CancellationSignal cancellationSignal0 = this.b;
        if(cancellationSignal0 != null) {
            cancellationSignal0.cancel();
        }
        L0.cancel$default(this.c, null, 1, null);
    }
}

