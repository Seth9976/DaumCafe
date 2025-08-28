package androidx.compose.foundation.layout;

import androidx.compose.runtime.Y;

public final class q1 implements Y {
    public final WindowInsetsNestedScrollConnection a;

    public q1(WindowInsetsNestedScrollConnection windowInsetsNestedScrollConnection0) {
        this.a = windowInsetsNestedScrollConnection0;
        super();
    }

    @Override  // androidx.compose.runtime.Y
    public void dispose() {
        this.a.dispose();
    }
}

