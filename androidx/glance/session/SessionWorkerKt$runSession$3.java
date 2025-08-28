package androidx.glance.session;

import O7.d;
import U7.p;
import android.content.Context;
import androidx.compose.runtime.Recomposer;
import androidx.compose.runtime.u;
import java.util.concurrent.CancellationException;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.W;

@d(c = "androidx.glance.session.SessionWorkerKt$runSession$3", f = "SessionWorker.kt", i = {1}, l = {0xBC, 0xC0}, m = "invokeSuspend", n = {"throwable"}, s = {"L$0"})
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001A\u00020\u0001*\u00020\u0000H\u008A@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/V;", "Lkotlin/L;", "<anonymous>", "(Lkotlinx/coroutines/V;)V"}, k = 3, mv = {1, 8, 0})
final class SessionWorkerKt.runSession.3 extends SuspendLambda implements p {
    final u $composition;
    final Context $context;
    final Recomposer $recomposer;
    final Session $session;
    final q $this_runSession;
    Object L$0;
    int label;

    public SessionWorkerKt.runSession.3(u u0, Session session0, Context context0, Recomposer recomposer0, q q0, kotlin.coroutines.d d0) {
        this.$composition = u0;
        this.$session = session0;
        this.$context = context0;
        this.$recomposer = recomposer0;
        this.$this_runSession = q0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        return new SessionWorkerKt.runSession.3(this.$composition, this.$session, this.$context, this.$recomposer, this.$this_runSession, d0);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(V v0, kotlin.coroutines.d d0) {
        return ((SessionWorkerKt.runSession.3)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                try {
                    p p0 = this.$session.provideGlance(this.$context);
                    this.$composition.setContent(p0);
                    this.label = 1;
                    if(this.$recomposer.runRecomposeAndApplyChanges(this) == object1) {
                        return object1;
                    }
                    break;
                }
                catch(CancellationException unused_ex) {
                    break;
                }
                catch(Throwable throwable0) {
                }
            label_12:
                this.L$0 = throwable0;
                this.label = 2;
                if(this.$session.onCompositionError(this.$context, throwable0, this) == object1) {
                    return object1;
                }
                W.cancel(this.$this_runSession, "Error in recomposition coroutine", throwable0);
                return L.INSTANCE;
            }
            case 1: {
                try {
                    r.throwOnFailure(object0);
                    return L.INSTANCE;
                }
                catch(CancellationException unused_ex) {
                    break;
                }
                catch(Throwable throwable0) {
                    goto label_12;
                }
            }
            case 2: {
                Throwable throwable1 = (Throwable)this.L$0;
                r.throwOnFailure(object0);
                W.cancel(this.$this_runSession, "Error in recomposition coroutine", throwable1);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        return L.INSTANCE;
    }
}

