package androidx.compose.ui.semantics;

import U7.l;
import androidx.compose.ui.node.r0;
import androidx.compose.ui.platform.N0;
import androidx.compose.ui.v;
import androidx.compose.ui.w;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0080\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u001B\u0012\u0012\u0010\u0007\u001A\u000E\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\b\u0010\tJ\u000F\u0010\n\u001A\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000BJ\u0017\u0010\r\u001A\u00020\u00062\u0006\u0010\f\u001A\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000EJ\u0013\u0010\u0010\u001A\u00020\u0006*\u00020\u000FH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001C\u0010\u0012\u001A\u000E\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J&\u0010\u0014\u001A\u00020\u00002\u0014\b\u0002\u0010\u0007\u001A\u000E\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004HÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001A\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001A\u001A\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001A\u0010\u001BJ\u001A\u0010\u001F\u001A\u00020\u001E2\b\u0010\u001D\u001A\u0004\u0018\u00010\u001CHÖ\u0003¢\u0006\u0004\b\u001F\u0010 R#\u0010\u0007\u001A\u000E\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001A\u0004\b#\u0010\u0013R\u0014\u0010\'\u001A\u00020$8VX\u0096\u0004¢\u0006\u0006\u001A\u0004\b%\u0010&¨\u0006("}, d2 = {"Landroidx/compose/ui/semantics/ClearAndSetSemanticsElement;", "Landroidx/compose/ui/node/r0;", "Landroidx/compose/ui/semantics/d;", "Landroidx/compose/ui/semantics/p;", "Lkotlin/Function1;", "Landroidx/compose/ui/semantics/w;", "Lkotlin/L;", "properties", "<init>", "(LU7/l;)V", "create", "()Landroidx/compose/ui/semantics/d;", "node", "update", "(Landroidx/compose/ui/semantics/d;)V", "Landroidx/compose/ui/platform/N0;", "inspectableProperties", "(Landroidx/compose/ui/platform/N0;)V", "component1", "()LU7/l;", "copy", "(LU7/l;)Landroidx/compose/ui/semantics/ClearAndSetSemanticsElement;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "c", "LU7/l;", "getProperties", "Landroidx/compose/ui/semantics/o;", "getSemanticsConfiguration", "()Landroidx/compose/ui/semantics/o;", "semanticsConfiguration", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
public final class ClearAndSetSemanticsElement extends r0 implements p {
    public static final int $stable;
    public final l c;

    public ClearAndSetSemanticsElement(l l0) {
        super();
        this.c = l0;
    }

    @Override  // androidx.compose.ui.node.r0, androidx.compose.ui.semantics.p
    public boolean all(l l0) {
        return super.all(l0);
    }

    @Override  // androidx.compose.ui.node.r0, androidx.compose.ui.semantics.p
    public boolean any(l l0) {
        return super.any(l0);
    }

    public final l component1() {
        return this.c;
    }

    public final ClearAndSetSemanticsElement copy(l l0) {
        return new ClearAndSetSemanticsElement(l0);
    }

    public static ClearAndSetSemanticsElement copy$default(ClearAndSetSemanticsElement clearAndSetSemanticsElement0, l l0, int v, Object object0) {
        if((v & 1) != 0) {
            l0 = clearAndSetSemanticsElement0.c;
        }
        return clearAndSetSemanticsElement0.copy(l0);
    }

    public d create() {
        return new d(false, true, this.c);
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
        return object0 instanceof ClearAndSetSemanticsElement ? A.areEqual(this.c, ((ClearAndSetSemanticsElement)object0).c) : false;
    }

    @Override  // androidx.compose.ui.node.r0, androidx.compose.ui.semantics.p
    public Object foldIn(Object object0, U7.p p0) {
        return super.foldIn(object0, p0);
    }

    @Override  // androidx.compose.ui.node.r0, androidx.compose.ui.semantics.p
    public Object foldOut(Object object0, U7.p p0) {
        return super.foldOut(object0, p0);
    }

    @Override  // androidx.compose.ui.semantics.p
    public int getId() {
        return p.super.getId();
    }

    public final l getProperties() {
        return this.c;
    }

    @Override  // androidx.compose.ui.semantics.p
    public o getSemanticsConfiguration() {
        o o0 = new o();
        o0.setMergingSemanticsOfDescendants(false);
        o0.setClearingSemantics(true);
        this.c.invoke(o0);
        return o0;
    }

    @Override  // androidx.compose.ui.node.r0
    public int hashCode() {
        return this.c.hashCode();
    }

    @Override  // androidx.compose.ui.node.r0
    public void inspectableProperties(N0 n00) {
        n00.setName("clearAndSetSemantics");
        q.access$addSemanticsPropertiesFrom(n00, this.getSemanticsConfiguration());
    }

    @Override  // androidx.compose.ui.node.r0, androidx.compose.ui.semantics.p
    public w then(w w0) {
        return super.then(w0);
    }

    @Override
    public String toString() {
        return "ClearAndSetSemanticsElement(properties=" + this.c + ')';
    }

    public void update(d d0) {
        d0.setProperties(this.c);
    }

    @Override  // androidx.compose.ui.node.r0
    public void update(v v0) {
        this.update(((d)v0));
    }
}

