package androidx.compose.ui.text.input;

import android.view.inputmethod.ExtractedText;
import androidx.compose.ui.text.h0;
import kotlin.text.T;

public abstract class y {
    public static final ExtractedText toExtractedText(Y y0) {
        ExtractedText extractedText0 = new ExtractedText();
        extractedText0.text = y0.getText();
        extractedText0.startOffset = 0;
        extractedText0.partialEndOffset = y0.getText().length();
        extractedText0.partialStartOffset = -1;
        extractedText0.selectionStart = h0.getMin-impl(y0.getSelection-d9O1mEE());
        extractedText0.selectionEnd = h0.getMax-impl(y0.getSelection-d9O1mEE());
        extractedText0.flags = !T.contains$default(y0.getText(), '\n', false, 2, null);
        return extractedText0;
    }
}

