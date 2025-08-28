package androidx.compose.foundation.layout;

import android.view.View;
import androidx.compose.runtime.Y;

public final class r1 implements Y {
    public final s1 a;
    public final View b;

    public r1(s1 s10, View view0) {
        this.a = s10;
        this.b = view0;
        super();
    }

    @Override  // androidx.compose.runtime.Y
    public void dispose() {
        this.a.decrementAccessors(this.b);
    }
}

