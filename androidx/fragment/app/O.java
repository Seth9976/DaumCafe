package androidx.fragment.app;

import kotlin.jvm.internal.A;

public final class o extends k {
    public final Object b;
    public final boolean c;
    public final Object d;

    public o(j1 j10, boolean z, boolean z1) {
        A.checkNotNullParameter(j10, "operation");
        Object object1;
        boolean z2;
        Object object0;
        super(j10);
        SpecialEffectsController.Operation.State specialEffectsController$Operation$State0 = SpecialEffectsController.Operation.State.VISIBLE;
        if(j10.getFinalState() == specialEffectsController$Operation$State0) {
            J j0 = j10.getFragment();
            object0 = z ? j0.getReenterTransition() : j0.getEnterTransition();
        }
        else {
            J j1 = j10.getFragment();
            object0 = z ? j1.getReturnTransition() : j1.getExitTransition();
        }
        this.b = object0;
        if(j10.getFinalState() != specialEffectsController$Operation$State0) {
            z2 = true;
        }
        else if(z) {
            z2 = j10.getFragment().getAllowReturnTransitionOverlap();
        }
        else {
            z2 = j10.getFragment().getAllowEnterTransitionOverlap();
        }
        this.c = z2;
        if(!z1) {
            object1 = null;
        }
        else if(z) {
            object1 = j10.getFragment().getSharedElementReturnTransition();
        }
        else {
            object1 = j10.getFragment().getSharedElementEnterTransition();
        }
        this.d = object1;
    }

    public final Z0 a(Object object0) {
        if(object0 == null) {
            return null;
        }
        Z0 z00 = R0.PLATFORM_IMPL;
        if(z00 != null && z00.canHandle(object0)) {
            return z00;
        }
        Z0 z01 = R0.SUPPORT_IMPL;
        if(z01 == null || !z01.canHandle(object0)) {
            throw new IllegalArgumentException("Transition " + object0 + " for fragment " + this.getOperation().getFragment() + " is not a valid framework Transition or AndroidX Transition");
        }
        return z01;
    }

    public final Z0 getHandlingImpl() {
        Object object0 = this.b;
        Z0 z00 = this.a(object0);
        Object object1 = this.d;
        Z0 z01 = this.a(object1);
        if(z00 != null && z01 != null && z00 != z01) {
            throw new IllegalArgumentException(("Mixing framework transitions and AndroidX transitions is not allowed. Fragment " + this.getOperation().getFragment() + " returned Transition " + object0 + " which uses a different Transition  type than its shared element transition " + object1).toString());
        }
        return z00 == null ? z01 : z00;
    }

    public final Object getSharedElementTransition() {
        return this.d;
    }

    public final Object getTransition() {
        return this.b;
    }

    public final boolean hasSharedElementTransition() {
        return this.d != null;
    }

    public final boolean isOverlapAllowed() {
        return this.c;
    }
}

