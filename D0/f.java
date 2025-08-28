package d0;

import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;

public final class f extends MetricAffectingSpan {
    public static final int $stable;
    public final float b;

    public f(float f) {
        super();
        this.b = f;
    }

    public final float getLetterSpacing() {
        return this.b;
    }

    @Override  // android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint0) {
        textPaint0.setLetterSpacing(this.b);
    }

    @Override  // android.text.style.MetricAffectingSpan
    public void updateMeasureState(TextPaint textPaint0) {
        textPaint0.setLetterSpacing(this.b);
    }
}

