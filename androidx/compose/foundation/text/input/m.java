package androidx.compose.foundation.text.input;

import androidx.compose.ui.text.h0;

public abstract class m {
    public static final CharSequence getSelectedText(l l0) {
        return l0.subSequence(h0.getMin-impl(l0.getSelection-d9O1mEE()), h0.getMax-impl(l0.getSelection-d9O1mEE()));
    }

    public static final CharSequence getTextAfterSelection(l l0, int v) {
        return l0.subSequence(h0.getMax-impl(l0.getSelection-d9O1mEE()), Math.min(h0.getMax-impl(l0.getSelection-d9O1mEE()) + v, l0.length()));
    }

    public static final CharSequence getTextBeforeSelection(l l0, int v) {
        return l0.subSequence(Math.max(0, h0.getMin-impl(l0.getSelection-d9O1mEE()) - v), h0.getMin-impl(l0.getSelection-d9O1mEE()));
    }
}

