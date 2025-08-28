package androidx.room;

import O7.d;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

@d(c = "androidx.room.TriggerBasedInvalidationTracker", f = "InvalidationTracker.kt", i = {0, 0}, l = {412}, m = "notifyInvalidation", n = {"this", "$this$ifNotClosed$iv"}, s = {"L$0", "L$1"})
@Metadata(k = 3, mv = {2, 0, 0}, xi = 0x30)
final class TriggerBasedInvalidationTracker.notifyInvalidation.1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    Object result;

    public TriggerBasedInvalidationTracker.notifyInvalidation.1(TriggerBasedInvalidationTracker triggerBasedInvalidationTracker0, kotlin.coroutines.d d0) {
        TriggerBasedInvalidationTracker.this = triggerBasedInvalidationTracker0;
        super(d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        this.result = object0;
        this.label |= 0x80000000;
        return TriggerBasedInvalidationTracker.access$notifyInvalidation(TriggerBasedInvalidationTracker.this, this);
    }
}

