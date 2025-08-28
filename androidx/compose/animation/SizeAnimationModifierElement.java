package androidx.compose.animation;

import U7.l;
import U7.p;
import androidx.compose.animation.core.H;
import androidx.compose.ui.g;
import androidx.compose.ui.node.r0;
import androidx.compose.ui.platform.N0;
import androidx.compose.ui.v;
import androidx.compose.ui.w;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000B\n\u0002\b\f\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B9\u0012\f\u0010\u0005\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0007\u001A\u00020\u0006\u0012\u001A\u0010\n\u001A\u0016\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u00A2\u0006\u0004\b\u000B\u0010\fJ\u000F\u0010\r\u001A\u00020\u0002H\u0016\u00A2\u0006\u0004\b\r\u0010\u000EJ\u0017\u0010\u0010\u001A\u00020\t2\u0006\u0010\u000F\u001A\u00020\u0002H\u0016\u00A2\u0006\u0004\b\u0010\u0010\u0011J\u0013\u0010\u0013\u001A\u00020\t*\u00020\u0012H\u0016\u00A2\u0006\u0004\b\u0013\u0010\u0014J\u0016\u0010\u0015\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00C6\u0003\u00A2\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001A\u00020\u0006H\u00C6\u0003\u00A2\u0006\u0004\b\u0017\u0010\u0018J$\u0010\u0019\u001A\u0016\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\t\u0018\u00010\bH\u00C6\u0003\u00A2\u0006\u0004\b\u0019\u0010\u001AJH\u0010\u001B\u001A\u00020\u00002\u000E\b\u0002\u0010\u0005\u001A\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0007\u001A\u00020\u00062\u001C\b\u0002\u0010\n\u001A\u0016\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\t\u0018\u00010\bH\u00C6\u0001\u00A2\u0006\u0004\b\u001B\u0010\u001CJ\u0010\u0010\u001E\u001A\u00020\u001DH\u00D6\u0001\u00A2\u0006\u0004\b\u001E\u0010\u001FJ\u0010\u0010!\u001A\u00020 H\u00D6\u0001\u00A2\u0006\u0004\b!\u0010\"J\u001A\u0010&\u001A\u00020%2\b\u0010$\u001A\u0004\u0018\u00010#H\u00D6\u0003\u00A2\u0006\u0004\b&\u0010\'R\u001D\u0010\u0005\u001A\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006\u00A2\u0006\f\n\u0004\b(\u0010)\u001A\u0004\b*\u0010\u0016R\u0017\u0010\u0007\u001A\u00020\u00068\u0006\u00A2\u0006\f\n\u0004\b+\u0010,\u001A\u0004\b-\u0010\u0018R+\u0010\n\u001A\u0016\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0006\u00A2\u0006\f\n\u0004\b.\u0010/\u001A\u0004\b0\u0010\u001A\u00A8\u00061"}, d2 = {"Landroidx/compose/animation/SizeAnimationModifierElement;", "Landroidx/compose/ui/node/r0;", "Landroidx/compose/animation/SizeAnimationModifierNode;", "Landroidx/compose/animation/core/H;", "Lg0/A;", "animationSpec", "Landroidx/compose/ui/g;", "alignment", "Lkotlin/Function2;", "Lkotlin/L;", "finishedListener", "<init>", "(Landroidx/compose/animation/core/H;Landroidx/compose/ui/g;LU7/p;)V", "create", "()Landroidx/compose/animation/SizeAnimationModifierNode;", "node", "update", "(Landroidx/compose/animation/SizeAnimationModifierNode;)V", "Landroidx/compose/ui/platform/N0;", "inspectableProperties", "(Landroidx/compose/ui/platform/N0;)V", "component1", "()Landroidx/compose/animation/core/H;", "component2", "()Landroidx/compose/ui/g;", "component3", "()LU7/p;", "copy", "(Landroidx/compose/animation/core/H;Landroidx/compose/ui/g;LU7/p;)Landroidx/compose/animation/SizeAnimationModifierElement;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "c", "Landroidx/compose/animation/core/H;", "getAnimationSpec", "d", "Landroidx/compose/ui/g;", "getAlignment", "e", "LU7/p;", "getFinishedListener", "animation_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
final class SizeAnimationModifierElement extends r0 {
    public final H c;
    public final g d;
    public final p e;

    public SizeAnimationModifierElement(H h0, g g0, p p0) {
        super();
        this.c = h0;
        this.d = g0;
        this.e = p0;
    }

    @Override  // androidx.compose.ui.node.r0
    public boolean all(l l0) {
        return super.all(l0);
    }

    @Override  // androidx.compose.ui.node.r0
    public boolean any(l l0) {
        return super.any(l0);
    }

    public final H component1() {
        return this.c;
    }

    public final g component2() {
        return this.d;
    }

    public final p component3() {
        return this.e;
    }

    public final SizeAnimationModifierElement copy(H h0, g g0, p p0) {
        return new SizeAnimationModifierElement(h0, g0, p0);
    }

    public static SizeAnimationModifierElement copy$default(SizeAnimationModifierElement sizeAnimationModifierElement0, H h0, g g0, p p0, int v, Object object0) {
        if((v & 1) != 0) {
            h0 = sizeAnimationModifierElement0.c;
        }
        if((v & 2) != 0) {
            g0 = sizeAnimationModifierElement0.d;
        }
        if((v & 4) != 0) {
            p0 = sizeAnimationModifierElement0.e;
        }
        return sizeAnimationModifierElement0.copy(h0, g0, p0);
    }

    public SizeAnimationModifierNode create() {
        return new SizeAnimationModifierNode(this.c, this.d, this.e);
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
        if(!(object0 instanceof SizeAnimationModifierElement)) {
            return false;
        }
        if(!A.areEqual(this.c, ((SizeAnimationModifierElement)object0).c)) {
            return false;
        }
        return A.areEqual(this.d, ((SizeAnimationModifierElement)object0).d) ? A.areEqual(this.e, ((SizeAnimationModifierElement)object0).e) : false;
    }

    @Override  // androidx.compose.ui.node.r0
    public Object foldIn(Object object0, p p0) {
        return super.foldIn(object0, p0);
    }

    @Override  // androidx.compose.ui.node.r0
    public Object foldOut(Object object0, p p0) {
        return super.foldOut(object0, p0);
    }

    public final g getAlignment() {
        return this.d;
    }

    public final H getAnimationSpec() {
        return this.c;
    }

    public final p getFinishedListener() {
        return this.e;
    }

    @Override  // androidx.compose.ui.node.r0
    public int hashCode() {
        int v = this.c.hashCode();
        int v1 = this.d.hashCode();
        return this.e == null ? (v1 + v * 0x1F) * 0x1F : (v1 + v * 0x1F) * 0x1F + this.e.hashCode();
    }

    @Override  // androidx.compose.ui.node.r0
    public void inspectableProperties(N0 n00) {
        n00.setName("animateContentSize");
        n00.getProperties().set("animationSpec", this.c);
        n00.getProperties().set("alignment", this.d);
        n00.getProperties().set("finishedListener", this.e);
    }

    @Override  // androidx.compose.ui.node.r0
    public w then(w w0) {
        return super.then(w0);
    }

    @Override
    public String toString() {
        return "SizeAnimationModifierElement(animationSpec=" + this.c + ", alignment=" + this.d + ", finishedListener=" + this.e + ')';
    }

    public void update(SizeAnimationModifierNode sizeAnimationModifierNode0) {
        sizeAnimationModifierNode0.setAnimationSpec(this.c);
        sizeAnimationModifierNode0.setListener(this.e);
        sizeAnimationModifierNode0.setAlignment(this.d);
    }

    @Override  // androidx.compose.ui.node.r0
    public void update(v v0) {
        this.update(((SizeAnimationModifierNode)v0));
    }
}

