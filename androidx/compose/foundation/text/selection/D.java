package androidx.compose.foundation.text.selection;

import androidx.compose.ui.input.pointer.m;
import androidx.compose.ui.input.pointer.y;
import androidx.compose.ui.platform.F1;

public final class d {
    public final F1 a;
    public int b;
    public y c;

    public d(F1 f10) {
        super();
        this.a = f10;
    }

    public final int getClicks() {
        return this.b;
    }

    public final y getPrevClick() {
        return this.c;
    }

    public final boolean positionIsTolerable(y y0, y y1) {
        return SelectionGesturesKt.a(this.a, y0, y1);
    }

    public final void setClicks(int v) {
        this.b = v;
    }

    public final void setPrevClick(y y0) {
        this.c = y0;
    }

    public final boolean timeIsTolerable(y y0, y y1) {
        return y1.getUptimeMillis() - y0.getUptimeMillis() < this.a.getDoubleTapTimeoutMillis();
    }

    public final void update(m m0) {
        y y0 = this.c;
        y y1 = (y)m0.getChanges().get(0);
        if(y0 == null || !this.timeIsTolerable(y0, y1) || !this.positionIsTolerable(y0, y1)) {
            this.b = 1;
        }
        else {
            ++this.b;
        }
        this.c = y1;
    }
}

