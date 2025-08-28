package androidx.databinding;

import O7.d;
import U7.p;
import androidx.lifecycle.F;
import androidx.lifecycle.Lifecycle.State;
import androidx.lifecycle.RepeatOnLifecycleKt;
import androidx.lifecycle.y;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.flow.h;

@d(c = "androidx.databinding.ViewDataBindingKtx$StateFlowListener$startCollection$1", f = "ViewDataBindingKtx.kt", i = {}, l = {0x5F}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001A\u00020\u0001*\u00020\u0000H\u008A@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/V;", "Lkotlin/L;", "<anonymous>", "(Lkotlinx/coroutines/V;)V"}, k = 3, mv = {1, 9, 0})
final class ViewDataBindingKtx.StateFlowListener.startCollection.1 extends SuspendLambda implements p {
    final h $flow;
    final F $owner;
    int label;

    public ViewDataBindingKtx.StateFlowListener.startCollection.1(F f0, h h0, Y y0, kotlin.coroutines.d d0) {
        this.$owner = f0;
        this.$flow = h0;
        Y.this = y0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        return new ViewDataBindingKtx.StateFlowListener.startCollection.1(this.$owner, this.$flow, Y.this, d0);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(V v0, kotlin.coroutines.d d0) {
        return ((ViewDataBindingKtx.StateFlowListener.startCollection.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                y y0 = this.$owner.getLifecycle();
                androidx.databinding.ViewDataBindingKtx.StateFlowListener.startCollection.1.1 viewDataBindingKtx$StateFlowListener$startCollection$1$10 = new p(Y.this, null) {
                    final h $flow;
                    int label;

                    {
                        this.$flow = h0;
                        Y.this = y0;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                        return new androidx.databinding.ViewDataBindingKtx.StateFlowListener.startCollection.1.1(this.$flow, Y.this, d0);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
                    }

                    public final Object invoke(V v0, kotlin.coroutines.d d0) {
                        return ((androidx.databinding.ViewDataBindingKtx.StateFlowListener.startCollection.1.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        Object object1 = a.getCOROUTINE_SUSPENDED();
                        switch(this.label) {
                            case 0: {
                                r.throwOnFailure(object0);
                                X x0 = new X(Y.this);
                                this.label = 1;
                                return this.$flow.collect(x0, this) == object1 ? object1 : L.INSTANCE;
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
                this.label = 1;
                return RepeatOnLifecycleKt.repeatOnLifecycle(y0, Lifecycle.State.STARTED, viewDataBindingKtx$StateFlowListener$startCollection$1$10, this) == object1 ? object1 : L.INSTANCE;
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
}

