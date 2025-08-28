package d0;

import android.text.TextPaint;
import android.text.style.CharacterStyle;

public final class p extends CharacterStyle {
    public static final int $stable;
    public final boolean a;
    public final boolean b;

    public p(boolean z, boolean z1) {
        super();
        this.a = z;
        this.b = z1;
    }

    public final boolean isStrikethroughText() {
        return this.b;
    }

    public final boolean isUnderlineText() {
        return this.a;
    }

    @Override  // android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint0) {
        textPaint0.setUnderlineText(this.a);
        textPaint0.setStrikeThruText(this.b);
    }
}

