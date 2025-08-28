package androidx.compose.animation;

import O.i;
import O.m;
import O.r;
import U7.a;
import U7.l;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.N1;
import androidx.compose.runtime.S1;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import kotlin.L;
import kotlin.jvm.internal.A;

public final class SharedElement {
    public static final int $stable = 8;
    public final Object a;
    public final SharedTransitionScopeImpl b;
    public final D0 c;
    public final D0 d;
    public final D0 e;
    public SharedElementInternalState f;
    public final SnapshotStateList g;
    public final l h;
    public final a i;

    public SharedElement(Object object0, SharedTransitionScopeImpl sharedTransitionScopeImpl0) {
        super();
        this.a = object0;
        this.b = sharedTransitionScopeImpl0;
        this.c = S1.mutableStateOf$default(null, null, 2, null);
        this.d = S1.mutableStateOf$default(Boolean.FALSE, null, 2, null);
        this.e = S1.mutableStateOf$default(null, null, 2, null);
        this.g = N1.mutableStateListOf();
        this.h = new l() {
            {
                SharedElement.this = sharedElement0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((SharedElement)object0));
                return L.INSTANCE;
            }

            public final void invoke(SharedElement sharedElement0) {
                SharedElement.this.updateMatch();
            }
        };
        this.i = new a() {
            {
                SharedElement.this = sharedElement0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                this.invoke();
                return L.INSTANCE;
            }

            public final void invoke() {
                SharedElement.access$hasVisibleContent(SharedElement.this);
            }
        };
    }

    public final boolean a() {
        SnapshotStateList snapshotStateList0 = this.g;
        int v = snapshotStateList0.size();
        for(int v1 = 0; v1 < v; ++v1) {
            if(((SharedElementInternalState)snapshotStateList0.get(v1)).getBoundsAnimation().getTarget()) {
                return true;
            }
        }
        return false;
    }

    public static final boolean access$hasVisibleContent(SharedElement sharedElement0) {
        return sharedElement0.a();
    }

    public final void addState(SharedElementInternalState sharedElementInternalState0) {
        this.g.add(sharedElementInternalState0);
        SharedTransitionScopeKt.getSharedTransitionObserver().observeReads(this, this.h, this.i);
    }

    public final O.l getCurrentBounds() {
        return (O.l)this.e.getValue();
    }

    public final boolean getFoundMatch() {
        return ((Boolean)this.d.getValue()).booleanValue();
    }

    public final Object getKey() {
        return this.a;
    }

    public final SharedTransitionScopeImpl getScope() {
        return this.b;
    }

    public final SnapshotStateList getStates() {
        return this.g;
    }

    public final O.l getTargetBounds() {
        SharedElementInternalState sharedElementInternalState0 = this.f;
        O.l l0 = sharedElementInternalState0 == null ? null : m.Rect-tz77jQw(sharedElementInternalState0.calculateLookaheadOffset-F1C5BW0(), sharedElementInternalState0.getNonNullLookaheadSize-NH-jbRc());
        this.c.setValue(l0);
        return (O.l)this.c.getValue();
    }

    public final SharedElementInternalState getTargetBoundsProvider$animation_release() {
        return this.f;
    }

    public final boolean isAnimating() {
        SnapshotStateList snapshotStateList0 = this.g;
        int v = snapshotStateList0.size();
        for(int v1 = 0; v1 < v; ++v1) {
            if(((SharedElementInternalState)snapshotStateList0.get(v1)).getBoundsAnimation().isRunning()) {
                return this.getFoundMatch();
            }
        }
        return false;
    }

    public final void onLookaheadResult-v_w8tDc(SharedElementInternalState sharedElementInternalState0, long v, long v1) {
        if(sharedElementInternalState0.getBoundsAnimation().getTarget()) {
            this.f = sharedElementInternalState0;
            D0 d00 = this.c;
            O.l l0 = (O.l)d00.getValue();
            r r0 = null;
            i i0 = l0 == null ? null : i.box-impl(l0.getTopLeft-F1C5BW0());
            if((i0 == null ? false : i.equals-impl0(i0.unbox-impl(), v1))) {
                O.l l1 = (O.l)d00.getValue();
                if(l1 != null) {
                    r0 = r.box-impl(l1.getSize-NH-jbRc());
                }
                if(!(r0 == null ? false : r.equals-impl0(r0.unbox-impl(), v))) {
                    goto label_12;
                }
            }
            else {
            label_12:
                O.l l2 = m.Rect-tz77jQw(v1, v);
                d00.setValue(l2);
                SnapshotStateList snapshotStateList0 = this.g;
                int v3 = snapshotStateList0.size();
                for(int v2 = 0; v2 < v3; ++v2) {
                    BoundsAnimation boundsAnimation0 = ((SharedElementInternalState)snapshotStateList0.get(v2)).getBoundsAnimation();
                    O.l l3 = this.getCurrentBounds();
                    A.checkNotNull(l3);
                    boundsAnimation0.animate(l3, l2);
                }
            }
        }
    }

    public final void onSharedTransitionFinished() {
        boolean z = this.g.size() > 1 && this.a();
        this.d.setValue(Boolean.valueOf(z));
        this.c.setValue(null);
    }

    public final void removeState(SharedElementInternalState sharedElementInternalState0) {
        this.g.remove(sharedElementInternalState0);
        if(this.g.isEmpty()) {
            this.updateMatch();
            SharedTransitionScopeKt.getSharedTransitionObserver().clear(this);
            return;
        }
        SharedTransitionScopeKt.getSharedTransitionObserver().observeReads(this, this.h, this.i);
    }

    public final void setCurrentBounds(O.l l0) {
        this.e.setValue(l0);
    }

    public final void updateMatch() {
        boolean z = this.a();
        SnapshotStateList snapshotStateList0 = this.g;
        D0 d00 = this.d;
        if(snapshotStateList0.size() > 1 && z) {
            d00.setValue(Boolean.TRUE);
        }
        else if(!this.b.isTransitionActive()) {
            d00.setValue(Boolean.FALSE);
        }
        else if(!z) {
            d00.setValue(Boolean.FALSE);
        }
        if(!snapshotStateList0.isEmpty()) {
            SharedTransitionScopeKt.getSharedTransitionObserver().observeReads(this, this.h, this.i);
        }
    }

    public final void updateTargetBoundsProvider() {
        SnapshotStateList snapshotStateList0 = this.g;
        int v = snapshotStateList0.size() - 1;
        SharedElementInternalState sharedElementInternalState0 = null;
        if(v >= 0) {
            while(true) {
                SharedElementInternalState sharedElementInternalState1 = (SharedElementInternalState)snapshotStateList0.get(v);
                if(sharedElementInternalState1.getBoundsAnimation().getTarget()) {
                    sharedElementInternalState0 = sharedElementInternalState1;
                }
                if(v - 1 < 0) {
                    break;
                }
                --v;
            }
        }
        if(A.areEqual(sharedElementInternalState0, this.f)) {
            return;
        }
        this.f = sharedElementInternalState0;
        this.c.setValue(null);
    }
}

