package androidx.compose.foundation.text.selection;

import I3.e;
import U7.a;
import U7.l;
import U7.p;
import U7.r;
import U7.t;
import androidx.collection.C;
import androidx.collection.D;
import androidx.collection.U;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.S1;
import androidx.compose.runtime.saveable.i;
import androidx.compose.runtime.saveable.k;
import androidx.compose.ui.layout.N;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.collections.m0;
import kotlin.jvm.internal.s;

public final class SelectionRegistrarImpl implements I {
    public static final int $stable;
    public static final J Companion;
    public boolean a;
    public final ArrayList b;
    public final U c;
    public final AtomicLong d;
    public l e;
    public r f;
    public p g;
    public t h;
    public a i;
    public l j;
    public l k;
    public final D0 l;
    public static final i m;

    static {
        SelectionRegistrarImpl.Companion = new J(null);
        SelectionRegistrarImpl.$stable = 8;
        SelectionRegistrarImpl.m = k.Saver(SelectionRegistrarImpl.Companion.Saver.1.INSTANCE, SelectionRegistrarImpl.Companion.Saver.2.INSTANCE);
    }

    public SelectionRegistrarImpl() {
        this(1L);
    }

    public SelectionRegistrarImpl(long v) {
        super();
        this.b = new ArrayList();
        this.c = D.mutableLongObjectMapOf();
        this.d = new AtomicLong(v);
        this.l = S1.mutableStateOf$default(D.emptyLongObjectMap(), null, 2, null);
    }

    public SelectionRegistrarImpl(long v, s s0) {
        this(v);
    }

    public static final AtomicLong access$getIncrementId$p(SelectionRegistrarImpl selectionRegistrarImpl0) {
        return selectionRegistrarImpl0.d;
    }

    public static final i access$getSaver$cp() {
        return SelectionRegistrarImpl.m;
    }

    public final l getAfterSelectableUnsubscribe$foundation_release() {
        return this.k;
    }

    public final l getOnPositionChangeCallback$foundation_release() {
        return this.e;
    }

    public final l getOnSelectableChangeCallback$foundation_release() {
        return this.j;
    }

    public final t getOnSelectionUpdateCallback$foundation_release() {
        return this.h;
    }

    public final a getOnSelectionUpdateEndCallback$foundation_release() {
        return this.i;
    }

    public final p getOnSelectionUpdateSelectAll$foundation_release() {
        return this.g;
    }

    public final r getOnSelectionUpdateStartCallback$foundation_release() {
        return this.f;
    }

    public final C getSelectableMap$foundation_release() {
        return this.c;
    }

    public final List getSelectables$foundation_release() {
        return this.b;
    }

    public final boolean getSorted$foundation_release() {
        return this.a;
    }

    @Override  // androidx.compose.foundation.text.selection.I
    public C getSubselections() {
        return (C)this.l.getValue();
    }

    @Override  // androidx.compose.foundation.text.selection.I
    public long nextSelectableId() {
        AtomicLong atomicLong0 = this.d;
        long v;
        for(v = atomicLong0.getAndIncrement(); v == 0L; v = atomicLong0.getAndIncrement()) {
        }
        return v;
    }

    @Override  // androidx.compose.foundation.text.selection.I
    public void notifyPositionChange(long v) {
        this.a = false;
        l l0 = this.e;
        if(l0 != null) {
            l0.invoke(v);
        }
    }

    @Override  // androidx.compose.foundation.text.selection.I
    public void notifySelectableChange(long v) {
        l l0 = this.j;
        if(l0 != null) {
            l0.invoke(v);
        }
    }

    @Override  // androidx.compose.foundation.text.selection.I
    public boolean notifySelectionUpdate-njBpvok(N n0, long v, long v1, boolean z, androidx.compose.foundation.text.selection.t t0, boolean z1) {
        return this.h == null ? true : ((Boolean)this.h.invoke(Boolean.valueOf(z1), n0, O.i.box-impl(v), O.i.box-impl(v1), Boolean.valueOf(z), t0)).booleanValue();
    }

    @Override  // androidx.compose.foundation.text.selection.I
    public void notifySelectionUpdateEnd() {
        a a0 = this.i;
        if(a0 != null) {
            a0.invoke();
        }
    }

    @Override  // androidx.compose.foundation.text.selection.I
    public void notifySelectionUpdateSelectAll(long v, boolean z) {
        p p0 = this.g;
        if(p0 != null) {
            p0.invoke(Boolean.valueOf(z), v);
        }
    }

    @Override  // androidx.compose.foundation.text.selection.I
    public void notifySelectionUpdateStart-ubNVwUQ(N n0, long v, androidx.compose.foundation.text.selection.t t0, boolean z) {
        r r0 = this.f;
        if(r0 != null) {
            r0.invoke(Boolean.valueOf(z), n0, O.i.box-impl(v), t0);
        }
    }

    public final void setAfterSelectableUnsubscribe$foundation_release(l l0) {
        this.k = l0;
    }

    public final void setOnPositionChangeCallback$foundation_release(l l0) {
        this.e = l0;
    }

    public final void setOnSelectableChangeCallback$foundation_release(l l0) {
        this.j = l0;
    }

    public final void setOnSelectionUpdateCallback$foundation_release(t t0) {
        this.h = t0;
    }

    public final void setOnSelectionUpdateEndCallback$foundation_release(a a0) {
        this.i = a0;
    }

    public final void setOnSelectionUpdateSelectAll$foundation_release(p p0) {
        this.g = p0;
    }

    public final void setOnSelectionUpdateStartCallback$foundation_release(r r0) {
        this.f = r0;
    }

    public final void setSorted$foundation_release(boolean z) {
        this.a = z;
    }

    public void setSubselections(C c0) {
        this.l.setValue(c0);
    }

    public final List sort(N n0) {
        if(!this.a) {
            e e0 = new e(new p() {
                final N $containerLayoutCoordinates;

                {
                    this.$containerLayoutCoordinates = n0;
                    super(2);
                }

                public final Integer invoke(androidx.compose.foundation.text.selection.l l0, androidx.compose.foundation.text.selection.l l1) {
                    N n0 = ((androidx.compose.foundation.text.selection.i)l0).getLayoutCoordinates();
                    N n1 = ((androidx.compose.foundation.text.selection.i)l1).getLayoutCoordinates();
                    long v = n0 == null ? O.i.Companion.getZero-F1C5BW0() : this.$containerLayoutCoordinates.localPositionOf-R5De75A(n0, O.i.Companion.getZero-F1C5BW0());
                    long v1 = n1 == null ? O.i.Companion.getZero-F1C5BW0() : this.$containerLayoutCoordinates.localPositionOf-R5De75A(n1, O.i.Companion.getZero-F1C5BW0());
                    return O.i.getY-impl(v) == O.i.getY-impl(v1) ? M7.e.compareValues(O.i.getX-impl(v), O.i.getX-impl(v1)) : M7.e.compareValues(O.i.getY-impl(v), O.i.getY-impl(v1));
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    return this.invoke(((androidx.compose.foundation.text.selection.l)object0), ((androidx.compose.foundation.text.selection.l)object1));
                }
            }, 3);
            m0.sortWith(this.b, e0);
            this.a = true;
        }
        return this.getSelectables$foundation_release();
    }

    @Override  // androidx.compose.foundation.text.selection.I
    public androidx.compose.foundation.text.selection.l subscribe(androidx.compose.foundation.text.selection.l l0) {
        if(((androidx.compose.foundation.text.selection.i)l0).getSelectableId() == 0L) {
            throw new IllegalArgumentException(("The selectable contains an invalid id: " + ((androidx.compose.foundation.text.selection.i)l0).getSelectableId()).toString());
        }
        U u0 = this.c;
        if(u0.containsKey(((androidx.compose.foundation.text.selection.i)l0).getSelectableId())) {
            throw new IllegalArgumentException(("Another selectable with the id: " + ((androidx.compose.foundation.text.selection.i)l0) + ".selectableId has already subscribed.").toString());
        }
        u0.set(((androidx.compose.foundation.text.selection.i)l0).getSelectableId(), ((androidx.compose.foundation.text.selection.i)l0));
        this.b.add(((androidx.compose.foundation.text.selection.i)l0));
        this.a = false;
        return (androidx.compose.foundation.text.selection.i)l0;
    }

    @Override  // androidx.compose.foundation.text.selection.I
    public void unsubscribe(androidx.compose.foundation.text.selection.l l0) {
        U u0 = this.c;
        if(!u0.containsKey(((androidx.compose.foundation.text.selection.i)l0).getSelectableId())) {
            return;
        }
        this.b.remove(((androidx.compose.foundation.text.selection.i)l0));
        u0.remove(((androidx.compose.foundation.text.selection.i)l0).getSelectableId());
        l l1 = this.k;
        if(l1 != null) {
            l1.invoke(((androidx.compose.foundation.text.selection.i)l0).getSelectableId());
        }
    }
}

