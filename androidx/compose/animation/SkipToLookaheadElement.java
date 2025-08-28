package androidx.compose.animation;

import U7.a;
import U7.l;
import U7.p;
import androidx.compose.ui.node.r0;
import androidx.compose.ui.platform.N0;
import androidx.compose.ui.v;
import androidx.compose.ui.w;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000B\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\t\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B#\u0012\n\b\u0002\u0010\u0004\u001A\u0004\u0018\u00010\u0003\u0012\u000E\b\u0002\u0010\u0007\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ\u000F\u0010\n\u001A\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000BJ\u0017\u0010\u000E\u001A\u00020\r2\u0006\u0010\f\u001A\u00020\u0002H\u0016¢\u0006\u0004\b\u000E\u0010\u000FJ\u0013\u0010\u0011\u001A\u00020\r*\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0013\u001A\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0016\u0010\u0015\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J,\u0010\u0017\u001A\u00020\u00002\n\b\u0002\u0010\u0004\u001A\u0004\u0018\u00010\u00032\u000E\b\u0002\u0010\u0007\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001A\u001A\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001A\u0010\u001BJ\u0010\u0010\u001D\u001A\u00020\u001CHÖ\u0001¢\u0006\u0004\b\u001D\u0010\u001EJ\u001A\u0010!\u001A\u00020\u00062\b\u0010 \u001A\u0004\u0018\u00010\u001FHÖ\u0003¢\u0006\u0004\b!\u0010\"R\u0019\u0010\u0004\u001A\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b#\u0010$\u001A\u0004\b%\u0010\u0014R\u001D\u0010\u0007\u001A\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b&\u0010\'\u001A\u0004\b\u0007\u0010\u0016¨\u0006("}, d2 = {"Landroidx/compose/animation/SkipToLookaheadElement;", "Landroidx/compose/ui/node/r0;", "Landroidx/compose/animation/SkipToLookaheadNode;", "Landroidx/compose/animation/O;", "scaleToBounds", "Lkotlin/Function0;", "", "isEnabled", "<init>", "(Landroidx/compose/animation/O;LU7/a;)V", "create", "()Landroidx/compose/animation/SkipToLookaheadNode;", "node", "Lkotlin/L;", "update", "(Landroidx/compose/animation/SkipToLookaheadNode;)V", "Landroidx/compose/ui/platform/N0;", "inspectableProperties", "(Landroidx/compose/ui/platform/N0;)V", "component1", "()Landroidx/compose/animation/O;", "component2", "()LU7/a;", "copy", "(Landroidx/compose/animation/O;LU7/a;)Landroidx/compose/animation/SkipToLookaheadElement;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "c", "Landroidx/compose/animation/O;", "getScaleToBounds", "d", "LU7/a;", "animation_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
final class SkipToLookaheadElement extends r0 {
    public final O c;
    public final a d;

    public SkipToLookaheadElement() {
        this(null, null, 3, null);
    }

    public SkipToLookaheadElement(O o0, a a0) {
        super();
        this.c = o0;
        this.d = a0;
    }

    public SkipToLookaheadElement(O o0, a a0, int v, s s0) {
        if((v & 1) != 0) {
            o0 = null;
        }
        if((v & 2) != 0) {
            a0 = SharedTransitionScopeKt.a;
        }
        this(o0, a0);
    }

    @Override  // androidx.compose.ui.node.r0
    public boolean all(l l0) {
        return super.all(l0);
    }

    @Override  // androidx.compose.ui.node.r0
    public boolean any(l l0) {
        return super.any(l0);
    }

    public final O component1() {
        return this.c;
    }

    public final a component2() {
        return this.d;
    }

    public final SkipToLookaheadElement copy(O o0, a a0) {
        return new SkipToLookaheadElement(o0, a0);
    }

    public static SkipToLookaheadElement copy$default(SkipToLookaheadElement skipToLookaheadElement0, O o0, a a0, int v, Object object0) {
        if((v & 1) != 0) {
            o0 = skipToLookaheadElement0.c;
        }
        if((v & 2) != 0) {
            a0 = skipToLookaheadElement0.d;
        }
        return skipToLookaheadElement0.copy(o0, a0);
    }

    public SkipToLookaheadNode create() {
        return new SkipToLookaheadNode(this.c, this.d);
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
        if(!(object0 instanceof SkipToLookaheadElement)) {
            return false;
        }
        return A.areEqual(this.c, ((SkipToLookaheadElement)object0).c) ? A.areEqual(this.d, ((SkipToLookaheadElement)object0).d) : false;
    }

    @Override  // androidx.compose.ui.node.r0
    public Object foldIn(Object object0, p p0) {
        return super.foldIn(object0, p0);
    }

    @Override  // androidx.compose.ui.node.r0
    public Object foldOut(Object object0, p p0) {
        return super.foldOut(object0, p0);
    }

    public final O getScaleToBounds() {
        return this.c;
    }

    @Override  // androidx.compose.ui.node.r0
    public int hashCode() {
        return this.c == null ? this.d.hashCode() : this.d.hashCode() + this.c.hashCode() * 0x1F;
    }

    @Override  // androidx.compose.ui.node.r0
    public void inspectableProperties(N0 n00) {
        n00.setName("skipToLookahead");
        n00.getProperties().set("scaleToBounds", this.c);
        n00.getProperties().set("isEnabled", this.d);
    }

    public final a isEnabled() {
        return this.d;
    }

    @Override  // androidx.compose.ui.node.r0
    public w then(w w0) {
        return super.then(w0);
    }

    @Override
    public String toString() {
        return "SkipToLookaheadElement(scaleToBounds=" + this.c + ", isEnabled=" + this.d + ')';
    }

    public void update(SkipToLookaheadNode skipToLookaheadNode0) {
        skipToLookaheadNode0.setScaleToBounds(this.c);
        skipToLookaheadNode0.setEnabled(this.d);
    }

    @Override  // androidx.compose.ui.node.r0
    public void update(v v0) {
        this.update(((SkipToLookaheadNode)v0));
    }
}

