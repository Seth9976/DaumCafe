package androidx.activity;

import kotlin.jvm.internal.A;

public final class r implements Runnable {
    public final int b;
    public final ComponentActivity c;

    public r(ComponentActivity componentActivity0, int v) {
        this.b = v;
        this.c = componentActivity0;
        super();
    }

    @Override
    public final void run() {
        if(this.b != 0) {
            A.checkNotNullParameter(this.c, "this$0");
            this.c.invalidateMenu();
            return;
        }
        androidx.activity.ComponentActivity.onBackPressedDispatcher.2.invoke$lambda$0(this.c);
    }
}

