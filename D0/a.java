package d0;

import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;

public final class a extends MetricAffectingSpan {
    public static final int $stable;
    public final float b;

    public a(float f) {
        super();
        this.b = f;
    }

    public final float getMultiplier() {
        return this.b;
    }

    @Override  // android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint0) {
        textPaint0.baselineShift += (int)(((float)Math.ceil(textPaint0.ascent() * this.b)));
    }

    @Override  // android.text.style.MetricAffectingSpan
    public void updateMeasureState(TextPaint textPaint0) {
        textPaint0.baselineShift += (int)(((float)Math.ceil(textPaint0.ascent() * this.b)));
    }
}

