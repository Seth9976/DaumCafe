package androidx.compose.ui.focus;

import U7.a;
import U7.l;
import U7.p;
import androidx.compose.ui.node.r0;
import androidx.compose.ui.platform.N0;
import androidx.compose.ui.v;
import androidx.compose.ui.w;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0006\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u000E\u0010\u0005\u001A\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000F\u0010\b\u001A\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001A\u00020\u000B2\u0006\u0010\n\u001A\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0013\u0010\u000F\u001A\u00020\u000B*\u00020\u000EH\u0016¢\u0006\u0004\b\u000F\u0010\u0010J\u0018\u0010\u0011\u001A\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\"\u0010\u0013\u001A\u00020\u00002\u0010\b\u0002\u0010\u0005\u001A\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001A\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001A\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001AJ\u001A\u0010\u001E\u001A\u00020\u001D2\b\u0010\u001C\u001A\u0004\u0018\u00010\u001BHÖ\u0003¢\u0006\u0004\b\u001E\u0010\u001FR\u001F\u0010\u0005\u001A\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b \u0010!\u001A\u0004\b\"\u0010\u0012¨\u0006#"}, d2 = {"Landroidx/compose/ui/focus/FocusRestorerElement;", "Landroidx/compose/ui/node/r0;", "Landroidx/compose/ui/focus/FocusRestorerNode;", "Lkotlin/Function0;", "Landroidx/compose/ui/focus/FocusRequester;", "onRestoreFailed", "<init>", "(LU7/a;)V", "create", "()Landroidx/compose/ui/focus/FocusRestorerNode;", "node", "Lkotlin/L;", "update", "(Landroidx/compose/ui/focus/FocusRestorerNode;)V", "Landroidx/compose/ui/platform/N0;", "inspectableProperties", "(Landroidx/compose/ui/platform/N0;)V", "component1", "()LU7/a;", "copy", "(LU7/a;)Landroidx/compose/ui/focus/FocusRestorerElement;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "c", "LU7/a;", "getOnRestoreFailed", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
final class FocusRestorerElement extends r0 {
    public final a c;

    public FocusRestorerElement(a a0) {
        super();
        this.c = a0;
    }

    @Override  // androidx.compose.ui.node.r0
    public boolean all(l l0) {
        return super.all(l0);
    }

    @Override  // androidx.compose.ui.node.r0
    public boolean any(l l0) {
        return super.any(l0);
    }

    public final a component1() {
        return this.c;
    }

    public final FocusRestorerElement copy(a a0) {
        return new FocusRestorerElement(a0);
    }

    public static FocusRestorerElement copy$default(FocusRestorerElement focusRestorerElement0, a a0, int v, Object object0) {
        if((v & 1) != 0) {
            a0 = focusRestorerElement0.c;
        }
        return focusRestorerElement0.copy(a0);
    }

    public FocusRestorerNode create() {
        return new FocusRestorerNode(this.c);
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
        return object0 instanceof FocusRestorerElement ? A.areEqual(this.c, ((FocusRestorerElement)object0).c) : false;
    }

    @Override  // androidx.compose.ui.node.r0
    public Object foldIn(Object object0, p p0) {
        return super.foldIn(object0, p0);
    }

    @Override  // androidx.compose.ui.node.r0
    public Object foldOut(Object object0, p p0) {
        return super.foldOut(object0, p0);
    }

    public final a getOnRestoreFailed() {
        return this.c;
    }

    @Override  // androidx.compose.ui.node.r0
    public int hashCode() {
        return this.c == null ? 0 : this.c.hashCode();
    }

    @Override  // androidx.compose.ui.node.r0
    public void inspectableProperties(N0 n00) {
        n00.setName("focusRestorer");
        n00.getProperties().set("onRestoreFailed", this.c);
    }

    @Override  // androidx.compose.ui.node.r0
    public w then(w w0) {
        return super.then(w0);
    }

    @Override
    public String toString() {
        return "FocusRestorerElement(onRestoreFailed=" + this.c + ')';
    }

    public void update(FocusRestorerNode focusRestorerNode0) {
        focusRestorerNode0.setOnRestoreFailed(this.c);
    }

    @Override  // androidx.compose.ui.node.r0
    public void update(v v0) {
        this.update(((FocusRestorerNode)v0));
    }
}

