package androidx.compose.foundation.text.input.internal;

import U7.l;
import android.os.Build.VERSION;
import android.os.CancellationSignal;
import android.view.KeyEvent;
import android.view.inputmethod.HandwritingGesture;
import android.view.inputmethod.PreviewableHandwritingGesture;
import androidx.compose.foundation.content.g;
import androidx.compose.foundation.content.internal.e;
import androidx.compose.foundation.text.input.internal.undo.TextFieldEditUndoBehavior;
import androidx.compose.foundation.text.input.u;
import androidx.compose.ui.platform.F1;
import androidx.compose.ui.text.input.t;

public final class f implements B0 {
    public final TransformedTextFieldState a;
    public final r b;
    public final l c;
    public final e d;
    public final C e;
    public final TextLayoutState f;
    public final F1 g;

    public f(TransformedTextFieldState transformedTextFieldState0, r r0, l l0, e e0, C c0, TextLayoutState textLayoutState0, F1 f10) {
        super();
        this.a = transformedTextFieldState0;
        this.b = r0;
        this.c = l0;
        this.d = e0;
        this.e = c0;
        this.f = textLayoutState0;
        this.g = f10;
    }

    @Override  // androidx.compose.foundation.text.input.internal.B0
    public androidx.compose.foundation.text.input.l getText() {
        return this.a.getVisualText();
    }

    @Override  // androidx.compose.foundation.text.input.internal.B0
    public boolean onCommitContent(g g0) {
        return this.d == null ? false : this.d.onCommitContent(g0);
    }

    @Override  // androidx.compose.foundation.text.input.internal.B0
    public void onImeAction-KlQnJC8(int v) {
        l l0 = this.c;
        if(l0 != null) {
            l0.invoke(t.box-impl(v));
        }
    }

    @Override  // androidx.compose.foundation.text.input.internal.B0
    public int performHandwritingGesture(HandwritingGesture handwritingGesture0) {
        return Build.VERSION.SDK_INT < 34 ? 2 : HandwritingGestureApi34.INSTANCE.performHandwritingGesture$foundation_release(this.a, handwritingGesture0, this.f, this.g);
    }

    @Override  // androidx.compose.foundation.text.input.internal.B0
    public boolean previewHandwritingGesture(PreviewableHandwritingGesture previewableHandwritingGesture0, CancellationSignal cancellationSignal0) {
        return Build.VERSION.SDK_INT < 34 ? false : HandwritingGestureApi34.INSTANCE.previewHandwritingGesture$foundation_release(this.a, previewableHandwritingGesture0, this.f, cancellationSignal0);
    }

    @Override  // androidx.compose.foundation.text.input.internal.B0
    public void requestCursorUpdates(int v) {
        this.e.requestUpdates(v);
    }

    @Override  // androidx.compose.foundation.text.input.internal.B0
    public void requestEdit(l l0) {
        u u0 = this.a.a;
        u0.getMainBuffer$foundation_release().getChangeTracker().clearChanges();
        l0.invoke(u0.getMainBuffer$foundation_release());
        u.access$commitEditAsUser(u0, this.a.b, false, TextFieldEditUndoBehavior.MergeIfPossible);
    }

    @Override  // androidx.compose.foundation.text.input.internal.B0
    public void sendKeyEvent(KeyEvent keyEvent0) {
        this.b.sendKeyEvent(keyEvent0);
    }
}

