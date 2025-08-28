package androidx.compose.material3;

import B.e;
import U7.l;
import U7.p;
import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.E0;
import androidx.compose.animation.core.H0;
import androidx.compose.animation.core.f;
import androidx.compose.animation.j0;
import androidx.compose.ui.layout.K;
import androidx.compose.ui.layout.M0;
import androidx.compose.ui.layout.N0;
import androidx.compose.ui.layout.m0;
import androidx.compose.ui.layout.o0;
import androidx.compose.ui.layout.q0;
import androidx.compose.ui.layout.w0;
import java.util.ArrayList;
import java.util.List;
import kotlin.L;
import kotlin.collections.h0;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.y;
import kotlin.r;
import kotlinx.coroutines.V;

public final class SegmentedButtonContentMeasurePolicy implements w0 {
    public static final int $stable;
    public final V a;
    public Animatable b;
    public Integer c;

    public SegmentedButtonContentMeasurePolicy(V v0) {
        super();
        this.a = v0;
    }

    public final Animatable getAnimatable() {
        return this.b;
    }

    public final V getScope() {
        return this.a;
    }

    @Override  // androidx.compose.ui.layout.w0
    public int maxIntrinsicHeight(K k0, List list0, int v) {
        return w0.super.maxIntrinsicHeight(k0, list0, v);
    }

    @Override  // androidx.compose.ui.layout.w0
    public int maxIntrinsicWidth(K k0, List list0, int v) {
        return w0.super.maxIntrinsicWidth(k0, list0, v);
    }

    @Override  // androidx.compose.ui.layout.w0
    public o0 measure-3p2s80s(q0 q00, List list0, long v) {
        int v23;
        Object object4;
        Object object2;
        Object object0;
        List list1 = (List)list0.get(0);
        List list2 = (List)list0.get(1);
        ArrayList arrayList0 = new ArrayList(list1.size());
        int v2 = list1.size();
        for(int v3 = 0; v3 < v2; v3 = e.d(((m0)list1.get(v3)), v, arrayList0, v3, 1)) {
        }
        if(arrayList0.isEmpty()) {
            object0 = null;
        }
        else {
            object0 = arrayList0.get(0);
            int v4 = ((N0)object0).getWidth();
            int v5 = h0.getLastIndex(arrayList0);
            if(1 <= v5) {
                for(int v6 = 1; true; ++v6) {
                    Object object1 = arrayList0.get(v6);
                    int v7 = ((N0)object1).getWidth();
                    if(v4 < v7) {
                        object0 = object1;
                        v4 = v7;
                    }
                    if(v6 == v5) {
                        break;
                    }
                }
            }
        }
        int v8 = ((N0)object0) == null ? 0 : ((N0)object0).getWidth();
        ArrayList arrayList1 = new ArrayList(list2.size());
        int v9 = list2.size();
        for(int v10 = 0; v10 < v9; v10 = e.d(((m0)list2.get(v10)), v, arrayList1, v10, 1)) {
        }
        if(arrayList1.isEmpty()) {
            object2 = null;
        }
        else {
            object2 = arrayList1.get(0);
            int v11 = ((N0)object2).getWidth();
            int v12 = h0.getLastIndex(arrayList1);
            if(1 <= v12) {
                for(int v13 = 1; true; ++v13) {
                    Object object3 = arrayList1.get(v13);
                    int v14 = ((N0)object3).getWidth();
                    if(v11 < v14) {
                        object2 = object3;
                        v11 = v14;
                    }
                    if(v13 == v12) {
                        break;
                    }
                }
            }
        }
        Integer integer0 = ((N0)object2) == null ? null : ((N0)object2).getWidth();
        if(arrayList1.isEmpty()) {
            object4 = null;
        }
        else {
            object4 = arrayList1.get(0);
            int v15 = ((N0)object4).getHeight();
            int v16 = h0.getLastIndex(arrayList1);
            if(1 <= v16) {
                for(int v1 = 1; true; ++v1) {
                    Object object5 = arrayList1.get(v1);
                    int v17 = ((N0)object5).getHeight();
                    if(v15 < v17) {
                        object4 = object5;
                        v15 = v17;
                    }
                    if(v1 == v16) {
                        break;
                    }
                }
            }
        }
        int v18 = ((N0)object4) == null ? 0 : ((N0)object4).getHeight();
        SegmentedButtonDefaults segmentedButtonDefaults0 = SegmentedButtonDefaults.INSTANCE;
        int v19 = Math.max(q00.roundToPx-0680j_4(segmentedButtonDefaults0.getIconSize-D9Ej5fM()), v8);
        int v20 = q00.roundToPx-0680j_4(SegmentedButtonKt.access$getIconSpacing$p());
        int v21 = integer0 == null ? 0 : ((int)integer0);
        if(v8 == 0) {
            int v22 = q00.roundToPx-0680j_4(segmentedButtonDefaults0.getIconSize-D9Ej5fM());
            v23 = -(q00.roundToPx-0680j_4(SegmentedButtonKt.access$getIconSpacing$p()) + v22) / 2;
        }
        else {
            v23 = 0;
        }
        Integer integer1 = this.c;
        if(integer1 == null) {
            this.c = v23;
            return q0.layout$default(q00, v20 + v19 + v21, v18, null, new l(q00, this, v23, arrayList1, v18) {
                final List $contentPlaceables;
                final int $height;
                final List $iconPlaceables;
                final int $offsetX;
                final q0 $this_measure;

                {
                    this.$iconPlaceables = list0;
                    this.$this_measure = q00;
                    SegmentedButtonContentMeasurePolicy.this = segmentedButtonContentMeasurePolicy0;
                    this.$offsetX = v;
                    this.$contentPlaceables = list1;
                    this.$height = v1;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((M0)object0));
                    return L.INSTANCE;
                }

                public final void invoke(M0 m00) {
                    List list0 = this.$iconPlaceables;
                    int v = this.$height;
                    int v1 = list0.size();
                    for(int v3 = 0; v3 < v1; ++v3) {
                        Object object0 = list0.get(v3);
                        M0.place$default(m00, ((N0)object0), 0, j0.g(((N0)object0), v, 2), 0.0f, 4, null);
                    }
                    int v4 = this.$this_measure.roundToPx-0680j_4(SegmentedButtonDefaults.INSTANCE.getIconSize-D9Ej5fM());
                    int v5 = this.$this_measure.roundToPx-0680j_4(SegmentedButtonKt.access$getIconSpacing$p());
                    Animatable animatable0 = SegmentedButtonContentMeasurePolicy.this.getAnimatable();
                    int v6 = animatable0 == null ? this.$offsetX : ((Number)animatable0.getValue()).intValue();
                    List list1 = this.$contentPlaceables;
                    int v7 = this.$height;
                    int v8 = list1.size();
                    for(int v2 = 0; v2 < v8; ++v2) {
                        Object object1 = list1.get(v2);
                        M0.place$default(m00, ((N0)object1), v5 + v4 + v6, j0.g(((N0)object1), v7, 2), 0.0f, 4, null);
                    }
                }
            }, 4, null);
        }
        Animatable animatable0 = this.b;
        if(animatable0 == null) {
            A.checkNotNull(integer1);
            animatable0 = new Animatable(integer1, H0.getVectorConverter(y.INSTANCE), null, null, 12, null);
            this.b = animatable0;
        }
        if(((Number)animatable0.getTargetValue()).intValue() != v23) {
            androidx.compose.material3.SegmentedButtonContentMeasurePolicy.measure.1 segmentedButtonContentMeasurePolicy$measure$10 = new p(v23, null) {
                final Animatable $anim;
                final int $offsetX;
                int label;

                {
                    this.$anim = animatable0;
                    this.$offsetX = v;
                    super(2, d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final d create(Object object0, d d0) {
                    return new androidx.compose.material3.SegmentedButtonContentMeasurePolicy.measure.1(this.$anim, this.$offsetX, d0);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    return this.invoke(((V)object0), ((d)object1));
                }

                public final Object invoke(V v0, d d0) {
                    return ((androidx.compose.material3.SegmentedButtonContentMeasurePolicy.measure.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    Object object1 = a.getCOROUTINE_SUSPENDED();
                    switch(this.label) {
                        case 0: {
                            r.throwOnFailure(object0);
                            E0 e00 = f.tween$default(350, 0, null, 6, null);
                            this.label = 1;
                            return Animatable.animateTo$default(this.$anim, O7.a.boxInt(this.$offsetX), e00, null, null, this, 12, null) == object1 ? object1 : L.INSTANCE;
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
            };
            kotlinx.coroutines.l.launch$default(this.a, null, null, segmentedButtonContentMeasurePolicy$measure$10, 3, null);
        }
        return q0.layout$default(q00, v20 + v19 + v21, v18, null, new l(q00, this, v23, arrayList1, v18) {
            final List $contentPlaceables;
            final int $height;
            final List $iconPlaceables;
            final int $offsetX;
            final q0 $this_measure;

            {
                this.$iconPlaceables = list0;
                this.$this_measure = q00;
                SegmentedButtonContentMeasurePolicy.this = segmentedButtonContentMeasurePolicy0;
                this.$offsetX = v;
                this.$contentPlaceables = list1;
                this.$height = v1;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((M0)object0));
                return L.INSTANCE;
            }

            public final void invoke(M0 m00) {
                List list0 = this.$iconPlaceables;
                int v = this.$height;
                int v1 = list0.size();
                for(int v3 = 0; v3 < v1; ++v3) {
                    Object object0 = list0.get(v3);
                    M0.place$default(m00, ((N0)object0), 0, j0.g(((N0)object0), v, 2), 0.0f, 4, null);
                }
                int v4 = this.$this_measure.roundToPx-0680j_4(SegmentedButtonDefaults.INSTANCE.getIconSize-D9Ej5fM());
                int v5 = this.$this_measure.roundToPx-0680j_4(SegmentedButtonKt.access$getIconSpacing$p());
                Animatable animatable0 = SegmentedButtonContentMeasurePolicy.this.getAnimatable();
                int v6 = animatable0 == null ? this.$offsetX : ((Number)animatable0.getValue()).intValue();
                List list1 = this.$contentPlaceables;
                int v7 = this.$height;
                int v8 = list1.size();
                for(int v2 = 0; v2 < v8; ++v2) {
                    Object object1 = list1.get(v2);
                    M0.place$default(m00, ((N0)object1), v5 + v4 + v6, j0.g(((N0)object1), v7, 2), 0.0f, 4, null);
                }
            }
        }, 4, null);
    }

    @Override  // androidx.compose.ui.layout.w0
    public int minIntrinsicHeight(K k0, List list0, int v) {
        return w0.super.minIntrinsicHeight(k0, list0, v);
    }

    @Override  // androidx.compose.ui.layout.w0
    public int minIntrinsicWidth(K k0, List list0, int v) {
        return w0.super.minIntrinsicWidth(k0, list0, v);
    }

    public final void setAnimatable(Animatable animatable0) {
        this.b = animatable0;
    }
}

