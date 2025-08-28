package d0;

import android.text.TextPaint;
import android.text.style.CharacterStyle;

public final class n extends CharacterStyle {
    public static final int $stable;
    public final int a;
    public final float b;
    public final float c;
    public final float d;

    public n(int v, float f, float f1, float f2) {
        super();
        this.a = v;
        this.b = f;
        this.c = f1;
        this.d = f2;
    }

    public final int getColor() {
        return this.a;
    }

    public final float getOffsetX() {
        return this.b;
    }

    public final float getOffsetY() {
        return this.c;
    }

    public final float getRadius() {
        return this.d;
    }

    @Override  // android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint0) {
        textPaint0.setShadowLayer(this.d, this.b, this.c, this.a);
    }
}

