package dev.chrisbanes.haze;

import U7.l;
import U7.p;
import androidx.compose.ui.node.r0;
import androidx.compose.ui.platform.N0;
import androidx.compose.ui.v;
import androidx.compose.ui.w;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000B\n\u0002\b\t\b\u0080\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\u0006\u0010\u0006\u001A\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000F\u0010\t\u001A\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001A\u00020\f2\u0006\u0010\u000B\u001A\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000EJ\u0013\u0010\u0010\u001A\u00020\f*\u00020\u000FH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001A\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001A\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J$\u0010\u0016\u001A\u00020\u00002\b\b\u0002\u0010\u0004\u001A\u00020\u00032\b\b\u0002\u0010\u0006\u001A\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001A\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001AJ\u0010\u0010\u001C\u001A\u00020\u001BHÖ\u0001¢\u0006\u0004\b\u001C\u0010\u001DJ\u001A\u0010!\u001A\u00020 2\b\u0010\u001F\u001A\u0004\u0018\u00010\u001EHÖ\u0003¢\u0006\u0004\b!\u0010\"R\u0017\u0010\u0004\u001A\u00020\u00038\u0006¢\u0006\f\n\u0004\b#\u0010$\u001A\u0004\b%\u0010\u0013R\u0017\u0010\u0006\u001A\u00020\u00058\u0006¢\u0006\f\n\u0004\b&\u0010\'\u001A\u0004\b(\u0010\u0015¨\u0006)"}, d2 = {"Ldev/chrisbanes/haze/HazeNodeElement;", "Landroidx/compose/ui/node/r0;", "Ldev/chrisbanes/haze/g;", "Ldev/chrisbanes/haze/h;", "state", "Ldev/chrisbanes/haze/j;", "style", "<init>", "(Ldev/chrisbanes/haze/h;Ldev/chrisbanes/haze/j;)V", "create", "()Ldev/chrisbanes/haze/g;", "node", "Lkotlin/L;", "update", "(Ldev/chrisbanes/haze/g;)V", "Landroidx/compose/ui/platform/N0;", "inspectableProperties", "(Landroidx/compose/ui/platform/N0;)V", "component1", "()Ldev/chrisbanes/haze/h;", "component2", "()Ldev/chrisbanes/haze/j;", "copy", "(Ldev/chrisbanes/haze/h;Ldev/chrisbanes/haze/j;)Ldev/chrisbanes/haze/HazeNodeElement;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "c", "Ldev/chrisbanes/haze/h;", "getState", "d", "Ldev/chrisbanes/haze/j;", "getStyle", "haze_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class HazeNodeElement extends r0 {
    public static final int $stable;
    public final h c;
    public final j d;

    public HazeNodeElement(h h0, j j0) {
        A.checkNotNullParameter(h0, "state");
        A.checkNotNullParameter(j0, "style");
        super();
        this.c = h0;
        this.d = j0;
    }

    @Override  // androidx.compose.ui.node.r0
    public boolean all(l l0) {
        return super.all(l0);
    }

    @Override  // androidx.compose.ui.node.r0
    public boolean any(l l0) {
        return super.any(l0);
    }

    public final h component1() {
        return this.c;
    }

    public final j component2() {
        return this.d;
    }

    public final HazeNodeElement copy(h h0, j j0) {
        A.checkNotNullParameter(h0, "state");
        A.checkNotNullParameter(j0, "style");
        return new HazeNodeElement(h0, j0);
    }

    public static HazeNodeElement copy$default(HazeNodeElement hazeNodeElement0, h h0, j j0, int v, Object object0) {
        if((v & 1) != 0) {
            h0 = hazeNodeElement0.c;
        }
        if((v & 2) != 0) {
            j0 = hazeNodeElement0.d;
        }
        return hazeNodeElement0.copy(h0, j0);
    }

    @Override  // androidx.compose.ui.node.r0
    public v create() {
        return this.create();
    }

    public g create() {
        return k.createHazeNode(this.c, this.d);
    }

    @Override  // androidx.compose.ui.node.r0
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof HazeNodeElement)) {
            return false;
        }
        return A.areEqual(this.c, ((HazeNodeElement)object0).c) ? A.areEqual(this.d, ((HazeNodeElement)object0).d) : false;
    }

    @Override  // androidx.compose.ui.node.r0
    public Object foldIn(Object object0, p p0) {
        return super.foldIn(object0, p0);
    }

    @Override  // androidx.compose.ui.node.r0
    public Object foldOut(Object object0, p p0) {
        return super.foldOut(object0, p0);
    }

    public final h getState() {
        return this.c;
    }

    public final j getStyle() {
        return this.d;
    }

    @Override  // androidx.compose.ui.node.r0
    public int hashCode() {
        return this.d.hashCode() + this.c.hashCode() * 0x1F;
    }

    @Override  // androidx.compose.ui.node.r0
    public void inspectableProperties(N0 n00) {
        A.checkNotNullParameter(n00, "<this>");
        n00.setName("haze");
        n00.getProperties().set("style", this.d);
    }

    @Override  // androidx.compose.ui.node.r0
    public w then(w w0) {
        return super.then(w0);
    }

    @Override
    public String toString() {
        return "HazeNodeElement(state=" + this.c + ", style=" + this.d + ")";
    }

    @Override  // androidx.compose.ui.node.r0
    public void update(v v0) {
        this.update(((g)v0));
    }

    public void update(g g0) {
        A.checkNotNullParameter(g0, "node");
        g0.setState(this.c);
        g0.setStyle(this.d);
        g0.onUpdate();
    }
}

