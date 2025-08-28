package androidx.compose.animation;

import U7.a;
import U7.l;
import U7.p;
import U7.q;
import androidx.collection.l0;
import androidx.compose.animation.core.Transition;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.N1;
import androidx.compose.runtime.S1;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.ui.g;
import androidx.compose.ui.graphics.drawscope.f;
import androidx.compose.ui.graphics.w1;
import androidx.compose.ui.layout.B;
import androidx.compose.ui.layout.M0;
import androidx.compose.ui.layout.N;
import androidx.compose.ui.layout.k0;
import androidx.compose.ui.n;
import androidx.compose.ui.t;
import androidx.compose.ui.w;
import java.util.Iterator;
import kotlin.L;
import kotlin.Metadata;
import kotlin.collections.m0;
import kotlin.coroutines.d;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.r;
import kotlinx.coroutines.V;

public final class SharedTransitionScopeImpl implements SharedTransitionScope, k0 {
    public static final int $stable;
    public final V b;
    public final k0 c;
    public final D0 d;
    public final a e;
    public final l f;
    public N g;
    public final SnapshotStateList h;
    public final l0 i;
    public N root;

    public SharedTransitionScopeImpl(k0 k00, V v0) {
        super();
        this.b = v0;
        this.c = k00;
        this.d = S1.mutableStateOf$default(Boolean.FALSE, null, 2, null);
        this.e = new a() {
            {
                SharedTransitionScopeImpl.this = sharedTransitionScopeImpl0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                this.invoke();
                return L.INSTANCE;
            }

            public final void invoke() {
                l0 l00 = SharedTransitionScopeImpl.access$getSharedElements$p(SharedTransitionScopeImpl.this);
                Object[] arr_object = l00.keys;
                Object[] arr_object1 = l00.values;
                long[] arr_v = l00.metadata;
                int v = arr_v.length - 2;
                if(v >= 0) {
                    int v1 = 0;
                alab1:
                    while(true) {
                        long v2 = arr_v[v1];
                        if((~v2 << 7 & v2 & 0x8080808080808080L) != 0x8080808080808080L) {
                            int v3 = 8 - (~(v1 - v) >>> 0x1F);
                            int v4 = 0;
                            while(v4 < v3) {
                                if((0xFFL & v2) < 0x80L) {
                                    int v5 = (v1 << 3) + v4;
                                    Object object0 = arr_object[v5];
                                    if(!((SharedElement)arr_object1[v5]).isAnimating()) {
                                        goto label_16;
                                    }
                                    break alab1;
                                }
                            label_16:
                                v2 >>= 8;
                                ++v4;
                            }
                            if(v3 == 8) {
                                goto label_20;
                            }
                            break;
                        }
                    label_20:
                        if(v1 == v) {
                            break;
                        }
                        ++v1;
                    }
                }
            }
        };
        this.f = new l() {
            {
                SharedTransitionScopeImpl.this = sharedTransitionScopeImpl0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((SharedTransitionScope)object0));
                return L.INSTANCE;
            }

            public final void invoke(SharedTransitionScope sharedTransitionScope0) {
                SharedTransitionScopeImpl.access$updateTransitionActiveness(SharedTransitionScopeImpl.this);
            }
        };
        this.h = N1.mutableStateListOf();
        this.i = new l0(0, 1, null);
    }

    @Override  // androidx.compose.animation.SharedTransitionScope
    public Q OverlayClip(w1 w10) {
        return new Z(w10);
    }

    public static final SharedElementInternalState access$rememberSharedElementState(SharedTransitionScopeImpl sharedTransitionScopeImpl0, SharedElement sharedElement0, BoundsAnimation boundsAnimation0, androidx.compose.animation.V v0, boolean z, Y y0, Q q0, float f, boolean z1, o o0, int v1) {
        sharedTransitionScopeImpl0.getClass();
        Object object0 = ((s)o0).rememberedValue();
        if(object0 == o.Companion.getEmpty()) {
            object0 = new SharedElementInternalState(sharedElement0, boundsAnimation0, v0, z, q0, z1, y0, f);
            ((s)o0).updateRememberedValue(object0);
        }
        y0.setInternalState$animation_release(((SharedElementInternalState)object0));
        ((SharedElementInternalState)object0).setSharedElement(sharedElement0);
        ((SharedElementInternalState)object0).setRenderOnlyWhenVisible(z);
        ((SharedElementInternalState)object0).setBoundsAnimation(boundsAnimation0);
        ((SharedElementInternalState)object0).setPlaceHolderSize(v0);
        ((SharedElementInternalState)object0).setOverlayClip(q0);
        ((SharedElementInternalState)object0).setZIndex(f);
        ((SharedElementInternalState)object0).setRenderInOverlayDuringTransition(z1);
        ((SharedElementInternalState)object0).setUserState(y0);
        return (SharedElementInternalState)object0;
    }

    public static final SharedElement access$sharedElementsFor(SharedTransitionScopeImpl sharedTransitionScopeImpl0, Object object0) {
        l0 l00 = sharedTransitionScopeImpl0.i;
        SharedElement sharedElement0 = (SharedElement)l00.get(object0);
        if(sharedElement0 == null) {
            sharedElement0 = new SharedElement(object0, sharedTransitionScopeImpl0);
            l00.set(object0, sharedElement0);
        }
        return sharedElement0;
    }

    public static final void access$updateTransitionActiveness(SharedTransitionScopeImpl sharedTransitionScopeImpl0) {
        boolean z;
        l0 l00 = sharedTransitionScopeImpl0.i;
        Object[] arr_object = l00.keys;
        Object[] arr_object1 = l00.values;
        long[] arr_v = l00.metadata;
        int v = arr_v.length - 2;
        if(v >= 0) {
            int v1 = 0;
            while(true) {
                long v2 = arr_v[v1];
                if((~v2 << 7 & v2 & 0x8080808080808080L) == 0x8080808080808080L) {
                    goto label_24;
                }
                int v3 = 8 - (~(v1 - v) >>> 0x1F);
                int v4 = 0;
                while(v4 < v3) {
                    if((v2 & 0xFFL) < 0x80L) {
                        int v5 = (v1 << 3) + v4;
                        Object object0 = arr_object[v5];
                        if(((SharedElement)arr_object1[v5]).isAnimating()) {
                            z = true;
                            goto label_30;
                        }
                    }
                    v2 >>= 8;
                    ++v4;
                }
                if(v3 == 8) {
                label_24:
                    if(v1 != v) {
                        ++v1;
                        continue;
                    }
                    break;
                }
                else {
                    z = false;
                }
                goto label_30;
            }
        }
        z = false;
    label_30:
        if(z == sharedTransitionScopeImpl0.isTransitionActive()) {
        label_55:
            Object[] arr_object4 = l00.keys;
            Object[] arr_object5 = l00.values;
            long[] arr_v2 = l00.metadata;
            int v12 = arr_v2.length - 2;
            if(v12 >= 0) {
                int v13 = 0;
                while(true) {
                    long v14 = arr_v2[v13];
                    if((~v14 << 7 & v14 & 0x8080808080808080L) != 0x8080808080808080L) {
                        int v15 = 8 - (~(v13 - v12) >>> 0x1F);
                        for(int v16 = 0; v16 < v15; ++v16) {
                            if((v14 & 0xFFL) < 0x80L) {
                                int v17 = (v13 << 3) + v16;
                                Object object2 = arr_object4[v17];
                                ((SharedElement)arr_object5[v17]).updateMatch();
                            }
                            v14 >>= 8;
                        }
                        if(v15 == 8) {
                            goto label_74;
                        }
                        break;
                    }
                label_74:
                    if(v13 == v12) {
                        break;
                    }
                    ++v13;
                }
            }
        }
        else {
            sharedTransitionScopeImpl0.d.setValue(Boolean.valueOf(z));
            if(z) {
                goto label_55;
            }
            else {
                Object[] arr_object2 = l00.keys;
                Object[] arr_object3 = l00.values;
                long[] arr_v1 = l00.metadata;
                int v6 = arr_v1.length - 2;
                if(v6 >= 0) {
                    int v7 = 0;
                    while(true) {
                        long v8 = arr_v1[v7];
                        if((~v8 << 7 & v8 & 0x8080808080808080L) == 0x8080808080808080L) {
                            goto label_52;
                        }
                        int v9 = 8 - (~(v7 - v6) >>> 0x1F);
                        for(int v10 = 0; v10 < v9; ++v10) {
                            if((v8 & 0xFFL) < 0x80L) {
                                int v11 = (v7 << 3) + v10;
                                Object object1 = arr_object2[v11];
                                ((SharedElement)arr_object3[v11]).onSharedTransitionFinished();
                            }
                            v8 >>= 8;
                        }
                        if(v9 == 8) {
                        label_52:
                            if(v7 != v6) {
                                ++v7;
                                continue;
                            }
                        }
                        goto label_55;
                    }
                }
                else {
                    goto label_55;
                }
            }
        }
        SharedTransitionScopeKt.getSharedTransitionObserver().observeReads(sharedTransitionScopeImpl0, sharedTransitionScopeImpl0.f, sharedTransitionScopeImpl0.e);
    }

    public final void drawInOverlay$animation_release(f f0) {
        SnapshotStateList snapshotStateList0 = this.h;
        if(snapshotStateList0.size() > 1) {
            m0.sortWith(snapshotStateList0, new a0());
        }
        int v = snapshotStateList0.size();
        for(int v1 = 0; v1 < v; ++v1) {
            ((H)snapshotStateList0.get(v1)).drawInOverlay(f0);
        }
    }

    public final V getCoroutineScope() {
        return this.b;
    }

    public final N getLookaheadRoot$animation_release() {
        N n0 = this.g;
        if(n0 == null) {
            throw new IllegalArgumentException("Error: Uninitialized LayoutCoordinates. Please make sure when using the SharedTransitionScope composable function, the modifier passed to the child content is being used, or use SharedTransitionLayout instead.");
        }
        return n0;
    }

    @Override  // androidx.compose.animation.SharedTransitionScope, androidx.compose.ui.layout.k0
    public N getLookaheadScopeCoordinates(M0 m00) {
        return this.c.getLookaheadScopeCoordinates(m00);
    }

    public final N getNullableLookaheadRoot$animation_release() {
        return this.g;
    }

    public final N getRoot$animation_release() {
        N n0 = this.root;
        if(n0 != null) {
            return n0;
        }
        A.throwUninitializedPropertyAccessException("root");
        return null;
    }

    @Override  // androidx.compose.animation.SharedTransitionScope
    public boolean isTransitionActive() {
        return ((Boolean)this.d.getValue()).booleanValue();
    }

    @Override  // androidx.compose.animation.SharedTransitionScope, androidx.compose.ui.layout.k0
    public long localLookaheadPositionOf-au-aQtc(N n0, N n1, long v, boolean z) {
        return this.c.localLookaheadPositionOf-au-aQtc(n0, n1, v, z);
    }

    public final void onLayerRendererCreated$animation_release(H h0) {
        this.h.add(h0);
    }

    public final void onLayerRendererRemoved$animation_release(H h0) {
        this.h.remove(h0);
    }

    public final void onStateAdded$animation_release(SharedElementInternalState sharedElementInternalState0) {
        SharedElement sharedElement0 = sharedElementInternalState0.getSharedElement();
        sharedElement0.addState(sharedElementInternalState0);
        this.f.invoke(this);
        SharedTransitionScopeKt.getSharedTransitionObserver().observeReads(sharedElement0.getScope(), this.f, this.e);
        SnapshotStateList snapshotStateList0 = this.h;
        int v = 0;
        Iterator iterator0 = snapshotStateList0.iterator();
        while(true) {
            if(!iterator0.hasNext()) {
                v = -1;
                break;
            }
            Object object0 = iterator0.next();
            H h0 = (H)object0;
            SharedElement sharedElement1 = null;
            SharedElementInternalState sharedElementInternalState1 = h0 instanceof SharedElementInternalState ? ((SharedElementInternalState)h0) : null;
            if(sharedElementInternalState1 != null) {
                sharedElement1 = sharedElementInternalState1.getSharedElement();
            }
            if(A.areEqual(sharedElement1, sharedElementInternalState0.getSharedElement())) {
                break;
            }
            ++v;
        }
        if(v != snapshotStateList0.size() - 1 && v != -1) {
            snapshotStateList0.add(v + 1, sharedElementInternalState0);
            return;
        }
        snapshotStateList0.add(sharedElementInternalState0);
    }

    public final void onStateRemoved$animation_release(SharedElementInternalState sharedElementInternalState0) {
        SharedElement sharedElement0 = sharedElementInternalState0.getSharedElement();
        sharedElement0.removeState(sharedElementInternalState0);
        this.f.invoke(this);
        SharedTransitionScopeKt.getSharedTransitionObserver().observeReads(sharedElement0.getScope(), this.f, this.e);
        this.h.remove(sharedElementInternalState0);
        if(sharedElement0.getStates().isEmpty()) {
            androidx.compose.animation.SharedTransitionScopeImpl.onStateRemoved.1.1 sharedTransitionScopeImpl$onStateRemoved$1$10 = new p(null) {
                final SharedElement $this_with;
                int label;

                {
                    this.$this_with = sharedElement0;
                    super(2, d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final d create(Object object0, d d0) {
                    return new androidx.compose.animation.SharedTransitionScopeImpl.onStateRemoved.1.1(this.$this_with, d0);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    return this.invoke(((V)object0), ((d)object1));
                }

                public final Object invoke(V v0, d d0) {
                    return ((androidx.compose.animation.SharedTransitionScopeImpl.onStateRemoved.1.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    if(this.label != 0) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                    r.throwOnFailure(object0);
                    if(this.$this_with.getStates().isEmpty()) {
                        this.$this_with.getScope().i.remove(this.$this_with.getKey());
                    }
                    return L.INSTANCE;
                }
            };
            kotlinx.coroutines.l.launch$default(sharedElement0.getScope().b, null, null, sharedTransitionScopeImpl$onStateRemoved$1$10, 3, null);
        }
    }

    @Override  // androidx.compose.animation.SharedTransitionScope
    public Y rememberSharedContentState(Object object0, o o0, int v) {
        ((s)o0).startReplaceGroup(0x2FAA7DF2);
        boolean z = ((s)o0).changed(object0);
        Object object1 = ((s)o0).rememberedValue();
        if(z || object1 == o.Companion.getEmpty()) {
            object1 = new Y(object0);
            ((s)o0).updateRememberedValue(object1);
        }
        ((s)o0).endReplaceGroup();
        return (Y)object1;
    }

    @Override  // androidx.compose.animation.SharedTransitionScope
    public w renderInSharedTransitionScopeOverlay(w w0, a a0, float f, p p0) {
        return w0.then(new RenderInTransitionOverlayNodeElement(this, a0, f, p0));
    }

    @Override  // androidx.compose.animation.SharedTransitionScope
    @kotlin.f
    public x scaleInSharedContentToBounds(B b0, g g0) {
        return SharedTransitionScope.super.scaleInSharedContentToBounds(b0, g0);
    }

    @Override  // androidx.compose.animation.SharedTransitionScope
    @kotlin.f
    public androidx.compose.animation.A scaleOutSharedContentToBounds(B b0, g g0) {
        return SharedTransitionScope.super.scaleOutSharedContentToBounds(b0, g0);
    }

    public final void setNullableLookaheadRoot$animation_release(N n0) {
        this.g = n0;
    }

    public final void setRoot$animation_release(N n0) {
        this.root = n0;
    }

    @Override  // androidx.compose.animation.SharedTransitionScope
    public w sharedBounds(w w0, Y y0, AnimatedVisibilityScope animatedVisibilityScope0, x x0, androidx.compose.animation.A a0, m m0, X x1, androidx.compose.animation.V v0, boolean z, float f, Q q0) {
        return n.composed$default(n.composed$default(w0, null, new SharedTransitionScopeImpl.sharedBoundsImpl.1(y0, animatedVisibilityScope0.getTransition(), androidx.compose.animation.SharedTransitionScopeImpl.sharedBounds.1.INSTANCE, this, v0, false, q0, f, z, m0), 1, null), null, new q(x0, a0, y0, x1) {
            final AnimatedVisibilityScope $animatedVisibilityScope;
            final x $enter;
            final androidx.compose.animation.A $exit;
            final X $resizeMode;
            final Y $sharedContentState;

            {
                this.$animatedVisibilityScope = animatedVisibilityScope0;
                this.$enter = x0;
                this.$exit = a0;
                this.$sharedContentState = y0;
                this.$resizeMode = x1;
                super(3);
            }

            public final w invoke(w w0, o o0, int v) {
                w w2;
                ((s)o0).startReplaceGroup(0xE7015AFB);
                Transition transition0 = this.$animatedVisibilityScope.getTransition();
                x x0 = this.$enter;
                androidx.compose.animation.A a0 = this.$exit;
                boolean z = ((s)o0).changedInstance(this.$sharedContentState);
                Y y0 = this.$sharedContentState;
                Object object0 = ((s)o0).rememberedValue();
                if(z || object0 == o.Companion.getEmpty()) {
                    object0 = new a() {
                        final Y $sharedContentState;

                        {
                            this.$sharedContentState = y0;
                            super(0);
                        }

                        public final Boolean invoke() {
                            return Boolean.valueOf(this.$sharedContentState.isMatchFound());
                        }

                        @Override  // U7.a
                        public Object invoke() {
                            return this.invoke();
                        }
                    };
                    ((s)o0).updateRememberedValue(object0);
                }
                w w1 = EnterExitTransitionKt.createModifier(transition0, x0, a0, ((a)object0), "enter/exit for " + this.$sharedContentState.getKey(), ((s)o0), 0, 0);
                if(this.$resizeMode instanceof O) {
                    ((s)o0).startReplaceGroup(0xD000E710);
                    t t0 = w.Companion;
                    O o1 = (O)this.$resizeMode;
                    boolean z1 = ((s)o0).changedInstance(this.$sharedContentState);
                    Y y1 = this.$sharedContentState;
                    Object object1 = ((s)o0).rememberedValue();
                    if(z1 || object1 == o.Companion.getEmpty()) {
                        object1 = new a() {
                            final Y $sharedContentState;

                            {
                                this.$sharedContentState = y0;
                                super(0);
                            }

                            public final Boolean invoke() {
                                return Boolean.valueOf(this.$sharedContentState.isMatchFound());
                            }

                            @Override  // U7.a
                            public Object invoke() {
                                return this.invoke();
                            }
                        };
                        ((s)o0).updateRememberedValue(object1);
                    }
                    w2 = SharedTransitionScopeKt.access$createContentScaleModifier(t0, o1, ((a)object1));
                    ((s)o0).endReplaceGroup();
                }
                else {
                    ((s)o0).startReplaceGroup(-804630006);
                    ((s)o0).endReplaceGroup();
                    w2 = w.Companion;
                }
                w w3 = w1.then(w2);
                ((s)o0).endReplaceGroup();
                return w3;
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((w)object0), ((o)object1), ((Number)object2).intValue());
            }
        }, 1, null);

        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "it", "Landroidx/compose/animation/EnterExitState;", "invoke", "(Landroidx/compose/animation/EnterExitState;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class androidx.compose.animation.SharedTransitionScopeImpl.sharedBounds.1 extends Lambda implements l {
            public static final androidx.compose.animation.SharedTransitionScopeImpl.sharedBounds.1 INSTANCE;

            static {
                androidx.compose.animation.SharedTransitionScopeImpl.sharedBounds.1.INSTANCE = new androidx.compose.animation.SharedTransitionScopeImpl.sharedBounds.1();
            }

            public androidx.compose.animation.SharedTransitionScopeImpl.sharedBounds.1() {
                super(1);
            }

            public final Boolean invoke(EnterExitState enterExitState0) {
                return enterExitState0 == EnterExitState.Visible;
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((EnterExitState)object0));
            }
        }

    }

    public final w sharedBoundsWithCallerManagedVisibility$animation_release(w w0, Y y0, boolean z, m m0, androidx.compose.animation.V v0, boolean z1, float f, Q q0) {
        return n.composed$default(w0, null, new SharedTransitionScopeImpl.sharedBoundsImpl.1(y0, null, new l() {
            final boolean $visible;

            {
                this.$visible = z;
                super(1);
            }

            public final Boolean invoke(L l0) {
                return Boolean.valueOf(this.$visible);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((L)object0));
            }
        }, this, v0, false, q0, f, z1, m0), 1, null);
    }

    public static w sharedBoundsWithCallerManagedVisibility$animation_release$default(SharedTransitionScopeImpl sharedTransitionScopeImpl0, w w0, Y y0, boolean z, m m0, androidx.compose.animation.V v0, boolean z1, float f, Q q0, int v1, Object object0) {
        m m1 = (v1 & 4) == 0 ? m0 : SharedTransitionScopeKt.access$getDefaultBoundsTransform$p();
        androidx.compose.animation.V v2 = (v1 & 8) == 0 ? v0 : androidx.compose.animation.V.Companion.getContentSize();
        boolean z2 = (v1 & 16) == 0 ? z1 : true;
        float f1 = (v1 & 0x20) == 0 ? f : 0.0f;
        return (v1 & 0x40) == 0 ? sharedTransitionScopeImpl0.sharedBoundsWithCallerManagedVisibility$animation_release(w0, y0, z, m1, v2, z2, f1, q0) : sharedTransitionScopeImpl0.sharedBoundsWithCallerManagedVisibility$animation_release(w0, y0, z, m1, v2, z2, f1, SharedTransitionScopeKt.access$getParentClip$p());
    }

    @Override  // androidx.compose.animation.SharedTransitionScope
    public w sharedElement(w w0, Y y0, AnimatedVisibilityScope animatedVisibilityScope0, m m0, androidx.compose.animation.V v0, boolean z, float f, Q q0) {
        return n.composed$default(w0, null, new SharedTransitionScopeImpl.sharedBoundsImpl.1(y0, animatedVisibilityScope0.getTransition(), androidx.compose.animation.SharedTransitionScopeImpl.sharedElement.1.INSTANCE, this, v0, true, q0, f, z, m0), 1, null);

        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "it", "Landroidx/compose/animation/EnterExitState;", "invoke", "(Landroidx/compose/animation/EnterExitState;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class androidx.compose.animation.SharedTransitionScopeImpl.sharedElement.1 extends Lambda implements l {
            public static final androidx.compose.animation.SharedTransitionScopeImpl.sharedElement.1 INSTANCE;

            static {
                androidx.compose.animation.SharedTransitionScopeImpl.sharedElement.1.INSTANCE = new androidx.compose.animation.SharedTransitionScopeImpl.sharedElement.1();
            }

            public androidx.compose.animation.SharedTransitionScopeImpl.sharedElement.1() {
                super(1);
            }

            public final Boolean invoke(EnterExitState enterExitState0) {
                return enterExitState0 == EnterExitState.Visible;
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((EnterExitState)object0));
            }
        }

    }

    @Override  // androidx.compose.animation.SharedTransitionScope
    public w sharedElementWithCallerManagedVisibility(w w0, Y y0, boolean z, m m0, androidx.compose.animation.V v0, boolean z1, float f, Q q0) {
        return n.composed$default(w0, null, new SharedTransitionScopeImpl.sharedBoundsImpl.1(y0, null, new l() {
            final boolean $visible;

            {
                this.$visible = z;
                super(1);
            }

            public final Boolean invoke(L l0) {
                return Boolean.valueOf(this.$visible);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((L)object0));
            }
        }, this, v0, true, q0, f, z1, m0), 1, null);
    }

    @Override  // androidx.compose.animation.SharedTransitionScope
    public w skipToLookaheadSize(w w0) {
        return w0.then(new SkipToLookaheadElement(null, null, 3, null));
    }

    @Override  // androidx.compose.animation.SharedTransitionScope, androidx.compose.ui.layout.k0
    public N toLookaheadCoordinates(N n0) {
        return this.c.toLookaheadCoordinates(n0);
    }
}

