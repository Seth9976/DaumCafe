package androidx.activity;

import android.content.Context;
import androidx.activity.contextaware.d;

public final class h implements d {
    public final ComponentActivity a;

    public h(ComponentActivity componentActivity0) {
        super();
        this.a = componentActivity0;
    }

    @Override  // androidx.activity.contextaware.d
    public final void onContextAvailable(Context context0) {
        ComponentActivity.a(this.a, context0);
    }
}

