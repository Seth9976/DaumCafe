package androidx.compose.animation.core;

import O.i;
import O.l;
import O.r;
import U7.a;
import U7.p;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.N1;
import androidx.compose.runtime.S1;
import androidx.compose.runtime.a2;
import androidx.compose.runtime.n;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import g0.A;
import g0.j;
import g0.u;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.jvm.internal.y;
import kotlinx.coroutines.V;
import kotlinx.coroutines.channels.g;
import kotlinx.coroutines.channels.k;
import kotlinx.coroutines.channels.m;

public abstract class AnimateAsStateKt {
    public static final l0 a;
    public static final l0 b;
    public static final l0 c;
    public static final l0 d;
    public static final l0 e;
    public static final l0 f;
    public static final l0 g;
    public static final l0 h;

    static {
        AnimateAsStateKt.a = f.spring$default(0.0f, 0.0f, null, 7, null);
        AnimateAsStateKt.b = f.spring$default(0.0f, 0.0f, j.box-impl(a1.getVisibilityThreshold(j.Companion)), 3, null);
        AnimateAsStateKt.c = f.spring$default(0.0f, 0.0f, r.box-impl(a1.getVisibilityThreshold(r.Companion)), 3, null);
        AnimateAsStateKt.d = f.spring$default(0.0f, 0.0f, i.box-impl(a1.getVisibilityThreshold(i.Companion)), 3, null);
        AnimateAsStateKt.e = f.spring$default(0.0f, 0.0f, a1.getVisibilityThreshold(l.Companion), 3, null);
        AnimateAsStateKt.f = f.spring$default(0.0f, 0.0f, 1, 3, null);
        AnimateAsStateKt.g = f.spring$default(0.0f, 0.0f, u.box-impl(a1.getVisibilityThreshold(u.Companion)), 3, null);
        AnimateAsStateKt.h = f.spring$default(0.0f, 0.0f, A.box-impl(a1.getVisibilityThreshold(A.Companion)), 3, null);
    }

    public static final U7.l access$animateValueAsState$lambda$4(a2 a20) {
        return (U7.l)a20.getValue();
    }

    public static final e access$animateValueAsState$lambda$6(a2 a20) {
        return (e)a20.getValue();
    }

    public static final a2 animateDpAsState-AjpBEmI(float f, e e0, String s, U7.l l0, o o0, int v, int v1) {
        if((v1 & 2) != 0) {
            e0 = AnimateAsStateKt.b;
        }
        if((v1 & 4) != 0) {
            s = "DpAnimation";
        }
        if((v1 & 8) != 0) {
            l0 = null;
        }
        return AnimateAsStateKt.animateValueAsState(j.box-impl(f), H0.getVectorConverter(j.Companion), e0, null, s, l0, o0, v & 14 | v << 3 & 0x380 | 0xE000 & v << 6 | v << 6 & 0x70000, 8);
    }

    @kotlin.f
    public static final a2 animateDpAsState-Kz89ssw(float f, e e0, U7.l l0, o o0, int v, int v1) {
        if((v1 & 2) != 0) {
            e0 = AnimateAsStateKt.b;
        }
        if((v1 & 4) != 0) {
            l0 = null;
        }
        return AnimateAsStateKt.animateValueAsState(j.box-impl(f), H0.getVectorConverter(j.Companion), e0, null, null, l0, o0, v & 14 | v << 3 & 0x380 | v << 9 & 0x70000, 24);
    }

    @kotlin.f
    public static final a2 animateFloatAsState(float f, e e0, float f1, U7.l l0, o o0, int v, int v1) {
        if((v1 & 2) != 0) {
            e0 = AnimateAsStateKt.a;
        }
        if((v1 & 4) != 0) {
            f1 = 0.01f;
        }
        if((v1 & 8) != 0) {
            l0 = null;
        }
        return AnimateAsStateKt.animateFloatAsState(f, e0, f1, null, l0, o0, v & 0x3FE | v << 3 & 0xE000, 8);
    }

    public static final a2 animateFloatAsState(float f, e e0, float f1, String s, U7.l l0, o o0, int v, int v1) {
        l0 l00 = AnimateAsStateKt.a;
        e e1 = (v1 & 2) == 0 ? e0 : l00;
        float f2 = (v1 & 4) == 0 ? f1 : 0.01f;
        String s1 = (v1 & 8) == 0 ? s : "FloatAnimation";
        U7.l l1 = (v1 & 16) == 0 ? l0 : null;
        if(e1 == l00) {
            ((s)o0).startReplaceGroup(0x431745D7);
            boolean z = (v & 0x380 ^ 0x180) > 0x100 && ((s)o0).changed(f2) || (v & 0x180) == 0x100;
            Object object0 = ((s)o0).rememberedValue();
            if(z || object0 == o.Companion.getEmpty()) {
                object0 = f.spring$default(0.0f, 0.0f, f2, 3, null);
                ((s)o0).updateRememberedValue(object0);
            }
            ((s)o0).endReplaceGroup();
            return AnimateAsStateKt.animateValueAsState(f, H0.getVectorConverter(kotlin.jvm.internal.u.INSTANCE), ((l0)object0), f2, s1, l1, o0, v << 3 & 0x1C00 | v & 14 | 0xE000 & v << 3 | v << 3 & 0x70000, 0);
        }
        ((s)o0).startReplaceGroup(1125708605);
        ((s)o0).endReplaceGroup();
        return AnimateAsStateKt.animateValueAsState(f, H0.getVectorConverter(kotlin.jvm.internal.u.INSTANCE), e1, f2, s1, l1, o0, v << 3 & 0x1C00 | v & 14 | 0xE000 & v << 3 | v << 3 & 0x70000, 0);
    }

    @kotlin.f
    public static final a2 animateIntAsState(int v, e e0, U7.l l0, o o0, int v1, int v2) {
        if((v2 & 2) != 0) {
            e0 = AnimateAsStateKt.f;
        }
        if((v2 & 4) != 0) {
            l0 = null;
        }
        return AnimateAsStateKt.animateValueAsState(v, H0.getVectorConverter(y.INSTANCE), e0, null, null, l0, o0, v1 & 14 | v1 << 3 & 0x380 | v1 << 9 & 0x70000, 24);
    }

    public static final a2 animateIntAsState(int v, e e0, String s, U7.l l0, o o0, int v1, int v2) {
        if((v2 & 2) != 0) {
            e0 = AnimateAsStateKt.f;
        }
        if((v2 & 4) != 0) {
            s = "IntAnimation";
        }
        if((v2 & 8) != 0) {
            l0 = null;
        }
        return AnimateAsStateKt.animateValueAsState(v, H0.getVectorConverter(y.INSTANCE), e0, null, s, l0, o0, v1 & 14 | v1 << 3 & 0x380 | 0xE000 & v1 << 6 | v1 << 6 & 0x70000, 8);
    }

    @kotlin.f
    public static final a2 animateIntOffsetAsState-8f6pmRE(long v, e e0, U7.l l0, o o0, int v1, int v2) {
        if((v2 & 2) != 0) {
            e0 = AnimateAsStateKt.g;
        }
        if((v2 & 4) != 0) {
            l0 = null;
        }
        return AnimateAsStateKt.animateValueAsState(u.box-impl(v), H0.getVectorConverter(u.Companion), e0, null, null, l0, o0, v1 & 14 | v1 << 3 & 0x380 | v1 << 9 & 0x70000, 24);
    }

    public static final a2 animateIntOffsetAsState-HyPO7BM(long v, e e0, String s, U7.l l0, o o0, int v1, int v2) {
        e e1 = (v2 & 2) == 0 ? e0 : AnimateAsStateKt.g;
        String s1 = (v2 & 4) == 0 ? s : "IntOffsetAnimation";
        return (v2 & 8) == 0 ? AnimateAsStateKt.animateValueAsState(u.box-impl(v), H0.getVectorConverter(u.Companion), e1, null, s1, l0, o0, v1 & 14 | v1 << 3 & 0x380 | 0xE000 & v1 << 6 | v1 << 6 & 0x70000, 8) : AnimateAsStateKt.animateValueAsState(u.box-impl(v), H0.getVectorConverter(u.Companion), e1, null, s1, null, o0, v1 & 14 | v1 << 3 & 0x380 | 0xE000 & v1 << 6 | v1 << 6 & 0x70000, 8);
    }

    public static final a2 animateIntSizeAsState-4goxYXU(long v, e e0, String s, U7.l l0, o o0, int v1, int v2) {
        e e1 = (v2 & 2) == 0 ? e0 : AnimateAsStateKt.h;
        String s1 = (v2 & 4) == 0 ? s : "IntSizeAnimation";
        return (v2 & 8) == 0 ? AnimateAsStateKt.animateValueAsState(A.box-impl(v), H0.getVectorConverter(A.Companion), e1, null, s1, l0, o0, v1 & 14 | v1 << 3 & 0x380 | 0xE000 & v1 << 6 | v1 << 6 & 0x70000, 8) : AnimateAsStateKt.animateValueAsState(A.box-impl(v), H0.getVectorConverter(A.Companion), e1, null, s1, null, o0, v1 & 14 | v1 << 3 & 0x380 | 0xE000 & v1 << 6 | v1 << 6 & 0x70000, 8);
    }

    @kotlin.f
    public static final a2 animateIntSizeAsState-zTRF_AQ(long v, e e0, U7.l l0, o o0, int v1, int v2) {
        if((v2 & 2) != 0) {
            e0 = AnimateAsStateKt.h;
        }
        if((v2 & 4) != 0) {
            l0 = null;
        }
        return AnimateAsStateKt.animateValueAsState(A.box-impl(v), H0.getVectorConverter(A.Companion), e0, null, null, l0, o0, v1 & 14 | v1 << 3 & 0x380 | v1 << 9 & 0x70000, 24);
    }

    public static final a2 animateOffsetAsState-7362WCg(long v, e e0, String s, U7.l l0, o o0, int v1, int v2) {
        e e1 = (v2 & 2) == 0 ? e0 : AnimateAsStateKt.d;
        String s1 = (v2 & 4) == 0 ? s : "OffsetAnimation";
        return (v2 & 8) == 0 ? AnimateAsStateKt.animateValueAsState(i.box-impl(v), H0.getVectorConverter(i.Companion), e1, null, s1, l0, o0, v1 & 14 | v1 << 3 & 0x380 | 0xE000 & v1 << 6 | v1 << 6 & 0x70000, 8) : AnimateAsStateKt.animateValueAsState(i.box-impl(v), H0.getVectorConverter(i.Companion), e1, null, s1, null, o0, v1 & 14 | v1 << 3 & 0x380 | 0xE000 & v1 << 6 | v1 << 6 & 0x70000, 8);
    }

    @kotlin.f
    public static final a2 animateOffsetAsState-N6fFfp4(long v, e e0, U7.l l0, o o0, int v1, int v2) {
        if((v2 & 2) != 0) {
            e0 = AnimateAsStateKt.d;
        }
        if((v2 & 4) != 0) {
            l0 = null;
        }
        return AnimateAsStateKt.animateValueAsState(i.box-impl(v), H0.getVectorConverter(i.Companion), e0, null, null, l0, o0, v1 & 14 | v1 << 3 & 0x380 | v1 << 9 & 0x70000, 24);
    }

    @kotlin.f
    public static final a2 animateRectAsState(l l0, e e0, U7.l l1, o o0, int v, int v1) {
        if((v1 & 2) != 0) {
            e0 = AnimateAsStateKt.e;
        }
        if((v1 & 4) != 0) {
            l1 = null;
        }
        return AnimateAsStateKt.animateValueAsState(l0, H0.getVectorConverter(l.Companion), e0, null, null, l1, o0, v & 14 | v << 3 & 0x380 | v << 9 & 0x70000, 24);
    }

    public static final a2 animateRectAsState(l l0, e e0, String s, U7.l l1, o o0, int v, int v1) {
        if((v1 & 2) != 0) {
            e0 = AnimateAsStateKt.e;
        }
        if((v1 & 4) != 0) {
            s = "RectAnimation";
        }
        if((v1 & 8) != 0) {
            l1 = null;
        }
        return AnimateAsStateKt.animateValueAsState(l0, H0.getVectorConverter(l.Companion), e0, null, s, l1, o0, v & 14 | v << 3 & 0x380 | 0xE000 & v << 6 | v << 6 & 0x70000, 8);
    }

    @kotlin.f
    public static final a2 animateSizeAsState-LjSzlW0(long v, e e0, U7.l l0, o o0, int v1, int v2) {
        if((v2 & 2) != 0) {
            e0 = AnimateAsStateKt.c;
        }
        if((v2 & 4) != 0) {
            l0 = null;
        }
        return AnimateAsStateKt.animateValueAsState(r.box-impl(v), H0.getVectorConverter(r.Companion), e0, null, null, l0, o0, v1 & 14 | v1 << 3 & 0x380 | v1 << 9 & 0x70000, 24);
    }

    public static final a2 animateSizeAsState-YLp_XPw(long v, e e0, String s, U7.l l0, o o0, int v1, int v2) {
        e e1 = (v2 & 2) == 0 ? e0 : AnimateAsStateKt.c;
        String s1 = (v2 & 4) == 0 ? s : "SizeAnimation";
        return (v2 & 8) == 0 ? AnimateAsStateKt.animateValueAsState(r.box-impl(v), H0.getVectorConverter(r.Companion), e1, null, s1, l0, o0, v1 & 14 | v1 << 3 & 0x380 | 0xE000 & v1 << 6 | v1 << 6 & 0x70000, 8) : AnimateAsStateKt.animateValueAsState(r.box-impl(v), H0.getVectorConverter(r.Companion), e1, null, s1, null, o0, v1 & 14 | v1 << 3 & 0x380 | 0xE000 & v1 << 6 | v1 << 6 & 0x70000, 8);
    }

    @kotlin.f
    public static final a2 animateValueAsState(Object object0, F0 f00, e e0, Object object1, U7.l l0, o o0, int v, int v1) {
        e e1;
        if((v1 & 4) == 0) {
            e1 = e0;
        }
        else {
            Object object2 = ((s)o0).rememberedValue();
            if(object2 == o.Companion.getEmpty()) {
                object2 = f.spring$default(0.0f, 0.0f, null, 7, null);
                ((s)o0).updateRememberedValue(object2);
            }
            e1 = (l0)object2;
        }
        Object object3 = (v1 & 8) == 0 ? object1 : null;
        return (v1 & 16) == 0 ? AnimateAsStateKt.animateValueAsState(object0, f00, e1, object3, "ValueAnimation", l0, o0, (v & 8) << 9 | (v & 8 | 0x6000 | v & 14 | v & 0x70 | v & 0x380) | v & 0x1C00 | v << 3 & 0x70000, 0) : AnimateAsStateKt.animateValueAsState(object0, f00, e1, object3, "ValueAnimation", null, o0, (v & 8) << 9 | (v & 8 | 0x6000 | v & 14 | v & 0x70 | v & 0x380) | v & 0x1C00 | v << 3 & 0x70000, 0);
    }

    public static final a2 animateValueAsState(Object object0, F0 f00, e e0, Object object1, String s, U7.l l0, o o0, int v, int v1) {
        e e1;
        if((v1 & 4) == 0) {
            e1 = e0;
        }
        else {
            Object object2 = ((s)o0).rememberedValue();
            if(object2 == o.Companion.getEmpty()) {
                object2 = f.spring$default(0.0f, 0.0f, null, 7, null);
                ((s)o0).updateRememberedValue(object2);
            }
            e1 = (l0)object2;
        }
        Object object3 = (v1 & 8) == 0 ? object1 : null;
        s s1 = (s)o0;
        Object object4 = s1.rememberedValue();
        n n0 = o.Companion;
        if(object4 == n0.getEmpty()) {
            object4 = S1.mutableStateOf$default(null, null, 2, null);
            s1.updateRememberedValue(object4);
        }
        Object object5 = s1.rememberedValue();
        if(object5 == n0.getEmpty()) {
            object5 = new Animatable(object0, f00, object3, ((v1 & 16) == 0 ? s : "ValueAnimation"));
            s1.updateRememberedValue(object5);
        }
        a2 a20 = N1.rememberUpdatedState(((v1 & 0x20) == 0 ? l0 : null), s1, v >> 15 & 14);
        if(object3 != null && e1 instanceof l0 && !kotlin.jvm.internal.A.areEqual(((l0)e1).getVisibilityThreshold(), object3)) {
            e1 = f.spring(((l0)e1).getDampingRatio(), ((l0)e1).getStiffness(), object3);
        }
        a2 a21 = N1.rememberUpdatedState(e1, s1, 0);
        Object object6 = s1.rememberedValue();
        if(object6 == n0.getEmpty()) {
            object6 = kotlinx.coroutines.channels.n.Channel$default(-1, null, null, 6, null);
            s1.updateRememberedValue(object6);
        }
        boolean z = s1.changedInstance(((k)object6));
        boolean z1 = (v & 14 ^ 6) > 4 && s1.changedInstance(object0) || (v & 6) == 4;
        Object object7 = s1.rememberedValue();
        if((z1 | z) != 0 || object7 == n0.getEmpty()) {
            object7 = new a(((k)object6), object0) {
                final k $channel;
                final Object $targetValue;

                {
                    this.$channel = k0;
                    this.$targetValue = object0;
                    super(0);
                }

                @Override  // U7.a
                public Object invoke() {
                    this.invoke();
                    return L.INSTANCE;
                }

                public final void invoke() {
                    this.$channel.trySend-JP2dKIU(this.$targetValue);
                }
            };
            s1.updateRememberedValue(object7);
        }
        EffectsKt.SideEffect(((a)object7), s1, 0);
        boolean z2 = s1.changedInstance(((k)object6));
        boolean z3 = s1.changedInstance(((Animatable)object5));
        boolean z4 = s1.changed(a21);
        boolean z5 = s1.changed(a20);
        Object object8 = s1.rememberedValue();
        if((z2 | z3 | z4 | z5) != 0 || object8 == n0.getEmpty()) {
            object8 = new p(((k)object6), ((Animatable)object5), a21, a20, null) {
                final a2 $animSpec$delegate;
                final Animatable $animatable;
                final k $channel;
                final a2 $listener$delegate;
                private Object L$0;
                Object L$1;
                int label;

                {
                    this.$channel = k0;
                    this.$animatable = animatable0;
                    this.$animSpec$delegate = a20;
                    this.$listener$delegate = a21;
                    super(2, d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final d create(Object object0, d d0) {
                    d d1 = new androidx.compose.animation.core.AnimateAsStateKt.animateValueAsState.3.1(this.$channel, this.$animatable, this.$animSpec$delegate, this.$listener$delegate, d0);
                    d1.L$0 = object0;
                    return d1;
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    return this.invoke(((V)object0), ((d)object1));
                }

                public final Object invoke(V v0, d d0) {
                    return ((androidx.compose.animation.core.AnimateAsStateKt.animateValueAsState.3.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    Object object2;
                    V v1;
                    m m1;
                    m m0;
                    V v0;
                    Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                    switch(this.label) {
                        case 0: {
                            kotlin.r.throwOnFailure(object0);
                            v0 = (V)this.L$0;
                            m0 = this.$channel.iterator();
                            goto label_17;
                        }
                        case 1: {
                            m1 = (m)this.L$1;
                            v1 = (V)this.L$0;
                            kotlin.r.throwOnFailure(object0);
                            object2 = object0;
                            break;
                        }
                        default: {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        }
                    }
                    while(((Boolean)object2).booleanValue()) {
                        Object object3 = ((g)m1).next();
                        Object object4 = kotlinx.coroutines.channels.r.getOrNull-impl(this.$channel.tryReceive-PtdJZtk());
                        kotlinx.coroutines.l.launch$default(v1, null, null, new p(this.$animatable, this.$animSpec$delegate, this.$listener$delegate, null) {
                            final a2 $animSpec$delegate;
                            final Animatable $animatable;
                            final a2 $listener$delegate;
                            final Object $newTarget;
                            int label;

                            {
                                this.$newTarget = object0;
                                this.$animatable = animatable0;
                                this.$animSpec$delegate = a20;
                                this.$listener$delegate = a21;
                                super(2, d0);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final d create(Object object0, d d0) {
                                return new androidx.compose.animation.core.AnimateAsStateKt.animateValueAsState.3.1.1(this.$newTarget, this.$animatable, this.$animSpec$delegate, this.$listener$delegate, d0);
                            }

                            @Override  // U7.p
                            public Object invoke(Object object0, Object object1) {
                                return this.invoke(((V)object0), ((d)object1));
                            }

                            public final Object invoke(V v0, d d0) {
                                return ((androidx.compose.animation.core.AnimateAsStateKt.animateValueAsState.3.1.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object object0) {
                                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                                switch(this.label) {
                                    case 0: {
                                        kotlin.r.throwOnFailure(object0);
                                        Object object2 = this.$animatable.getTargetValue();
                                        if(!kotlin.jvm.internal.A.areEqual(this.$newTarget, object2)) {
                                            e e0 = AnimateAsStateKt.access$animateValueAsState$lambda$6(this.$animSpec$delegate);
                                            this.label = 1;
                                            if(Animatable.animateTo$default(this.$animatable, this.$newTarget, e0, null, null, this, 12, null) == object1) {
                                                return object1;
                                            }
                                            goto label_11;
                                        }
                                        break;
                                    }
                                    case 1: {
                                        kotlin.r.throwOnFailure(object0);
                                    label_11:
                                        U7.l l0 = AnimateAsStateKt.access$animateValueAsState$lambda$4(this.$listener$delegate);
                                        if(l0 != null) {
                                            l0.invoke(this.$animatable.getValue());
                                        }
                                        break;
                                    }
                                    default: {
                                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                    }
                                }
                                return L.INSTANCE;
                            }
                        }, 3, null);
                        m0 = (g)m1;
                        v0 = v1;
                    label_17:
                        this.L$0 = v0;
                        this.L$1 = m0;
                        this.label = 1;
                        object2 = ((g)m0).hasNext(this);
                        if(object2 == object1) {
                            return object1;
                        }
                        v1 = v0;
                        m1 = (g)m0;
                    }
                    return L.INSTANCE;
                }
            };
            s1.updateRememberedValue(object8);
        }
        EffectsKt.LaunchedEffect(((k)object6), ((p)object8), s1, 0);
        a2 a22 = (a2)((D0)object4).getValue();
        return a22 == null ? ((Animatable)object5).asState() : a22;
    }
}

