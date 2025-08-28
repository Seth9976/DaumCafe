package androidx.compose.animation;

import B.e;
import U7.a;
import U7.l;
import U7.p;
import androidx.compose.animation.core.Transition;
import androidx.compose.animation.core.t0;
import androidx.compose.ui.node.r0;
import androidx.compose.ui.platform.N0;
import androidx.compose.ui.v;
import androidx.compose.ui.w;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b%\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u009B\u0001\u0012\f\u0010\u0005\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u001E\u0010\t\u001A\u001A\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006R\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u001E\u0010\u000B\u001A\u001A\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006R\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u001E\u0010\f\u001A\u001A\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006R\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u000E\u001A\u00020\r\u0012\u0006\u0010\u0010\u001A\u00020\u000F\u0012\f\u0010\u0013\u001A\b\u0012\u0004\u0012\u00020\u00120\u0011\u0012\u0006\u0010\u0015\u001A\u00020\u0014\u00A2\u0006\u0004\b\u0016\u0010\u0017J\u000F\u0010\u0018\u001A\u00020\u0002H\u0016\u00A2\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001C\u001A\u00020\u001B2\u0006\u0010\u001A\u001A\u00020\u0002H\u0016\u00A2\u0006\u0004\b\u001C\u0010\u001DJ\u0013\u0010\u001F\u001A\u00020\u001B*\u00020\u001EH\u0016\u00A2\u0006\u0004\b\u001F\u0010 J\u0016\u0010!\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00C6\u0003\u00A2\u0006\u0004\b!\u0010\"J(\u0010#\u001A\u001A\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006R\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00C6\u0003\u00A2\u0006\u0004\b#\u0010$J(\u0010%\u001A\u001A\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006R\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00C6\u0003\u00A2\u0006\u0004\b%\u0010$J(\u0010&\u001A\u001A\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006R\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00C6\u0003\u00A2\u0006\u0004\b&\u0010$J\u0010\u0010\'\u001A\u00020\rH\u00C6\u0003\u00A2\u0006\u0004\b\'\u0010(J\u0010\u0010)\u001A\u00020\u000FH\u00C6\u0003\u00A2\u0006\u0004\b)\u0010*J\u0016\u0010+\u001A\b\u0012\u0004\u0012\u00020\u00120\u0011H\u00C6\u0003\u00A2\u0006\u0004\b+\u0010,J\u0010\u0010-\u001A\u00020\u0014H\u00C6\u0003\u00A2\u0006\u0004\b-\u0010.J\u00B4\u0001\u0010/\u001A\u00020\u00002\u000E\b\u0002\u0010\u0005\u001A\b\u0012\u0004\u0012\u00020\u00040\u00032 \b\u0002\u0010\t\u001A\u001A\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006R\b\u0012\u0004\u0012\u00020\u00040\u00032 \b\u0002\u0010\u000B\u001A\u001A\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006R\b\u0012\u0004\u0012\u00020\u00040\u00032 \b\u0002\u0010\f\u001A\u001A\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006R\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u000E\u001A\u00020\r2\b\b\u0002\u0010\u0010\u001A\u00020\u000F2\u000E\b\u0002\u0010\u0013\u001A\b\u0012\u0004\u0012\u00020\u00120\u00112\b\b\u0002\u0010\u0015\u001A\u00020\u0014H\u00C6\u0001\u00A2\u0006\u0004\b/\u00100J\u0010\u00102\u001A\u000201H\u00D6\u0001\u00A2\u0006\u0004\b2\u00103J\u0010\u00105\u001A\u000204H\u00D6\u0001\u00A2\u0006\u0004\b5\u00106J\u001A\u00109\u001A\u00020\u00122\b\u00108\u001A\u0004\u0018\u000107H\u00D6\u0003\u00A2\u0006\u0004\b9\u0010:R\u001D\u0010\u0005\u001A\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006\u00A2\u0006\f\n\u0004\b;\u0010<\u001A\u0004\b=\u0010\"R:\u0010\t\u001A\u001A\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006R\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006@\u0006X\u0086\u000E\u00A2\u0006\u0012\n\u0004\b>\u0010?\u001A\u0004\b@\u0010$\"\u0004\bA\u0010BR:\u0010\u000B\u001A\u001A\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006R\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006@\u0006X\u0086\u000E\u00A2\u0006\u0012\n\u0004\bC\u0010?\u001A\u0004\bD\u0010$\"\u0004\bE\u0010BR:\u0010\f\u001A\u001A\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006R\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006@\u0006X\u0086\u000E\u00A2\u0006\u0012\n\u0004\bF\u0010?\u001A\u0004\bG\u0010$\"\u0004\bH\u0010BR\"\u0010\u000E\u001A\u00020\r8\u0006@\u0006X\u0086\u000E\u00A2\u0006\u0012\n\u0004\bI\u0010J\u001A\u0004\bK\u0010(\"\u0004\bL\u0010MR\"\u0010\u0010\u001A\u00020\u000F8\u0006@\u0006X\u0086\u000E\u00A2\u0006\u0012\n\u0004\bN\u0010O\u001A\u0004\bP\u0010*\"\u0004\bQ\u0010RR(\u0010\u0013\u001A\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006@\u0006X\u0086\u000E\u00A2\u0006\u0012\n\u0004\bS\u0010T\u001A\u0004\b\u0013\u0010,\"\u0004\bU\u0010VR\"\u0010\u0015\u001A\u00020\u00148\u0006@\u0006X\u0086\u000E\u00A2\u0006\u0012\n\u0004\bW\u0010X\u001A\u0004\bY\u0010.\"\u0004\bZ\u0010[\u00A8\u0006\\"}, d2 = {"Landroidx/compose/animation/EnterExitTransitionElement;", "Landroidx/compose/ui/node/r0;", "Landroidx/compose/animation/EnterExitTransitionModifierNode;", "Landroidx/compose/animation/core/Transition;", "Landroidx/compose/animation/EnterExitState;", "transition", "Landroidx/compose/animation/core/t0;", "Lg0/A;", "Landroidx/compose/animation/core/j;", "sizeAnimation", "Lg0/u;", "offsetAnimation", "slideAnimation", "Landroidx/compose/animation/x;", "enter", "Landroidx/compose/animation/A;", "exit", "Lkotlin/Function0;", "", "isEnabled", "Landroidx/compose/animation/G;", "graphicsLayerBlock", "<init>", "(Landroidx/compose/animation/core/Transition;Landroidx/compose/animation/core/t0;Landroidx/compose/animation/core/t0;Landroidx/compose/animation/core/t0;Landroidx/compose/animation/x;Landroidx/compose/animation/A;LU7/a;Landroidx/compose/animation/G;)V", "create", "()Landroidx/compose/animation/EnterExitTransitionModifierNode;", "node", "Lkotlin/L;", "update", "(Landroidx/compose/animation/EnterExitTransitionModifierNode;)V", "Landroidx/compose/ui/platform/N0;", "inspectableProperties", "(Landroidx/compose/ui/platform/N0;)V", "component1", "()Landroidx/compose/animation/core/Transition;", "component2", "()Landroidx/compose/animation/core/t0;", "component3", "component4", "component5", "()Landroidx/compose/animation/x;", "component6", "()Landroidx/compose/animation/A;", "component7", "()LU7/a;", "component8", "()Landroidx/compose/animation/G;", "copy", "(Landroidx/compose/animation/core/Transition;Landroidx/compose/animation/core/t0;Landroidx/compose/animation/core/t0;Landroidx/compose/animation/core/t0;Landroidx/compose/animation/x;Landroidx/compose/animation/A;LU7/a;Landroidx/compose/animation/G;)Landroidx/compose/animation/EnterExitTransitionElement;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "c", "Landroidx/compose/animation/core/Transition;", "getTransition", "d", "Landroidx/compose/animation/core/t0;", "getSizeAnimation", "setSizeAnimation", "(Landroidx/compose/animation/core/t0;)V", "e", "getOffsetAnimation", "setOffsetAnimation", "f", "getSlideAnimation", "setSlideAnimation", "g", "Landroidx/compose/animation/x;", "getEnter", "setEnter", "(Landroidx/compose/animation/x;)V", "h", "Landroidx/compose/animation/A;", "getExit", "setExit", "(Landroidx/compose/animation/A;)V", "i", "LU7/a;", "setEnabled", "(LU7/a;)V", "j", "Landroidx/compose/animation/G;", "getGraphicsLayerBlock", "setGraphicsLayerBlock", "(Landroidx/compose/animation/G;)V", "animation_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
final class EnterExitTransitionElement extends r0 {
    public final Transition c;
    public t0 d;
    public t0 e;
    public t0 f;
    public x g;
    public A h;
    public a i;
    public G j;

    public EnterExitTransitionElement(Transition transition0, t0 t00, t0 t01, t0 t02, x x0, A a0, a a1, G g0) {
        super();
        this.c = transition0;
        this.d = t00;
        this.e = t01;
        this.f = t02;
        this.g = x0;
        this.h = a0;
        this.i = a1;
        this.j = g0;
    }

    @Override  // androidx.compose.ui.node.r0
    public boolean all(l l0) {
        return super.all(l0);
    }

    @Override  // androidx.compose.ui.node.r0
    public boolean any(l l0) {
        return super.any(l0);
    }

    public final Transition component1() {
        return this.c;
    }

    public final t0 component2() {
        return this.d;
    }

    public final t0 component3() {
        return this.e;
    }

    public final t0 component4() {
        return this.f;
    }

    public final x component5() {
        return this.g;
    }

    public final A component6() {
        return this.h;
    }

    public final a component7() {
        return this.i;
    }

    public final G component8() {
        return this.j;
    }

    public final EnterExitTransitionElement copy(Transition transition0, t0 t00, t0 t01, t0 t02, x x0, A a0, a a1, G g0) {
        return new EnterExitTransitionElement(transition0, t00, t01, t02, x0, a0, a1, g0);
    }

    public static EnterExitTransitionElement copy$default(EnterExitTransitionElement enterExitTransitionElement0, Transition transition0, t0 t00, t0 t01, t0 t02, x x0, A a0, a a1, G g0, int v, Object object0) {
        Transition transition1 = (v & 1) == 0 ? transition0 : enterExitTransitionElement0.c;
        t0 t03 = (v & 2) == 0 ? t00 : enterExitTransitionElement0.d;
        t0 t04 = (v & 4) == 0 ? t01 : enterExitTransitionElement0.e;
        t0 t05 = (v & 8) == 0 ? t02 : enterExitTransitionElement0.f;
        x x1 = (v & 16) == 0 ? x0 : enterExitTransitionElement0.g;
        A a2 = (v & 0x20) == 0 ? a0 : enterExitTransitionElement0.h;
        a a3 = (v & 0x40) == 0 ? a1 : enterExitTransitionElement0.i;
        return (v & 0x80) == 0 ? enterExitTransitionElement0.copy(transition1, t03, t04, t05, x1, a2, a3, g0) : enterExitTransitionElement0.copy(transition1, t03, t04, t05, x1, a2, a3, enterExitTransitionElement0.j);
    }

    public EnterExitTransitionModifierNode create() {
        return new EnterExitTransitionModifierNode(this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j);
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
        if(!(object0 instanceof EnterExitTransitionElement)) {
            return false;
        }
        if(!kotlin.jvm.internal.A.areEqual(this.c, ((EnterExitTransitionElement)object0).c)) {
            return false;
        }
        if(!kotlin.jvm.internal.A.areEqual(this.d, ((EnterExitTransitionElement)object0).d)) {
            return false;
        }
        if(!kotlin.jvm.internal.A.areEqual(this.e, ((EnterExitTransitionElement)object0).e)) {
            return false;
        }
        if(!kotlin.jvm.internal.A.areEqual(this.f, ((EnterExitTransitionElement)object0).f)) {
            return false;
        }
        if(!kotlin.jvm.internal.A.areEqual(this.g, ((EnterExitTransitionElement)object0).g)) {
            return false;
        }
        if(!kotlin.jvm.internal.A.areEqual(this.h, ((EnterExitTransitionElement)object0).h)) {
            return false;
        }
        return kotlin.jvm.internal.A.areEqual(this.i, ((EnterExitTransitionElement)object0).i) ? kotlin.jvm.internal.A.areEqual(this.j, ((EnterExitTransitionElement)object0).j) : false;
    }

    @Override  // androidx.compose.ui.node.r0
    public Object foldIn(Object object0, p p0) {
        return super.foldIn(object0, p0);
    }

    @Override  // androidx.compose.ui.node.r0
    public Object foldOut(Object object0, p p0) {
        return super.foldOut(object0, p0);
    }

    public final x getEnter() {
        return this.g;
    }

    public final A getExit() {
        return this.h;
    }

    public final G getGraphicsLayerBlock() {
        return this.j;
    }

    public final t0 getOffsetAnimation() {
        return this.e;
    }

    public final t0 getSizeAnimation() {
        return this.d;
    }

    public final t0 getSlideAnimation() {
        return this.f;
    }

    public final Transition getTransition() {
        return this.c;
    }

    @Override  // androidx.compose.ui.node.r0
    public int hashCode() {
        int v = this.c.hashCode();
        int v1 = 0;
        int v2 = this.d == null ? 0 : this.d.hashCode();
        int v3 = this.e == null ? 0 : this.e.hashCode();
        t0 t00 = this.f;
        if(t00 != null) {
            v1 = t00.hashCode();
        }
        return this.j.hashCode() + e.c(this.i, (this.h.hashCode() + (this.g.hashCode() + (((v * 0x1F + v2) * 0x1F + v3) * 0x1F + v1) * 0x1F) * 0x1F) * 0x1F, 0x1F);
    }

    @Override  // androidx.compose.ui.node.r0
    public void inspectableProperties(N0 n00) {
        n00.setName("enterExitTransition");
        n00.getProperties().set("transition", this.c);
        n00.getProperties().set("sizeAnimation", this.d);
        n00.getProperties().set("offsetAnimation", this.e);
        n00.getProperties().set("slideAnimation", this.f);
        n00.getProperties().set("enter", this.g);
        n00.getProperties().set("exit", this.h);
        n00.getProperties().set("graphicsLayerBlock", this.j);
    }

    public final a isEnabled() {
        return this.i;
    }

    public final void setEnabled(a a0) {
        this.i = a0;
    }

    public final void setEnter(x x0) {
        this.g = x0;
    }

    public final void setExit(A a0) {
        this.h = a0;
    }

    public final void setGraphicsLayerBlock(G g0) {
        this.j = g0;
    }

    public final void setOffsetAnimation(t0 t00) {
        this.e = t00;
    }

    public final void setSizeAnimation(t0 t00) {
        this.d = t00;
    }

    public final void setSlideAnimation(t0 t00) {
        this.f = t00;
    }

    @Override  // androidx.compose.ui.node.r0
    public w then(w w0) {
        return super.then(w0);
    }

    @Override
    public String toString() {
        return "EnterExitTransitionElement(transition=" + this.c + ", sizeAnimation=" + this.d + ", offsetAnimation=" + this.e + ", slideAnimation=" + this.f + ", enter=" + this.g + ", exit=" + this.h + ", isEnabled=" + this.i + ", graphicsLayerBlock=" + this.j + ')';
    }

    public void update(EnterExitTransitionModifierNode enterExitTransitionModifierNode0) {
        enterExitTransitionModifierNode0.setTransition(this.c);
        enterExitTransitionModifierNode0.setSizeAnimation(this.d);
        enterExitTransitionModifierNode0.setOffsetAnimation(this.e);
        enterExitTransitionModifierNode0.setSlideAnimation(this.f);
        enterExitTransitionModifierNode0.setEnter(this.g);
        enterExitTransitionModifierNode0.setExit(this.h);
        enterExitTransitionModifierNode0.setEnabled(this.i);
        enterExitTransitionModifierNode0.setGraphicsLayerBlock(this.j);
    }

    @Override  // androidx.compose.ui.node.r0
    public void update(v v0) {
        this.update(((EnterExitTransitionModifierNode)v0));
    }
}

