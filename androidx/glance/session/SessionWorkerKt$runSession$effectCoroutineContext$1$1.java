package androidx.glance.session;

import U7.l;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.L0;
import kotlinx.coroutines.N0;

@Metadata(d1 = {"\u0000\u000E\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\b\u0010\u0001\u001A\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "Lkotlin/L;", "invoke", "(Ljava/lang/Throwable;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class SessionWorkerKt.runSession.effectCoroutineContext.1.1 extends Lambda implements l {
    final N0 $job;

    public SessionWorkerKt.runSession.effectCoroutineContext.1.1(N0 n00) {
        this.$job = n00;
        super(1);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        this.invoke(((Throwable)object0));
        return L.INSTANCE;
    }

    public final void invoke(Throwable throwable0) {
        L0.cancel$default(this.$job, null, 1, null);
    }
}

