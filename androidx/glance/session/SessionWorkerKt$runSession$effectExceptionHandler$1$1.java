package androidx.glance.session;

import O7.d;
import U7.p;
import android.content.Context;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.W;

@d(c = "androidx.glance.session.SessionWorkerKt$runSession$effectExceptionHandler$1$1", f = "SessionWorker.kt", i = {}, l = {0xAD}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001A\u00020\u0001*\u00020\u0000H\u008A@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/V;", "Lkotlin/L;", "<anonymous>", "(Lkotlinx/coroutines/V;)V"}, k = 3, mv = {1, 8, 0})
final class SessionWorkerKt.runSession.effectExceptionHandler.1.1 extends SuspendLambda implements p {
    final Context $context;
    final Session $session;
    final q $this_runSession;
    final Throwable $throwable;
    int label;

    public SessionWorkerKt.runSession.effectExceptionHandler.1.1(Session session0, Context context0, Throwable throwable0, q q0, kotlin.coroutines.d d0) {
        this.$session = session0;
        this.$context = context0;
        this.$throwable = throwable0;
        this.$this_runSession = q0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        return new SessionWorkerKt.runSession.effectExceptionHandler.1.1(this.$session, this.$context, this.$throwable, this.$this_runSession, d0);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(V v0, kotlin.coroutines.d d0) {
        return ((SessionWorkerKt.runSession.effectExceptionHandler.1.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                this.label = 1;
                if(this.$session.onCompositionError(this.$context, this.$throwable, this) == object1) {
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
        W.cancel(this.$this_runSession, "Error in composition effect coroutine", this.$throwable);
        return L.INSTANCE;
    }
}

