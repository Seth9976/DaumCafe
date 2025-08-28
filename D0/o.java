package d0;

import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;

public final class o extends MetricAffectingSpan {
    public static final int $stable;
    public final float b;

    public o(float f) {
        super();
        this.b = f;
    }

    public final float getSkewX() {
        return this.b;
    }

    @Override  // android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint0) {
        textPaint0.setTextSkewX(textPaint0.getTextSkewX() + this.b);
    }

    @Override  // android.text.style.MetricAffectingSpan
    public void updateMeasureState(TextPaint textPaint0) {
        textPaint0.setTextSkewX(textPaint0.getTextSkewX() + this.b);
    }
}

