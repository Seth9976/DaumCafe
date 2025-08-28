package androidx.compose.material3;

import U7.p;
import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.H0;
import androidx.compose.runtime.a2;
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
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.l;

public final class TabIndicatorOffsetNode extends v implements K {
    public static final int $stable = 8;
    public a2 o;
    public int p;
    public boolean q;
    public Animatable r;
    public Animatable s;
    public j t;
    public j u;

    public TabIndicatorOffsetNode(a2 a20, int v, boolean z) {
        super();
        this.o = a20;
        this.p = v;
        this.q = z;
    }

    public final boolean getFollowContentSize() {
        return this.q;
    }

    public final int getSelectedTabIndex() {
        return this.p;
    }

    public final a2 getTabPositionsState() {
        return this.o;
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
        if(((List)this.o.getValue()).isEmpty()) {
            return q0.layout$default(q00, 0, 0, null, androidx.compose.material3.TabIndicatorOffsetNode.measure.1.INSTANCE, 4, null);
        }
        float f = this.q ? ((A2)((List)this.o.getValue()).get(this.p)).getContentWidth-D9Ej5fM() : ((A2)((List)this.o.getValue()).get(this.p)).getWidth-D9Ej5fM();
        j j0 = this.u;
        if(j0 == null) {
            this.u = j.box-impl(f);
        }
        else {
            Animatable animatable0 = this.s;
            if(animatable0 == null) {
                A.checkNotNull(j0);
                animatable0 = new Animatable(j0, H0.getVectorConverter(j.Companion), null, null, 12, null);
                this.s = animatable0;
            }
            if(!j.equals-impl0(f, ((j)animatable0.getTargetValue()).unbox-impl())) {
                l.launch$default(this.getCoroutineScope(), null, null, new p(f, null) {
                    final float $currentTabWidth;
                    final Animatable $widthAnim;
                    int label;

                    {
                        this.$widthAnim = animatable0;
                        this.$currentTabWidth = f;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final d create(Object object0, d d0) {
                        return new androidx.compose.material3.TabIndicatorOffsetNode.measure.2(this.$widthAnim, this.$currentTabWidth, d0);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((V)object0), ((d)object1));
                    }

                    public final Object invoke(V v0, d d0) {
                        return ((androidx.compose.material3.TabIndicatorOffsetNode.measure.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        Object object1 = a.getCOROUTINE_SUSPENDED();
                        switch(this.label) {
                            case 0: {
                                r.throwOnFailure(object0);
                                j j0 = j.box-impl(this.$currentTabWidth);
                                this.label = 1;
                                return Animatable.animateTo$default(this.$widthAnim, j0, TabRowKt.access$getTabRowIndicatorSpec$p(), null, null, this, 12, null) == object1 ? object1 : L.INSTANCE;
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
        }
        float f1 = ((A2)((List)this.o.getValue()).get(this.p)).getLeft-D9Ej5fM();
        j j1 = this.t;
        if(j1 == null) {
            this.t = j.box-impl(f1);
        }
        else {
            Animatable animatable1 = this.r;
            if(animatable1 == null) {
                A.checkNotNull(j1);
                animatable1 = new Animatable(j1, H0.getVectorConverter(j.Companion), null, null, 12, null);
                this.r = animatable1;
            }
            if(!j.equals-impl0(f1, ((j)animatable1.getTargetValue()).unbox-impl())) {
                l.launch$default(this.getCoroutineScope(), null, null, new p(f1, null) {
                    final float $indicatorOffset;
                    final Animatable $offsetAnim;
                    int label;

                    {
                        this.$offsetAnim = animatable0;
                        this.$indicatorOffset = f;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final d create(Object object0, d d0) {
                        return new androidx.compose.material3.TabIndicatorOffsetNode.measure.3(this.$offsetAnim, this.$indicatorOffset, d0);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((V)object0), ((d)object1));
                    }

                    public final Object invoke(V v0, d d0) {
                        return ((androidx.compose.material3.TabIndicatorOffsetNode.measure.3)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        Object object1 = a.getCOROUTINE_SUSPENDED();
                        switch(this.label) {
                            case 0: {
                                r.throwOnFailure(object0);
                                j j0 = j.box-impl(this.$indicatorOffset);
                                this.label = 1;
                                return Animatable.animateTo$default(this.$offsetAnim, j0, TabRowKt.access$getTabRowIndicatorSpec$p(), null, null, this, 12, null) == object1 ? object1 : L.INSTANCE;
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
        }
        Animatable animatable2 = this.r;
        if(animatable2 != null) {
            f1 = ((j)animatable2.getValue()).unbox-impl();
        }
        Animatable animatable3 = this.s;
        if(animatable3 != null) {
            f = ((j)animatable3.getValue()).unbox-impl();
        }
        N0 n00 = m00.measure-BRTryo0(c.copy-Zbe2FdA$default(v, q00.roundToPx-0680j_4(f), q00.roundToPx-0680j_4(f), 0, 0, 12, null));
        return q0.layout$default(q00, n00.getWidth(), n00.getHeight(), null, new U7.l(q00, f1) {
            final float $offset;
            final N0 $placeable;
            final q0 $this_measure;

            {
                this.$placeable = n00;
                this.$this_measure = q00;
                this.$offset = f;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((M0)object0));
                return L.INSTANCE;
            }

            public final void invoke(M0 m00) {
                int v = this.$this_measure.roundToPx-0680j_4(this.$offset);
                M0.place$default(m00, this.$placeable, v, 0, 0.0f, 4, null);
            }
        }, 4, null);

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001A\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/layout/M0;", "Lkotlin/L;", "invoke", "(Landroidx/compose/ui/layout/M0;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.material3.TabIndicatorOffsetNode.measure.1 extends Lambda implements U7.l {
            public static final androidx.compose.material3.TabIndicatorOffsetNode.measure.1 INSTANCE;

            static {
                androidx.compose.material3.TabIndicatorOffsetNode.measure.1.INSTANCE = new androidx.compose.material3.TabIndicatorOffsetNode.measure.1();
            }

            public androidx.compose.material3.TabIndicatorOffsetNode.measure.1() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((M0)object0));
                return L.INSTANCE;
            }

            public final void invoke(M0 m00) {
            }
        }

    }

    @Override  // androidx.compose.ui.node.K
    public int minIntrinsicHeight(androidx.compose.ui.layout.K k0, J j0, int v) {
        return K.super.minIntrinsicHeight(k0, j0, v);
    }

    @Override  // androidx.compose.ui.node.K
    public int minIntrinsicWidth(androidx.compose.ui.layout.K k0, J j0, int v) {
        return K.super.minIntrinsicWidth(k0, j0, v);
    }

    public final void setFollowContentSize(boolean z) {
        this.q = z;
    }

    public final void setSelectedTabIndex(int v) {
        this.p = v;
    }

    public final void setTabPositionsState(a2 a20) {
        this.o = a20;
    }
}

