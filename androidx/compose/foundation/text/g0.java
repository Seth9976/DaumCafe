package androidx.compose.foundation.text;

import U7.l;
import androidx.compose.runtime.Y;

public final class g0 implements Y {
    public final TextLinkScope a;
    public final l b;

    public g0(TextLinkScope textLinkScope0, l l0) {
        this.a = textLinkScope0;
        this.b = l0;
        super();
    }

    @Override  // androidx.compose.runtime.Y
    public void dispose() {
        this.a.d.remove(this.b);
    }
}

