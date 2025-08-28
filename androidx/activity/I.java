package androidx.activity;

import androidx.lifecycle.C;
import androidx.lifecycle.F;
import androidx.lifecycle.Lifecycle.Event;
import kotlin.jvm.internal.A;

public final class i implements C {
    public final OnBackPressedDispatcher b;
    public final ComponentActivity c;

    public i(ComponentActivity componentActivity0, OnBackPressedDispatcher onBackPressedDispatcher0) {
        super();
        this.b = onBackPressedDispatcher0;
        this.c = componentActivity0;
    }

    @Override  // androidx.lifecycle.C
    public final void onStateChanged(F f0, Lifecycle.Event lifecycle$Event0) {
        OnBackPressedDispatcher onBackPressedDispatcher0 = this.b;
        A.checkNotNullParameter(onBackPressedDispatcher0, "$dispatcher");
        ComponentActivity componentActivity0 = this.c;
        A.checkNotNullParameter(componentActivity0, "this$0");
        A.checkNotNullParameter(f0, "<anonymous parameter 0>");
        A.checkNotNullParameter(lifecycle$Event0, "event");
        if(lifecycle$Event0 == Lifecycle.Event.ON_CREATE) {
            onBackPressedDispatcher0.setOnBackInvokedDispatcher(k.INSTANCE.getOnBackInvokedDispatcher(componentActivity0));
        }
    }
}

