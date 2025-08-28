package androidx.compose.ui.text.input;

import B.e;

public final class h implements i {
    public static final int $stable;
    public final int a;
    public final int b;

    public h(int v, int v1) {
        super();
        this.a = v;
        this.b = v1;
        if(v < 0 || v1 < 0) {
            throw new IllegalArgumentException(("Expected lengthBeforeCursor and lengthAfterCursor to be non-negative, were " + v + " and " + v1 + " respectively.").toString());
        }
    }

    @Override  // androidx.compose.ui.text.input.i
    public void applyTo(m m0) {
        int v = 0;
        int v1 = 0;
        int v2 = 0;
        while(v1 < this.a) {
            if(m0.getSelectionStart$ui_text_release() > v2 + 1) {
                v2 = j.access$isSurrogatePair(m0.get$ui_text_release(m0.getSelectionStart$ui_text_release() - (v2 + 1) - 1), m0.get$ui_text_release(m0.getSelectionStart$ui_text_release() - (v2 + 1))) ? v2 + 2 : v2 + 1;
                ++v1;
            }
            else {
                v2 = m0.getSelectionStart$ui_text_release();
                if(true) {
                    break;
                }
            }
        }
        int v3 = 0;
        while(v < this.b) {
            if(m0.getSelectionEnd$ui_text_release() + (v3 + 1) < m0.getLength$ui_text_release()) {
                v3 = j.access$isSurrogatePair(m0.get$ui_text_release(m0.getSelectionEnd$ui_text_release() + (v3 + 1) - 1), m0.get$ui_text_release(m0.getSelectionEnd$ui_text_release() + (v3 + 1))) ? v3 + 2 : v3 + 1;
                ++v;
            }
            else {
                v3 = m0.getLength$ui_text_release() - m0.getSelectionEnd$ui_text_release();
                if(true) {
                    break;
                }
            }
        }
        m0.delete$ui_text_release(m0.getSelectionEnd$ui_text_release(), m0.getSelectionEnd$ui_text_release() + v3);
        m0.delete$ui_text_release(m0.getSelectionStart$ui_text_release() - v2, m0.getSelectionStart$ui_text_release());
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof h)) {
            return false;
        }
        return this.a == ((h)object0).a ? this.b == ((h)object0).b : false;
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
        StringBuilder stringBuilder0 = new StringBuilder("DeleteSurroundingTextInCodePointsCommand(lengthBeforeCursor=");
        stringBuilder0.append(this.a);
        stringBuilder0.append(", lengthAfterCursor=");
        return e.r(stringBuilder0, this.b, ')');
    }
}

