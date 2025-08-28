package androidx.compose.ui.text.input;

import O.l;
import kotlin.jvm.internal.A;

public final class h0 {
    public static final int $stable = 8;
    public final a0 a;
    public final S b;

    public h0(a0 a00, S s0) {
        super();
        this.a = a00;
        this.b = s0;
    }

    public final void dispose() {
        this.a.stopInput(this);
    }

    public final boolean hideSoftwareKeyboard() {
        boolean z = this.isOpen();
        if(z) {
            this.b.hideSoftwareKeyboard();
        }
        return z;
    }

    public final boolean isOpen() {
        return A.areEqual(this.a.getCurrentInputSession$ui_text_release(), this);
    }

    public final boolean notifyFocusedRect(l l0) {
        boolean z = this.isOpen();
        if(z) {
            this.b.notifyFocusedRect(l0);
        }
        return z;
    }

    public final boolean showSoftwareKeyboard() {
        boolean z = this.isOpen();
        if(z) {
            this.b.showSoftwareKeyboard();
        }
        return z;
    }

    public final boolean updateState(Y y0, Y y1) {
        boolean z = this.isOpen();
        if(z) {
            this.b.updateState(y0, y1);
        }
        return z;
    }

    public final boolean updateTextLayoutResult(Y y0, M m0, androidx.compose.ui.text.a0 a00, U7.l l0, l l1, l l2) {
        boolean z = this.isOpen();
        if(z) {
            this.b.updateTextLayoutResult(y0, m0, a00, l0, l1, l2);
        }
        return z;
    }
}

