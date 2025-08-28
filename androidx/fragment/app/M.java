package androidx.fragment.app;

import android.view.ViewGroup;
import kotlin.jvm.internal.A;

public final class m implements Runnable {
    public final int b;
    public final Object c;
    public final Object d;

    public m(int v, Object object0, Object object1) {
        this.b = v;
        this.c = object0;
        this.d = object1;
        super();
    }

    @Override
    public final void run() {
        if(this.b != 0) {
            A.checkNotNullParameter(((p)this.c), "this$0");
            A.checkNotNullParameter(((j1)this.d), "$operation");
            ((p)this.c).applyContainerChangesToOperation$fragment_release(((j1)this.d));
            return;
        }
        androidx.fragment.app.DefaultSpecialEffectsController.TransitionEffect.onStart.4.2.invoke$lambda$2(((DefaultSpecialEffectsController.TransitionEffect)this.c), ((ViewGroup)this.d));
    }
}

