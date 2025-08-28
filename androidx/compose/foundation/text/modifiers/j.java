package androidx.compose.foundation.text.modifiers;

import O.i;
import U7.a;
import androidx.compose.foundation.text.P;
import androidx.compose.foundation.text.selection.I;
import androidx.compose.foundation.text.selection.K;
import androidx.compose.foundation.text.selection.SelectionRegistrarImpl;
import androidx.compose.foundation.text.selection.t;
import androidx.compose.ui.layout.N;

public final class j implements P {
    public long a;
    public long b;
    public final a c;
    public final I d;
    public final long e;

    public j(I i0, long v, a a0) {
        super();
        this.c = a0;
        this.d = i0;
        this.e = v;
        this.a = i.Companion.getZero-F1C5BW0();
        this.b = i.Companion.getZero-F1C5BW0();
    }

    public final long getDragTotalDistance() {
        return this.b;
    }

    public final long getLastPosition() {
        return this.a;
    }

    @Override  // androidx.compose.foundation.text.P
    public void onCancel() {
        I i0 = this.d;
        if(K.hasSelection(i0, this.e)) {
            ((SelectionRegistrarImpl)i0).notifySelectionUpdateEnd();
        }
    }

    @Override  // androidx.compose.foundation.text.P
    public void onDown-k-4lQ0M(long v) {
    }

    @Override  // androidx.compose.foundation.text.P
    public void onDrag-k-4lQ0M(long v) {
        Object object0 = this.c.invoke();
        if(((N)object0) == null || !((N)object0).isAttached()) {
            return;
        }
        I i0 = this.d;
        if(!K.hasSelection(i0, this.e)) {
            return;
        }
        long v1 = i.plus-MK-Hz9U(this.b, v);
        this.b = v1;
        long v2 = i.plus-MK-Hz9U(this.a, v1);
        if(((SelectionRegistrarImpl)i0).notifySelectionUpdate-njBpvok(((N)object0), v2, this.a, false, t.Companion.getWord(), true)) {
            this.a = v2;
            this.b = i.Companion.getZero-F1C5BW0();
        }
    }

    @Override  // androidx.compose.foundation.text.P
    public void onStart-k-4lQ0M(long v) {
        Object object0 = this.c.invoke();
        I i0 = this.d;
        if(((N)object0) != null) {
            if(!((N)object0).isAttached()) {
                return;
            }
            ((SelectionRegistrarImpl)i0).notifySelectionUpdateStart-ubNVwUQ(((N)object0), v, t.Companion.getWord(), true);
            this.a = v;
        }
        if(!K.hasSelection(i0, this.e)) {
            return;
        }
        this.b = i.Companion.getZero-F1C5BW0();
    }

    @Override  // androidx.compose.foundation.text.P
    public void onStop() {
        I i0 = this.d;
        if(K.hasSelection(i0, this.e)) {
            ((SelectionRegistrarImpl)i0).notifySelectionUpdateEnd();
        }
    }

    @Override  // androidx.compose.foundation.text.P
    public void onUp() {
    }

    public final void setDragTotalDistance(long v) {
        this.b = v;
    }

    public final void setLastPosition(long v) {
        this.a = v;
    }
}

