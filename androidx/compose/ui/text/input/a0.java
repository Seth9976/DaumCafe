package androidx.compose.ui.text.input;

import U7.l;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.f;

public final class a0 {
    public static final int $stable = 8;
    public final S a;
    public final AtomicReference b;

    public a0(S s0) {
        super();
        this.a = s0;
        this.b = new AtomicReference(null);
    }

    public final h0 getCurrentInputSession$ui_text_release() {
        return (h0)this.b.get();
    }

    @f
    public final void hideSoftwareKeyboard() {
        this.a.hideSoftwareKeyboard();
    }

    @f
    public final void showSoftwareKeyboard() {
        if(this.getCurrentInputSession$ui_text_release() != null) {
            this.a.showSoftwareKeyboard();
        }
    }

    public h0 startInput(Y y0, v v0, l l0, l l1) {
        this.a.startInput(y0, v0, l0, l1);
        h0 h00 = new h0(this, this.a);
        this.b.set(h00);
        return h00;
    }

    public final void startInput() {
        this.a.startInput();
        h0 h00 = new h0(this, this.a);
        this.b.set(h00);
    }

    public final void stopInput() {
        this.a.stopInput();
    }

    public void stopInput(h0 h00) {
        AtomicReference atomicReference0 = this.b;
        do {
            if(atomicReference0.compareAndSet(h00, null)) {
                this.a.stopInput();
                return;
            }
        }
        while(atomicReference0.get() == h00);
    }
}

