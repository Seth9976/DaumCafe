package androidx.compose.foundation.text.input.internal;

import U7.p;
import androidx.compose.runtime.U0;
import androidx.compose.runtime.z0;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.r;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.L0;
import kotlinx.coroutines.N0;
import kotlinx.coroutines.Q0;
import kotlinx.coroutines.V;
import kotlinx.coroutines.W;
import kotlinx.coroutines.l;

public final class CursorAnimationState {
    public static final int $stable = 8;
    public final AtomicReference a;
    public final z0 b;

    public CursorAnimationState() {
        super();
        this.a = new AtomicReference(null);
        this.b = U0.mutableFloatStateOf(0.0f);
    }

    public static final void access$setCursorAlpha(CursorAnimationState cursorAnimationState0, float f) {
        cursorAnimationState0.b.setFloatValue(f);
    }

    public final void cancelAndHide() {
        N0 n00 = (N0)this.a.getAndSet(null);
        if(n00 != null) {
            L0.cancel$default(n00, null, 1, null);
        }
    }

    public final float getCursorAlpha() {
        return this.b.getFloatValue();
    }

    public final Object snapToVisibleAndAnimate(d d0) {
        Object object0 = W.coroutineScope(new p(null) {
            private Object L$0;
            int label;

            {
                CursorAnimationState.this = cursorAnimationState0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new androidx.compose.foundation.text.input.internal.CursorAnimationState.snapToVisibleAndAnimate.2(CursorAnimationState.this, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((androidx.compose.foundation.text.input.internal.CursorAnimationState.snapToVisibleAndAnimate.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                V v0 = (V)this.L$0;
                N0 n00 = (N0)CursorAnimationState.this.a.getAndSet(null);
                AtomicReference atomicReference0 = CursorAnimationState.this.a;
                N0 n01 = l.launch$default(v0, null, null, new p(CursorAnimationState.this, null) {
                    final N0 $oldJob;
                    int label;

                    {
                        this.$oldJob = n00;
                        CursorAnimationState.this = cursorAnimationState0;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final d create(Object object0, d d0) {
                        return new androidx.compose.foundation.text.input.internal.CursorAnimationState.snapToVisibleAndAnimate.2.1(this.$oldJob, CursorAnimationState.this, d0);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((V)object0), ((d)object1));
                    }

                    public final Object invoke(V v0, d d0) {
                        return ((androidx.compose.foundation.text.input.internal.CursorAnimationState.snapToVisibleAndAnimate.2.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        Object object1;
                        try {
                            object1 = a.getCOROUTINE_SUSPENDED();
                            switch(this.label) {
                                case 0: {
                                    goto label_3;
                                }
                                case 1: {
                                    goto label_9;
                                }
                                case 2: {
                                    goto label_11;
                                }
                                case 3: {
                                    goto label_13;
                                }
                            }
                        }
                        catch(Throwable throwable0) {
                            CursorAnimationState.access$setCursorAlpha(CursorAnimationState.this, 0.0f);
                            throw throwable0;
                        }
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    label_3:
                        r.throwOnFailure(object0);
                        N0 n00 = this.$oldJob;
                        if(n00 == null) {
                            goto label_14;
                        }
                        else {
                            this.label = 1;
                            if(Q0.cancelAndJoin(n00, this) == object1) {
                                return object1;
                            label_9:
                                r.throwOnFailure(object0);
                                goto label_14;
                                try {
                                label_11:
                                    r.throwOnFailure(object0);
                                    goto label_18;
                                label_13:
                                    r.throwOnFailure(object0);
                                    do {
                                    label_14:
                                        CursorAnimationState.access$setCursorAlpha(CursorAnimationState.this, 1.0f);
                                        this.label = 2;
                                        if(DelayKt.delay(500L, this) == object1) {
                                            return object1;
                                        }
                                    label_18:
                                        CursorAnimationState.access$setCursorAlpha(CursorAnimationState.this, 0.0f);
                                        this.label = 3;
                                    }
                                    while(DelayKt.delay(500L, this) != object1);
                                    return object1;
                                }
                                catch(Throwable throwable0) {
                                }
                            }
                        }
                        CursorAnimationState.access$setCursorAlpha(CursorAnimationState.this, 0.0f);
                        throw throwable0;
                    }
                }, 3, null);
                do {
                    if(atomicReference0.compareAndSet(null, n01)) {
                        return O7.a.boxBoolean(true);
                    }
                }
                while(atomicReference0.get() == null);
                return O7.a.boxBoolean(false);
            }
        }, d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }
}

