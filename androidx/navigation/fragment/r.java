package androidx.navigation.fragment;

import android.os.Bundle;
import androidx.navigation.Q;
import androidx.savedstate.g;

public final class r implements g {
    public final int a;
    public final Object b;

    public r(Object object0, int v) {
        this.a = v;
        this.b = object0;
        super();
    }

    @Override  // androidx.savedstate.g
    public final Bundle saveState() {
        return this.a == 0 ? androidx.navigation.fragment.NavHostFragment.navHostController.2.invoke$lambda$5$lambda$2(((Q)this.b)) : androidx.navigation.fragment.NavHostFragment.navHostController.2.invoke$lambda$5$lambda$4(((NavHostFragment)this.b));
    }
}

