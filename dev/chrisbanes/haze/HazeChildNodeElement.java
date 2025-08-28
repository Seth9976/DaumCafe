package dev.chrisbanes.haze;

import U7.l;
import U7.p;
import androidx.compose.ui.graphics.w1;
import androidx.compose.ui.node.r0;
import androidx.compose.ui.platform.N0;
import androidx.compose.ui.v;
import androidx.compose.ui.w;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000B\n\u0002\b\f\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001F\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\u0006\u0010\u0006\u001A\u00020\u0005\u0012\u0006\u0010\b\u001A\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000F\u0010\u000B\u001A\u00020\u0002H\u0016¢\u0006\u0004\b\u000B\u0010\fJ\u0017\u0010\u000F\u001A\u00020\u000E2\u0006\u0010\r\u001A\u00020\u0002H\u0016¢\u0006\u0004\b\u000F\u0010\u0010J\u0013\u0010\u0012\u001A\u00020\u000E*\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001A\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001A\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001A\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J.\u0010\u001A\u001A\u00020\u00002\b\b\u0002\u0010\u0004\u001A\u00020\u00032\b\b\u0002\u0010\u0006\u001A\u00020\u00052\b\b\u0002\u0010\b\u001A\u00020\u0007HÆ\u0001¢\u0006\u0004\b\u001A\u0010\u001BJ\u0010\u0010\u001D\u001A\u00020\u001CHÖ\u0001¢\u0006\u0004\b\u001D\u0010\u001EJ\u0010\u0010 \u001A\u00020\u001FHÖ\u0001¢\u0006\u0004\b \u0010!J\u001A\u0010%\u001A\u00020$2\b\u0010#\u001A\u0004\u0018\u00010\"HÖ\u0003¢\u0006\u0004\b%\u0010&R\u0017\u0010\u0004\u001A\u00020\u00038\u0006¢\u0006\f\n\u0004\b\'\u0010(\u001A\u0004\b)\u0010\u0015R\u0017\u0010\u0006\u001A\u00020\u00058\u0006¢\u0006\f\n\u0004\b*\u0010+\u001A\u0004\b,\u0010\u0017R\u0017\u0010\b\u001A\u00020\u00078\u0006¢\u0006\f\n\u0004\b-\u0010.\u001A\u0004\b/\u0010\u0019¨\u00060"}, d2 = {"Ldev/chrisbanes/haze/HazeChildNodeElement;", "Landroidx/compose/ui/node/r0;", "Ldev/chrisbanes/haze/HazeChildNode;", "Ldev/chrisbanes/haze/h;", "state", "Landroidx/compose/ui/graphics/w1;", "shape", "Ldev/chrisbanes/haze/j;", "style", "<init>", "(Ldev/chrisbanes/haze/h;Landroidx/compose/ui/graphics/w1;Ldev/chrisbanes/haze/j;)V", "create", "()Ldev/chrisbanes/haze/HazeChildNode;", "node", "Lkotlin/L;", "update", "(Ldev/chrisbanes/haze/HazeChildNode;)V", "Landroidx/compose/ui/platform/N0;", "inspectableProperties", "(Landroidx/compose/ui/platform/N0;)V", "component1", "()Ldev/chrisbanes/haze/h;", "component2", "()Landroidx/compose/ui/graphics/w1;", "component3", "()Ldev/chrisbanes/haze/j;", "copy", "(Ldev/chrisbanes/haze/h;Landroidx/compose/ui/graphics/w1;Ldev/chrisbanes/haze/j;)Ldev/chrisbanes/haze/HazeChildNodeElement;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "c", "Ldev/chrisbanes/haze/h;", "getState", "d", "Landroidx/compose/ui/graphics/w1;", "getShape", "e", "Ldev/chrisbanes/haze/j;", "getStyle", "haze_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
final class HazeChildNodeElement extends r0 {
    public final h c;
    public final w1 d;
    public final j e;

    public HazeChildNodeElement(h h0, w1 w10, j j0) {
        A.checkNotNullParameter(h0, "state");
        A.checkNotNullParameter(w10, "shape");
        A.checkNotNullParameter(j0, "style");
        super();
        this.c = h0;
        this.d = w10;
        this.e = j0;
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

    public final w1 component2() {
        return this.d;
    }

    public final j component3() {
        return this.e;
    }

    public final HazeChildNodeElement copy(h h0, w1 w10, j j0) {
        A.checkNotNullParameter(h0, "state");
        A.checkNotNullParameter(w10, "shape");
        A.checkNotNullParameter(j0, "style");
        return new HazeChildNodeElement(h0, w10, j0);
    }

    public static HazeChildNodeElement copy$default(HazeChildNodeElement hazeChildNodeElement0, h h0, w1 w10, j j0, int v, Object object0) {
        if((v & 1) != 0) {
            h0 = hazeChildNodeElement0.c;
        }
        if((v & 2) != 0) {
            w10 = hazeChildNodeElement0.d;
        }
        if((v & 4) != 0) {
            j0 = hazeChildNodeElement0.e;
        }
        return hazeChildNodeElement0.copy(h0, w10, j0);
    }

    @Override  // androidx.compose.ui.node.r0
    public v create() {
        return this.create();
    }

    public HazeChildNode create() {
        return new HazeChildNode(this.c, this.d, this.e);
    }

    @Override  // androidx.compose.ui.node.r0
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof HazeChildNodeElement)) {
            return false;
        }
        if(!A.areEqual(this.c, ((HazeChildNodeElement)object0).c)) {
            return false;
        }
        return A.areEqual(this.d, ((HazeChildNodeElement)object0).d) ? A.areEqual(this.e, ((HazeChildNodeElement)object0).e) : false;
    }

    @Override  // androidx.compose.ui.node.r0
    public Object foldIn(Object object0, p p0) {
        return super.foldIn(object0, p0);
    }

    @Override  // androidx.compose.ui.node.r0
    public Object foldOut(Object object0, p p0) {
        return super.foldOut(object0, p0);
    }

    public final w1 getShape() {
        return this.d;
    }

    public final h getState() {
        return this.c;
    }

    public final j getStyle() {
        return this.e;
    }

    @Override  // androidx.compose.ui.node.r0
    public int hashCode() {
        return this.e.hashCode() + (this.d.hashCode() + this.c.hashCode() * 0x1F) * 0x1F;
    }

    @Override  // androidx.compose.ui.node.r0
    public void inspectableProperties(N0 n00) {
        A.checkNotNullParameter(n00, "<this>");
        n00.setName("HazeChild");
        n00.getProperties().set("shape", this.d);
        n00.getProperties().set("style", this.e);
    }

    @Override  // androidx.compose.ui.node.r0
    public w then(w w0) {
        return super.then(w0);
    }

    @Override
    public String toString() {
        return "HazeChildNodeElement(state=" + this.c + ", shape=" + this.d + ", style=" + this.e + ")";
    }

    @Override  // androidx.compose.ui.node.r0
    public void update(v v0) {
        this.update(((HazeChildNode)v0));
    }

    public void update(HazeChildNode hazeChildNode0) {
        A.checkNotNullParameter(hazeChildNode0, "node");
        hazeChildNode0.setState(this.c);
        hazeChildNode0.setShape(this.d);
        hazeChildNode0.setStyle(this.e);
        hazeChildNode0.onUpdate();
    }
}

