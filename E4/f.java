package e4;

import W3.b;
import android.text.Layout.Alignment;

public final class f extends b {
    public final long endTime;
    public final long startTime;

    public f(long v, long v1, CharSequence charSequence0, Layout.Alignment layout$Alignment0, float f, int v2, int v3, float f1, int v4, float f2) {
        super(charSequence0, layout$Alignment0, f, v2, v3, f1, v4, f2);
        this.startTime = v;
        this.endTime = v1;
    }

    public boolean isNormalCue() {
        return this.line == -3.402823E+38f && this.position == 0.5f;
    }
}

