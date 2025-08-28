package androidx.core.view;

import android.view.WindowInsetsController.OnControllableInsetsChangedListener;
import android.view.WindowInsetsController;
import java.util.concurrent.atomic.AtomicBoolean;

public final class i0 implements WindowInsetsController.OnControllableInsetsChangedListener {
    public final int a;
    public final Object b;

    public i0(Object object0, int v) {
        this.a = v;
        this.b = object0;
        super();
    }

    @Override  // android.view.WindowInsetsController$OnControllableInsetsChangedListener
    public final void onControllableInsetsChanged(WindowInsetsController windowInsetsController0, int v) {
        if(this.a != 0) {
            if(((P1)this.b).a == windowInsetsController0) {
                throw null;
            }
            return;
        }
        ((AtomicBoolean)this.b).set((v & 8) != 0);
    }
}

