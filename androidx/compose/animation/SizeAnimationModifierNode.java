package androidx.compose.animation;

import U7.p;
import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimationEndReason;
import androidx.compose.animation.core.H0;
import androidx.compose.animation.core.c;
import androidx.compose.animation.core.e;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.S1;
import androidx.compose.ui.g;
import androidx.compose.ui.layout.M0;
import androidx.compose.ui.layout.N0;
import androidx.compose.ui.layout.m0;
import androidx.compose.ui.layout.o0;
import androidx.compose.ui.layout.q0;
import androidx.compose.ui.unit.LayoutDirection;
import g0.A;
import g0.B;
import g0.d;
import kotlin.L;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.s;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.l;

public final class SizeAnimationModifierNode extends I {
    public e o;
    public g p;
    public p q;
    public long r;
    public long s;
    public boolean t;
    public final D0 u;

    public SizeAnimationModifierNode(e e0, g g0, p p0) {
        super();
        this.o = e0;
        this.p = g0;
        this.q = p0;
        this.r = k.getInvalidSize();
        this.s = d.Constraints$default(0, 0, 0, 0, 15, null);
        this.u = S1.mutableStateOf$default(null, null, 2, null);
    }

    public SizeAnimationModifierNode(e e0, g g0, p p0, int v, s s0) {
        if((v & 2) != 0) {
            g0 = g.Companion.getTopStart();
        }
        if((v & 4) != 0) {
            p0 = null;
        }
        this(e0, g0, p0);
    }

    public final long animateTo-mzRDjE0(long v) {
        f0 f00 = this.getAnimData();
        boolean z = true;
        if(f00 == null) {
            A a0 = A.box-impl(v);
            A a1 = A.box-impl(B.IntSize(1, 1));
            f00 = new f0(new Animatable(a0, H0.getVectorConverter(A.Companion), a1, null, 8, null), v, null);
        }
        else {
            if(A.equals-impl0(v, ((A)f00.getAnim().getValue()).unbox-impl()) || f00.getAnim().isRunning()) {
                z = false;
            }
            if(!A.equals-impl0(v, ((A)f00.getAnim().getTargetValue()).unbox-impl()) || z) {
                f00.setStartSize-ozmzZPI(((A)f00.getAnim().getValue()).unbox-impl());
                l.launch$default(this.getCoroutineScope(), null, null, new p(v, this, null) {
                    final long $targetSize;
                    final f0 $this_apply;
                    int label;

                    {
                        this.$this_apply = f00;
                        this.$targetSize = v;
                        SizeAnimationModifierNode.this = sizeAnimationModifierNode0;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                        return new androidx.compose.animation.SizeAnimationModifierNode.animateTo.data.1.1(this.$this_apply, this.$targetSize, SizeAnimationModifierNode.this, d0);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
                    }

                    public final Object invoke(V v0, kotlin.coroutines.d d0) {
                        return ((androidx.compose.animation.SizeAnimationModifierNode.animateTo.data.1.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        Object object1 = a.getCOROUTINE_SUSPENDED();
                        switch(this.label) {
                            case 0: {
                                r.throwOnFailure(object0);
                                A a0 = A.box-impl(this.$targetSize);
                                this.label = 1;
                                object0 = Animatable.animateTo$default(this.$this_apply.getAnim(), a0, SizeAnimationModifierNode.this.getAnimationSpec(), null, null, this, 12, null);
                                if(object0 == object1) {
                                    return object1;
                                }
                                break;
                            }
                            case 1: {
                                r.throwOnFailure(object0);
                                break;
                            }
                            default: {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            }
                        }
                        if(((c)object0).getEndReason() == AnimationEndReason.Finished) {
                            p p0 = SizeAnimationModifierNode.this.getListener();
                            if(p0 != null) {
                                p0.invoke(A.box-impl(this.$this_apply.getStartSize-YbymL2g()), ((c)object0).getEndState().getValue());
                            }
                        }
                        return L.INSTANCE;
                    }
                }, 3, null);
            }
        }
        this.setAnimData(f00);
        return ((A)f00.getAnim().getValue()).unbox-impl();
    }

    public final g getAlignment() {
        return this.p;
    }

    public final f0 getAnimData() {
        return (f0)this.u.getValue();
    }

    public final e getAnimationSpec() {
        return this.o;
    }

    public final p getListener() {
        return this.q;
    }

    @Override  // androidx.compose.animation.I
    public o0 measure-3p2s80s(q0 q00, m0 m00, long v) {
        long v2;
        N0 n00;
        if(q00.isLookingAhead()) {
            this.s = v;
            this.t = true;
            n00 = m00.measure-BRTryo0(v);
        }
        else {
            n00 = m00.measure-BRTryo0((this.t ? this.s : v));
        }
        long v1 = B.IntSize(n00.getWidth(), n00.getHeight());
        if(q00.isLookingAhead()) {
            this.r = v1;
            v2 = v1;
        }
        else {
            v2 = d.constrain-4WqzIAM(v, this.animateTo-mzRDjE0((k.isValid-ozmzZPI(this.r) ? this.r : v1)));
        }
        int v3 = A.getWidth-impl(v2);
        int v4 = A.getHeight-impl(v2);
        return q0.layout$default(q00, v3, v4, null, new U7.l(v1, v3, v4, q00, n00) {
            final int $height;
            final long $measuredSize;
            final N0 $placeable;
            final q0 $this_measure;
            final int $width;

            {
                SizeAnimationModifierNode.this = sizeAnimationModifierNode0;
                this.$measuredSize = v;
                this.$width = v1;
                this.$height = v2;
                this.$this_measure = q00;
                this.$placeable = n00;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((M0)object0));
                return L.INSTANCE;
            }

            public final void invoke(M0 m00) {
                g g0 = SizeAnimationModifierNode.this.getAlignment();
                LayoutDirection layoutDirection0 = this.$this_measure.getLayoutDirection();
                long v = g0.align-KFBX0sM(this.$measuredSize, B.IntSize(this.$width, this.$height), layoutDirection0);
                M0.place-70tqf50$default(m00, this.$placeable, v, 0.0f, 2, null);
            }
        }, 4, null);
    }

    @Override  // androidx.compose.ui.v
    public void onAttach() {
        super.onAttach();
        this.r = k.getInvalidSize();
        this.t = false;
    }

    @Override  // androidx.compose.ui.v
    public void onReset() {
        super.onReset();
        this.setAnimData(null);
    }

    public final void setAlignment(g g0) {
        this.p = g0;
    }

    public final void setAnimData(f0 f00) {
        this.u.setValue(f00);
    }

    public final void setAnimationSpec(e e0) {
        this.o = e0;
    }

    public final void setListener(p p0) {
        this.q = p0;
    }
}

