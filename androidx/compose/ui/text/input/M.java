package androidx.compose.ui.text.input;

import androidx.compose.ui.text.h0;
import androidx.compose.ui.text.i0;
import androidx.compose.ui.text.i;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.widget.errorlayout.d;

public final class m {
    public static final int $stable = 0;
    public static final l Companion = null;
    public static final int NOWHERE = -1;
    public final O a;
    public int b;
    public int c;
    public int d;
    public int e;

    static {
        m.Companion = new l(null);
        m.$stable = 8;
    }

    public m(i i0, long v, s s0) {
        super();
        this.a = new O(i0.getText());
        this.b = h0.getMin-impl(v);
        this.c = h0.getMax-impl(v);
        this.d = -1;
        this.e = -1;
        int v1 = h0.getMin-impl(v);
        int v2 = h0.getMax-impl(v);
        if(v1 >= 0 && v1 <= i0.length()) {
            if(v2 >= 0 && v2 <= i0.length()) {
                if(v1 > v2) {
                    throw new IllegalArgumentException("Do not set reversed range: " + v1 + " > " + v2);
                }
                return;
            }
            StringBuilder stringBuilder0 = d.f(v2, "end (", ") offset is outside of text region ");
            stringBuilder0.append(i0.length());
            throw new IndexOutOfBoundsException(stringBuilder0.toString());
        }
        StringBuilder stringBuilder1 = d.f(v1, "start (", ") offset is outside of text region ");
        stringBuilder1.append(i0.length());
        throw new IndexOutOfBoundsException(stringBuilder1.toString());
    }

    public m(String s, long v, s s1) {
        this(new i(s, null, null, 6, null), v, null);
    }

    public final void a(int v) {
        if(v < 0) {
            throw new IllegalArgumentException(("Cannot set selectionEnd to a negative value: " + v).toString());
        }
        this.c = v;
    }

    public final void b(int v) {
        if(v < 0) {
            throw new IllegalArgumentException(("Cannot set selectionStart to a negative value: " + v).toString());
        }
        this.b = v;
    }

    public final void cancelComposition$ui_text_release() {
        this.replace$ui_text_release(this.d, this.e, "");
        this.d = -1;
        this.e = -1;
    }

    public final void commitComposition$ui_text_release() {
        this.d = -1;
        this.e = -1;
    }

    public final void delete$ui_text_release(int v, int v1) {
        long v2 = i0.TextRange(v, v1);
        this.a.replace(v, v1, "");
        long v3 = n.updateRangeAfterDelete-pWDy79M(i0.TextRange(this.b, this.c), v2);
        this.b(h0.getMin-impl(v3));
        this.a(h0.getMax-impl(v3));
        if(this.hasComposition$ui_text_release()) {
            long v4 = n.updateRangeAfterDelete-pWDy79M(i0.TextRange(this.d, this.e), v2);
            if(h0.getCollapsed-impl(v4)) {
                this.commitComposition$ui_text_release();
                return;
            }
            this.d = h0.getMin-impl(v4);
            this.e = h0.getMax-impl(v4);
        }
    }

    public final char get$ui_text_release(int v) {
        return this.a.get(v);
    }

    // 去混淆评级： 低(20)
    public final h0 getComposition-MzsxiRA$ui_text_release() {
        return this.hasComposition$ui_text_release() ? h0.box-impl(i0.TextRange(this.d, this.e)) : null;
    }

    public final int getCompositionEnd$ui_text_release() {
        return this.e;
    }

    public final int getCompositionStart$ui_text_release() {
        return this.d;
    }

    public final int getCursor$ui_text_release() {
        return this.b == this.c ? this.c : -1;
    }

    public final int getLength$ui_text_release() {
        return this.a.getLength();
    }

    public final long getSelection-d9O1mEE$ui_text_release() {
        return i0.TextRange(this.b, this.c);
    }

    public final int getSelectionEnd$ui_text_release() {
        return this.c;
    }

    public final int getSelectionStart$ui_text_release() {
        return this.b;
    }

    public final boolean hasComposition$ui_text_release() {
        return this.d != -1;
    }

    public final void replace$ui_text_release(int v, int v1, i i0) {
        this.replace$ui_text_release(v, v1, i0.getText());
    }

    public final void replace$ui_text_release(int v, int v1, String s) {
        O o0 = this.a;
        if(v >= 0 && v <= o0.getLength()) {
            if(v1 >= 0 && v1 <= o0.getLength()) {
                if(v > v1) {
                    throw new IllegalArgumentException("Do not set reversed range: " + v + " > " + v1);
                }
                o0.replace(v, v1, s);
                this.b(s.length() + v);
                this.a(s.length() + v);
                this.d = -1;
                this.e = -1;
                return;
            }
            StringBuilder stringBuilder0 = d.f(v1, "end (", ") offset is outside of text region ");
            stringBuilder0.append(o0.getLength());
            throw new IndexOutOfBoundsException(stringBuilder0.toString());
        }
        StringBuilder stringBuilder1 = d.f(v, "start (", ") offset is outside of text region ");
        stringBuilder1.append(o0.getLength());
        throw new IndexOutOfBoundsException(stringBuilder1.toString());
    }

    public final void setComposition$ui_text_release(int v, int v1) {
        O o0 = this.a;
        if(v >= 0 && v <= o0.getLength()) {
            if(v1 >= 0 && v1 <= o0.getLength()) {
                if(v >= v1) {
                    throw new IllegalArgumentException("Do not set reversed or empty range: " + v + " > " + v1);
                }
                this.d = v;
                this.e = v1;
                return;
            }
            StringBuilder stringBuilder0 = d.f(v1, "end (", ") offset is outside of text region ");
            stringBuilder0.append(o0.getLength());
            throw new IndexOutOfBoundsException(stringBuilder0.toString());
        }
        StringBuilder stringBuilder1 = d.f(v, "start (", ") offset is outside of text region ");
        stringBuilder1.append(o0.getLength());
        throw new IndexOutOfBoundsException(stringBuilder1.toString());
    }

    public final void setCursor$ui_text_release(int v) {
        this.setSelection$ui_text_release(v, v);
    }

    public final void setSelection$ui_text_release(int v, int v1) {
        O o0 = this.a;
        if(v >= 0 && v <= o0.getLength()) {
            if(v1 >= 0 && v1 <= o0.getLength()) {
                if(v > v1) {
                    throw new IllegalArgumentException("Do not set reversed range: " + v + " > " + v1);
                }
                this.b(v);
                this.a(v1);
                return;
            }
            StringBuilder stringBuilder0 = d.f(v1, "end (", ") offset is outside of text region ");
            stringBuilder0.append(o0.getLength());
            throw new IndexOutOfBoundsException(stringBuilder0.toString());
        }
        StringBuilder stringBuilder1 = d.f(v, "start (", ") offset is outside of text region ");
        stringBuilder1.append(o0.getLength());
        throw new IndexOutOfBoundsException(stringBuilder1.toString());
    }

    public final i toAnnotatedString$ui_text_release() {
        return new i(this.toString(), null, null, 6, null);
    }

    @Override
    public String toString() {
        return this.a.toString();
    }
}

