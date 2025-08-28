package androidx.room;

import O7.d;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

@d(c = "androidx.room.TriggerBasedInvalidationTracker", f = "InvalidationTracker.kt", i = {0, 0, 0, 1, 1, 1, 1}, l = {323, 328}, m = "startTrackingTable", n = {"this", "connection", "tableId", "this", "connection", "tableName", "tableId"}, s = {"L$0", "L$1", "I$0", "L$0", "L$1", "L$2", "I$0"})
@Metadata(k = 3, mv = {2, 0, 0}, xi = 0x30)
final class TriggerBasedInvalidationTracker.startTrackingTable.1 extends ContinuationImpl {
    int I$0;
    int I$1;
    int I$2;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    Object result;

    public TriggerBasedInvalidationTracker.startTrackingTable.1(TriggerBasedInvalidationTracker triggerBasedInvalidationTracker0, kotlin.coroutines.d d0) {
        TriggerBasedInvalidationTracker.this = triggerBasedInvalidationTracker0;
        super(d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        this.result = object0;
        this.label |= 0x80000000;
        return TriggerBasedInvalidationTracker.access$startTrackingTable(TriggerBasedInvalidationTracker.this, null, 0, this);
    }
}

