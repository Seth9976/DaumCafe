package androidx.compose.material3;

import G.d0;
import U7.p;
import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.h0;
import androidx.compose.foundation.interaction.m;
import androidx.compose.ui.layout.J;
import androidx.compose.ui.layout.M0;
import androidx.compose.ui.layout.N0;
import androidx.compose.ui.layout.m0;
import androidx.compose.ui.layout.o0;
import androidx.compose.ui.layout.q0;
import androidx.compose.ui.node.K;
import androidx.compose.ui.v;
import g0.c;
import g0.j;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Ref.IntRef;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.l;

public final class ThumbNode extends v implements K {
    public m o;
    public boolean p;
    public boolean q;
    public Animatable r;
    public Animatable s;
    public float t;
    public float u;

    public ThumbNode(m m0, boolean z) {
        super();
        this.o = m0;
        this.p = z;
        this.t = NaNf;
        this.u = NaNf;
    }

    public static final void access$setPressed$p(ThumbNode thumbNode0, boolean z) {
        thumbNode0.q = z;
    }

    public final boolean getChecked() {
        return this.p;
    }

    public final m getInteractionSource() {
        return this.o;
    }

    @Override  // androidx.compose.ui.v
    public boolean getShouldAutoInvalidate() {
        return false;
    }

    @Override  // androidx.compose.ui.node.K
    public int maxIntrinsicHeight(androidx.compose.ui.layout.K k0, J j0, int v) {
        return K.super.maxIntrinsicHeight(k0, j0, v);
    }

    @Override  // androidx.compose.ui.node.K
    public int maxIntrinsicWidth(androidx.compose.ui.layout.K k0, J j0, int v) {
        return K.super.maxIntrinsicWidth(k0, j0, v);
    }

    @Override  // androidx.compose.ui.node.K
    public o0 measure-3p2s80s(q0 q00, m0 m00, long v) {
        float f;
        boolean z = m00.maxIntrinsicHeight(c.getMaxWidth-impl(v)) != 0 && m00.maxIntrinsicWidth(c.getMaxHeight-impl(v)) != 0;
        if(this.q) {
            f = d0.INSTANCE.getPressedHandleWidth-D9Ej5fM();
        }
        else {
            f = z || this.p ? SwitchKt.getThumbDiameter() : SwitchKt.getUncheckedThumbDiameter();
        }
        float f1 = q00.toPx-0680j_4(f);
        float f2 = this.s == null ? f1 : ((Number)this.s.getValue()).floatValue();
        N0 n00 = m00.measure-BRTryo0(c.Companion.fixed-JhjzzOo(((int)f2), ((int)f2)));
        float f3 = q00.toPx-0680j_4(j.constructor-impl(j.constructor-impl(SwitchKt.d - q00.toDp-u2uoSUM(f1)) / 2.0f));
        float f4 = q00.toPx-0680j_4(SwitchKt.c - SwitchKt.getThumbDiameter() - SwitchKt.e);
        boolean z1 = this.q;
        if(z1 && this.p) {
            f3 = f4 - q00.toPx-0680j_4(d0.INSTANCE.getTrackOutlineWidth-D9Ej5fM());
        }
        else if(z1 && !this.p) {
            f3 = q00.toPx-0680j_4(d0.INSTANCE.getTrackOutlineWidth-D9Ej5fM());
        }
        else if(this.p) {
            f3 = f4;
        }
        if(!A.areEqual((this.s == null ? null : ((Float)this.s.getTargetValue())), f1)) {
            l.launch$default(this.getCoroutineScope(), null, null, new p(f1, null) {
                final float $size;
                int label;

                {
                    ThumbNode.this = thumbNode0;
                    this.$size = f;
                    super(2, d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final d create(Object object0, d d0) {
                    return new androidx.compose.material3.ThumbNode.measure.1(ThumbNode.this, this.$size, d0);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    return this.invoke(((V)object0), ((d)object1));
                }

                public final Object invoke(V v0, d d0) {
                    return ((androidx.compose.material3.ThumbNode.measure.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    androidx.compose.animation.core.c c0;
                    Object object1 = a.getCOROUTINE_SUSPENDED();
                    switch(this.label) {
                        case 0: {
                            r.throwOnFailure(object0);
                            Animatable animatable0 = ThumbNode.this.s;
                            if(animatable0 != null) {
                                Float float0 = O7.a.boxFloat(this.$size);
                                h0 h00 = ThumbNode.this.q ? SwitchKt.f : SwitchKt.g;
                                this.label = 1;
                                object0 = Animatable.animateTo$default(animatable0, float0, h00, null, null, this, 12, null);
                                if(object0 == object1) {
                                    return object1;
                                }
                                c0 = (androidx.compose.animation.core.c)object0;
                                return L.INSTANCE;
                            }
                            break;
                        }
                        case 1: {
                            r.throwOnFailure(object0);
                            c0 = (androidx.compose.animation.core.c)object0;
                            break;
                        }
                        default: {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        }
                    }
                    return L.INSTANCE;
                }
            }, 3, null);
        }
        if(!A.areEqual((this.r == null ? null : ((Float)this.r.getTargetValue())), f3)) {
            l.launch$default(this.getCoroutineScope(), null, null, new p(f3, null) {
                final float $offset;
                int label;

                {
                    ThumbNode.this = thumbNode0;
                    this.$offset = f;
                    super(2, d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final d create(Object object0, d d0) {
                    return new androidx.compose.material3.ThumbNode.measure.2(ThumbNode.this, this.$offset, d0);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    return this.invoke(((V)object0), ((d)object1));
                }

                public final Object invoke(V v0, d d0) {
                    return ((androidx.compose.material3.ThumbNode.measure.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    androidx.compose.animation.core.c c0;
                    Object object1 = a.getCOROUTINE_SUSPENDED();
                    switch(this.label) {
                        case 0: {
                            r.throwOnFailure(object0);
                            Animatable animatable0 = ThumbNode.this.r;
                            if(animatable0 != null) {
                                Float float0 = O7.a.boxFloat(this.$offset);
                                h0 h00 = ThumbNode.this.q ? SwitchKt.f : SwitchKt.g;
                                this.label = 1;
                                object0 = Animatable.animateTo$default(animatable0, float0, h00, null, null, this, 12, null);
                                if(object0 == object1) {
                                    return object1;
                                }
                                c0 = (androidx.compose.animation.core.c)object0;
                                return L.INSTANCE;
                            }
                            break;
                        }
                        case 1: {
                            r.throwOnFailure(object0);
                            c0 = (androidx.compose.animation.core.c)object0;
                            break;
                        }
                        default: {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        }
                    }
                    return L.INSTANCE;
                }
            }, 3, null);
        }
        if(Float.isNaN(this.u) && Float.isNaN(this.t)) {
            this.u = f1;
            this.t = f3;
        }
        return q0.layout$default(q00, ((int)f2), ((int)f2), null, new U7.l(this, f3) {
            final float $offset;
            final N0 $placeable;

            {
                this.$placeable = n00;
                ThumbNode.this = thumbNode0;
                this.$offset = f;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((M0)object0));
                return L.INSTANCE;
            }

            public final void invoke(M0 m00) {
                Animatable animatable0 = ThumbNode.this.r;
                float f = animatable0 == null ? this.$offset : ((Number)animatable0.getValue()).floatValue();
                M0.placeRelative$default(m00, this.$placeable, ((int)f), 0, 0.0f, 4, null);
            }
        }, 4, null);
    }

    @Override  // androidx.compose.ui.node.K
    public int minIntrinsicHeight(androidx.compose.ui.layout.K k0, J j0, int v) {
        return K.super.minIntrinsicHeight(k0, j0, v);
    }

    @Override  // androidx.compose.ui.node.K
    public int minIntrinsicWidth(androidx.compose.ui.layout.K k0, J j0, int v) {
        return K.super.minIntrinsicWidth(k0, j0, v);
    }

    @Override  // androidx.compose.ui.v
    public void onAttach() {
        l.launch$default(this.getCoroutineScope(), null, null, new p(null) {
            int label;

            {
                ThumbNode.this = thumbNode0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new androidx.compose.material3.ThumbNode.onAttach.1(ThumbNode.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((androidx.compose.material3.ThumbNode.onAttach.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        Ref.IntRef ref$IntRef0 = new Ref.IntRef();
                        h h0 = ThumbNode.this.getInteractionSource().getInteractions();
                        D2 d20 = new D2(ref$IntRef0, ThumbNode.this);
                        this.label = 1;
                        return h0.collect(d20, this) == object1 ? object1 : L.INSTANCE;
                    }
                    case 1: {
                        r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        }, 3, null);
    }

    public final void setChecked(boolean z) {
        this.p = z;
    }

    public final void setInteractionSource(m m0) {
        this.o = m0;
    }

    public final void update() {
        if(this.s == null && !Float.isNaN(this.u)) {
            this.s = androidx.compose.animation.core.a.Animatable$default(this.u, 0.0f, 2, null);
        }
        if(this.r == null && !Float.isNaN(this.t)) {
            this.r = androidx.compose.animation.core.a.Animatable$default(this.t, 0.0f, 2, null);
        }
    }
}

