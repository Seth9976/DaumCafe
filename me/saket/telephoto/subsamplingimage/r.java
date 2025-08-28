package me.saket.telephoto.subsamplingimage;

import androidx.compose.runtime.Y;

public final class r implements Y {
    public final m a;

    public r(m m0) {
        this.a = m0;
        super();
    }

    @Override  // androidx.compose.runtime.Y
    public void dispose() {
        this.a.close();
    }
}

