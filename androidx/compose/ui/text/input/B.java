package androidx.compose.ui.text.input;

import B.e;
import Z7.B;
import kotlin.jvm.internal.A;

public final class b implements i {
    public static final int $stable;
    public final androidx.compose.ui.text.i a;
    public final int b;

    public b(androidx.compose.ui.text.i i0, int v) {
        super();
        this.a = i0;
        this.b = v;
    }

    public b(String s, int v) {
        this(new androidx.compose.ui.text.i(s, null, null, 6, null), v);
    }

    @Override  // androidx.compose.ui.text.input.i
    public void applyTo(m m0) {
        if(m0.hasComposition$ui_text_release()) {
            m0.replace$ui_text_release(m0.getCompositionStart$ui_text_release(), m0.getCompositionEnd$ui_text_release(), this.getText());
        }
        else {
            m0.replace$ui_text_release(m0.getSelectionStart$ui_text_release(), m0.getSelectionEnd$ui_text_release(), this.getText());
        }
        int v = m0.getCursor$ui_text_release();
        m0.setCursor$ui_text_release(B.coerceIn((this.b <= 0 ? v + this.b - this.getText().length() : v + this.b - 1), 0, m0.getLength$ui_text_release()));
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof b)) {
            return false;
        }
        return A.areEqual(this.getText(), ((b)object0).getText()) ? this.b == ((b)object0).b : false;
    }

    public final androidx.compose.ui.text.i getAnnotatedString() {
        return this.a;
    }

    public final int getNewCursorPosition() {
        return this.b;
    }

    public final String getText() {
        return this.a.getText();
    }

    @Override
    public int hashCode() {
        return this.getText().hashCode() * 0x1F + this.b;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("CommitTextCommand(text=\'");
        stringBuilder0.append(this.getText());
        stringBuilder0.append("\', newCursorPosition=");
        return e.r(stringBuilder0, this.b, ')');
    }
}

