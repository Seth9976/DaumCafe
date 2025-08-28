package androidx.compose.foundation.gestures;

import O.i;
import O.j;
import U7.l;
import U7.p;
import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.l0;
import androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher;
import androidx.compose.ui.input.nestedscroll.e;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Ref.LongRef;
import kotlin.r;

public final class ScrollingLogic {
    public static final int $stable = 8;
    public S a;
    public l0 b;
    public E c;
    public Orientation d;
    public boolean e;
    public NestedScrollDispatcher f;
    public int g;
    public J h;
    public final U i;
    public final l j;

    public ScrollingLogic(S s0, l0 l00, E e0, Orientation orientation0, boolean z, NestedScrollDispatcher nestedScrollDispatcher0) {
        super();
        this.a = s0;
        this.b = l00;
        this.c = e0;
        this.d = orientation0;
        this.e = z;
        this.f = nestedScrollDispatcher0;
        this.g = e.Companion.getUserInput-WNlRxjI();
        this.h = Q.b;
        this.i = new U(this);
        this.j = new l() {
            {
                ScrollingLogic.this = scrollingLogic0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return i.box-impl(this.invoke-MK-Hz9U(((i)object0).unbox-impl()));
            }

            public final long invoke-MK-Hz9U(long v) {
                J j0 = ScrollingLogic.access$getOuterStateScope$p(ScrollingLogic.this);
                int v1 = ScrollingLogic.access$getLatestScrollSource$p(ScrollingLogic.this);
                return ScrollingLogic.access$performScroll-3eAAhYA(ScrollingLogic.this, j0, v, v1);
            }
        };
    }

    // 去混淆评级： 低(20)
    public static final boolean access$getShouldDispatchOverscroll(ScrollingLogic scrollingLogic0) {
        return scrollingLogic0.a.getCanScrollForward() || scrollingLogic0.a.getCanScrollBackward();
    }

    public static final long access$performScroll-3eAAhYA(ScrollingLogic scrollingLogic0, J j0, long v, int v1) {
        long v2 = scrollingLogic0.f.dispatchPreScroll-OzD1aCk(v, v1);
        long v3 = i.minus-MK-Hz9U(v, v2);
        long v4 = scrollingLogic0.reverseIfNeeded-MK-Hz9U(scrollingLogic0.toOffset-tuRUvjQ(j0.scrollBy(scrollingLogic0.toFloat-k-4lQ0M(scrollingLogic0.reverseIfNeeded-MK-Hz9U(scrollingLogic0.singleAxisOffset-MK-Hz9U(v3))))));
        return i.plus-MK-Hz9U(i.plus-MK-Hz9U(v2, v4), scrollingLogic0.f.dispatchPostScroll-DzOQY0M(v4, i.minus-MK-Hz9U(v3, v4), v1));
    }

    public static final float access$toFloat-TH1AsA0(ScrollingLogic scrollingLogic0, long v) {
        return scrollingLogic0.d == Orientation.Horizontal ? g0.J.getX-impl(v) : g0.J.getY-impl(v);
    }

    public static final long access$update-QWom1Mo(ScrollingLogic scrollingLogic0, long v, float f) {
        return scrollingLogic0.d == Orientation.Horizontal ? g0.J.copy-OhffZ5M$default(v, f, 0.0f, 2, null) : g0.J.copy-OhffZ5M$default(v, 0.0f, f, 1, null);
    }

    public final Object doFlingAnimation-QWom1Mo(long v, d d0) {
        androidx.compose.foundation.gestures.ScrollingLogic.doFlingAnimation.1 scrollingLogic$doFlingAnimation$10;
        if(d0 instanceof androidx.compose.foundation.gestures.ScrollingLogic.doFlingAnimation.1) {
            scrollingLogic$doFlingAnimation$10 = (androidx.compose.foundation.gestures.ScrollingLogic.doFlingAnimation.1)d0;
            int v1 = scrollingLogic$doFlingAnimation$10.label;
            if((v1 & 0x80000000) == 0) {
                scrollingLogic$doFlingAnimation$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    int label;
                    Object result;

                    {
                        ScrollingLogic.this = scrollingLogic0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return ScrollingLogic.this.doFlingAnimation-QWom1Mo(0L, this);
                    }
                };
            }
            else {
                scrollingLogic$doFlingAnimation$10.label = v1 ^ 0x80000000;
            }
        }
        else {
            scrollingLogic$doFlingAnimation$10 = new ContinuationImpl(d0) {
                Object L$0;
                int label;
                Object result;

                {
                    ScrollingLogic.this = scrollingLogic0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return ScrollingLogic.this.doFlingAnimation-QWom1Mo(0L, this);
                }
            };
        }
        Object object0 = scrollingLogic$doFlingAnimation$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(scrollingLogic$doFlingAnimation$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                Ref.LongRef ref$LongRef0 = new Ref.LongRef();
                ref$LongRef0.element = v;
                androidx.compose.foundation.gestures.ScrollingLogic.doFlingAnimation.2 scrollingLogic$doFlingAnimation$20 = new p(ref$LongRef0, v, null) {
                    final long $available;
                    final Ref.LongRef $result;
                    long J$0;
                    private Object L$0;
                    Object L$1;
                    Object L$2;
                    int label;

                    {
                        ScrollingLogic.this = scrollingLogic0;
                        this.$result = ref$LongRef0;
                        this.$available = v;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final d create(Object object0, d d0) {
                        d d1 = new androidx.compose.foundation.gestures.ScrollingLogic.doFlingAnimation.2(ScrollingLogic.this, this.$result, this.$available, d0);
                        d1.L$0 = object0;
                        return d1;
                    }

                    public final Object invoke(G g0, d d0) {
                        return ((androidx.compose.foundation.gestures.ScrollingLogic.doFlingAnimation.2)this.create(g0, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((G)object0), ((d)object1));
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        long v1;
                        ScrollingLogic scrollingLogic1;
                        Ref.LongRef ref$LongRef1;
                        ScrollingLogic scrollingLogic0;
                        Object object1 = a.getCOROUTINE_SUSPENDED();
                        switch(this.label) {
                            case 0: {
                                r.throwOnFailure(object0);
                                scrollingLogic0 = ScrollingLogic.this;
                                T t0 = new T(((G)this.L$0), scrollingLogic0);
                                Ref.LongRef ref$LongRef0 = this.$result;
                                long v = ref$LongRef0.element;
                                float f = scrollingLogic0.reverseIfNeeded(ScrollingLogic.access$toFloat-TH1AsA0(scrollingLogic0, this.$available));
                                this.L$0 = scrollingLogic0;
                                this.L$1 = scrollingLogic0;
                                this.L$2 = ref$LongRef0;
                                this.J$0 = v;
                                this.label = 1;
                                Object object2 = scrollingLogic0.c.performFling(t0, f, this);
                                if(object2 == object1) {
                                    return object1;
                                }
                                ref$LongRef1 = ref$LongRef0;
                                object0 = object2;
                                scrollingLogic1 = scrollingLogic0;
                                v1 = v;
                                break;
                            }
                            case 1: {
                                v1 = this.J$0;
                                ref$LongRef1 = (Ref.LongRef)this.L$2;
                                scrollingLogic0 = (ScrollingLogic)this.L$1;
                                scrollingLogic1 = (ScrollingLogic)this.L$0;
                                r.throwOnFailure(object0);
                                break;
                            }
                            default: {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            }
                        }
                        ref$LongRef1.element = ScrollingLogic.access$update-QWom1Mo(scrollingLogic0, v1, scrollingLogic1.reverseIfNeeded(((Number)object0).floatValue()));
                        return L.INSTANCE;
                    }
                };
                scrollingLogic$doFlingAnimation$10.L$0 = ref$LongRef0;
                scrollingLogic$doFlingAnimation$10.label = 1;
                return this.scroll(MutatePriority.Default, scrollingLogic$doFlingAnimation$20, scrollingLogic$doFlingAnimation$10) == object1 ? object1 : g0.J.box-impl(ref$LongRef0.element);
            }
            case 1: {
                Ref.LongRef ref$LongRef1 = (Ref.LongRef)scrollingLogic$doFlingAnimation$10.L$0;
                r.throwOnFailure(object0);
                return g0.J.box-impl(ref$LongRef1.element);
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }

    public final boolean isVertical() {
        return this.d == Orientation.Vertical;
    }

    public final Object onDragStopped-sF-c-tU(long v, d d0) {
        long v1 = this.d == Orientation.Horizontal ? g0.J.copy-OhffZ5M$default(v, 0.0f, 0.0f, 1, null) : g0.J.copy-OhffZ5M$default(v, 0.0f, 0.0f, 2, null);
        androidx.compose.foundation.gestures.ScrollingLogic.onDragStopped.performFling.1 scrollingLogic$onDragStopped$performFling$10 = new p(null) {
            long J$0;
            long J$1;
            int label;

            {
                ScrollingLogic.this = scrollingLogic0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new androidx.compose.foundation.gestures.ScrollingLogic.onDragStopped.performFling.1(ScrollingLogic.this, d0);
                d1.J$0 = ((g0.J)object0).unbox-impl();
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke-sF-c-tU(((g0.J)object0).unbox-impl(), ((d)object1));
            }

            public final Object invoke-sF-c-tU(long v, d d0) {
                return ((androidx.compose.foundation.gestures.ScrollingLogic.onDragStopped.performFling.1)this.create(g0.J.box-impl(v), d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                long v6;
                long v5;
                Object object3;
                long v3;
                Object object2;
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        long v2 = this.J$0;
                        this.J$0 = v2;
                        this.label = 1;
                        object2 = ScrollingLogic.this.f.dispatchPreFling-QWom1Mo(v2, this);
                        if(object2 == object1) {
                            return object1;
                        }
                        v3 = v2;
                        goto label_19;
                    }
                    case 1: {
                        v3 = this.J$0;
                        r.throwOnFailure(object0);
                        object2 = object0;
                    label_19:
                        long v4 = g0.J.minus-AH228Gc(v3, ((g0.J)object2).unbox-impl());
                        this.J$0 = v3;
                        this.J$1 = v4;
                        this.label = 2;
                        object3 = ScrollingLogic.this.doFlingAnimation-QWom1Mo(v4, this);
                        if(object3 == object1) {
                            return object1;
                        }
                        v5 = v4;
                        v6 = v3;
                        break;
                    }
                    case 2: {
                        v5 = this.J$1;
                        long v7 = this.J$0;
                        r.throwOnFailure(object0);
                        object3 = object0;
                        v6 = v7;
                        break;
                    }
                    case 3: {
                        long v = this.J$1;
                        long v1 = this.J$0;
                        r.throwOnFailure(object0);
                        return g0.J.box-impl(g0.J.minus-AH228Gc(v1, g0.J.minus-AH228Gc(v, ((g0.J)object0).unbox-impl())));
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                long v8 = ((g0.J)object3).unbox-impl();
                this.J$0 = v6;
                this.J$1 = v8;
                this.label = 3;
                Object object4 = ScrollingLogic.this.f.dispatchPostFling-RZ2iAVY(g0.J.minus-AH228Gc(v5, v8), v8, this);
                return object4 == object1 ? object1 : g0.J.box-impl(g0.J.minus-AH228Gc(v6, g0.J.minus-AH228Gc(v8, ((g0.J)object4).unbox-impl())));
            }
        };
        l0 l00 = this.b;
        if(l00 != null && (this.a.getCanScrollForward() || this.a.getCanScrollBackward())) {
            Object object0 = l00.applyToFling-BMRW4eQ(v1, scrollingLogic$onDragStopped$performFling$10, d0);
            return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
        }
        Object object1 = scrollingLogic$onDragStopped$performFling$10.invoke(g0.J.box-impl(v1), d0);
        return object1 == a.getCOROUTINE_SUSPENDED() ? object1 : L.INSTANCE;
    }

    // 去混淆评级： 低(20)
    public final long performRawScroll-MK-Hz9U(long v) {
        return this.a.isScrollInProgress() ? i.Companion.getZero-F1C5BW0() : this.toOffset-tuRUvjQ(this.reverseIfNeeded(this.a.dispatchRawDelta(this.reverseIfNeeded(this.toFloat-k-4lQ0M(v)))));
    }

    // 去混淆评级： 低(20)
    public final float reverseIfNeeded(float f) {
        return this.e ? f * -1.0f : f;
    }

    // 去混淆评级： 低(20)
    public final long reverseIfNeeded-MK-Hz9U(long v) {
        return this.e ? i.times-tuRUvjQ(v, -1.0f) : v;
    }

    public final Object scroll(MutatePriority mutatePriority0, p p0, d d0) {
        Object object0 = this.a.scroll(mutatePriority0, new p(p0, null) {
            final p $block;
            private Object L$0;
            int label;

            {
                ScrollingLogic.this = scrollingLogic0;
                this.$block = p0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new androidx.compose.foundation.gestures.ScrollingLogic.scroll.2(ScrollingLogic.this, this.$block, d0);
                d1.L$0 = object0;
                return d1;
            }

            public final Object invoke(J j0, d d0) {
                return ((androidx.compose.foundation.gestures.ScrollingLogic.scroll.2)this.create(j0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((J)object0), ((d)object1));
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        ScrollingLogic.this.h = (J)this.L$0;
                        this.label = 1;
                        return this.$block.invoke(ScrollingLogic.this.i, this) == object1 ? object1 : L.INSTANCE;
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
        }, d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    public static Object scroll$default(ScrollingLogic scrollingLogic0, MutatePriority mutatePriority0, p p0, d d0, int v, Object object0) {
        if((v & 1) != 0) {
            mutatePriority0 = MutatePriority.Default;
        }
        return scrollingLogic0.scroll(mutatePriority0, p0, d0);
    }

    public final boolean shouldScrollImmediately() {
        if(!this.a.isScrollInProgress()) {
            return this.b == null ? false : this.b.isInProgress();
        }
        return true;
    }

    public final long singleAxisOffset-MK-Hz9U(long v) {
        return this.d == Orientation.Horizontal ? i.copy-dBAh8RU$default(v, 0.0f, 0.0f, 1, null) : i.copy-dBAh8RU$default(v, 0.0f, 0.0f, 2, null);
    }

    public final float toFloat-k-4lQ0M(long v) {
        return this.d == Orientation.Horizontal ? i.getX-impl(v) : i.getY-impl(v);
    }

    public final long toOffset-tuRUvjQ(float f) {
        if(f == 0.0f) {
            return i.Companion.getZero-F1C5BW0();
        }
        return this.d == Orientation.Horizontal ? j.Offset(f, 0.0f) : j.Offset(0.0f, f);
    }

    public final boolean update(S s0, Orientation orientation0, l0 l00, boolean z, E e0, NestedScrollDispatcher nestedScrollDispatcher0) {
        boolean z2;
        boolean z1 = true;
        if(A.areEqual(this.a, s0)) {
            z2 = false;
        }
        else {
            this.a = s0;
            z2 = true;
        }
        this.b = l00;
        if(this.d != orientation0) {
            this.d = orientation0;
            z2 = true;
        }
        if(this.e == z) {
            z1 = z2;
        }
        else {
            this.e = z;
        }
        this.c = e0;
        this.f = nestedScrollDispatcher0;
        return z1;
    }
}

