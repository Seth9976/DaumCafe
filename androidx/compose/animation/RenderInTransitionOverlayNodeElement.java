package androidx.compose.animation;

import B.e;
import U7.a;
import U7.l;
import U7.p;
import androidx.compose.ui.node.r0;
import androidx.compose.ui.platform.N0;
import androidx.compose.ui.v;
import androidx.compose.ui.w;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000E\n\u0002\b\u0013\b\u0080\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001BA\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\f\u0010\u0007\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\t\u001A\u00020\b\u0012\u001A\u0010\u000E\u001A\u0016\u0012\u0004\u0012\u00020\u000B\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\r0\n\u00A2\u0006\u0004\b\u000F\u0010\u0010J\u000F\u0010\u0011\u001A\u00020\u0002H\u0016\u00A2\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001A\u00020\u00142\u0006\u0010\u0013\u001A\u00020\u0002H\u0016\u00A2\u0006\u0004\b\u0015\u0010\u0016J\u000F\u0010\u0018\u001A\u00020\u0017H\u0016\u00A2\u0006\u0004\b\u0018\u0010\u0019J\u001A\u0010\u001C\u001A\u00020\u00062\b\u0010\u001B\u001A\u0004\u0018\u00010\u001AH\u0096\u0002\u00A2\u0006\u0004\b\u001C\u0010\u001DJ\u0013\u0010\u001F\u001A\u00020\u0014*\u00020\u001EH\u0016\u00A2\u0006\u0004\b\u001F\u0010 J\u0010\u0010!\u001A\u00020\u0003H\u00C6\u0003\u00A2\u0006\u0004\b!\u0010\"J\u0016\u0010#\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005H\u00C6\u0003\u00A2\u0006\u0004\b#\u0010$J\u0010\u0010%\u001A\u00020\bH\u00C6\u0003\u00A2\u0006\u0004\b%\u0010&J$\u0010\'\u001A\u0016\u0012\u0004\u0012\u00020\u000B\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\r0\nH\u00C6\u0003\u00A2\u0006\u0004\b\'\u0010(JR\u0010)\u001A\u00020\u00002\b\b\u0002\u0010\u0004\u001A\u00020\u00032\u000E\b\u0002\u0010\u0007\u001A\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\t\u001A\u00020\b2\u001C\b\u0002\u0010\u000E\u001A\u0016\u0012\u0004\u0012\u00020\u000B\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\r0\nH\u00C6\u0001\u00A2\u0006\u0004\b)\u0010*J\u0010\u0010,\u001A\u00020+H\u00D6\u0001\u00A2\u0006\u0004\b,\u0010-R\"\u0010\u0004\u001A\u00020\u00038\u0006@\u0006X\u0086\u000E\u00A2\u0006\u0012\n\u0004\b.\u0010/\u001A\u0004\b0\u0010\"\"\u0004\b1\u00102R(\u0010\u0007\u001A\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006@\u0006X\u0086\u000E\u00A2\u0006\u0012\n\u0004\b3\u00104\u001A\u0004\b5\u0010$\"\u0004\b6\u00107R\u0017\u0010\t\u001A\u00020\b8\u0006\u00A2\u0006\f\n\u0004\b8\u00109\u001A\u0004\b:\u0010&R+\u0010\u000E\u001A\u0016\u0012\u0004\u0012\u00020\u000B\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\r0\n8\u0006\u00A2\u0006\f\n\u0004\b;\u0010<\u001A\u0004\b=\u0010(\u00A8\u0006>"}, d2 = {"Landroidx/compose/animation/RenderInTransitionOverlayNodeElement;", "Landroidx/compose/ui/node/r0;", "Landroidx/compose/animation/RenderInTransitionOverlayNode;", "Landroidx/compose/animation/SharedTransitionScopeImpl;", "sharedTransitionScope", "Lkotlin/Function0;", "", "renderInOverlay", "", "zIndexInOverlay", "Lkotlin/Function2;", "Landroidx/compose/ui/unit/LayoutDirection;", "Lg0/e;", "Landroidx/compose/ui/graphics/U0;", "clipInOverlay", "<init>", "(Landroidx/compose/animation/SharedTransitionScopeImpl;LU7/a;FLU7/p;)V", "create", "()Landroidx/compose/animation/RenderInTransitionOverlayNode;", "node", "Lkotlin/L;", "update", "(Landroidx/compose/animation/RenderInTransitionOverlayNode;)V", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Landroidx/compose/ui/platform/N0;", "inspectableProperties", "(Landroidx/compose/ui/platform/N0;)V", "component1", "()Landroidx/compose/animation/SharedTransitionScopeImpl;", "component2", "()LU7/a;", "component3", "()F", "component4", "()LU7/p;", "copy", "(Landroidx/compose/animation/SharedTransitionScopeImpl;LU7/a;FLU7/p;)Landroidx/compose/animation/RenderInTransitionOverlayNodeElement;", "", "toString", "()Ljava/lang/String;", "c", "Landroidx/compose/animation/SharedTransitionScopeImpl;", "getSharedTransitionScope", "setSharedTransitionScope", "(Landroidx/compose/animation/SharedTransitionScopeImpl;)V", "d", "LU7/a;", "getRenderInOverlay", "setRenderInOverlay", "(LU7/a;)V", "e", "F", "getZIndexInOverlay", "f", "LU7/p;", "getClipInOverlay", "animation_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
public final class RenderInTransitionOverlayNodeElement extends r0 {
    public static final int $stable;
    public SharedTransitionScopeImpl c;
    public a d;
    public final float e;
    public final p f;

    public RenderInTransitionOverlayNodeElement(SharedTransitionScopeImpl sharedTransitionScopeImpl0, a a0, float f, p p0) {
        super();
        this.c = sharedTransitionScopeImpl0;
        this.d = a0;
        this.e = f;
        this.f = p0;
    }

    @Override  // androidx.compose.ui.node.r0
    public boolean all(l l0) {
        return super.all(l0);
    }

    @Override  // androidx.compose.ui.node.r0
    public boolean any(l l0) {
        return super.any(l0);
    }

    public final SharedTransitionScopeImpl component1() {
        return this.c;
    }

    public final a component2() {
        return this.d;
    }

    public final float component3() {
        return this.e;
    }

    public final p component4() {
        return this.f;
    }

    public final RenderInTransitionOverlayNodeElement copy(SharedTransitionScopeImpl sharedTransitionScopeImpl0, a a0, float f, p p0) {
        return new RenderInTransitionOverlayNodeElement(sharedTransitionScopeImpl0, a0, f, p0);
    }

    public static RenderInTransitionOverlayNodeElement copy$default(RenderInTransitionOverlayNodeElement renderInTransitionOverlayNodeElement0, SharedTransitionScopeImpl sharedTransitionScopeImpl0, a a0, float f, p p0, int v, Object object0) {
        if((v & 1) != 0) {
            sharedTransitionScopeImpl0 = renderInTransitionOverlayNodeElement0.c;
        }
        if((v & 2) != 0) {
            a0 = renderInTransitionOverlayNodeElement0.d;
        }
        if((v & 4) != 0) {
            f = renderInTransitionOverlayNodeElement0.e;
        }
        if((v & 8) != 0) {
            p0 = renderInTransitionOverlayNodeElement0.f;
        }
        return renderInTransitionOverlayNodeElement0.copy(sharedTransitionScopeImpl0, a0, f, p0);
    }

    public RenderInTransitionOverlayNode create() {
        return new RenderInTransitionOverlayNode(this.c, this.d, this.e, this.f);
    }

    @Override  // androidx.compose.ui.node.r0
    public v create() {
        return this.create();
    }

    // 去混淆评级： 低(20)
    @Override  // androidx.compose.ui.node.r0
    public boolean equals(Object object0) {
        return object0 instanceof RenderInTransitionOverlayNodeElement && A.areEqual(this.c, ((RenderInTransitionOverlayNodeElement)object0).c) && this.d == ((RenderInTransitionOverlayNodeElement)object0).d && this.e == ((RenderInTransitionOverlayNodeElement)object0).e && this.f == ((RenderInTransitionOverlayNodeElement)object0).f;
    }

    @Override  // androidx.compose.ui.node.r0
    public Object foldIn(Object object0, p p0) {
        return super.foldIn(object0, p0);
    }

    @Override  // androidx.compose.ui.node.r0
    public Object foldOut(Object object0, p p0) {
        return super.foldOut(object0, p0);
    }

    public final p getClipInOverlay() {
        return this.f;
    }

    public final a getRenderInOverlay() {
        return this.d;
    }

    public final SharedTransitionScopeImpl getSharedTransitionScope() {
        return this.c;
    }

    public final float getZIndexInOverlay() {
        return this.e;
    }

    @Override  // androidx.compose.ui.node.r0
    public int hashCode() {
        return this.f.hashCode() + e.a(this.e, e.c(this.d, this.c.hashCode() * 0x1F, 0x1F), 0x1F);
    }

    @Override  // androidx.compose.ui.node.r0
    public void inspectableProperties(N0 n00) {
        n00.setName("renderInSharedTransitionOverlay");
        n00.getProperties().set("sharedTransitionScope", this.c);
        n00.getProperties().set("renderInOverlay", this.d);
        n00.getProperties().set("zIndexInOverlay", this.e);
        n00.getProperties().set("clipInOverlayDuringTransition", this.f);
    }

    public final void setRenderInOverlay(a a0) {
        this.d = a0;
    }

    public final void setSharedTransitionScope(SharedTransitionScopeImpl sharedTransitionScopeImpl0) {
        this.c = sharedTransitionScopeImpl0;
    }

    @Override  // androidx.compose.ui.node.r0
    public w then(w w0) {
        return super.then(w0);
    }

    @Override
    public String toString() {
        return "RenderInTransitionOverlayNodeElement(sharedTransitionScope=" + this.c + ", renderInOverlay=" + this.d + ", zIndexInOverlay=" + this.e + ", clipInOverlay=" + this.f + ')';
    }

    public void update(RenderInTransitionOverlayNode renderInTransitionOverlayNode0) {
        renderInTransitionOverlayNode0.setSharedScope(this.c);
        renderInTransitionOverlayNode0.setRenderInOverlay(this.d);
        renderInTransitionOverlayNode0.setZIndexInOverlay(this.e);
        renderInTransitionOverlayNode0.setClipInOverlay(this.f);
    }

    @Override  // androidx.compose.ui.node.r0
    public void update(v v0) {
        this.update(((RenderInTransitionOverlayNode)v0));
    }
}

