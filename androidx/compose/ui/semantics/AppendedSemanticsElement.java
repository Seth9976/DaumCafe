package androidx.compose.ui.semantics;

import U7.l;
import androidx.compose.ui.node.r0;
import androidx.compose.ui.platform.N0;
import androidx.compose.ui.v;
import androidx.compose.ui.w;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0080\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B#\u0012\u0006\u0010\u0005\u001A\u00020\u0004\u0012\u0012\u0010\t\u001A\u000E\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\n\u0010\u000BJ\u000F\u0010\f\u001A\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000F\u001A\u00020\b2\u0006\u0010\u000E\u001A\u00020\u0002H\u0016¢\u0006\u0004\b\u000F\u0010\u0010J\u0013\u0010\u0012\u001A\u00020\b*\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001A\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u001C\u0010\u0016\u001A\u000E\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J0\u0010\u0018\u001A\u00020\u00002\b\b\u0002\u0010\u0005\u001A\u00020\u00042\u0014\b\u0002\u0010\t\u001A\u000E\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006HÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001B\u001A\u00020\u001AHÖ\u0001¢\u0006\u0004\b\u001B\u0010\u001CJ\u0010\u0010\u001E\u001A\u00020\u001DHÖ\u0001¢\u0006\u0004\b\u001E\u0010\u001FJ\u001A\u0010\"\u001A\u00020\u00042\b\u0010!\u001A\u0004\u0018\u00010 HÖ\u0003¢\u0006\u0004\b\"\u0010#R\u0017\u0010\u0005\u001A\u00020\u00048\u0006¢\u0006\f\n\u0004\b$\u0010%\u001A\u0004\b&\u0010\u0015R#\u0010\t\u001A\u000E\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00068\u0006¢\u0006\f\n\u0004\b\'\u0010(\u001A\u0004\b)\u0010\u0017R\u0014\u0010-\u001A\u00020*8VX\u0096\u0004¢\u0006\u0006\u001A\u0004\b+\u0010,¨\u0006."}, d2 = {"Landroidx/compose/ui/semantics/AppendedSemanticsElement;", "Landroidx/compose/ui/node/r0;", "Landroidx/compose/ui/semantics/d;", "Landroidx/compose/ui/semantics/p;", "", "mergeDescendants", "Lkotlin/Function1;", "Landroidx/compose/ui/semantics/w;", "Lkotlin/L;", "properties", "<init>", "(ZLU7/l;)V", "create", "()Landroidx/compose/ui/semantics/d;", "node", "update", "(Landroidx/compose/ui/semantics/d;)V", "Landroidx/compose/ui/platform/N0;", "inspectableProperties", "(Landroidx/compose/ui/platform/N0;)V", "component1", "()Z", "component2", "()LU7/l;", "copy", "(ZLU7/l;)Landroidx/compose/ui/semantics/AppendedSemanticsElement;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "c", "Z", "getMergeDescendants", "d", "LU7/l;", "getProperties", "Landroidx/compose/ui/semantics/o;", "getSemanticsConfiguration", "()Landroidx/compose/ui/semantics/o;", "semanticsConfiguration", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
public final class AppendedSemanticsElement extends r0 implements p {
    public static final int $stable;
    public final boolean c;
    public final l d;

    public AppendedSemanticsElement(boolean z, l l0) {
        super();
        this.c = z;
        this.d = l0;
    }

    @Override  // androidx.compose.ui.node.r0, androidx.compose.ui.semantics.p
    public boolean all(l l0) {
        return super.all(l0);
    }

    @Override  // androidx.compose.ui.node.r0, androidx.compose.ui.semantics.p
    public boolean any(l l0) {
        return super.any(l0);
    }

    public final boolean component1() {
        return this.c;
    }

    public final l component2() {
        return this.d;
    }

    public final AppendedSemanticsElement copy(boolean z, l l0) {
        return new AppendedSemanticsElement(z, l0);
    }

    public static AppendedSemanticsElement copy$default(AppendedSemanticsElement appendedSemanticsElement0, boolean z, l l0, int v, Object object0) {
        if((v & 1) != 0) {
            z = appendedSemanticsElement0.c;
        }
        if((v & 2) != 0) {
            l0 = appendedSemanticsElement0.d;
        }
        return appendedSemanticsElement0.copy(z, l0);
    }

    public d create() {
        return new d(this.c, false, this.d);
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
        if(!(object0 instanceof AppendedSemanticsElement)) {
            return false;
        }
        return this.c == ((AppendedSemanticsElement)object0).c ? A.areEqual(this.d, ((AppendedSemanticsElement)object0).d) : false;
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

    public final boolean getMergeDescendants() {
        return this.c;
    }

    public final l getProperties() {
        return this.d;
    }

    @Override  // androidx.compose.ui.semantics.p
    public o getSemanticsConfiguration() {
        o o0 = new o();
        o0.setMergingSemanticsOfDescendants(this.c);
        this.d.invoke(o0);
        return o0;
    }

    @Override  // androidx.compose.ui.node.r0
    public int hashCode() {
        return this.d.hashCode() + Boolean.hashCode(this.c) * 0x1F;
    }

    @Override  // androidx.compose.ui.node.r0
    public void inspectableProperties(N0 n00) {
        n00.setName("semantics");
        n00.getProperties().set("mergeDescendants", Boolean.valueOf(this.c));
        q.access$addSemanticsPropertiesFrom(n00, this.getSemanticsConfiguration());
    }

    @Override  // androidx.compose.ui.node.r0, androidx.compose.ui.semantics.p
    public w then(w w0) {
        return super.then(w0);
    }

    @Override
    public String toString() {
        return "AppendedSemanticsElement(mergeDescendants=" + this.c + ", properties=" + this.d + ')';
    }

    public void update(d d0) {
        d0.setMergeDescendants(this.c);
        d0.setProperties(this.d);
    }

    @Override  // androidx.compose.ui.node.r0
    public void update(v v0) {
        this.update(((d)v0));
    }
}

