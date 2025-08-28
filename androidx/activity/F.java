package androidx.activity;

import android.view.View;
import android.view.Window;
import androidx.lifecycle.C;
import androidx.lifecycle.F;
import androidx.lifecycle.Lifecycle.Event;
import kotlin.jvm.internal.A;

public final class f implements C {
    public final int b;
    public final ComponentActivity c;

    public f(ComponentActivity componentActivity0, int v) {
        this.b = v;
        this.c = componentActivity0;
        super();
    }

    @Override  // androidx.lifecycle.C
    public final void onStateChanged(F f0, Lifecycle.Event lifecycle$Event0) {
        if(this.b != 0) {
            ComponentActivity.b(this.c, f0, lifecycle$Event0);
            return;
        }
        ComponentActivity componentActivity0 = this.c;
        A.checkNotNullParameter(componentActivity0, "this$0");
        A.checkNotNullParameter(f0, "<anonymous parameter 0>");
        A.checkNotNullParameter(lifecycle$Event0, "event");
        if(lifecycle$Event0 == Lifecycle.Event.ON_STOP) {
            Window window0 = componentActivity0.getWindow();
            if(window0 != null) {
                View view0 = window0.peekDecorView();
                if(view0 != null) {
                    view0.cancelPendingInputEvents();
                }
            }
        }
    }
}

