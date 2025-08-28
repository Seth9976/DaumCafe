package androidx.compose.ui.input.rotary;

import U7.l;
import U7.p;
import V.b;
import androidx.compose.ui.node.r0;
import androidx.compose.ui.platform.N0;
import androidx.compose.ui.v;
import androidx.compose.ui.w;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000B\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\t\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B3\u0012\u0014\u0010\u0006\u001A\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003\u0012\u0014\u0010\u0007\u001A\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\u000F\u0010\n\u001A\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000BJ\u0017\u0010\u000E\u001A\u00020\r2\u0006\u0010\f\u001A\u00020\u0002H\u0016¢\u0006\u0004\b\u000E\u0010\u000FJ\u0013\u0010\u0011\u001A\u00020\r*\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001E\u0010\u0013\u001A\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u001E\u0010\u0015\u001A\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0014J@\u0010\u0016\u001A\u00020\u00002\u0016\b\u0002\u0010\u0006\u001A\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00032\u0016\b\u0002\u0010\u0007\u001A\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003HÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001A\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001AJ\u0010\u0010\u001C\u001A\u00020\u001BHÖ\u0001¢\u0006\u0004\b\u001C\u0010\u001DJ\u001A\u0010 \u001A\u00020\u00052\b\u0010\u001F\u001A\u0004\u0018\u00010\u001EHÖ\u0003¢\u0006\u0004\b \u0010!R%\u0010\u0006\u001A\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001A\u0004\b$\u0010\u0014R%\u0010\u0007\u001A\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b%\u0010#\u001A\u0004\b&\u0010\u0014¨\u0006\'"}, d2 = {"Landroidx/compose/ui/input/rotary/RotaryInputElement;", "Landroidx/compose/ui/node/r0;", "LV/b;", "Lkotlin/Function1;", "LV/c;", "", "onRotaryScrollEvent", "onPreRotaryScrollEvent", "<init>", "(LU7/l;LU7/l;)V", "create", "()LV/b;", "node", "Lkotlin/L;", "update", "(LV/b;)V", "Landroidx/compose/ui/platform/N0;", "inspectableProperties", "(Landroidx/compose/ui/platform/N0;)V", "component1", "()LU7/l;", "component2", "copy", "(LU7/l;LU7/l;)Landroidx/compose/ui/input/rotary/RotaryInputElement;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "c", "LU7/l;", "getOnRotaryScrollEvent", "d", "getOnPreRotaryScrollEvent", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
final class RotaryInputElement extends r0 {
    public final l c;
    public final l d;

    public RotaryInputElement(l l0, l l1) {
        super();
        this.c = l0;
        this.d = l1;
    }

    @Override  // androidx.compose.ui.node.r0
    public boolean all(l l0) {
        return super.all(l0);
    }

    @Override  // androidx.compose.ui.node.r0
    public boolean any(l l0) {
        return super.any(l0);
    }

    public final l component1() {
        return this.c;
    }

    public final l component2() {
        return this.d;
    }

    public final RotaryInputElement copy(l l0, l l1) {
        return new RotaryInputElement(l0, l1);
    }

    public static RotaryInputElement copy$default(RotaryInputElement rotaryInputElement0, l l0, l l1, int v, Object object0) {
        if((v & 1) != 0) {
            l0 = rotaryInputElement0.c;
        }
        if((v & 2) != 0) {
            l1 = rotaryInputElement0.d;
        }
        return rotaryInputElement0.copy(l0, l1);
    }

    public b create() {
        return new b(this.c, this.d);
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
        if(!(object0 instanceof RotaryInputElement)) {
            return false;
        }
        return A.areEqual(this.c, ((RotaryInputElement)object0).c) ? A.areEqual(this.d, ((RotaryInputElement)object0).d) : false;
    }

    @Override  // androidx.compose.ui.node.r0
    public Object foldIn(Object object0, p p0) {
        return super.foldIn(object0, p0);
    }

    @Override  // androidx.compose.ui.node.r0
    public Object foldOut(Object object0, p p0) {
        return super.foldOut(object0, p0);
    }

    public final l getOnPreRotaryScrollEvent() {
        return this.d;
    }

    public final l getOnRotaryScrollEvent() {
        return this.c;
    }

    @Override  // androidx.compose.ui.node.r0
    public int hashCode() {
        int v = 0;
        int v1 = this.c == null ? 0 : this.c.hashCode();
        l l0 = this.d;
        if(l0 != null) {
            v = l0.hashCode();
        }
        return v1 * 0x1F + v;
    }

    @Override  // androidx.compose.ui.node.r0
    public void inspectableProperties(N0 n00) {
        l l0 = this.c;
        if(l0 != null) {
            n00.setName("onRotaryScrollEvent");
            n00.getProperties().set("onRotaryScrollEvent", l0);
        }
        l l1 = this.d;
        if(l1 != null) {
            n00.setName("onPreRotaryScrollEvent");
            n00.getProperties().set("onPreRotaryScrollEvent", l1);
        }
    }

    @Override  // androidx.compose.ui.node.r0
    public w then(w w0) {
        return super.then(w0);
    }

    @Override
    public String toString() {
        return "RotaryInputElement(onRotaryScrollEvent=" + this.c + ", onPreRotaryScrollEvent=" + this.d + ')';
    }

    public void update(b b0) {
        b0.setOnEvent(this.c);
        b0.setOnPreEvent(this.d);
    }

    @Override  // androidx.compose.ui.node.r0
    public void update(v v0) {
        this.update(((b)v0));
    }
}

