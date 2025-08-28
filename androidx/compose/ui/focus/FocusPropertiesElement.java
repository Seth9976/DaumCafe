package androidx.compose.ui.focus;

import U7.l;
import U7.p;
import androidx.compose.ui.node.r0;
import androidx.compose.ui.platform.N0;
import androidx.compose.ui.v;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0006\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000F\u0012\u0006\u0010\u0004\u001A\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000F\u0010\u0007\u001A\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000B\u001A\u00020\n2\u0006\u0010\t\u001A\u00020\u0002H\u0016¢\u0006\u0004\b\u000B\u0010\fJ\u0013\u0010\u000E\u001A\u00020\n*\u00020\rH\u0016¢\u0006\u0004\b\u000E\u0010\u000FJ\u0010\u0010\u0010\u001A\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u001A\u0010\u0012\u001A\u00020\u00002\b\b\u0002\u0010\u0004\u001A\u00020\u0003HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001A\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001A\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001A\u0010\u001D\u001A\u00020\u001C2\b\u0010\u001B\u001A\u0004\u0018\u00010\u001AHÖ\u0003¢\u0006\u0004\b\u001D\u0010\u001ER\u0017\u0010\u0004\u001A\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u001F\u0010 \u001A\u0004\b!\u0010\u0011¨\u0006\""}, d2 = {"Landroidx/compose/ui/focus/FocusPropertiesElement;", "Landroidx/compose/ui/node/r0;", "Landroidx/compose/ui/focus/w;", "Landroidx/compose/ui/focus/x;", "scope", "<init>", "(Landroidx/compose/ui/focus/x;)V", "create", "()Landroidx/compose/ui/focus/w;", "node", "Lkotlin/L;", "update", "(Landroidx/compose/ui/focus/w;)V", "Landroidx/compose/ui/platform/N0;", "inspectableProperties", "(Landroidx/compose/ui/platform/N0;)V", "component1", "()Landroidx/compose/ui/focus/x;", "copy", "(Landroidx/compose/ui/focus/x;)Landroidx/compose/ui/focus/FocusPropertiesElement;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "c", "Landroidx/compose/ui/focus/x;", "getScope", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
final class FocusPropertiesElement extends r0 {
    public final x c;

    public FocusPropertiesElement(x x0) {
        super();
        this.c = x0;
    }

    @Override  // androidx.compose.ui.node.r0
    public boolean all(l l0) {
        return super.all(l0);
    }

    @Override  // androidx.compose.ui.node.r0
    public boolean any(l l0) {
        return super.any(l0);
    }

    public final x component1() {
        return this.c;
    }

    public final FocusPropertiesElement copy(x x0) {
        return new FocusPropertiesElement(x0);
    }

    public static FocusPropertiesElement copy$default(FocusPropertiesElement focusPropertiesElement0, x x0, int v, Object object0) {
        if((v & 1) != 0) {
            x0 = focusPropertiesElement0.c;
        }
        return focusPropertiesElement0.copy(x0);
    }

    public w create() {
        return new w(this.c);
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
        return object0 instanceof FocusPropertiesElement ? A.areEqual(this.c, ((FocusPropertiesElement)object0).c) : false;
    }

    @Override  // androidx.compose.ui.node.r0
    public Object foldIn(Object object0, p p0) {
        return super.foldIn(object0, p0);
    }

    @Override  // androidx.compose.ui.node.r0
    public Object foldOut(Object object0, p p0) {
        return super.foldOut(object0, p0);
    }

    public final x getScope() {
        return this.c;
    }

    @Override  // androidx.compose.ui.node.r0
    public int hashCode() {
        return this.c.hashCode();
    }

    @Override  // androidx.compose.ui.node.r0
    public void inspectableProperties(N0 n00) {
        n00.setName("focusProperties");
        n00.getProperties().set("scope", this.c);
    }

    @Override  // androidx.compose.ui.node.r0
    public androidx.compose.ui.w then(androidx.compose.ui.w w0) {
        return super.then(w0);
    }

    @Override
    public String toString() {
        return "FocusPropertiesElement(scope=" + this.c + ')';
    }

    public void update(w w0) {
        w0.setFocusPropertiesScope(this.c);
    }

    @Override  // androidx.compose.ui.node.r0
    public void update(v v0) {
        this.update(((w)v0));
    }
}

