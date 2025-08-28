package androidx.compose.foundation.text.modifiers;

import O.i;
import U7.a;
import androidx.compose.foundation.text.selection.I;
import androidx.compose.foundation.text.selection.K;
import androidx.compose.foundation.text.selection.SelectionRegistrarImpl;
import androidx.compose.foundation.text.selection.g;
import androidx.compose.foundation.text.selection.t;
import androidx.compose.ui.layout.N;

public final class k implements g {
    public long a;
    public final a b;
    public final I c;
    public final long d;

    public k(I i0, long v, a a0) {
        super();
        this.b = a0;
        this.c = i0;
        this.d = v;
        this.a = i.Companion.getZero-F1C5BW0();
    }

    public final long getLastPosition() {
        return this.a;
    }

    @Override  // androidx.compose.foundation.text.selection.g
    public boolean onDrag-3MmeM6k(long v, t t0) {
        Object object0 = this.b.invoke();
        if(((N)object0) != null) {
            if(!((N)object0).isAttached()) {
                return false;
            }
            I i0 = this.c;
            if(!K.hasSelection(i0, this.d)) {
                return false;
            }
            if(((SelectionRegistrarImpl)i0).notifySelectionUpdate-njBpvok(((N)object0), v, this.a, false, t0, false)) {
                this.a = v;
            }
        }
        return true;
    }

    @Override  // androidx.compose.foundation.text.selection.g
    public void onDragDone() {
        ((SelectionRegistrarImpl)this.c).notifySelectionUpdateEnd();
    }

    @Override  // androidx.compose.foundation.text.selection.g
    public boolean onExtend-k-4lQ0M(long v) {
        Object object0 = this.b.invoke();
        if(((N)object0) == null || !((N)object0).isAttached()) {
            return false;
        }
        long v1 = this.a;
        SelectionRegistrarImpl selectionRegistrarImpl0 = (SelectionRegistrarImpl)this.c;
        if(selectionRegistrarImpl0.notifySelectionUpdate-njBpvok(((N)object0), v, v1, false, t.Companion.getNone(), false)) {
            this.a = v;
        }
        return K.hasSelection(selectionRegistrarImpl0, this.d);
    }

    @Override  // androidx.compose.foundation.text.selection.g
    public boolean onExtendDrag-k-4lQ0M(long v) {
        Object object0 = this.b.invoke();
        if(((N)object0) != null) {
            if(!((N)object0).isAttached()) {
                return false;
            }
            I i0 = this.c;
            if(!K.hasSelection(i0, this.d)) {
                return false;
            }
            if(((SelectionRegistrarImpl)i0).notifySelectionUpdate-njBpvok(((N)object0), v, this.a, false, t.Companion.getNone(), false)) {
                this.a = v;
            }
        }
        return true;
    }

    @Override  // androidx.compose.foundation.text.selection.g
    public boolean onStart-3MmeM6k(long v, t t0) {
        Object object0 = this.b.invoke();
        if(((N)object0) == null || !((N)object0).isAttached()) {
            return false;
        }
        ((SelectionRegistrarImpl)this.c).notifySelectionUpdateStart-ubNVwUQ(((N)object0), v, t0, false);
        this.a = v;
        return K.hasSelection(((SelectionRegistrarImpl)this.c), this.d);
    }

    public final void setLastPosition(long v) {
        this.a = v;
    }
}

