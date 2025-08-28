package androidx.compose.foundation.gestures;

import U7.p;
import androidx.compose.animation.core.SuspendAnimationKt;
import androidx.compose.animation.core.e;
import androidx.compose.animation.core.f;
import androidx.compose.foundation.MutatePriority;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Ref.FloatRef;
import kotlin.r;

public abstract class ScrollExtensionsKt {
    public static final Object animateScrollBy(S s0, float f, e e0, d d0) {
        androidx.compose.foundation.gestures.ScrollExtensionsKt.animateScrollBy.1 scrollExtensionsKt$animateScrollBy$10;
        if(d0 instanceof androidx.compose.foundation.gestures.ScrollExtensionsKt.animateScrollBy.1) {
            scrollExtensionsKt$animateScrollBy$10 = (androidx.compose.foundation.gestures.ScrollExtensionsKt.animateScrollBy.1)d0;
            int v = scrollExtensionsKt$animateScrollBy$10.label;
            if((v & 0x80000000) == 0) {
                scrollExtensionsKt$animateScrollBy$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    int label;
                    Object result;

                    {
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return ScrollExtensionsKt.animateScrollBy(null, 0.0f, null, this);
                    }
                };
            }
            else {
                scrollExtensionsKt$animateScrollBy$10.label = v ^ 0x80000000;
            }
        }
        else {
            scrollExtensionsKt$animateScrollBy$10 = new ContinuationImpl(d0) {
                Object L$0;
                int label;
                Object result;

                {
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return ScrollExtensionsKt.animateScrollBy(null, 0.0f, null, this);
                }
            };
        }
        Object object0 = scrollExtensionsKt$animateScrollBy$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(scrollExtensionsKt$animateScrollBy$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                Ref.FloatRef ref$FloatRef0 = new Ref.FloatRef();
                androidx.compose.foundation.gestures.ScrollExtensionsKt.animateScrollBy.2 scrollExtensionsKt$animateScrollBy$20 = new p(f, e0, ref$FloatRef0, null) {
                    final e $animationSpec;
                    final Ref.FloatRef $previousValue;
                    final float $value;
                    private Object L$0;
                    int label;

                    {
                        this.$value = f;
                        this.$animationSpec = e0;
                        this.$previousValue = ref$FloatRef0;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final d create(Object object0, d d0) {
                        d d1 = new androidx.compose.foundation.gestures.ScrollExtensionsKt.animateScrollBy.2(this.$value, this.$animationSpec, this.$previousValue, d0);
                        d1.L$0 = object0;
                        return d1;
                    }

                    public final Object invoke(J j0, d d0) {
                        return ((androidx.compose.foundation.gestures.ScrollExtensionsKt.animateScrollBy.2)this.create(j0, d0)).invokeSuspend(L.INSTANCE);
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
                                androidx.compose.foundation.gestures.ScrollExtensionsKt.animateScrollBy.2.1 scrollExtensionsKt$animateScrollBy$2$10 = new p(((J)this.L$0)) {
                                    final J $$this$scroll;
                                    final Ref.FloatRef $previousValue;

                                    {
                                        this.$previousValue = ref$FloatRef0;
                                        this.$$this$scroll = j0;
                                        super(2);
                                    }

                                    @Override  // U7.p
                                    public Object invoke(Object object0, Object object1) {
                                        this.invoke(((Number)object0).floatValue(), ((Number)object1).floatValue());
                                        return L.INSTANCE;
                                    }

                                    public final void invoke(float f, float f1) {
                                        float f2 = this.$previousValue.element;
                                        this.$previousValue.element = this.$$this$scroll.scrollBy(f - f2) + f2;
                                    }
                                };
                                this.label = 1;
                                return SuspendAnimationKt.animate$default(0.0f, this.$value, 0.0f, this.$animationSpec, scrollExtensionsKt$animateScrollBy$2$10, this, 4, null) == object1 ? object1 : L.INSTANCE;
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
                scrollExtensionsKt$animateScrollBy$10.L$0 = ref$FloatRef0;
                scrollExtensionsKt$animateScrollBy$10.label = 1;
                return S.scroll$default(s0, null, scrollExtensionsKt$animateScrollBy$20, scrollExtensionsKt$animateScrollBy$10, 1, null) == object1 ? object1 : O7.a.boxFloat(ref$FloatRef0.element);
            }
            case 1: {
                Ref.FloatRef ref$FloatRef1 = (Ref.FloatRef)scrollExtensionsKt$animateScrollBy$10.L$0;
                r.throwOnFailure(object0);
                return O7.a.boxFloat(ref$FloatRef1.element);
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }

    public static Object animateScrollBy$default(S s0, float f, e e0, d d0, int v, Object object0) {
        if((v & 2) != 0) {
            e0 = f.spring$default(0.0f, 0.0f, null, 7, null);
        }
        return ScrollExtensionsKt.animateScrollBy(s0, f, e0, d0);
    }

    public static final Object scrollBy(S s0, float f, d d0) {
        androidx.compose.foundation.gestures.ScrollExtensionsKt.scrollBy.1 scrollExtensionsKt$scrollBy$10;
        if(d0 instanceof androidx.compose.foundation.gestures.ScrollExtensionsKt.scrollBy.1) {
            scrollExtensionsKt$scrollBy$10 = (androidx.compose.foundation.gestures.ScrollExtensionsKt.scrollBy.1)d0;
            int v = scrollExtensionsKt$scrollBy$10.label;
            if((v & 0x80000000) == 0) {
                scrollExtensionsKt$scrollBy$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    int label;
                    Object result;

                    {
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return ScrollExtensionsKt.scrollBy(null, 0.0f, this);
                    }
                };
            }
            else {
                scrollExtensionsKt$scrollBy$10.label = v ^ 0x80000000;
            }
        }
        else {
            scrollExtensionsKt$scrollBy$10 = new ContinuationImpl(d0) {
                Object L$0;
                int label;
                Object result;

                {
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return ScrollExtensionsKt.scrollBy(null, 0.0f, this);
                }
            };
        }
        Object object0 = scrollExtensionsKt$scrollBy$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(scrollExtensionsKt$scrollBy$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                Ref.FloatRef ref$FloatRef0 = new Ref.FloatRef();
                androidx.compose.foundation.gestures.ScrollExtensionsKt.scrollBy.2 scrollExtensionsKt$scrollBy$20 = new p(ref$FloatRef0, f, null) {
                    final Ref.FloatRef $consumed;
                    final float $value;
                    private Object L$0;
                    int label;

                    {
                        this.$consumed = ref$FloatRef0;
                        this.$value = f;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final d create(Object object0, d d0) {
                        d d1 = new androidx.compose.foundation.gestures.ScrollExtensionsKt.scrollBy.2(this.$consumed, this.$value, d0);
                        d1.L$0 = object0;
                        return d1;
                    }

                    public final Object invoke(J j0, d d0) {
                        return ((androidx.compose.foundation.gestures.ScrollExtensionsKt.scrollBy.2)this.create(j0, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((J)object0), ((d)object1));
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        if(this.label != 0) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        }
                        r.throwOnFailure(object0);
                        this.$consumed.element = ((J)this.L$0).scrollBy(this.$value);
                        return L.INSTANCE;
                    }
                };
                scrollExtensionsKt$scrollBy$10.L$0 = ref$FloatRef0;
                scrollExtensionsKt$scrollBy$10.label = 1;
                return S.scroll$default(s0, null, scrollExtensionsKt$scrollBy$20, scrollExtensionsKt$scrollBy$10, 1, null) == object1 ? object1 : O7.a.boxFloat(ref$FloatRef0.element);
            }
            case 1: {
                Ref.FloatRef ref$FloatRef1 = (Ref.FloatRef)scrollExtensionsKt$scrollBy$10.L$0;
                r.throwOnFailure(object0);
                return O7.a.boxFloat(ref$FloatRef1.element);
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }

    public static final Object stopScroll(S s0, MutatePriority mutatePriority0, d d0) {
        Object object0 = s0.scroll(mutatePriority0, new p(null) {
            int label;

            {
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new androidx.compose.foundation.gestures.ScrollExtensionsKt.stopScroll.2(d0);
            }

            public final Object invoke(J j0, d d0) {
                return ((androidx.compose.foundation.gestures.ScrollExtensionsKt.stopScroll.2)this.create(j0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((J)object0), ((d)object1));
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                return L.INSTANCE;
            }
        }, d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    public static Object stopScroll$default(S s0, MutatePriority mutatePriority0, d d0, int v, Object object0) {
        if((v & 1) != 0) {
            mutatePriority0 = MutatePriority.Default;
        }
        return ScrollExtensionsKt.stopScroll(s0, mutatePriority0, d0);
    }
}

