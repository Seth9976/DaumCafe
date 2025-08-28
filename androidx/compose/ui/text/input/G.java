package androidx.compose.ui.text.input;

import B.e;

public final class g implements i {
    public static final int $stable;
    public final int a;
    public final int b;

    public g(int v, int v1) {
        super();
        this.a = v;
        this.b = v1;
        if(v < 0 || v1 < 0) {
            throw new IllegalArgumentException(("Expected lengthBeforeCursor and lengthAfterCursor to be non-negative, were " + v + " and " + v1 + " respectively.").toString());
        }
    }

    @Override  // androidx.compose.ui.text.input.i
    public void applyTo(m m0) {
        int v = m0.getSelectionEnd$ui_text_release();
        int v1 = v + this.b;
        m0.delete$ui_text_release(m0.getSelectionEnd$ui_text_release(), Math.min((((v ^ v1) & (this.b ^ v1)) >= 0 ? v + this.b : m0.getLength$ui_text_release()), m0.getLength$ui_text_release()));
        int v2 = m0.getSelectionStart$ui_text_release();
        m0.delete$ui_text_release(Math.max(0, (((v2 ^ v2 - this.a) & (this.a ^ v2)) >= 0 ? v2 - this.a : 0)), m0.getSelectionStart$ui_text_release());
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof g)) {
            return false;
        }
        return this.a == ((g)object0).a ? this.b == ((g)object0).b : false;
    }

    public final int getLengthAfterCursor() {
        return this.b;
    }

    public final int getLengthBeforeCursor() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.a * 0x1F + this.b;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("DeleteSurroundingTextCommand(lengthBeforeCursor=");
        stringBuilder0.append(this.a);
        stringBuilder0.append(", lengthAfterCursor=");
        return e.r(stringBuilder0, this.b, ')');
    }
}

