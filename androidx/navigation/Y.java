package androidx.navigation;

import androidx.activity.G;

public final class y extends G {
    public final NavController a;

    public y(NavController navController0) {
        this.a = navController0;
        super(false);
    }

    @Override  // androidx.activity.G
    public void handleOnBackPressed() {
        this.a.popBackStack();
    }
}

