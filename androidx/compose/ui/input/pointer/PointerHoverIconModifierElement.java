package androidx.compose.ui.input.pointer;

import B.e;
import U7.l;
import U7.p;
import androidx.compose.ui.node.r0;
import androidx.compose.ui.platform.N0;
import androidx.compose.ui.v;
import androidx.compose.ui.w;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\n\b\u0080\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0019\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001A\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000F\u0010\t\u001A\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001A\u00020\f2\u0006\u0010\u000B\u001A\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000EJ\u0013\u0010\u0010\u001A\u00020\f*\u00020\u000FH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001A\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001A\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J$\u0010\u0016\u001A\u00020\u00002\b\b\u0002\u0010\u0004\u001A\u00020\u00032\b\b\u0002\u0010\u0006\u001A\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001A\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001AJ\u0010\u0010\u001C\u001A\u00020\u001BHÖ\u0001¢\u0006\u0004\b\u001C\u0010\u001DJ\u001A\u0010 \u001A\u00020\u00052\b\u0010\u001F\u001A\u0004\u0018\u00010\u001EHÖ\u0003¢\u0006\u0004\b \u0010!R\u0017\u0010\u0004\u001A\u00020\u00038\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001A\u0004\b$\u0010\u0013R\u0017\u0010\u0006\u001A\u00020\u00058\u0006¢\u0006\f\n\u0004\b%\u0010&\u001A\u0004\b\'\u0010\u0015¨\u0006("}, d2 = {"Landroidx/compose/ui/input/pointer/PointerHoverIconModifierElement;", "Landroidx/compose/ui/node/r0;", "Landroidx/compose/ui/input/pointer/r;", "Landroidx/compose/ui/input/pointer/t;", "icon", "", "overrideDescendants", "<init>", "(Landroidx/compose/ui/input/pointer/t;Z)V", "create", "()Landroidx/compose/ui/input/pointer/r;", "node", "Lkotlin/L;", "update", "(Landroidx/compose/ui/input/pointer/r;)V", "Landroidx/compose/ui/platform/N0;", "inspectableProperties", "(Landroidx/compose/ui/platform/N0;)V", "component1", "()Landroidx/compose/ui/input/pointer/t;", "component2", "()Z", "copy", "(Landroidx/compose/ui/input/pointer/t;Z)Landroidx/compose/ui/input/pointer/PointerHoverIconModifierElement;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "c", "Landroidx/compose/ui/input/pointer/t;", "getIcon", "d", "Z", "getOverrideDescendants", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
public final class PointerHoverIconModifierElement extends r0 {
    public static final int $stable;
    public final t c;
    public final boolean d;

    public PointerHoverIconModifierElement(t t0, boolean z) {
        super();
        this.c = t0;
        this.d = z;
    }

    public PointerHoverIconModifierElement(t t0, boolean z, int v, s s0) {
        if((v & 2) != 0) {
            z = false;
        }
        this(t0, z);
    }

    @Override  // androidx.compose.ui.node.r0
    public boolean all(l l0) {
        return super.all(l0);
    }

    @Override  // androidx.compose.ui.node.r0
    public boolean any(l l0) {
        return super.any(l0);
    }

    public final t component1() {
        return this.c;
    }

    public final boolean component2() {
        return this.d;
    }

    public final PointerHoverIconModifierElement copy(t t0, boolean z) {
        return new PointerHoverIconModifierElement(t0, z);
    }

    public static PointerHoverIconModifierElement copy$default(PointerHoverIconModifierElement pointerHoverIconModifierElement0, t t0, boolean z, int v, Object object0) {
        if((v & 1) != 0) {
            t0 = pointerHoverIconModifierElement0.c;
        }
        if((v & 2) != 0) {
            z = pointerHoverIconModifierElement0.d;
        }
        return pointerHoverIconModifierElement0.copy(t0, z);
    }

    public r create() {
        return new r(this.c, this.d);
    }

    @Override  // androidx.compose.ui.node.r0
    public v create() {
        return this.create();
    }

    @Override  // androidx.compose.ui.node.r0
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof PointerHoverIconModifierElement)) {
            return false;
        }
        return A.areEqual(this.c, ((PointerHoverIconModifierElement)object0).c) ? this.d == ((PointerHoverIconModifierElement)object0).d : false;
    }

    @Override  // androidx.compose.ui.node.r0
    public Object foldIn(Object object0, p p0) {
        return super.foldIn(object0, p0);
    }

    @Override  // androidx.compose.ui.node.r0
    public Object foldOut(Object object0, p p0) {
        return super.foldOut(object0, p0);
    }

    public final t getIcon() {
        return this.c;
    }

    public final boolean getOverrideDescendants() {
        return this.d;
    }

    @Override  // androidx.compose.ui.node.r0
    public int hashCode() {
        return Boolean.hashCode(this.d) + this.c.hashCode() * 0x1F;
    }

    @Override  // androidx.compose.ui.node.r0
    public void inspectableProperties(N0 n00) {
        n00.setName("pointerHoverIcon");
        n00.getProperties().set("icon", this.c);
        n00.getProperties().set("overrideDescendants", Boolean.valueOf(this.d));
    }

    @Override  // androidx.compose.ui.node.r0
    public w then(w w0) {
        return super.then(w0);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("PointerHoverIconModifierElement(icon=");
        stringBuilder0.append(this.c);
        stringBuilder0.append(", overrideDescendants=");
        return e.s(stringBuilder0, this.d, ')');
    }

    public void update(r r0) {
        r0.setIcon(this.c);
        r0.setOverrideDescendants(this.d);
    }

    @Override  // androidx.compose.ui.node.r0
    public void update(v v0) {
        this.update(((r)v0));
    }
}

