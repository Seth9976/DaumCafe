package androidx.compose.animation;

import U7.l;
import androidx.collection.l0;
import androidx.collection.x0;
import androidx.compose.animation.core.H0;
import androidx.compose.animation.core.H;
import androidx.compose.animation.core.Transition;
import androidx.compose.animation.core.TransitionKt;
import androidx.compose.animation.core.t0;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.N1;
import androidx.compose.runtime.S1;
import androidx.compose.runtime.a2;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.draw.f;
import androidx.compose.ui.g;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.w;
import g0.A;
import g0.B;
import g0.u;

public final class AnimatedContentTransitionScopeImpl implements AnimatedContentTransitionScope {
    public static final int $stable = 8;
    public final Transition a;
    public g b;
    public LayoutDirection c;
    public final D0 d;
    public final l0 e;
    public a2 f;

    public AnimatedContentTransitionScopeImpl(Transition transition0, g g0, LayoutDirection layoutDirection0) {
        super();
        this.a = transition0;
        this.b = g0;
        this.c = layoutDirection0;
        this.d = S1.mutableStateOf$default(A.box-impl(A.Companion.getZero-YbymL2g()), null, 2, null);
        this.e = x0.mutableScatterMapOf();
    }

    // 去混淆评级： 低(30)
    public final boolean a(int v) {
        return androidx.compose.animation.g.equals-impl0(v, androidx.compose.animation.g.Companion.getLeft-DKzdypw()) || androidx.compose.animation.g.equals-impl0(v, androidx.compose.animation.g.Companion.getStart-DKzdypw()) && this.c == LayoutDirection.Ltr || androidx.compose.animation.g.equals-impl0(v, androidx.compose.animation.g.Companion.getEnd-DKzdypw()) && this.c == LayoutDirection.Rtl;
    }

    public static final long access$calculateOffset-emnUabE(AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl0, long v, long v1) {
        return animatedContentTransitionScopeImpl0.getContentAlignment().align-KFBX0sM(v, v1, LayoutDirection.Ltr);
    }

    public static final long access$getCurrentSize-YbymL2g(AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl0) {
        a2 a20 = animatedContentTransitionScopeImpl0.f;
        return a20 == null ? animatedContentTransitionScopeImpl0.getMeasuredSize-YbymL2g$animation_release() : ((A)a20.getValue()).unbox-impl();
    }

    // 去混淆评级： 低(30)
    public final boolean b(int v) {
        return androidx.compose.animation.g.equals-impl0(v, androidx.compose.animation.g.Companion.getRight-DKzdypw()) || androidx.compose.animation.g.equals-impl0(v, androidx.compose.animation.g.Companion.getStart-DKzdypw()) && this.c == LayoutDirection.Rtl || androidx.compose.animation.g.equals-impl0(v, androidx.compose.animation.g.Companion.getEnd-DKzdypw()) && this.c == LayoutDirection.Ltr;
    }

    public final w createSizeAnimationModifier$animation_release(q q0, o o0, int v) {
        boolean z = ((s)o0).changed(this);
        Object object0 = ((s)o0).rememberedValue();
        if(z || object0 == o.Companion.getEmpty()) {
            object0 = S1.mutableStateOf$default(Boolean.FALSE, null, 2, null);
            ((s)o0).updateRememberedValue(object0);
        }
        a2 a20 = N1.rememberUpdatedState(q0.getSizeTransform(), ((s)o0), 0);
        if(kotlin.jvm.internal.A.areEqual(this.a.getCurrentState(), this.a.getTargetState())) {
            ((D0)object0).setValue(Boolean.FALSE);
        }
        else if(a20.getValue() != null) {
            ((D0)object0).setValue(Boolean.TRUE);
        }
        if(((Boolean)((D0)object0).getValue()).booleanValue()) {
            ((s)o0).startReplaceGroup(0xED801FD);
            t0 t00 = TransitionKt.createDeferredAnimation(this.a, H0.getVectorConverter(A.Companion), null, ((s)o0), 0, 2);
            boolean z1 = ((s)o0).changed(t00);
            Object object1 = ((s)o0).rememberedValue();
            if(z1 || object1 == o.Companion.getEmpty()) {
                g0 g00 = (g0)a20.getValue();
                w w0 = g00 == null || ((h0)g00).getClip() ? f.clipToBounds(w.Companion) : w.Companion;
                object1 = w0.then(new AnimatedContentTransitionScopeImpl.SizeModifier(this, t00, a20));
                ((s)o0).updateRememberedValue(object1);
            }
            ((s)o0).endReplaceGroup();
            return (w)object1;
        }
        ((s)o0).startReplaceGroup(0xEDCD5FE);
        ((s)o0).endReplaceGroup();
        this.f = null;
        return w.Companion;
    }

    public final a2 getAnimatedSize$animation_release() {
        return this.f;
    }

    @Override  // androidx.compose.animation.AnimatedContentTransitionScope
    public g getContentAlignment() {
        return this.b;
    }

    @Override  // androidx.compose.animation.AnimatedContentTransitionScope
    public Object getInitialState() {
        return this.a.getSegment().getInitialState();
    }

    @Override  // androidx.compose.animation.AnimatedContentTransitionScope
    public androidx.compose.animation.A getKeepUntilTransitionsFinished(z z0) {
        return AnimatedContentTransitionScope.super.getKeepUntilTransitionsFinished(z0);
    }

    public final LayoutDirection getLayoutDirection$animation_release() {
        return this.c;
    }

    public final long getMeasuredSize-YbymL2g$animation_release() {
        return ((A)this.d.getValue()).unbox-impl();
    }

    public final l0 getTargetSizeMap$animation_release() {
        return this.e;
    }

    @Override  // androidx.compose.animation.AnimatedContentTransitionScope
    public Object getTargetState() {
        return this.a.getSegment().getTargetState();
    }

    public final Transition getTransition$animation_release() {
        return this.a;
    }

    @Override  // androidx.compose.animation.AnimatedContentTransitionScope
    public boolean isTransitioningTo(Object object0, Object object1) {
        return super.isTransitioningTo(object0, object1);
    }

    public final void setAnimatedSize$animation_release(a2 a20) {
        this.f = a20;
    }

    public void setContentAlignment(g g0) {
        this.b = g0;
    }

    public final void setLayoutDirection$animation_release(LayoutDirection layoutDirection0) {
        this.c = layoutDirection0;
    }

    public final void setMeasuredSize-ozmzZPI$animation_release(long v) {
        A a0 = A.box-impl(v);
        this.d.setValue(a0);
    }

    @Override  // androidx.compose.animation.AnimatedContentTransitionScope
    public x slideIntoContainer-mOhB8PU(int v, H h0, l l0) {
        if(this.a(v)) {
            return EnterExitTransitionKt.slideInHorizontally(h0, new l(this) {
                final l $initialOffset;

                {
                    this.$initialOffset = l0;
                    AnimatedContentTransitionScopeImpl.this = animatedContentTransitionScopeImpl0;
                    super(1);
                }

                public final Integer invoke(int v) {
                    int v1 = A.getWidth-impl(AnimatedContentTransitionScopeImpl.access$getCurrentSize-YbymL2g(AnimatedContentTransitionScopeImpl.this));
                    long v2 = AnimatedContentTransitionScopeImpl.access$getCurrentSize-YbymL2g(AnimatedContentTransitionScopeImpl.this);
                    Integer integer0 = (int)(v1 - u.getX-impl(AnimatedContentTransitionScopeImpl.access$calculateOffset-emnUabE(AnimatedContentTransitionScopeImpl.this, B.IntSize(v, v), v2)));
                    return (Integer)this.$initialOffset.invoke(integer0);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    return this.invoke(((Number)object0).intValue());
                }
            });
        }
        if(this.b(v)) {
            return EnterExitTransitionKt.slideInHorizontally(h0, new l(this) {
                final l $initialOffset;

                {
                    this.$initialOffset = l0;
                    AnimatedContentTransitionScopeImpl.this = animatedContentTransitionScopeImpl0;
                    super(1);
                }

                public final Integer invoke(int v) {
                    long v1 = AnimatedContentTransitionScopeImpl.access$getCurrentSize-YbymL2g(AnimatedContentTransitionScopeImpl.this);
                    Integer integer0 = (int)(-u.getX-impl(AnimatedContentTransitionScopeImpl.access$calculateOffset-emnUabE(AnimatedContentTransitionScopeImpl.this, B.IntSize(v, v), v1)) - v);
                    return (Integer)this.$initialOffset.invoke(integer0);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    return this.invoke(((Number)object0).intValue());
                }
            });
        }
        androidx.compose.animation.f f0 = androidx.compose.animation.g.Companion;
        if(androidx.compose.animation.g.equals-impl0(v, f0.getUp-DKzdypw())) {
            return EnterExitTransitionKt.slideInVertically(h0, new l(this) {
                final l $initialOffset;

                {
                    this.$initialOffset = l0;
                    AnimatedContentTransitionScopeImpl.this = animatedContentTransitionScopeImpl0;
                    super(1);
                }

                public final Integer invoke(int v) {
                    int v1 = A.getHeight-impl(AnimatedContentTransitionScopeImpl.access$getCurrentSize-YbymL2g(AnimatedContentTransitionScopeImpl.this));
                    long v2 = AnimatedContentTransitionScopeImpl.access$getCurrentSize-YbymL2g(AnimatedContentTransitionScopeImpl.this);
                    Integer integer0 = (int)(v1 - u.getY-impl(AnimatedContentTransitionScopeImpl.access$calculateOffset-emnUabE(AnimatedContentTransitionScopeImpl.this, B.IntSize(v, v), v2)));
                    return (Integer)this.$initialOffset.invoke(integer0);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    return this.invoke(((Number)object0).intValue());
                }
            });
        }
        return androidx.compose.animation.g.equals-impl0(v, f0.getDown-DKzdypw()) ? EnterExitTransitionKt.slideInVertically(h0, new l(this) {
            final l $initialOffset;

            {
                this.$initialOffset = l0;
                AnimatedContentTransitionScopeImpl.this = animatedContentTransitionScopeImpl0;
                super(1);
            }

            public final Integer invoke(int v) {
                long v1 = AnimatedContentTransitionScopeImpl.access$getCurrentSize-YbymL2g(AnimatedContentTransitionScopeImpl.this);
                Integer integer0 = (int)(-u.getY-impl(AnimatedContentTransitionScopeImpl.access$calculateOffset-emnUabE(AnimatedContentTransitionScopeImpl.this, B.IntSize(v, v), v1)) - v);
                return (Integer)this.$initialOffset.invoke(integer0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((Number)object0).intValue());
            }
        }) : x.Companion.getNone();
    }

    @Override  // androidx.compose.animation.AnimatedContentTransitionScope
    public androidx.compose.animation.A slideOutOfContainer-mOhB8PU(int v, H h0, l l0) {
        if(this.a(v)) {
            return EnterExitTransitionKt.slideOutHorizontally(h0, new l(l0) {
                final l $targetOffset;

                {
                    AnimatedContentTransitionScopeImpl.this = animatedContentTransitionScopeImpl0;
                    this.$targetOffset = l0;
                    super(1);
                }

                public final Integer invoke(int v) {
                    Object object0 = AnimatedContentTransitionScopeImpl.this.getTransition$animation_release().getTargetState();
                    a2 a20 = (a2)AnimatedContentTransitionScopeImpl.this.getTargetSizeMap$animation_release().get(object0);
                    long v1 = a20 == null ? A.Companion.getZero-YbymL2g() : ((A)a20.getValue()).unbox-impl();
                    Integer integer0 = (int)(-u.getX-impl(AnimatedContentTransitionScopeImpl.access$calculateOffset-emnUabE(AnimatedContentTransitionScopeImpl.this, B.IntSize(v, v), v1)) - v);
                    return (Integer)this.$targetOffset.invoke(integer0);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    return this.invoke(((Number)object0).intValue());
                }
            });
        }
        if(this.b(v)) {
            return EnterExitTransitionKt.slideOutHorizontally(h0, new l(l0) {
                final l $targetOffset;

                {
                    AnimatedContentTransitionScopeImpl.this = animatedContentTransitionScopeImpl0;
                    this.$targetOffset = l0;
                    super(1);
                }

                public final Integer invoke(int v) {
                    Object object0 = AnimatedContentTransitionScopeImpl.this.getTransition$animation_release().getTargetState();
                    a2 a20 = (a2)AnimatedContentTransitionScopeImpl.this.getTargetSizeMap$animation_release().get(object0);
                    long v1 = a20 == null ? A.Companion.getZero-YbymL2g() : ((A)a20.getValue()).unbox-impl();
                    Integer integer0 = (int)(A.getWidth-impl(v1) - u.getX-impl(AnimatedContentTransitionScopeImpl.access$calculateOffset-emnUabE(AnimatedContentTransitionScopeImpl.this, B.IntSize(v, v), v1)));
                    return (Integer)this.$targetOffset.invoke(integer0);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    return this.invoke(((Number)object0).intValue());
                }
            });
        }
        androidx.compose.animation.f f0 = androidx.compose.animation.g.Companion;
        if(androidx.compose.animation.g.equals-impl0(v, f0.getUp-DKzdypw())) {
            return EnterExitTransitionKt.slideOutVertically(h0, new l(l0) {
                final l $targetOffset;

                {
                    AnimatedContentTransitionScopeImpl.this = animatedContentTransitionScopeImpl0;
                    this.$targetOffset = l0;
                    super(1);
                }

                public final Integer invoke(int v) {
                    Object object0 = AnimatedContentTransitionScopeImpl.this.getTransition$animation_release().getTargetState();
                    a2 a20 = (a2)AnimatedContentTransitionScopeImpl.this.getTargetSizeMap$animation_release().get(object0);
                    long v1 = a20 == null ? A.Companion.getZero-YbymL2g() : ((A)a20.getValue()).unbox-impl();
                    Integer integer0 = (int)(-u.getY-impl(AnimatedContentTransitionScopeImpl.access$calculateOffset-emnUabE(AnimatedContentTransitionScopeImpl.this, B.IntSize(v, v), v1)) - v);
                    return (Integer)this.$targetOffset.invoke(integer0);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    return this.invoke(((Number)object0).intValue());
                }
            });
        }
        return androidx.compose.animation.g.equals-impl0(v, f0.getDown-DKzdypw()) ? EnterExitTransitionKt.slideOutVertically(h0, new l(l0) {
            final l $targetOffset;

            {
                AnimatedContentTransitionScopeImpl.this = animatedContentTransitionScopeImpl0;
                this.$targetOffset = l0;
                super(1);
            }

            public final Integer invoke(int v) {
                Object object0 = AnimatedContentTransitionScopeImpl.this.getTransition$animation_release().getTargetState();
                a2 a20 = (a2)AnimatedContentTransitionScopeImpl.this.getTargetSizeMap$animation_release().get(object0);
                long v1 = a20 == null ? A.Companion.getZero-YbymL2g() : ((A)a20.getValue()).unbox-impl();
                Integer integer0 = (int)(A.getHeight-impl(v1) - u.getY-impl(AnimatedContentTransitionScopeImpl.access$calculateOffset-emnUabE(AnimatedContentTransitionScopeImpl.this, B.IntSize(v, v), v1)));
                return (Integer)this.$targetOffset.invoke(integer0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((Number)object0).intValue());
            }
        }) : androidx.compose.animation.A.Companion.getNone();
    }

    @Override  // androidx.compose.animation.AnimatedContentTransitionScope
    public q using(q q0, g0 g00) {
        q0.setSizeTransform$animation_release(g00);
        return q0;
    }
}

