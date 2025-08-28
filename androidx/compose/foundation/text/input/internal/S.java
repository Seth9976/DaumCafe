package androidx.compose.foundation.text.input.internal;

import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.CursorAnchorInfo;
import android.view.inputmethod.ExtractedText;
import android.view.inputmethod.InputMethodManager;
import androidx.core.view.k0;
import kotlin.jvm.internal.A;

public abstract class s implements r {
    public final View a;
    public InputMethodManager b;
    public final k0 c;

    public s(View view0) {
        super();
        this.a = view0;
        this.c = new k0(view0);
    }

    public final InputMethodManager a() {
        InputMethodManager inputMethodManager0 = this.b;
        if(inputMethodManager0 == null) {
            Object object0 = this.a.getContext().getSystemService("input_method");
            A.checkNotNull(object0, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
            inputMethodManager0 = (InputMethodManager)object0;
            this.b = inputMethodManager0;
        }
        return inputMethodManager0;
    }

    @Override  // androidx.compose.foundation.text.input.internal.r
    public void acceptStylusHandwritingDelegation() {
    }

    @Override  // androidx.compose.foundation.text.input.internal.r
    public void hideSoftInput() {
        this.c.hide();
    }

    @Override  // androidx.compose.foundation.text.input.internal.r
    public void prepareStylusHandwritingDelegation() {
    }

    @Override  // androidx.compose.foundation.text.input.internal.r
    public void restartInput() {
        this.a().restartInput(this.a);
    }

    @Override  // androidx.compose.foundation.text.input.internal.r
    public abstract void sendKeyEvent(KeyEvent arg1);

    @Override  // androidx.compose.foundation.text.input.internal.r
    public void showSoftInput() {
        this.c.show();
    }

    @Override  // androidx.compose.foundation.text.input.internal.r
    public void startStylusHandwriting() {
    }

    @Override  // androidx.compose.foundation.text.input.internal.r
    public void updateCursorAnchorInfo(CursorAnchorInfo cursorAnchorInfo0) {
        this.a().updateCursorAnchorInfo(this.a, cursorAnchorInfo0);
    }

    @Override  // androidx.compose.foundation.text.input.internal.r
    public void updateExtractedText(int v, ExtractedText extractedText0) {
        this.a().updateExtractedText(this.a, v, extractedText0);
    }

    @Override  // androidx.compose.foundation.text.input.internal.r
    public void updateSelection(int v, int v1, int v2, int v3) {
        this.a().updateSelection(this.a, v, v1, v2, v3);
    }
}

