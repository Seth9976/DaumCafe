package androidx.compose.animation;

import B.e;
import U7.a;
import U7.p;
import U7.q;
import U7.r;
import androidx.compose.animation.core.a1;
import androidx.compose.animation.core.f;
import androidx.compose.animation.core.l0;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.F;
import androidx.compose.runtime.I;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.a0;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.k;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.snapshots.SnapshotStateObserver;
import androidx.compose.runtime.u1;
import androidx.compose.ui.draw.i;
import androidx.compose.ui.g;
import androidx.compose.ui.graphics.w0;
import androidx.compose.ui.layout.B;
import androidx.compose.ui.layout.LookaheadScopeKt;
import androidx.compose.ui.layout.M0;
import androidx.compose.ui.layout.N0;
import androidx.compose.ui.layout.N;
import androidx.compose.ui.layout.W;
import androidx.compose.ui.layout.k0;
import androidx.compose.ui.layout.m0;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.layout.o0;
import androidx.compose.ui.layout.q0;
import androidx.compose.ui.node.Y;
import androidx.compose.ui.t;
import androidx.compose.ui.w;
import com.google.common.base.z;
import g0.c;
import kotlin.L;
import kotlin.LazyThreadSafetyMode;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.internal.A;
import kotlin.l;
import kotlin.n;
import kotlinx.coroutines.V;

public abstract class SharedTransitionScopeKt {
    public static final boolean VisualDebugging = false;
    public static final a a;
    public static final l0 b;
    public static final c0 c;
    public static final p d;
    public static final b0 e;
    public static final l f;
    public static final androidx.collection.l0 g;

    static {
        SharedTransitionScopeKt.a = SharedTransitionScopeKt.DefaultEnabled.1.INSTANCE;
        SharedTransitionScopeKt.b = f.spring$default(0.0f, 400.0f, a1.getVisibilityThreshold(O.l.Companion), 1, null);
        SharedTransitionScopeKt.c = new c0();  // 初始化器: Ljava/lang/Object;-><init>()V
        SharedTransitionScopeKt.d = SharedTransitionScopeKt.DefaultClipInOverlayDuringTransition.1.INSTANCE;
        SharedTransitionScopeKt.e = new b0();  // 初始化器: Ljava/lang/Object;-><init>()V
        SharedTransitionScopeKt.f = n.lazy(LazyThreadSafetyMode.NONE, SharedTransitionScopeKt.SharedTransitionObserver.2.INSTANCE);
        SharedTransitionScopeKt.g = new androidx.collection.l0(0, 1, null);
    }

    public static final void SharedTransitionLayout(w w0, q q0, o o0, int v, int v1) {
        int v2;
        o o1 = ((s)o0).startRestartGroup(2043053727);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v1 & 2) != 0) {
            v2 |= 0x30;
        }
        else if((v & 0x30) == 0) {
            v2 |= (((s)o1).changedInstance(q0) ? 0x20 : 16);
        }
        if((v2 & 19) != 18 || !((s)o1).getSkipping()) {
            if((v1 & 1) != 0) {
                w0 = w.Companion;
            }
            SharedTransitionScopeKt.SharedTransitionScope(b.rememberComposableLambda(-130587847, true, new r(w0, q0) {
                final q $content;
                final w $modifier;

                {
                    this.$modifier = w0;
                    this.$content = q0;
                    super(4);
                }

                @Override  // U7.r
                public Object invoke(Object object0, Object object1, Object object2, Object object3) {
                    this.invoke(((SharedTransitionScope)object0), ((w)object1), ((o)object2), ((Number)object3).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(SharedTransitionScope sharedTransitionScope0, w w0, o o0, int v) {
                    int v1 = (v & 6) == 0 ? (((s)o0).changed(sharedTransitionScope0) ? 4 : 2) | v : v;
                    if((v & 0x30) == 0) {
                        v1 |= (((s)o0).changed(w0) ? 0x20 : 16);
                    }
                    if((v1 & 0x93) == 0x92 && ((s)o0).getSkipping()) {
                        ((s)o0).skipToGroupEnd();
                        return;
                    }
                    w w1 = this.$modifier.then(w0);
                    q q0 = this.$content;
                    n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(g.Companion.getTopStart(), false);
                    int v2 = k.getCurrentCompositeKeyHash(o0, 0);
                    F f0 = ((s)o0).getCurrentCompositionLocalMap();
                    w w2 = androidx.compose.ui.n.materializeModifier(((s)o0), w1);
                    androidx.compose.ui.node.f f1 = androidx.compose.ui.node.g.Companion;
                    a a0 = f1.getConstructor();
                    if(((s)o0).getApplier() == null) {
                        k.invalidApplier();
                    }
                    ((s)o0).startReusableNode();
                    if(((s)o0).getInserting()) {
                        ((s)o0).createNode(a0);
                    }
                    else {
                        ((s)o0).useNode();
                    }
                    o o1 = Updater.constructor-impl(((s)o0));
                    p p0 = z.e(f1, o1, n00, o1, f0);
                    if(((s)o1).getInserting() || !A.areEqual(((s)o1).rememberedValue(), v2)) {
                        z.w(v2, ((s)o1), v2, p0);
                    }
                    Updater.set-impl(((s)o1), w2, f1.getSetModifier());
                    q0.invoke(sharedTransitionScope0, ((s)o0), ((int)(v1 & 14)));
                    ((s)o0).endNode();
                }
            }, o1, 54), o1, 6);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(w0, q0, v, v1) {
                final int $$changed;
                final int $$default;
                final q $content;
                final w $modifier;

                {
                    this.$modifier = w0;
                    this.$content = q0;
                    this.$$changed = v;
                    this.$$default = v1;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    SharedTransitionScopeKt.SharedTransitionLayout(this.$modifier, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public static final void SharedTransitionScope(r r0, o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(0x833C0783);
        if((((v & 6) == 0 ? (((s)o1).changedInstance(r0) ? 4 : 2) | v : v) & 3) != 2 || !((s)o1).getSkipping()) {
            LookaheadScopeKt.LookaheadScope(b.rememberComposableLambda(0xCC80E542, true, new q(r0) {
                final r $content;

                {
                    this.$content = r0;
                    super(3);
                }

                @Override  // U7.q
                public Object invoke(Object object0, Object object1, Object object2) {
                    this.invoke(((k0)object0), ((o)object1), ((Number)object2).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(k0 k00, o o0, int v) {
                    Object object0 = ((s)o0).rememberedValue();
                    androidx.compose.runtime.n n0 = o.Companion;
                    if(object0 == n0.getEmpty()) {
                        object0 = e.f(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, ((s)o0)), ((s)o0));
                    }
                    V v1 = ((I)object0).getCoroutineScope();
                    Object object1 = ((s)o0).rememberedValue();
                    if(object1 == n0.getEmpty()) {
                        object1 = new SharedTransitionScopeImpl(k00, v1);
                        ((s)o0).updateRememberedValue(object1);
                    }
                    r r0 = this.$content;
                    t t0 = w.Companion;
                    Object object2 = ((s)o0).rememberedValue();
                    if(object2 == n0.getEmpty()) {
                        object2 = new q() {
                            final SharedTransitionScopeImpl $sharedScope;

                            {
                                this.$sharedScope = sharedTransitionScopeImpl0;
                                super(3);
                            }

                            @Override  // U7.q
                            public Object invoke(Object object0, Object object1, Object object2) {
                                return this.invoke-3p2s80s(((q0)object0), ((m0)object1), ((c)object2).unbox-impl());
                            }

                            public final o0 invoke-3p2s80s(q0 q00, m0 m00, long v) {
                                N0 n00 = m00.measure-BRTryo0(v);
                                return q0.layout$default(q00, n00.getWidth(), n00.getHeight(), null, new U7.l(this.$sharedScope, n00) {
                                    final N0 $p;
                                    final SharedTransitionScopeImpl $sharedScope;
                                    final q0 $this_layout;

                                    {
                                        this.$this_layout = q00;
                                        this.$sharedScope = sharedTransitionScopeImpl0;
                                        this.$p = n00;
                                        super(1);
                                    }

                                    @Override  // U7.l
                                    public Object invoke(Object object0) {
                                        this.invoke(((M0)object0));
                                        return L.INSTANCE;
                                    }

                                    public final void invoke(M0 m00) {
                                        N n0 = m00.getCoordinates();
                                        if(n0 != null) {
                                            if(this.$this_layout.isLookingAhead()) {
                                                this.$sharedScope.setNullableLookaheadRoot$animation_release(n0);
                                            }
                                            else {
                                                this.$sharedScope.setRoot$animation_release(n0);
                                            }
                                        }
                                        M0.place$default(m00, this.$p, 0, 0, 0.0f, 4, null);
                                    }
                                }, 4, null);
                            }
                        };
                        ((s)o0).updateRememberedValue(object2);
                    }
                    w w0 = W.layout(t0, ((q)object2));
                    Object object3 = ((s)o0).rememberedValue();
                    if(object3 == n0.getEmpty()) {
                        object3 = new U7.l() {
                            final SharedTransitionScopeImpl $sharedScope;

                            {
                                this.$sharedScope = sharedTransitionScopeImpl0;
                                super(1);
                            }

                            @Override  // U7.l
                            public Object invoke(Object object0) {
                                this.invoke(((androidx.compose.ui.graphics.drawscope.f)object0));
                                return L.INSTANCE;
                            }

                            public final void invoke(androidx.compose.ui.graphics.drawscope.f f0) {
                                ((Y)f0).drawContent();
                                this.$sharedScope.drawInOverlay$animation_release(((Y)f0));
                            }
                        };
                        ((s)o0).updateRememberedValue(object3);
                    }
                    r0.invoke(((SharedTransitionScopeImpl)object1), i.drawWithContent(w0, ((U7.l)object3)), ((s)o0), 6);
                    L l0 = L.INSTANCE;
                    Object object4 = ((s)o0).rememberedValue();
                    if(object4 == n0.getEmpty()) {
                        object4 = new U7.l() {
                            final SharedTransitionScopeImpl $sharedScope;

                            {
                                this.$sharedScope = sharedTransitionScopeImpl0;
                                super(1);
                            }

                            public final androidx.compose.runtime.Y invoke(a0 a00) {
                                return new d0(this.$sharedScope);
                            }

                            @Override  // U7.l
                            public Object invoke(Object object0) {
                                return this.invoke(((a0)object0));
                            }
                        };
                        ((s)o0).updateRememberedValue(object4);
                    }
                    EffectsKt.DisposableEffect(l0, ((U7.l)object4), ((s)o0), 54);
                }
            }, o1, 54), o1, 6);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(r0, v) {
                final int $$changed;
                final r $content;

                {
                    this.$content = r0;
                    this.$$changed = v;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    SharedTransitionScopeKt.SharedTransitionScope(this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
                }
            });
        }
    }

    public static final O access$ScaleToBoundsCached(B b0, g g0) {
        if(b0 != B.Companion.getFillWidth() && b0 != B.Companion.getFillHeight() && b0 != B.Companion.getFillBounds() && b0 != B.Companion.getFit() && b0 != B.Companion.getCrop() && b0 != B.Companion.getNone() && b0 != B.Companion.getInside() || g0 != g.Companion.getTopStart() && g0 != g.Companion.getTopCenter() && g0 != g.Companion.getTopEnd() && g0 != g.Companion.getCenterStart() && g0 != g.Companion.getCenter() && g0 != g.Companion.getCenterEnd() && g0 != g.Companion.getBottomStart() && g0 != g.Companion.getBottomCenter() && g0 != g.Companion.getBottomEnd()) {
            return new O(b0, g0);
        }
        androidx.collection.l0 l00 = SharedTransitionScopeKt.g;
        Object object0 = l00.get(b0);
        if(object0 == null) {
            object0 = new androidx.collection.l0(0, 1, null);
            l00.set(b0, object0);
        }
        Object object1 = ((androidx.collection.l0)object0).get(g0);
        if(object1 == null) {
            object1 = new O(b0, g0);
            ((androidx.collection.l0)object0).set(g0, object1);
        }
        return (O)object1;
    }

    public static final w access$createContentScaleModifier(w w0, O o0, a a0) {
        if(A.areEqual(o0.getContentScale(), B.Companion.getCrop())) {
            SharedTransitionScopeKt.createContentScaleModifier.1 sharedTransitionScopeKt$createContentScaleModifier$10 = new SharedTransitionScopeKt.createContentScaleModifier.1(a0);
            return w0.then(w0.graphicsLayer(w.Companion, sharedTransitionScopeKt$createContentScaleModifier$10)).then(new SkipToLookaheadElement(o0, a0));
        }
        return w0.then(w.Companion).then(new SkipToLookaheadElement(o0, a0));
    }

    public static final m access$getDefaultBoundsTransform$p() {
        return SharedTransitionScopeKt.e;
    }

    public static final p access$getDefaultClipInOverlayDuringTransition$p() {
        return SharedTransitionScopeKt.d;
    }

    public static final Q access$getParentClip$p() {
        return SharedTransitionScopeKt.c;
    }

    public static final SnapshotStateObserver getSharedTransitionObserver() {
        return (SnapshotStateObserver)SharedTransitionScopeKt.f.getValue();
    }
}

