package androidx.compose.foundation.text;

import androidx.compose.ui.text.input.Y;
import kotlin.jvm.internal.s;

public final class o0 {
    public o0 a;
    public Y b;

    public o0(o0 o00, Y y0) {
        super();
        this.a = o00;
        this.b = y0;
    }

    public o0(o0 o00, Y y0, int v, s s0) {
        if((v & 1) != 0) {
            o00 = null;
        }
        this(o00, y0);
    }

    public final o0 getNext() {
        return this.a;
    }

    public final Y getValue() {
        return this.b;
    }

    public final void setNext(o0 o00) {
        this.a = o00;
    }

    public final void setValue(Y y0) {
        this.b = y0;
    }
}

