package androidx.compose.foundation.lazy.layout;

import U7.a;
import U7.l;
import U7.p;
import androidx.compose.animation.j0;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.ui.node.r0;
import androidx.compose.ui.platform.N0;
import androidx.compose.ui.v;
import androidx.compose.ui.w;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0015\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B5\u0012\f\u0010\u0005\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0007\u001A\u00020\u0006\u0012\u0006\u0010\t\u001A\u00020\b\u0012\u0006\u0010\u000B\u001A\u00020\n\u0012\u0006\u0010\f\u001A\u00020\n¢\u0006\u0004\b\r\u0010\u000EJ\u000F\u0010\u000F\u001A\u00020\u0002H\u0016¢\u0006\u0004\b\u000F\u0010\u0010J\u0017\u0010\u0013\u001A\u00020\u00122\u0006\u0010\u0011\u001A\u00020\u0002H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0013\u0010\u0016\u001A\u00020\u0012*\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001A\u0010\u001A\u001A\u00020\n2\b\u0010\u0019\u001A\u0004\u0018\u00010\u0018H\u0096\u0002¢\u0006\u0004\b\u001A\u0010\u001BJ\u000F\u0010\u001D\u001A\u00020\u001CH\u0016¢\u0006\u0004\b\u001D\u0010\u001ER\u001D\u0010\u0005\u001A\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006¢\u0006\f\n\u0004\b\u001F\u0010 \u001A\u0004\b!\u0010\"R\u0017\u0010\u0007\u001A\u00020\u00068\u0006¢\u0006\f\n\u0004\b#\u0010$\u001A\u0004\b%\u0010&R\u0017\u0010\t\u001A\u00020\b8\u0006¢\u0006\f\n\u0004\b\'\u0010(\u001A\u0004\b)\u0010*R\u0017\u0010\u000B\u001A\u00020\n8\u0006¢\u0006\f\n\u0004\b+\u0010,\u001A\u0004\b-\u0010.R\u0017\u0010\f\u001A\u00020\n8\u0006¢\u0006\f\n\u0004\b/\u0010,\u001A\u0004\b0\u0010.¨\u00061"}, d2 = {"Landroidx/compose/foundation/lazy/layout/LazyLayoutSemanticsModifier;", "Landroidx/compose/ui/node/r0;", "Landroidx/compose/foundation/lazy/layout/LazyLayoutSemanticsModifierNode;", "Lkotlin/Function0;", "Landroidx/compose/foundation/lazy/layout/J;", "itemProviderLambda", "Landroidx/compose/foundation/lazy/layout/e0;", "state", "Landroidx/compose/foundation/gestures/Orientation;", "orientation", "", "userScrollEnabled", "reverseScrolling", "<init>", "(LU7/a;Landroidx/compose/foundation/lazy/layout/e0;Landroidx/compose/foundation/gestures/Orientation;ZZ)V", "create", "()Landroidx/compose/foundation/lazy/layout/LazyLayoutSemanticsModifierNode;", "node", "Lkotlin/L;", "update", "(Landroidx/compose/foundation/lazy/layout/LazyLayoutSemanticsModifierNode;)V", "Landroidx/compose/ui/platform/N0;", "inspectableProperties", "(Landroidx/compose/ui/platform/N0;)V", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "c", "LU7/a;", "getItemProviderLambda", "()LU7/a;", "d", "Landroidx/compose/foundation/lazy/layout/e0;", "getState", "()Landroidx/compose/foundation/lazy/layout/e0;", "e", "Landroidx/compose/foundation/gestures/Orientation;", "getOrientation", "()Landroidx/compose/foundation/gestures/Orientation;", "f", "Z", "getUserScrollEnabled", "()Z", "g", "getReverseScrolling", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
final class LazyLayoutSemanticsModifier extends r0 {
    public final a c;
    public final e0 d;
    public final Orientation e;
    public final boolean f;
    public final boolean g;

    public LazyLayoutSemanticsModifier(a a0, e0 e00, Orientation orientation0, boolean z, boolean z1) {
        super();
        this.c = a0;
        this.d = e00;
        this.e = orientation0;
        this.f = z;
        this.g = z1;
    }

    @Override  // androidx.compose.ui.node.r0
    public boolean all(l l0) {
        return super.all(l0);
    }

    @Override  // androidx.compose.ui.node.r0
    public boolean any(l l0) {
        return super.any(l0);
    }

    public LazyLayoutSemanticsModifierNode create() {
        return new LazyLayoutSemanticsModifierNode(this.c, this.d, this.e, this.f, this.g);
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
        if(!(object0 instanceof LazyLayoutSemanticsModifier)) {
            return false;
        }
        if(this.c != ((LazyLayoutSemanticsModifier)object0).c) {
            return false;
        }
        if(!A.areEqual(this.d, ((LazyLayoutSemanticsModifier)object0).d)) {
            return false;
        }
        if(this.e != ((LazyLayoutSemanticsModifier)object0).e) {
            return false;
        }
        return this.f == ((LazyLayoutSemanticsModifier)object0).f ? this.g == ((LazyLayoutSemanticsModifier)object0).g : false;
    }

    @Override  // androidx.compose.ui.node.r0
    public Object foldIn(Object object0, p p0) {
        return super.foldIn(object0, p0);
    }

    @Override  // androidx.compose.ui.node.r0
    public Object foldOut(Object object0, p p0) {
        return super.foldOut(object0, p0);
    }

    public final a getItemProviderLambda() {
        return this.c;
    }

    public final Orientation getOrientation() {
        return this.e;
    }

    public final boolean getReverseScrolling() {
        return this.g;
    }

    public final e0 getState() {
        return this.d;
    }

    public final boolean getUserScrollEnabled() {
        return this.f;
    }

    @Override  // androidx.compose.ui.node.r0
    public int hashCode() {
        return Boolean.hashCode(this.g) + j0.f((this.e.hashCode() + (this.d.hashCode() + this.c.hashCode() * 0x1F) * 0x1F) * 0x1F, 0x1F, this.f);
    }

    @Override  // androidx.compose.ui.node.r0
    public void inspectableProperties(N0 n00) {
    }

    @Override  // androidx.compose.ui.node.r0
    public w then(w w0) {
        return super.then(w0);
    }

    public void update(LazyLayoutSemanticsModifierNode lazyLayoutSemanticsModifierNode0) {
        lazyLayoutSemanticsModifierNode0.update(this.c, this.d, this.e, this.f, this.g);
    }

    @Override  // androidx.compose.ui.node.r0
    public void update(v v0) {
        this.update(((LazyLayoutSemanticsModifierNode)v0));
    }
}

