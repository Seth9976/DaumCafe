package androidx.compose.ui.platform;

import android.content.ClipboardManager;
import androidx.compose.ui.text.i;

public interface x0 {
    default v0 getClip() {
        return null;
    }

    default ClipboardManager getNativeClipboard() {
        throw new UnsupportedOperationException("This platform does not offer a native Clipboard");
    }

    i getText();

    default boolean hasText() {
        i i0 = ((q)this).getText();
        return i0 != null && i0.length() > 0;
    }

    default void setClip(v0 v00) {
    }

    void setText(i arg1);
}

