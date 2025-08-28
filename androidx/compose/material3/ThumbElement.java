package androidx.compose.material3;

import B.e;
import U7.l;
import U7.p;
import androidx.compose.foundation.interaction.m;
import androidx.compose.ui.node.Q;
import androidx.compose.ui.node.r0;
import androidx.compose.ui.platform.N0;
import androidx.compose.ui.v;
import androidx.compose.ui.w;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\n\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\u0006\u0010\u0006\u001A\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000F\u0010\t\u001A\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001A\u00020\f2\u0006\u0010\u000B\u001A\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000EJ\u0013\u0010\u0010\u001A\u00020\f*\u00020\u000FH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001A\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001A\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J$\u0010\u0016\u001A\u00020\u00002\b\b\u0002\u0010\u0004\u001A\u00020\u00032\b\b\u0002\u0010\u0006\u001A\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001A\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001AJ\u0010\u0010\u001C\u001A\u00020\u001BHÖ\u0001¢\u0006\u0004\b\u001C\u0010\u001DJ\u001A\u0010 \u001A\u00020\u00052\b\u0010\u001F\u001A\u0004\u0018\u00010\u001EHÖ\u0003¢\u0006\u0004\b \u0010!R\u0017\u0010\u0004\u001A\u00020\u00038\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001A\u0004\b$\u0010\u0013R\u0017\u0010\u0006\u001A\u00020\u00058\u0006¢\u0006\f\n\u0004\b%\u0010&\u001A\u0004\b\'\u0010\u0015¨\u0006("}, d2 = {"Landroidx/compose/material3/ThumbElement;", "Landroidx/compose/ui/node/r0;", "Landroidx/compose/material3/ThumbNode;", "Landroidx/compose/foundation/interaction/m;", "interactionSource", "", "checked", "<init>", "(Landroidx/compose/foundation/interaction/m;Z)V", "create", "()Landroidx/compose/material3/ThumbNode;", "node", "Lkotlin/L;", "update", "(Landroidx/compose/material3/ThumbNode;)V", "Landroidx/compose/ui/platform/N0;", "inspectableProperties", "(Landroidx/compose/ui/platform/N0;)V", "component1", "()Landroidx/compose/foundation/interaction/m;", "component2", "()Z", "copy", "(Landroidx/compose/foundation/interaction/m;Z)Landroidx/compose/material3/ThumbElement;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "c", "Landroidx/compose/foundation/interaction/m;", "getInteractionSource", "d", "Z", "getChecked", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
final class ThumbElement extends r0 {
    public final m c;
    public final boolean d;

    public ThumbElement(m m0, boolean z) {
        super();
        this.c = m0;
        this.d = z;
    }

    @Override  // androidx.compose.ui.node.r0
    public boolean all(l l0) {
        return super.all(l0);
    }

    @Override  // androidx.compose.ui.node.r0
    public boolean any(l l0) {
        return super.any(l0);
    }

    public final m component1() {
        return this.c;
    }

    public final boolean component2() {
        return this.d;
    }

    public final ThumbElement copy(m m0, boolean z) {
        return new ThumbElement(m0, z);
    }

    public static ThumbElement copy$default(ThumbElement thumbElement0, m m0, boolean z, int v, Object object0) {
        if((v & 1) != 0) {
            m0 = thumbElement0.c;
        }
        if((v & 2) != 0) {
            z = thumbElement0.d;
        }
        return thumbElement0.copy(m0, z);
    }

    public ThumbNode create() {
        return new ThumbNode(this.c, this.d);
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
        if(!(object0 instanceof ThumbElement)) {
            return false;
        }
        return A.areEqual(this.c, ((ThumbElement)object0).c) ? this.d == ((ThumbElement)object0).d : false;
    }

    @Override  // androidx.compose.ui.node.r0
    public Object foldIn(Object object0, p p0) {
        return super.foldIn(object0, p0);
    }

    @Override  // androidx.compose.ui.node.r0
    public Object foldOut(Object object0, p p0) {
        return super.foldOut(object0, p0);
    }

    public final boolean getChecked() {
        return this.d;
    }

    public final m getInteractionSource() {
        return this.c;
    }

    @Override  // androidx.compose.ui.node.r0
    public int hashCode() {
        return Boolean.hashCode(this.d) + this.c.hashCode() * 0x1F;
    }

    @Override  // androidx.compose.ui.node.r0
    public void inspectableProperties(N0 n00) {
        n00.setName("switchThumb");
        n00.getProperties().set("interactionSource", this.c);
        n00.getProperties().set("checked", Boolean.valueOf(this.d));
    }

    @Override  // androidx.compose.ui.node.r0
    public w then(w w0) {
        return super.then(w0);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("ThumbElement(interactionSource=");
        stringBuilder0.append(this.c);
        stringBuilder0.append(", checked=");
        return e.s(stringBuilder0, this.d, ')');
    }

    public void update(ThumbNode thumbNode0) {
        thumbNode0.setInteractionSource(this.c);
        boolean z = this.d;
        if(thumbNode0.getChecked() != z) {
            Q.invalidateMeasurement(thumbNode0);
        }
        thumbNode0.setChecked(z);
        thumbNode0.update();
    }

    @Override  // androidx.compose.ui.node.r0
    public void update(v v0) {
        this.update(((ThumbNode)v0));
    }
}

