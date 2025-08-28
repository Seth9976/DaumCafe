package androidx.compose.foundation.text.selection;

import B.e;
import androidx.compose.ui.text.a0;

public final class m {
    public static final int $stable;
    public final long a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final a0 f;

    static {
        m.$stable = a0.$stable;
    }

    public m(long v, int v1, int v2, int v3, int v4, a0 a00) {
        super();
        this.a = v;
        this.b = v1;
        this.c = v2;
        this.d = v3;
        this.e = v4;
        this.f = a00;
    }

    public final n anchorForOffset(int v) {
        return new n(SelectionLayoutKt.a(this.f, v), v, this.a);
    }

    public final String getInputText() {
        return this.f.getLayoutInput().getText().getText();
    }

    public final CrossStatus getRawCrossStatus() {
        int v = this.c;
        int v1 = this.d;
        if(v < v1) {
            return CrossStatus.NOT_CROSSED;
        }
        return v <= v1 ? CrossStatus.COLLAPSED : CrossStatus.CROSSED;
    }

    public final int getRawEndHandleOffset() {
        return this.d;
    }

    public final int getRawPreviousHandleOffset() {
        return this.e;
    }

    public final int getRawStartHandleOffset() {
        return this.c;
    }

    public final long getSelectableId() {
        return this.a;
    }

    public final int getSlot() {
        return this.b;
    }

    public final a0 getTextLayoutResult() {
        return this.f;
    }

    public final int getTextLength() {
        return this.getInputText().length();
    }

    public final o makeSingleLayoutSelection(int v, int v1) {
        n n0 = this.anchorForOffset(v);
        n n1 = this.anchorForOffset(v1);
        return v <= v1 ? new o(n0, n1, false) : new o(n0, n1, true);
    }

    public final boolean shouldRecomputeSelection(m m0) {
        return this.a != m0.a || this.c != m0.c || this.d != m0.d;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("SelectionInfo(id=");
        stringBuilder0.append(this.a);
        stringBuilder0.append(", range=(");
        stringBuilder0.append(this.c);
        stringBuilder0.append('-');
        stringBuilder0.append(SelectionLayoutKt.a(this.f, this.c));
        stringBuilder0.append(',');
        stringBuilder0.append(this.d);
        stringBuilder0.append('-');
        stringBuilder0.append(SelectionLayoutKt.a(this.f, this.d));
        stringBuilder0.append("), prevOffset=");
        return e.r(stringBuilder0, this.e, ')');
    }
}

