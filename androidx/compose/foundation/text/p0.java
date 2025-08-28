package androidx.compose.foundation.text;

import androidx.compose.ui.text.input.Y;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class p0 {
    public static final int $stable = 8;
    public final int a;
    public o0 b;
    public o0 c;
    public int d;
    public Long e;
    public boolean f;

    public p0() {
        this(0, 1, null);
    }

    public p0(int v) {
        super();
        this.a = v;
    }

    public p0(int v, int v1, s s0) {
        if((v1 & 1) != 0) {
            v = 100000;
        }
        this(v);
    }

    public final void forceNextSnapshot() {
        this.f = true;
    }

    public final int getMaxStoredCharacters() {
        return this.a;
    }

    public final void makeSnapshot(Y y0) {
        o0 o04;
        String s1;
        this.f = false;
        if(A.areEqual(y0, (this.b == null ? null : this.b.getValue()))) {
            return;
        }
        String s = y0.getText();
        o0 o00 = this.b;
        if(o00 == null) {
            s1 = null;
        }
        else {
            Y y1 = o00.getValue();
            s1 = y1 == null ? null : y1.getText();
        }
        if(A.areEqual(s, s1)) {
            o0 o01 = this.b;
            if(o01 != null) {
                o01.setValue(y0);
            }
            return;
        }
        this.b = new o0(this.b, y0);
        this.c = null;
        int v = y0.getText().length() + this.d;
        this.d = v;
        if(v > this.a) {
            o0 o02 = this.b;
            if((o02 == null ? null : o02.getNext()) != null) {
                while(true) {
                    if(o02 == null) {
                        o04 = null;
                    }
                    else {
                        o0 o03 = o02.getNext();
                        if(o03 != null) {
                            o04 = o03.getNext();
                        }
                    }
                    if(o04 == null) {
                        break;
                    }
                    o02 = o02.getNext();
                }
                if(o02 != null) {
                    o02.setNext(null);
                }
            }
        }
    }

    public final Y redo() {
        o0 o00 = this.c;
        if(o00 != null) {
            this.c = o00.getNext();
            this.b = new o0(this.b, o00.getValue());
            this.d = o00.getValue().getText().length() + this.d;
            return o00.getValue();
        }
        return null;
    }

    public final void snapshotIfNeeded(Y y0, long v) {
        if(this.f || v > (this.e == null ? 0L : ((long)this.e)) + 5000L) {
            this.e = v;
            this.makeSnapshot(y0);
        }
    }

    public static void snapshotIfNeeded$default(p0 p00, Y y0, long v, int v1, Object object0) {
        if((v1 & 2) != 0) {
            v = r0.timeNowMillis();
        }
        p00.snapshotIfNeeded(y0, v);
    }

    public final Y undo() {
        o0 o00 = this.b;
        if(o00 != null) {
            o0 o01 = o00.getNext();
            if(o01 != null) {
                this.b = o01;
                this.d -= o00.getValue().getText().length();
                this.c = new o0(this.c, o00.getValue());
                return o01.getValue();
            }
        }
        return null;
    }
}

