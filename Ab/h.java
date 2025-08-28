package Ab;

import Yd.a;
import android.content.DialogInterface.OnDismissListener;
import android.content.DialogInterface;
import kotlin.jvm.internal.A;
import pc.n;

public final class h implements DialogInterface.OnDismissListener {
    public final int b;
    public final Object c;

    public h(Object object0, int v) {
        this.b = v;
        this.c = object0;
        super();
    }

    @Override  // android.content.DialogInterface$OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface0) {
        if(this.b != 0) {
            A.checkNotNullParameter(((a)this.c), "$alert");
            ((a)this.c).getDismissCallback().invoke();
            return;
        }
        o o0 = (o)this.c;
        n n0 = o0.d;
        if(n0 != null) {
            n0.cancel();
            o0.d = null;
        }
    }
}

