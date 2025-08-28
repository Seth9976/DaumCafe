package androidx.compose.foundation.text.input.internal;

import android.view.inputmethod.CursorAnchorInfo;
import android.view.inputmethod.ExtractedText;

public interface P {
    void hideSoftInput();

    boolean isActive();

    void restartInput();

    void showSoftInput();

    void startStylusHandwriting();

    void updateCursorAnchorInfo(CursorAnchorInfo arg1);

    void updateExtractedText(int arg1, ExtractedText arg2);

    void updateSelection(int arg1, int arg2, int arg3, int arg4);
}

