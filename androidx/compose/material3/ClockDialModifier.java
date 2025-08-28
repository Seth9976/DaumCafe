package androidx.compose.material3;

import U7.l;
import U7.p;
import androidx.compose.animation.j0;
import androidx.compose.ui.node.r0;
import androidx.compose.ui.platform.N0;
import androidx.compose.ui.v;
import androidx.compose.ui.w;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0080\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001F\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\u0006\u0010\u0006\u001A\u00020\u0005\u0012\u0006\u0010\b\u001A\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000F\u0010\u000B\u001A\u00020\u0002H\u0016¢\u0006\u0004\b\u000B\u0010\fJ\u0017\u0010\u000F\u001A\u00020\u000E2\u0006\u0010\r\u001A\u00020\u0002H\u0016¢\u0006\u0004\b\u000F\u0010\u0010J\u0013\u0010\u0012\u001A\u00020\u000E*\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J1\u0010\u0016\u001A\u00020\u00002\b\b\u0002\u0010\u0004\u001A\u00020\u00032\b\b\u0002\u0010\u0006\u001A\u00020\u00052\b\b\u0002\u0010\b\u001A\u00020\u0007HÆ\u0001ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0018\u001A\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001B\u001A\u00020\u001AHÖ\u0001¢\u0006\u0004\b\u001B\u0010\u001CJ\u001A\u0010\u001F\u001A\u00020\u00052\b\u0010\u001E\u001A\u0004\u0018\u00010\u001DHÖ\u0003¢\u0006\u0004\b\u001F\u0010 \u0082\u0002\u0007\n\u0005\b¡\u001E0\u0001¨\u0006!"}, d2 = {"Landroidx/compose/material3/ClockDialModifier;", "Landroidx/compose/ui/node/r0;", "Landroidx/compose/material3/ClockDialNode;", "Landroidx/compose/material3/AnalogTimePickerState;", "state", "", "autoSwitchToMinute", "Landroidx/compose/material3/K2;", "selection", "<init>", "(Landroidx/compose/material3/AnalogTimePickerState;ZILkotlin/jvm/internal/s;)V", "create", "()Landroidx/compose/material3/ClockDialNode;", "node", "Lkotlin/L;", "update", "(Landroidx/compose/material3/ClockDialNode;)V", "Landroidx/compose/ui/platform/N0;", "inspectableProperties", "(Landroidx/compose/ui/platform/N0;)V", "copy-e8ubxrI", "(Landroidx/compose/material3/AnalogTimePickerState;ZI)Landroidx/compose/material3/ClockDialModifier;", "copy", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
public final class ClockDialModifier extends r0 {
    public static final int $stable;
    public final AnalogTimePickerState c;
    public final boolean d;
    public final int e;

    public ClockDialModifier(AnalogTimePickerState analogTimePickerState0, boolean z, int v, s s0) {
        super();
        this.c = analogTimePickerState0;
        this.d = z;
        this.e = v;
    }

    @Override  // androidx.compose.ui.node.r0
    public boolean all(l l0) {
        return super.all(l0);
    }

    @Override  // androidx.compose.ui.node.r0
    public boolean any(l l0) {
        return super.any(l0);
    }

    public final ClockDialModifier copy-e8ubxrI(AnalogTimePickerState analogTimePickerState0, boolean z, int v) {
        return new ClockDialModifier(analogTimePickerState0, z, v, null);
    }

    public static ClockDialModifier copy-e8ubxrI$default(ClockDialModifier clockDialModifier0, AnalogTimePickerState analogTimePickerState0, boolean z, int v, int v1, Object object0) {
        if((v1 & 1) != 0) {
            analogTimePickerState0 = clockDialModifier0.c;
        }
        if((v1 & 2) != 0) {
            z = clockDialModifier0.d;
        }
        if((v1 & 4) != 0) {
            v = clockDialModifier0.e;
        }
        return clockDialModifier0.copy-e8ubxrI(analogTimePickerState0, z, v);
    }

    public ClockDialNode create() {
        return new ClockDialNode(this.c, this.d, this.e, null);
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
        if(!(object0 instanceof ClockDialModifier)) {
            return false;
        }
        if(!A.areEqual(this.c, ((ClockDialModifier)object0).c)) {
            return false;
        }
        return this.d == ((ClockDialModifier)object0).d ? K2.equals-impl0(this.e, ((ClockDialModifier)object0).e) : false;
    }

    @Override  // androidx.compose.ui.node.r0
    public Object foldIn(Object object0, p p0) {
        return super.foldIn(object0, p0);
    }

    @Override  // androidx.compose.ui.node.r0
    public Object foldOut(Object object0, p p0) {
        return super.foldOut(object0, p0);
    }

    @Override  // androidx.compose.ui.node.r0
    public int hashCode() {
        return K2.hashCode-impl(this.e) + j0.f(this.c.hashCode() * 0x1F, 0x1F, this.d);
    }

    @Override  // androidx.compose.ui.node.r0
    public void inspectableProperties(N0 n00) {
    }

    @Override  // androidx.compose.ui.node.r0
    public w then(w w0) {
        return super.then(w0);
    }

    @Override
    public String toString() {
        return "ClockDialModifier(state=" + this.c + ", autoSwitchToMinute=" + this.d + ", selection=" + K2.toString-impl(this.e) + ')';
    }

    public void update(ClockDialNode clockDialNode0) {
        clockDialNode0.updateNode-e8ubxrI(this.c, this.d, this.e);
    }

    @Override  // androidx.compose.ui.node.r0
    public void update(v v0) {
        this.update(((ClockDialNode)v0));
    }
}

