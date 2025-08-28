package androidx.room;

import O7.d;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

@d(c = "androidx.room.TriggerBasedInvalidationTracker", f = "InvalidationTracker.kt", i = {0, 1}, l = {440, 0x1C0}, m = "checkInvalidatedTables", n = {"connection", "invalidatedTableIds"}, s = {"L$0", "L$0"})
@Metadata(k = 3, mv = {2, 0, 0}, xi = 0x30)
final class TriggerBasedInvalidationTracker.checkInvalidatedTables.1 extends ContinuationImpl {
    Object L$0;
    int label;
    Object result;

    public TriggerBasedInvalidationTracker.checkInvalidatedTables.1(TriggerBasedInvalidationTracker triggerBasedInvalidationTracker0, kotlin.coroutines.d d0) {
        TriggerBasedInvalidationTracker.this = triggerBasedInvalidationTracker0;
        super(d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        this.result = object0;
        this.label |= 0x80000000;
        return TriggerBasedInvalidationTracker.access$checkInvalidatedTables(TriggerBasedInvalidationTracker.this, null, this);
    }
}

