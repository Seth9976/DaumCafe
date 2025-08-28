package androidx.compose.runtime.changelist;

import U7.l;
import U7.p;
import androidx.compose.runtime.N;
import androidx.compose.runtime.Z1;
import androidx.compose.runtime.d;
import androidx.compose.runtime.k0;
import androidx.compose.runtime.p1;
import androidx.compose.runtime.s;
import androidx.compose.runtime.t;
import androidx.compose.runtime.u;
import androidx.compose.runtime.v;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.w1;
import androidx.compose.runtime.x0;
import androidx.compose.runtime.x1;
import java.util.List;

public final class c {
    public static final int $stable;
    public static final b Companion;
    public final s a;
    public a b;
    public boolean c;
    public final k0 d;
    public boolean e;
    public int f;
    public int g;
    public final Z1 h;
    public int i;
    public int j;
    public int k;
    public int l;

    static {
        c.Companion = new b(null);
        c.$stable = 8;
    }

    public c(s s0, a a0) {
        super();
        this.a = s0;
        this.b = a0;
        this.d = new k0();
        this.e = true;
        this.h = new Z1();
        this.i = -1;
        this.j = -1;
        this.k = -1;
    }

    public final void a() {
        int v = this.g;
        if(v > 0) {
            this.b.pushUps(v);
            this.g = 0;
        }
        Z1 z10 = this.h;
        if(z10.isNotEmpty()) {
            this.b.pushDowns(z10.toArray());
            z10.clear();
        }
    }

    public final void appendValue(d d0, Object object0) {
        this.b.pushAppendValue(d0, object0);
    }

    public final void b() {
        int v = this.l;
        if(v > 0) {
            int v1 = this.i;
            if(v1 >= 0) {
                this.a();
                this.b.pushRemoveNode(v1, v);
                this.i = -1;
            }
            else {
                int v2 = this.k;
                int v3 = this.j;
                this.a();
                this.b.pushMoveNode(v2, v3, v);
                this.j = -1;
                this.k = -1;
            }
            this.l = 0;
        }
    }

    public final void c(boolean z) {
        int v = z ? this.a.getReader$runtime_release().getParent() : this.a.getReader$runtime_release().getCurrentGroup();
        int v1 = v - this.f;
        if(v1 < 0) {
            t.composeImmediateRuntimeError("Tried to seek backward");
        }
        if(v1 > 0) {
            this.b.pushAdvanceSlotsBy(v1);
            this.f = v;
        }
    }

    public final void copyNodesToNewAnchorLocation(List list0, androidx.compose.runtime.internal.d d0) {
        this.b.pushCopyNodesToNewAnchorLocation(list0, d0);
    }

    public final void copySlotTableToAnchorLocation(w0 w00, v v0, x0 x00, x0 x01) {
        this.b.pushCopySlotTableToAnchorLocation(w00, v0, x00, x01);
    }

    public final void deactivateCurrentGroup() {
        this.c(false);
        this.b.pushDeactivateCurrentGroup();
    }

    public final void determineMovableContentNodeIndex(androidx.compose.runtime.internal.d d0, d d1) {
        this.a();
        this.b.pushDetermineMovableContentNodeIndex(d0, d1);
    }

    public final void endCompositionScope(l l0, u u0) {
        this.b.pushEndCompositionScope(l0, u0);
    }

    public final void endCurrentGroup() {
        int v = this.a.getReader$runtime_release().getParent();
        k0 k00 = this.d;
        if(k00.peekOr(-1) > v) {
            t.composeImmediateRuntimeError("Missed recording an endGroup");
        }
        if(k00.peekOr(-1) == v) {
            this.c(false);
            k00.pop();
            this.b.pushEndCurrentGroup();
        }
    }

    public final void endMovableContentPlacement() {
        this.b.pushEndMovableContentPlacement();
        this.f = 0;
    }

    public final void endNodeMovement() {
        this.b();
    }

    public final void endNodeMovementAndDeleteNode(int v, int v1) {
        this.endNodeMovement();
        this.a();
        int v2 = this.a.getReader$runtime_release().isNode(v1) ? 1 : this.a.getReader$runtime_release().nodeCount(v1);
        if(v2 > 0) {
            this.removeNode(v, v2);
        }
    }

    public final void endRoot() {
        if(this.c) {
            this.c(false);
            this.c(false);
            this.b.pushEndCurrentGroup();
            this.c = false;
        }
    }

    public final void finalizeComposition() {
        this.a();
        if(!this.d.isEmpty()) {
            t.composeImmediateRuntimeError("Missed recording an endGroup()");
        }
    }

    public final a getChangeList() {
        return this.b;
    }

    public final boolean getImplicitRootStart() {
        return this.e;
    }

    public final boolean getPastParent() {
        return this.a.getReader$runtime_release().getParent() - this.f < 0;
    }

    public final void includeOperationsIn(a a0, androidx.compose.runtime.internal.d d0) {
        this.b.pushExecuteOperationsIn(a0, d0);
    }

    public static void includeOperationsIn$default(c c0, a a0, androidx.compose.runtime.internal.d d0, int v, Object object0) {
        if((v & 2) != 0) {
            d0 = null;
        }
        c0.includeOperationsIn(a0, d0);
    }

    public final void insertSlots(d d0, x1 x10) {
        this.a();
        this.c(false);
        this.recordSlotEditing();
        this.b();
        this.b.pushInsertSlots(d0, x10);
    }

    public final void insertSlots(d d0, x1 x10, androidx.compose.runtime.changelist.d d1) {
        this.a();
        this.c(false);
        this.recordSlotEditing();
        this.b();
        this.b.pushInsertSlots(d0, x10, d1);
    }

    public final void moveCurrentGroup(int v) {
        this.c(false);
        this.recordSlotEditing();
        this.b.pushMoveCurrentGroup(v);
    }

    public final void moveDown(Object object0) {
        this.b();
        this.h.push(object0);
    }

    public final void moveNode(int v, int v1, int v2) {
        if(v2 > 0) {
            int v3 = this.l;
            if(v3 > 0 && this.j == v - v3 && this.k == v1 - v3) {
                this.l = v3 + v2;
                return;
            }
            this.b();
            this.j = v;
            this.k = v1;
            this.l = v2;
        }
    }

    public final void moveReaderRelativeTo(int v) {
        this.f = v - this.a.getReader$runtime_release().getCurrentGroup() + this.f;
    }

    public final void moveReaderToAbsolute(int v) {
        this.f = v;
    }

    public final void moveUp() {
        this.b();
        Z1 z10 = this.h;
        if(z10.isNotEmpty()) {
            z10.pop();
            return;
        }
        ++this.g;
    }

    public final void recordSlotEditing() {
        s s0 = this.a;
        if(s0.getReader$runtime_release().getSize() > 0) {
            w1 w10 = s0.getReader$runtime_release();
            int v = w10.getParent();
            k0 k00 = this.d;
            if(k00.peekOr(-2) != v) {
                if(!this.c && this.e) {
                    this.c(false);
                    this.b.pushEnsureRootStarted();
                    this.c = true;
                }
                if(v > 0) {
                    d d0 = w10.anchor(v);
                    k00.push(v);
                    this.c(false);
                    this.b.pushEnsureGroupStarted(d0);
                    this.c = true;
                }
            }
        }
    }

    public final void releaseMovableContent() {
        this.a();
        if(this.c) {
            this.skipToEndOfCurrentGroup();
            this.endRoot();
        }
    }

    public final void releaseMovableGroupAtCurrent(N n0, v v0, x0 x00) {
        this.b.pushReleaseMovableGroupAtCurrent(n0, v0, x00);
    }

    public final void remember(p1 p10) {
        this.b.pushRemember(p10);
    }

    public final void removeCurrentGroup() {
        this.c(false);
        this.recordSlotEditing();
        this.b.pushRemoveCurrentGroup();
        this.f = this.a.getReader$runtime_release().getGroupSize() + this.f;
    }

    public final void removeNode(int v, int v1) {
        if(v1 > 0) {
            if(v < 0) {
                t.composeImmediateRuntimeError(("Invalid remove index " + v));
            }
            if(this.i == v) {
                this.l += v1;
                return;
            }
            this.b();
            this.i = v;
            this.l = v1;
        }
    }

    public final void resetSlots() {
        this.b.pushResetSlots();
    }

    public final void resetTransientState() {
        this.c = false;
        this.d.clear();
        this.f = 0;
    }

    public final void setChangeList(a a0) {
        this.b = a0;
    }

    public final void setImplicitRootStart(boolean z) {
        this.e = z;
    }

    public final void sideEffect(U7.a a0) {
        this.b.pushSideEffect(a0);
    }

    public final void skipToEndOfCurrentGroup() {
        this.b.pushSkipToEndOfCurrentGroup();
    }

    public final void trimValues(int v) {
        if(v > 0) {
            this.c(false);
            this.recordSlotEditing();
            this.b.pushTrimValues(v);
        }
    }

    public final void updateAnchoredValue(Object object0, d d0, int v) {
        this.b.pushUpdateAnchoredValue(object0, d0, v);
    }

    public final void updateAuxData(Object object0) {
        this.c(false);
        this.b.pushUpdateAuxData(object0);
    }

    public final void updateNode(Object object0, p p0) {
        this.a();
        this.b.pushUpdateNode(object0, p0);
    }

    public final void updateValue(Object object0, int v) {
        this.c(true);
        this.b.pushUpdateValue(object0, v);
    }

    public final void useNode(Object object0) {
        this.a();
        this.b.pushUseNode(object0);
    }

    public final void withChangeList(a a0, U7.a a1) {
        a a2;
        try {
            a2 = this.getChangeList();
            this.setChangeList(a0);
            a1.invoke();
        }
        catch(Throwable throwable0) {
            this.setChangeList(a2);
            throw throwable0;
        }
        this.setChangeList(a2);
    }

    public final void withoutImplicitRootStart(U7.a a0) {
        boolean z;
        try {
            z = this.getImplicitRootStart();
            this.setImplicitRootStart(false);
            a0.invoke();
        }
        catch(Throwable throwable0) {
            this.setImplicitRootStart(z);
            throw throwable0;
        }
        this.setImplicitRootStart(z);
    }
}

