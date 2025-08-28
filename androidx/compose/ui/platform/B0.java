package androidx.compose.ui.platform;

import android.content.Context;
import androidx.compose.runtime.Y;

public final class b0 implements Y {
    public final Context a;
    public final c0 b;

    public b0(Context context0, c0 c00) {
        this.a = context0;
        this.b = c00;
        super();
    }

    @Override  // androidx.compose.runtime.Y
    public void dispose() {
        this.a.getApplicationContext().unregisterComponentCallbacks(this.b);
    }
}

