package kotlinx.coroutines.rx2;

import U7.l;
import io.reactivex.disposables.b;
import kotlin.Metadata;
import kotlin.coroutines.d;
import kotlin.coroutines.m;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.z;

@Metadata(k = 3, mv = {1, 9, 0}, xi = 0x30)
final class RxSchedulerKt.scheduleTask.toSchedule.1 extends FunctionReferenceImpl implements l {
    final m $ctx;
    final Runnable $decoratedBlock;
    final b $disposable;

    public RxSchedulerKt.scheduleTask.toSchedule.1(b b0, m m0, Runnable runnable0) {
        this.$disposable = b0;
        this.$ctx = m0;
        this.$decoratedBlock = runnable0;
        super(1, z.class, "task", "scheduleTask$task(Lio/reactivex/disposables/Disposable;Lkotlin/coroutines/CoroutineContext;Ljava/lang/Runnable;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(((d)object0));
    }

    public final Object invoke(d d0) {
        return j.access$scheduleTask$task(this.$disposable, this.$ctx, this.$decoratedBlock, d0);
    }
}

