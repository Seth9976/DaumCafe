package androidx.compose.foundation.text;

import androidx.compose.ui.text.b0;

public abstract class i0 {
    public static final boolean access$isNullOrEmpty(b0 b00) {
        return b00 == null || b00.getStyle() == null && b00.getFocusedStyle() == null && b00.getHoveredStyle() == null && b00.getPressedStyle() == null;
    }
}

