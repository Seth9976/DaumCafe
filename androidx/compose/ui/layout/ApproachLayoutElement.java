package androidx.compose.ui.layout;

import B.e;
import U7.l;
import U7.p;
import U7.q;
import androidx.compose.ui.node.r0;
import androidx.compose.ui.platform.N0;
import androidx.compose.ui.v;
import androidx.compose.ui.w;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000B\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001BW\u0012\u001E\u0010\b\u001A\u001A\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0003\u0012\u0012\u0010\f\u001A\u000E\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000B0\t\u0012\u001A\b\u0002\u0010\u0010\u001A\u0014\u0012\u0004\u0012\u00020\u000E\u0012\u0004\u0012\u00020\u000F\u0012\u0004\u0012\u00020\u000B0\r\u00A2\u0006\u0004\b\u0011\u0010\u0012J\u000F\u0010\u0013\u001A\u00020\u0002H\u0016\u00A2\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001A\u00020\u00162\u0006\u0010\u0015\u001A\u00020\u0002H\u0016\u00A2\u0006\u0004\b\u0017\u0010\u0018J\u0013\u0010\u001A\u001A\u00020\u0016*\u00020\u0019H\u0016\u00A2\u0006\u0004\b\u001A\u0010\u001BJ(\u0010\u001C\u001A\u001A\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0003H\u00C6\u0003\u00A2\u0006\u0004\b\u001C\u0010\u001DJ\u001C\u0010\u001E\u001A\u000E\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000B0\tH\u00C6\u0003\u00A2\u0006\u0004\b\u001E\u0010\u001FJ\"\u0010 \u001A\u0014\u0012\u0004\u0012\u00020\u000E\u0012\u0004\u0012\u00020\u000F\u0012\u0004\u0012\u00020\u000B0\rH\u00C6\u0003\u00A2\u0006\u0004\b \u0010!Jd\u0010\"\u001A\u00020\u00002 \b\u0002\u0010\b\u001A\u001A\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00032\u0014\b\u0002\u0010\f\u001A\u000E\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000B0\t2\u001A\b\u0002\u0010\u0010\u001A\u0014\u0012\u0004\u0012\u00020\u000E\u0012\u0004\u0012\u00020\u000F\u0012\u0004\u0012\u00020\u000B0\rH\u00C6\u0001\u00A2\u0006\u0004\b\"\u0010#J\u0010\u0010%\u001A\u00020$H\u00D6\u0001\u00A2\u0006\u0004\b%\u0010&J\u0010\u0010(\u001A\u00020\'H\u00D6\u0001\u00A2\u0006\u0004\b(\u0010)J\u001A\u0010,\u001A\u00020\u000B2\b\u0010+\u001A\u0004\u0018\u00010*H\u00D6\u0003\u00A2\u0006\u0004\b,\u0010-R/\u0010\b\u001A\u001A\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00038\u0006\u00A2\u0006\f\n\u0004\b.\u0010/\u001A\u0004\b0\u0010\u001DR#\u0010\f\u001A\u000E\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000B0\t8\u0006\u00A2\u0006\f\n\u0004\b1\u00102\u001A\u0004\b\f\u0010\u001FR)\u0010\u0010\u001A\u0014\u0012\u0004\u0012\u00020\u000E\u0012\u0004\u0012\u00020\u000F\u0012\u0004\u0012\u00020\u000B0\r8\u0006\u00A2\u0006\f\n\u0004\b3\u00104\u001A\u0004\b\u0010\u0010!\u00A8\u00065"}, d2 = {"Landroidx/compose/ui/layout/ApproachLayoutElement;", "Landroidx/compose/ui/node/r0;", "Landroidx/compose/ui/layout/k;", "Lkotlin/Function3;", "Landroidx/compose/ui/layout/l;", "Landroidx/compose/ui/layout/m0;", "Lg0/c;", "Landroidx/compose/ui/layout/o0;", "approachMeasure", "Lkotlin/Function1;", "Lg0/A;", "", "isMeasurementApproachInProgress", "Lkotlin/Function2;", "Landroidx/compose/ui/layout/M0;", "Landroidx/compose/ui/layout/N;", "isPlacementApproachInProgress", "<init>", "(LU7/q;LU7/l;LU7/p;)V", "create", "()Landroidx/compose/ui/layout/k;", "node", "Lkotlin/L;", "update", "(Landroidx/compose/ui/layout/k;)V", "Landroidx/compose/ui/platform/N0;", "inspectableProperties", "(Landroidx/compose/ui/platform/N0;)V", "component1", "()LU7/q;", "component2", "()LU7/l;", "component3", "()LU7/p;", "copy", "(LU7/q;LU7/l;LU7/p;)Landroidx/compose/ui/layout/ApproachLayoutElement;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "c", "LU7/q;", "getApproachMeasure", "d", "LU7/l;", "e", "LU7/p;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
final class ApproachLayoutElement extends r0 {
    public final q c;
    public final l d;
    public final p e;

    public ApproachLayoutElement(q q0, l l0, p p0) {
        super();
        this.c = q0;
        this.d = l0;
        this.e = p0;
    }

    public ApproachLayoutElement(q q0, l l0, p p0, int v, s s0) {
        if((v & 4) != 0) {
            p0 = LookaheadScopeKt.access$getDefaultPlacementApproachInProgress$p();
        }
        this(q0, l0, p0);
    }

    @Override  // androidx.compose.ui.node.r0
    public boolean all(l l0) {
        return super.all(l0);
    }

    @Override  // androidx.compose.ui.node.r0
    public boolean any(l l0) {
        return super.any(l0);
    }

    public final q component1() {
        return this.c;
    }

    public final l component2() {
        return this.d;
    }

    public final p component3() {
        return this.e;
    }

    public final ApproachLayoutElement copy(q q0, l l0, p p0) {
        return new ApproachLayoutElement(q0, l0, p0);
    }

    public static ApproachLayoutElement copy$default(ApproachLayoutElement approachLayoutElement0, q q0, l l0, p p0, int v, Object object0) {
        if((v & 1) != 0) {
            q0 = approachLayoutElement0.c;
        }
        if((v & 2) != 0) {
            l0 = approachLayoutElement0.d;
        }
        if((v & 4) != 0) {
            p0 = approachLayoutElement0.e;
        }
        return approachLayoutElement0.copy(q0, l0, p0);
    }

    public k create() {
        return new k(this.c, this.d, this.e);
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
        if(!(object0 instanceof ApproachLayoutElement)) {
            return false;
        }
        if(!A.areEqual(this.c, ((ApproachLayoutElement)object0).c)) {
            return false;
        }
        return A.areEqual(this.d, ((ApproachLayoutElement)object0).d) ? A.areEqual(this.e, ((ApproachLayoutElement)object0).e) : false;
    }

    @Override  // androidx.compose.ui.node.r0
    public Object foldIn(Object object0, p p0) {
        return super.foldIn(object0, p0);
    }

    @Override  // androidx.compose.ui.node.r0
    public Object foldOut(Object object0, p p0) {
        return super.foldOut(object0, p0);
    }

    public final q getApproachMeasure() {
        return this.c;
    }

    @Override  // androidx.compose.ui.node.r0
    public int hashCode() {
        return this.e.hashCode() + e.b(this.c.hashCode() * 0x1F, 0x1F, this.d);
    }

    @Override  // androidx.compose.ui.node.r0
    public void inspectableProperties(N0 n00) {
        n00.setName("approachLayout");
        n00.getProperties().set("approachMeasure", this.c);
        n00.getProperties().set("isMeasurementApproachInProgress", this.d);
        n00.getProperties().set("isPlacementApproachInProgress", this.e);
    }

    public final l isMeasurementApproachInProgress() {
        return this.d;
    }

    public final p isPlacementApproachInProgress() {
        return this.e;
    }

    @Override  // androidx.compose.ui.node.r0
    public w then(w w0) {
        return super.then(w0);
    }

    @Override
    public String toString() {
        return "ApproachLayoutElement(approachMeasure=" + this.c + ", isMeasurementApproachInProgress=" + this.d + ", isPlacementApproachInProgress=" + this.e + ')';
    }

    public void update(k k0) {
        k0.setMeasureBlock(this.c);
        k0.setMeasurementApproachInProgress(this.d);
        k0.setPlacementApproachInProgress(this.e);
    }

    @Override  // androidx.compose.ui.node.r0
    public void update(v v0) {
        this.update(((k)v0));
    }
}

