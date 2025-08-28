package coil.disk;

import O7.d;
import U7.p;
import java.io.IOException;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import kotlinx.coroutines.V;
import okio.N;

@d(c = "coil.disk.DiskLruCache$launchCleanup$1", f = "DiskLruCache.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001A\u00020\u0001*\u00020\u0000H\u008A@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/V;", "Lkotlin/L;", "<anonymous>", "(Lkotlinx/coroutines/V;)V"}, k = 3, mv = {1, 9, 0})
final class DiskLruCache.launchCleanup.1 extends SuspendLambda implements p {
    int label;

    public DiskLruCache.launchCleanup.1(j j0, kotlin.coroutines.d d0) {
        j.this = j0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        return new DiskLruCache.launchCleanup.1(j.this, d0);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(V v0, kotlin.coroutines.d d0) {
        return ((DiskLruCache.launchCleanup.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        r.throwOnFailure(object0);
        j j0 = j.this;
        __monitor_enter(j0);
        try {
            if(j.access$getInitialized$p(j0) && !j.access$getClosed$p(j0)) {
                try {
                    j.access$trimToSize(j0);
                }
                catch(IOException unused_ex) {
                    j.access$setMostRecentTrimFailed$p(j0, true);
                }
                try {
                    if(j.access$journalRewriteRequired(j0)) {
                        j.access$writeJournal(j0);
                    }
                }
                catch(IOException unused_ex) {
                    j.access$setMostRecentRebuildFailed$p(j0, true);
                    j.access$setJournalWriter$p(j0, N.buffer(N.blackhole()));
                }
                goto label_17;
            }
            goto label_19;
        }
        catch(Throwable throwable0) {
            __monitor_exit(j0);
            throw throwable0;
        }
    label_17:
        __monitor_exit(j0);
        return L.INSTANCE;
    label_19:
        __monitor_exit(j0);
        return L.INSTANCE;
    }
}

