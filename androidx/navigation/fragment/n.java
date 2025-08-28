package androidx.navigation.fragment;

import androidx.lifecycle.C;
import androidx.lifecycle.F;
import androidx.lifecycle.Lifecycle.Event;
import androidx.navigation.s;

public final class n implements C {
    public final FragmentNavigator b;
    public final s c;

    public n(FragmentNavigator fragmentNavigator0, s s0) {
        super();
        this.b = fragmentNavigator0;
        this.c = s0;
    }

    @Override  // androidx.lifecycle.C
    public final void onStateChanged(F f0, Lifecycle.Event lifecycle$Event0) {
        androidx.navigation.fragment.FragmentNavigator.fragmentViewObserver.1.invoke$lambda$0(this.b, this.c, f0, lifecycle$Event0);
    }
}

