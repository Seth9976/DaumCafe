package androidx.compose.foundation.text.selection;

import U7.a;
import Z7.B;
import androidx.compose.ui.layout.N;
import androidx.compose.ui.text.a0;
import androidx.compose.ui.text.h0;
import androidx.compose.ui.text.i0;
import g0.A;

public final class i implements l {
    public static final int $stable = 8;
    public final long a;
    public final a b;
    public final a c;
    public a0 d;
    public int e;

    public i(long v, a a0, a a1) {
        super();
        this.a = v;
        this.b = a0;
        this.c = a1;
        this.e = -1;
    }

    public final int a(a0 a00) {
        int v1;
        __monitor_enter(this);
        try {
            if(this.d != a00) {
                if(!a00.getDidOverflowHeight() || a00.getMultiParagraph().getDidExceedMaxLines()) {
                    v1 = a00.getLineCount() - 1;
                }
                else {
                    int v;
                    for(v = B.coerceAtMost(a00.getLineForVerticalPosition(((float)A.getHeight-impl(a00.getSize-YbymL2g()))), a00.getLineCount() - 1); v >= 0 && a00.getLineTop(v) >= ((float)A.getHeight-impl(a00.getSize-YbymL2g())); --v) {
                    }
                    v1 = B.coerceAtLeast(v, 0);
                }
                this.e = a00.getLineEnd(v1, true);
                this.d = a00;
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        return this.e;
    }

    @Override  // androidx.compose.foundation.text.selection.l
    public void appendSelectableInfoToBuilder(androidx.compose.foundation.text.selection.B b0) {
        N n0 = this.getLayoutCoordinates();
        if(n0 == null) {
            return;
        }
        Object object0 = this.c.invoke();
        if(((a0)object0) == null) {
            return;
        }
        long v = b0.getContainerCoordinates().localPositionOf-R5De75A(n0, O.i.Companion.getZero-F1C5BW0());
        j.appendSelectableInfo-Parwq6A(b0, ((a0)object0), O.i.minus-MK-Hz9U(b0.getCurrentPosition-F1C5BW0(), v), (O.j.isUnspecified-k-4lQ0M(b0.getPreviousHandlePosition-F1C5BW0()) ? O.i.Companion.getUnspecified-F1C5BW0() : O.i.minus-MK-Hz9U(b0.getPreviousHandlePosition-F1C5BW0(), v)), this.getSelectableId());
    }

    @Override  // androidx.compose.foundation.text.selection.l
    public O.l getBoundingBox(int v) {
        a0 a00 = (a0)this.c.invoke();
        if(a00 == null) {
            return O.l.Companion.getZero();
        }
        int v1 = a00.getLayoutInput().getText().length();
        return v1 >= 1 ? a00.getBoundingBox(B.coerceIn(v, 0, v1 - 1)) : O.l.Companion.getZero();
    }

    @Override  // androidx.compose.foundation.text.selection.l
    public float getCenterYForOffset(int v) {
        a0 a00 = (a0)this.c.invoke();
        if(a00 == null) {
            return -1.0f;
        }
        int v1 = a00.getLineForOffset(v);
        if(v1 >= a00.getLineCount()) {
            return -1.0f;
        }
        float f = a00.getLineTop(v1);
        return (a00.getLineBottom(v1) - f) / 2.0f + f;
    }

    @Override  // androidx.compose.foundation.text.selection.l
    public long getHandlePosition-dBAh8RU(o o0, boolean z) {
        if(z && o0.getStart().getSelectableId() != this.getSelectableId() || !z && o0.getEnd().getSelectableId() != this.getSelectableId()) {
            return O.i.Companion.getUnspecified-F1C5BW0();
        }
        if(this.getLayoutCoordinates() == null) {
            return O.i.Companion.getUnspecified-F1C5BW0();
        }
        a0 a00 = (a0)this.c.invoke();
        if(a00 == null) {
            return O.i.Companion.getUnspecified-F1C5BW0();
        }
        return z ? Y.getSelectionHandleCoordinates(a00, B.coerceIn(o0.getStart().getOffset(), 0, this.a(a00)), true, o0.getHandlesCrossed()) : Y.getSelectionHandleCoordinates(a00, B.coerceIn(o0.getEnd().getOffset(), 0, this.a(a00)), false, o0.getHandlesCrossed());
    }

    @Override  // androidx.compose.foundation.text.selection.l
    public int getLastVisibleOffset() {
        a0 a00 = (a0)this.c.invoke();
        return a00 == null ? 0 : this.a(a00);
    }

    @Override  // androidx.compose.foundation.text.selection.l
    public N getLayoutCoordinates() {
        N n0 = (N)this.b.invoke();
        return n0 == null || !n0.isAttached() ? null : n0;
    }

    @Override  // androidx.compose.foundation.text.selection.l
    public float getLineLeft(int v) {
        a0 a00 = (a0)this.c.invoke();
        if(a00 == null) {
            return -1.0f;
        }
        int v1 = a00.getLineForOffset(v);
        return v1 < a00.getLineCount() ? a00.getLineLeft(v1) : -1.0f;
    }

    @Override  // androidx.compose.foundation.text.selection.l
    public float getLineRight(int v) {
        a0 a00 = (a0)this.c.invoke();
        if(a00 == null) {
            return -1.0f;
        }
        int v1 = a00.getLineForOffset(v);
        return v1 < a00.getLineCount() ? a00.getLineRight(v1) : -1.0f;
    }

    @Override  // androidx.compose.foundation.text.selection.l
    public long getRangeOfLineContaining--jx7JFs(int v) {
        a0 a00 = (a0)this.c.invoke();
        if(a00 == null) {
            return h0.Companion.getZero-d9O1mEE();
        }
        int v1 = this.a(a00);
        if(v1 < 1) {
            return h0.Companion.getZero-d9O1mEE();
        }
        int v2 = a00.getLineForOffset(B.coerceIn(v, 0, v1 - 1));
        return i0.TextRange(a00.getLineStart(v2), a00.getLineEnd(v2, true));
    }

    @Override  // androidx.compose.foundation.text.selection.l
    public o getSelectAllSelection() {
        a0 a00 = (a0)this.c.invoke();
        if(a00 == null) {
            return null;
        }
        int v = a00.getLayoutInput().getText().length();
        return new o(new n(a00.getBidiRunDirection(0), 0, this.getSelectableId()), new n(a00.getBidiRunDirection(Math.max(v - 1, 0)), v, this.getSelectableId()), false);
    }

    @Override  // androidx.compose.foundation.text.selection.l
    public long getSelectableId() {
        return this.a;
    }

    @Override  // androidx.compose.foundation.text.selection.l
    public androidx.compose.ui.text.i getText() {
        a0 a00 = (a0)this.c.invoke();
        return a00 == null ? new androidx.compose.ui.text.i("", null, null, 6, null) : a00.getLayoutInput().getText();
    }
}

