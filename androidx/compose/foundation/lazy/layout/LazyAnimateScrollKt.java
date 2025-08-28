package androidx.compose.foundation.lazy.layout;

import U7.l;
import U7.p;
import Z7.B;
import androidx.compose.animation.core.SuspendAnimationKt;
import androidx.compose.animation.core.g;
import androidx.compose.animation.core.h;
import androidx.compose.foundation.gestures.J;
import g0.e;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.Ref.BooleanRef;
import kotlin.jvm.internal.Ref.FloatRef;
import kotlin.jvm.internal.Ref.IntRef;
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlin.r;

public abstract class LazyAnimateScrollKt {
    public static final float a;
    public static final float b;
    public static final float c;

    static {
        LazyAnimateScrollKt.a = 2500.0f;
        LazyAnimateScrollKt.b = 1500.0f;
        LazyAnimateScrollKt.c = 50.0f;
    }

    public static final Object animateScrollToItem(j j0, int v, int v1, int v2, e e0, d d0) {
        Object object0 = j0.scroll(new p(v, e0, j0, v1, v2, null) {
            final e $density;
            final int $index;
            final int $numOfItemsForTeleport;
            final int $scrollOffset;
            final j $this_animateScrollToItem;
            float F$0;
            float F$1;
            float F$2;
            int I$0;
            private Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            int label;

            {
                this.$index = v;
                this.$density = e0;
                this.$this_animateScrollToItem = j0;
                this.$scrollOffset = v1;
                this.$numOfItemsForTeleport = v2;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new androidx.compose.foundation.lazy.layout.LazyAnimateScrollKt.animateScrollToItem.2(this.$index, this.$density, this.$this_animateScrollToItem, this.$scrollOffset, this.$numOfItemsForTeleport, d0);
                d1.L$0 = object0;
                return d1;
            }

            public final Object invoke(J j0, d d0) {
                return ((androidx.compose.foundation.lazy.layout.LazyAnimateScrollKt.animateScrollToItem.2)this.create(j0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((J)object0), ((d)object1));
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                J j4;
                Ref.FloatRef ref$FloatRef0;
                float f11;
                float f10;
                Object object3;
                J j2;
                ItemFoundInScroll itemFoundInScroll1;
                Object object2;
                Ref.IntRef ref$IntRef1;
                int v2;
                float f5;
                J j1;
                float f4;
                float f3;
                Ref.ObjectRef ref$ObjectRef0;
                Ref.BooleanRef ref$BooleanRef0;
                Object object1 = a.getCOROUTINE_SUSPENDED();
            alab1:
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        J j0 = (J)this.L$0;
                        int v = this.$index;
                        if(((float)v) < 0.0f) {
                            throw new IllegalArgumentException(("Index should be non-negative (" + v + ')').toString());
                        }
                        try {
                            float f = this.$density.toPx-0680j_4(LazyAnimateScrollKt.a);
                            float f1 = this.$density.toPx-0680j_4(LazyAnimateScrollKt.b);
                            float f2 = this.$density.toPx-0680j_4(LazyAnimateScrollKt.c);
                            ref$BooleanRef0 = new Ref.BooleanRef();
                            ref$BooleanRef0.element = true;
                            ref$ObjectRef0 = new Ref.ObjectRef();
                            ref$ObjectRef0.element = h.AnimationState$default(0.0f, 0.0f, 0L, 0L, false, 30, null);
                            if(!LazyAnimateScrollKt.isItemVisible(this.$this_animateScrollToItem, this.$index)) {
                                int v1 = this.$this_animateScrollToItem.getFirstVisibleItemIndex();
                                Ref.IntRef ref$IntRef0 = new Ref.IntRef();
                                ref$IntRef0.element = 1;
                                f3 = f1;
                                f4 = f2;
                                j1 = j0;
                                f5 = f;
                                v2 = this.$index <= v1 ? 0 : 1;
                                ref$IntRef1 = ref$IntRef0;
                                goto label_59;
                            }
                        }
                        catch(ItemFoundInScroll itemFoundInScroll0) {
                            object2 = object1;
                            itemFoundInScroll1 = itemFoundInScroll0;
                            j2 = j0;
                            goto label_99;
                        }
                        try {
                            object2 = object1;
                            throw new ItemFoundInScroll(W7.d.roundToInt(this.$this_animateScrollToItem.calculateDistanceTo(this.$index)), ((g)ref$ObjectRef0.element));
                        }
                        catch(ItemFoundInScroll itemFoundInScroll0) {
                        }
                        itemFoundInScroll1 = itemFoundInScroll0;
                        j2 = j0;
                        goto label_99;
                    }
                    case 1: {
                        v2 = this.I$0;
                        float f6 = this.F$2;
                        float f7 = this.F$1;
                        float f8 = this.F$0;
                        Ref.IntRef ref$IntRef2 = (Ref.IntRef)this.L$3;
                        ref$ObjectRef0 = (Ref.ObjectRef)this.L$2;
                        Ref.BooleanRef ref$BooleanRef1 = (Ref.BooleanRef)this.L$1;
                        J j3 = (J)this.L$0;
                        try {
                            r.throwOnFailure(object0);
                            f4 = f6;
                            f3 = f7;
                            object3 = object1;
                            f5 = f8;
                            j1 = j3;
                            ref$IntRef1 = ref$IntRef2;
                            ref$BooleanRef0 = ref$BooleanRef1;
                        }
                        catch(ItemFoundInScroll itemFoundInScroll2) {
                            itemFoundInScroll1 = itemFoundInScroll2;
                            j2 = j3;
                            object2 = object1;
                            goto label_99;
                        }
                        while(true) {
                            ++ref$IntRef1.element;
                            object1 = object3;
                            try {
                            label_59:
                                if(!ref$BooleanRef0.element || this.$this_animateScrollToItem.getItemCount() <= 0) {
                                    break alab1;
                                }
                                float f9 = this.$this_animateScrollToItem.calculateDistanceTo(this.$index) + ((float)this.$scrollOffset);
                                if(Math.abs(f9) < f5) {
                                    f10 = Math.max(Math.abs(f9), f4);
                                    if(v2 == 0) {
                                        f10 = -f10;
                                    }
                                }
                                else if(v2 == 0) {
                                    f10 = -f5;
                                }
                                else {
                                    f11 = f5;
                                    goto label_71;
                                }
                                f11 = f10;
                            label_71:
                                ref$ObjectRef0.element = h.copy$default(((g)ref$ObjectRef0.element), 0.0f, 0.0f, 0L, 0L, false, 30, null);
                                ref$FloatRef0 = new Ref.FloatRef();
                                g g0 = (g)ref$ObjectRef0.element;
                                boolean z = ((Number)((g)ref$ObjectRef0.element).getVelocity()).floatValue() != 0.0f;
                            }
                            catch(ItemFoundInScroll itemFoundInScroll3) {
                                j4 = j1;
                                object2 = object1;
                                goto label_97;
                            }
                            try {
                                j4 = j1;
                                androidx.compose.foundation.lazy.layout.LazyAnimateScrollKt.animateScrollToItem.2.3 lazyAnimateScrollKt$animateScrollToItem$2$30 = new l(this.$index, f11, ref$FloatRef0, j1, ref$BooleanRef0, v2 != 0, f3, ref$IntRef1, this.$numOfItemsForTeleport, this.$scrollOffset, ref$ObjectRef0) {
                                    final J $$this$scroll;
                                    final Ref.ObjectRef $anim;
                                    final float $boundDistancePx;
                                    final boolean $forward;
                                    final int $index;
                                    final Ref.BooleanRef $loop;
                                    final Ref.IntRef $loops;
                                    final int $numOfItemsForTeleport;
                                    final Ref.FloatRef $prevValue;
                                    final int $scrollOffset;
                                    final float $target;
                                    final j $this_animateScrollToItem;

                                    {
                                        this.$this_animateScrollToItem = j0;
                                        this.$index = v;
                                        this.$target = f;
                                        this.$prevValue = ref$FloatRef0;
                                        this.$$this$scroll = j1;
                                        this.$loop = ref$BooleanRef0;
                                        this.$forward = z;
                                        this.$boundDistancePx = f1;
                                        this.$loops = ref$IntRef0;
                                        this.$numOfItemsForTeleport = v1;
                                        this.$scrollOffset = v2;
                                        this.$anim = ref$ObjectRef0;
                                        super(1);
                                    }

                                    @Override  // U7.l
                                    public Object invoke(Object object0) {
                                        this.invoke(((androidx.compose.animation.core.d)object0));
                                        return L.INSTANCE;
                                    }

                                    public final void invoke(androidx.compose.animation.core.d d0) {
                                        if(!LazyAnimateScrollKt.isItemVisible(this.$this_animateScrollToItem, this.$index)) {
                                            float f = (this.$target > 0.0f ? B.coerceAtMost(((Number)d0.getValue()).floatValue(), this.$target) : B.coerceAtLeast(((Number)d0.getValue()).floatValue(), this.$target)) - this.$prevValue.element;
                                            float f1 = this.$$this$scroll.scrollBy(f);
                                            if(!LazyAnimateScrollKt.isItemVisible(this.$this_animateScrollToItem, this.$index) && !androidx.compose.foundation.lazy.layout.LazyAnimateScrollKt.animateScrollToItem.2.invokeSuspend$isOvershot(this.$forward, this.$this_animateScrollToItem, this.$index, this.$scrollOffset)) {
                                                if(f != f1) {
                                                    d0.cancelAnimation();
                                                    this.$loop.element = false;
                                                    return;
                                                }
                                                this.$prevValue.element += f;
                                                if(!this.$forward) {
                                                    if(((Number)d0.getValue()).floatValue() < -this.$boundDistancePx) {
                                                        d0.cancelAnimation();
                                                    }
                                                }
                                                else if(((Number)d0.getValue()).floatValue() > this.$boundDistancePx) {
                                                    d0.cancelAnimation();
                                                }
                                                if(!this.$forward) {
                                                    if(this.$loops.element >= 2) {
                                                        int v2 = this.$this_animateScrollToItem.getFirstVisibleItemIndex();
                                                        int v3 = this.$index;
                                                        int v4 = this.$numOfItemsForTeleport;
                                                        if(v2 - v3 > v4) {
                                                            this.$this_animateScrollToItem.snapToItem(this.$$this$scroll, v3 + v4, 0);
                                                        }
                                                    }
                                                }
                                                else if(this.$loops.element >= 2) {
                                                    int v = this.$this_animateScrollToItem.getLastVisibleItemIndex();
                                                    int v1 = this.$numOfItemsForTeleport;
                                                    if(this.$index - v > v1) {
                                                        this.$this_animateScrollToItem.snapToItem(this.$$this$scroll, this.$index - v1, 0);
                                                    }
                                                }
                                            }
                                        }
                                        if(androidx.compose.foundation.lazy.layout.LazyAnimateScrollKt.animateScrollToItem.2.invokeSuspend$isOvershot(this.$forward, this.$this_animateScrollToItem, this.$index, this.$scrollOffset)) {
                                            this.$this_animateScrollToItem.snapToItem(this.$$this$scroll, this.$index, this.$scrollOffset);
                                            this.$loop.element = false;
                                            d0.cancelAnimation();
                                            return;
                                        }
                                        if(LazyAnimateScrollKt.isItemVisible(this.$this_animateScrollToItem, this.$index)) {
                                            throw new ItemFoundInScroll(W7.d.roundToInt(this.$this_animateScrollToItem.calculateDistanceTo(this.$index)), ((g)this.$anim.element));
                                        }
                                    }
                                };
                                this.L$0 = j1;
                                this.L$1 = ref$BooleanRef0;
                                this.L$2 = ref$ObjectRef0;
                                this.L$3 = ref$IntRef1;
                                this.F$0 = f5;
                                this.F$1 = f3;
                                this.F$2 = f4;
                                this.I$0 = v2;
                                this.label = 1;
                                j4 = j1;
                                object3 = object1;
                                if(SuspendAnimationKt.animateTo$default(g0, O7.a.boxFloat(f11), null, z, lazyAnimateScrollKt$animateScrollToItem$2$30, this, 2, null) == object3) {
                                    return object3;
                                }
                                goto label_114;
                            }
                            catch(ItemFoundInScroll itemFoundInScroll3) {
                                object2 = object1;
                            }
                        label_97:
                            itemFoundInScroll1 = itemFoundInScroll3;
                            j2 = j4;
                        label_99:
                            g g1 = h.copy$default(itemFoundInScroll1.getPreviousAnimation(), 0.0f, 0.0f, 0L, 0L, false, 30, null);
                            float f12 = (float)(itemFoundInScroll1.getItemOffset() + this.$scrollOffset);
                            Ref.FloatRef ref$FloatRef1 = new Ref.FloatRef();
                            int v3 = ((Number)g1.getVelocity()).floatValue() == 0.0f ? 1 : 0;
                            androidx.compose.foundation.lazy.layout.LazyAnimateScrollKt.animateScrollToItem.2.5 lazyAnimateScrollKt$animateScrollToItem$2$50 = new l(ref$FloatRef1, j2) {
                                final J $$this$scroll;
                                final Ref.FloatRef $prevValue;
                                final float $target;

                                {
                                    this.$target = f;
                                    this.$prevValue = ref$FloatRef0;
                                    this.$$this$scroll = j0;
                                    super(1);
                                }

                                @Override  // U7.l
                                public Object invoke(Object object0) {
                                    this.invoke(((androidx.compose.animation.core.d)object0));
                                    return L.INSTANCE;
                                }

                                public final void invoke(androidx.compose.animation.core.d d0) {
                                    float f = this.$target;
                                    float f1 = 0.0f;
                                    if(f > 0.0f) {
                                        f1 = B.coerceAtMost(((Number)d0.getValue()).floatValue(), this.$target);
                                    }
                                    else if(f < 0.0f) {
                                        f1 = B.coerceAtLeast(((Number)d0.getValue()).floatValue(), this.$target);
                                    }
                                    float f2 = f1 - this.$prevValue.element;
                                    if(f2 != this.$$this$scroll.scrollBy(f2) || f1 != ((Number)d0.getValue()).floatValue()) {
                                        d0.cancelAnimation();
                                    }
                                    this.$prevValue.element += f2;
                                }
                            };
                            this.L$0 = j2;
                            this.L$1 = null;
                            this.L$2 = null;
                            this.L$3 = null;
                            this.label = 2;
                            if(SuspendAnimationKt.animateTo$default(g1, O7.a.boxFloat(f12), null, ((boolean)(1 ^ v3)), lazyAnimateScrollKt$animateScrollToItem$2$50, this, 2, null) == object2) {
                                return object2;
                            }
                            this.$this_animateScrollToItem.snapToItem(j2, this.$index, this.$scrollOffset);
                            return L.INSTANCE;
                        label_114:
                            j1 = j4;
                        }
                    }
                    case 2: {
                        j2 = (J)this.L$0;
                        r.throwOnFailure(object0);
                        this.$this_animateScrollToItem.snapToItem(j2, this.$index, this.$scrollOffset);
                        break;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                return L.INSTANCE;
            }

            private static final boolean invokeSuspend$isOvershot(boolean z, j j0, int v, int v1) {
                if(z) {
                    return j0.getFirstVisibleItemIndex() <= v ? j0.getFirstVisibleItemIndex() == v && j0.getFirstVisibleItemScrollOffset() > v1 : true;
                }
                return j0.getFirstVisibleItemIndex() < v || j0.getFirstVisibleItemIndex() == v && j0.getFirstVisibleItemScrollOffset() < v1;
            }
        }, d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    public static final boolean isItemVisible(j j0, int v) {
        int v1 = j0.getFirstVisibleItemIndex();
        return v <= j0.getLastVisibleItemIndex() && v1 <= v;
    }
}

