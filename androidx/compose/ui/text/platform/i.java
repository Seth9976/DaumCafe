package androidx.compose.ui.text.platform;

import android.text.TextPaint;

public abstract class i {
    public static final void setAlpha(TextPaint textPaint0, float f) {
        if(!Float.isNaN(f)) {
            if(f < 0.0f) {
                f = 0.0f;
            }
            if(f > 1.0f) {
                f = 1.0f;
            }
            textPaint0.setAlpha(Math.round(f * 255.0f));
        }
    }
}

