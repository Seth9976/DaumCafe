package me.saket.telephoto.subsamplingimage;

import androidx.compose.runtime.D0;
import androidx.compose.runtime.Y;
import me.saket.telephoto.subsamplingimage.internal.s;

public final class o implements Y {
    public final D0 a;

    public o(D0 d00) {
        this.a = d00;
        super();
    }

    @Override  // androidx.compose.runtime.Y
    public void dispose() {
        s s0 = (s)this.a.getValue();
        if(s0 != null) {
            s0.recycle();
        }
    }
}

