package androidx.compose.foundation.text.input.internal;

import android.os.Bundle;
import android.view.inputmethod.InputConnectionWrapper;
import android.view.inputmethod.InputContentInfo;

public final class k0 extends InputConnectionWrapper {
    @Override  // android.view.inputmethod.InputConnectionWrapper
    public boolean commitContent(InputContentInfo inputContentInfo0, int v, Bundle bundle0) {
        return false;
    }

    @Override  // android.view.inputmethod.InputConnectionWrapper
    public boolean performPrivateCommand(String s, Bundle bundle0) {
        return true;
    }
}

