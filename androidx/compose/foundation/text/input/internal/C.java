package androidx.compose.foundation.text.input.internal;

import U7.l;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import androidx.compose.foundation.content.internal.e;
import androidx.compose.ui.platform.F1;
import androidx.compose.ui.platform.Z0;
import androidx.compose.ui.text.input.v;

public final class c implements Z0 {
    public final TransformedTextFieldState a;
    public final v b;
    public final e c;
    public final r d;
    public final l e;
    public final C f;
    public final TextLayoutState g;
    public final F1 h;

    public c(TransformedTextFieldState transformedTextFieldState0, v v0, e e0, r r0, l l0, C c0, TextLayoutState textLayoutState0, F1 f10) {
        super();
        this.a = transformedTextFieldState0;
        this.b = v0;
        this.c = e0;
        this.d = r0;
        this.e = l0;
        this.f = c0;
        this.g = textLayoutState0;
        this.h = f10;
    }

    @Override  // androidx.compose.ui.platform.Z0
    public final InputConnection createInputConnection(EditorInfo editorInfo0) {
        return androidx.compose.foundation.text.input.internal.AndroidTextInputSession_androidKt.platformSpecificTextInputSession.3.invokeSuspend$lambda$2(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, editorInfo0);
    }
}

