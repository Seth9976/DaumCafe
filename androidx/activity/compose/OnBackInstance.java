package androidx.activity.compose;

import U7.p;
import U7.q;
import androidx.activity.G;
import java.util.concurrent.CancellationException;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.Ref.BooleanRef;
import kotlin.r;
import kotlinx.coroutines.L0;
import kotlinx.coroutines.N0;
import kotlinx.coroutines.V;
import kotlinx.coroutines.channels.B;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.channels.k;
import kotlinx.coroutines.channels.n;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.j;
import kotlinx.coroutines.l;

public final class OnBackInstance {
    public boolean a;
    public final k b;
    public final N0 c;

    public OnBackInstance(V v0, boolean z, p p0, G g0) {
        super();
        this.a = z;
        this.b = n.Channel$default(-2, BufferOverflow.SUSPEND, null, 4, null);
        this.c = l.launch$default(v0, null, null, new p(p0, this, null) {
            final G $callback;
            final p $onBack;
            Object L$0;
            int label;

            {
                this.$callback = g0;
                this.$onBack = p0;
                OnBackInstance.this = onBackInstance0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new androidx.activity.compose.OnBackInstance.job.1(this.$callback, this.$onBack, OnBackInstance.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((androidx.activity.compose.OnBackInstance.job.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Ref.BooleanRef ref$BooleanRef1;
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        if(this.$callback.isEnabled()) {
                            Ref.BooleanRef ref$BooleanRef0 = new Ref.BooleanRef();
                            h h0 = j.onCompletion(j.consumeAsFlow(OnBackInstance.this.getChannel()), new q(null) {
                                final Ref.BooleanRef $completed;
                                int label;

                                {
                                    this.$completed = ref$BooleanRef0;
                                    super(3, d0);
                                }

                                @Override  // U7.q
                                public Object invoke(Object object0, Object object1, Object object2) {
                                    return this.invoke(((i)object0), ((Throwable)object1), ((d)object2));
                                }

                                public final Object invoke(i i0, Throwable throwable0, d d0) {
                                    return new androidx.activity.compose.OnBackInstance.job.1.1(this.$completed, d0).invokeSuspend(L.INSTANCE);
                                }

                                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final Object invokeSuspend(Object object0) {
                                    if(this.label != 0) {
                                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                    }
                                    r.throwOnFailure(object0);
                                    this.$completed.element = true;
                                    return L.INSTANCE;
                                }
                            });
                            this.L$0 = ref$BooleanRef0;
                            this.label = 1;
                            if(this.$onBack.invoke(h0, this) == object1) {
                                return object1;
                            }
                            ref$BooleanRef1 = ref$BooleanRef0;
                            goto label_15;
                        }
                        break;
                    }
                    case 1: {
                        ref$BooleanRef1 = (Ref.BooleanRef)this.L$0;
                        r.throwOnFailure(object0);
                    label_15:
                        if(!ref$BooleanRef1.element) {
                            throw new IllegalStateException("You must collect the progress flow");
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
    }

    public final void cancel() {
        CancellationException cancellationException0 = new CancellationException("onBack cancelled");
        this.b.cancel(cancellationException0);
        L0.cancel$default(this.c, null, 1, null);
    }

    public final boolean close() {
        return B.close$default(this.b, null, 1, null);
    }

    public final k getChannel() {
        return this.b;
    }

    public final N0 getJob() {
        return this.c;
    }

    public final boolean isPredictiveBack() {
        return this.a;
    }

    public final Object send-JP2dKIU(androidx.activity.d d0) {
        return this.b.trySend-JP2dKIU(d0);
    }

    public final void setPredictiveBack(boolean z) {
        this.a = z;
    }
}

