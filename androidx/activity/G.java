package androidx.activity;

import android.os.Bundle;

public final class g implements androidx.savedstate.g {
    public final ComponentActivity a;

    public g(ComponentActivity componentActivity0) {
        super();
        this.a = componentActivity0;
    }

    @Override  // androidx.savedstate.g
    public final Bundle saveState() {
        return ComponentActivity.c(this.a);
    }
}

