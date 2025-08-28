package androidx.compose.animation;

import U7.l;
import U7.q;
import androidx.compose.animation.core.H0;
import androidx.compose.animation.core.Transition;
import androidx.compose.animation.core.TransitionKt;
import androidx.compose.animation.core.b0;
import androidx.compose.animation.core.t0;
import androidx.compose.runtime.n;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.w;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.M;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001A\u00020\u0001\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u000B¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"T", "Landroidx/compose/ui/w;", "invoke", "(Landroidx/compose/ui/w;Landroidx/compose/runtime/o;I)Landroidx/compose/ui/w;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class SharedTransitionScopeImpl.sharedBoundsImpl.1 extends Lambda implements q {
    final m $boundsTransform;
    final Q $clipInOverlayDuringTransition;
    final Transition $parentTransition;
    final V $placeHolderSize;
    final boolean $renderInOverlayDuringTransition;
    final boolean $renderOnlyWhenVisible;
    final Y $sharedContentState;
    final l $visible;
    final float $zIndexInOverlay;

    public SharedTransitionScopeImpl.sharedBoundsImpl.1(Y y0, Transition transition0, l l0, SharedTransitionScopeImpl sharedTransitionScopeImpl0, V v0, boolean z, Q q0, float f, boolean z1, m m0) {
        this.$sharedContentState = y0;
        this.$parentTransition = transition0;
        this.$visible = l0;
        SharedTransitionScopeImpl.this = sharedTransitionScopeImpl0;
        this.$placeHolderSize = v0;
        this.$renderOnlyWhenVisible = z;
        this.$clipInOverlayDuringTransition = q0;
        this.$zIndexInOverlay = f;
        this.$renderInOverlayDuringTransition = z1;
        this.$boundsTransform = m0;
        super(3);
    }

    public final w invoke(w w0, o o0, int v) {
        Transition transition1;
        s s0 = (s)o0;
        s0.startReplaceGroup(0x921EBE6F);
        Object object0 = this.$sharedContentState.getKey();
        s0.startMovableGroup(0xEA8FCA61, object0);
        SharedTransitionScopeImpl sharedTransitionScopeImpl0 = SharedTransitionScopeImpl.this;
        Object object1 = s0.rememberedValue();
        n n0 = o.Companion;
        if(object1 == n0.getEmpty()) {
            object1 = SharedTransitionScopeImpl.access$sharedElementsFor(sharedTransitionScopeImpl0, object0);
            s0.updateRememberedValue(object1);
        }
        s0.startMovableGroup(0xEA8FD60E, this.$parentTransition);
        boolean z = false;
        if(this.$parentTransition == null) {
            s0.startReplaceGroup(1735245009);
            A.checkNotNull(this.$visible, "null cannot be cast to non-null type kotlin.Function1<kotlin.Unit, kotlin.Boolean>");
            Boolean boolean1 = (Boolean)((l)M.beforeCheckcastToFunctionOfArity(this.$visible, 1)).invoke(L.INSTANCE);
            boolean z2 = boolean1.booleanValue();
            Object object5 = s0.rememberedValue();
            if(object5 == n0.getEmpty()) {
                if(((SharedElement)object1).getCurrentBounds() == null) {
                    z = z2;
                }
                else if(!z2) {
                    z = true;
                }
                object5 = new b0(Boolean.valueOf(z));
                s0.updateRememberedValue(object5);
            }
            ((b0)object5).setTargetState(boolean1);
            transition1 = TransitionKt.rememberTransition(((b0)object5), null, s0, b0.$stable, 2);
        }
        else {
            s0.startReplaceGroup(1735101820);
            Transition transition0 = this.$parentTransition;
            String s1 = object0.toString();
            l l0 = this.$visible;
            boolean z1 = s0.changed(transition0);
            Object object2 = s0.rememberedValue();
            if(z1 || object2 == n0.getEmpty()) {
                object2 = transition0.getCurrentState();
                s0.updateRememberedValue(object2);
            }
            if(transition0.isSeeking()) {
                object2 = transition0.getCurrentState();
            }
            s0.startReplaceGroup(0x4F4141D1);
            Boolean boolean0 = (Boolean)l0.invoke(object2);
            boolean0.booleanValue();
            s0.endReplaceGroup();
            Object object3 = transition0.getTargetState();
            s0.startReplaceGroup(0x4F4141D1);
            Object object4 = l0.invoke(object3);
            ((Boolean)object4).booleanValue();
            s0.endReplaceGroup();
            transition1 = TransitionKt.createChildTransitionInternal(transition0, boolean0, ((Boolean)object4), s1, s0, 0);
        }
        s0.endReplaceGroup();
        s0.startMovableGroup(0xEA906D16, Boolean.valueOf(SharedTransitionScopeImpl.this.isTransitionActive()));
        t0 t00 = TransitionKt.createDeferredAnimation(transition1, H0.getVectorConverter(O.l.Companion), null, s0, 0, 2);
        s0.endMovableGroup();
        boolean z3 = s0.changed(transition1);
        SharedTransitionScopeImpl sharedTransitionScopeImpl1 = SharedTransitionScopeImpl.this;
        m m0 = this.$boundsTransform;
        Object object6 = s0.rememberedValue();
        if(z3 || object6 == n0.getEmpty()) {
            object6 = new BoundsAnimation(sharedTransitionScopeImpl1, transition1, t00, m0);
            s0.updateRememberedValue(object6);
        }
        ((BoundsAnimation)object6).updateAnimation(t00, this.$boundsTransform);
        s0.endMovableGroup();
        SharedElementInternalState sharedElementInternalState0 = SharedTransitionScopeImpl.access$rememberSharedElementState(SharedTransitionScopeImpl.this, ((SharedElement)object1), ((BoundsAnimation)object6), this.$placeHolderSize, this.$renderOnlyWhenVisible, this.$sharedContentState, this.$clipInOverlayDuringTransition, this.$zIndexInOverlay, this.$renderInOverlayDuringTransition, s0, 0);
        s0.endMovableGroup();
        w w1 = w0.then(new SharedBoundsNodeElement(sharedElementInternalState0));
        s0.endReplaceGroup();
        return w1;
    }

    @Override  // U7.q
    public Object invoke(Object object0, Object object1, Object object2) {
        return this.invoke(((w)object0), ((o)object1), ((Number)object2).intValue());
    }
}

