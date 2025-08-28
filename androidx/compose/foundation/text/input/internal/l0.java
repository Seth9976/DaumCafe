package androidx.compose.foundation.text.input.internal;

import K0.i;
import android.content.ClipData.Item;
import android.content.ClipData;
import android.net.Uri;
import android.os.Bundle;
import android.view.inputmethod.ExtractedText;
import androidx.compose.foundation.content.c;
import androidx.compose.foundation.content.f;
import androidx.compose.foundation.content.g;
import androidx.compose.foundation.text.input.l;
import androidx.compose.ui.platform.r;
import androidx.compose.ui.platform.v0;
import androidx.compose.ui.platform.w0;
import androidx.compose.ui.text.h0;
import kotlin.text.T;

public abstract class l0 {
    public static final boolean SIC_DEBUG = false;

    public static final ExtractedText access$toExtractedText(l l0) {
        ExtractedText extractedText0 = new ExtractedText();
        extractedText0.text = l0;
        extractedText0.startOffset = 0;
        extractedText0.partialEndOffset = l0.length();
        extractedText0.partialStartOffset = -1;
        extractedText0.selectionStart = h0.getMin-impl(l0.getSelection-d9O1mEE());
        extractedText0.selectionEnd = h0.getMax-impl(l0.getSelection-d9O1mEE());
        extractedText0.flags = !T.contains$default(l0, '\n', false, 2, null);
        return extractedText0;
    }

    public static void getSIC_DEBUG$annotations() {
    }

    public static final g toTransferableContent(i i0, Bundle bundle0) {
        v0 v00 = r.toClipEntry(new ClipData(i0.getDescription(), new ClipData.Item(i0.getContentUri())));
        int v = f.Companion.getKeyboard-kB6V9T0();
        w0 w00 = r.toClipMetadata(i0.getDescription());
        Uri uri0 = i0.getLinkUri();
        if(bundle0 == null) {
            bundle0 = Bundle.EMPTY;
        }
        return new g(v00, w00, v, new c(uri0, bundle0), null);
    }
}

