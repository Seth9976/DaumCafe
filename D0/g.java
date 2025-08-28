package d0;

import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;

public final class g extends MetricAffectingSpan {
    public static final int $stable;
    public final float b;

    public g(float f) {
        super();
        this.b = f;
    }

    public final float getLetterSpacing() {
        return this.b;
    }

    @Override  // android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint0) {
        float f = textPaint0.getTextSize();
        float f1 = textPaint0.getTextScaleX() * f;
        if(f1 != 0.0f) {
            textPaint0.setLetterSpacing(this.b / f1);
        }
    }

    @Override  // android.text.style.MetricAffectingSpan
    public void updateMeasureState(TextPaint textPaint0) {
        float f = textPaint0.getTextSize();
        float f1 = textPaint0.getTextScaleX() * f;
        if(f1 != 0.0f) {
            textPaint0.setLetterSpacing(this.b / f1);
        }
    }
}

