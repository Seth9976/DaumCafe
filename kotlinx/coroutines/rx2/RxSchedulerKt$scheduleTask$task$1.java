package kotlinx.coroutines.rx2;

import O7.d;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

@d(c = "kotlinx.coroutines.rx2.RxSchedulerKt", f = "RxScheduler.kt", i = {0}, l = {0x7A}, m = "scheduleTask$task", n = {"ctx"}, s = {"L$0"})
@Metadata(k = 3, mv = {1, 9, 0}, xi = 0x30)
final class RxSchedulerKt.scheduleTask.task.1 extends ContinuationImpl {
    Object L$0;
    int label;
    Object result;

    public RxSchedulerKt.scheduleTask.task.1(kotlin.coroutines.d d0) {
        super(d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        this.result = object0;
        this.label |= 0x80000000;
        return j.access$scheduleTask$task(null, null, null, this);
    }
}

