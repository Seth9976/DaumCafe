package androidx.datastore.core;

import O7.d;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

@d(c = "androidx.datastore.core.MultiProcessCoordinator$Companion", f = "MultiProcessCoordinator.android.kt", i = {0, 0}, l = {0xB6}, m = "getExclusiveFileLockWithRetryIfDeadlock", n = {"lockFileStream", "backoff"}, s = {"L$0", "J$0"})
@Metadata(k = 3, mv = {1, 8, 0}, xi = 0x30)
final class MultiProcessCoordinator.Companion.getExclusiveFileLockWithRetryIfDeadlock.1 extends ContinuationImpl {
    long J$0;
    Object L$0;
    int label;
    Object result;

    public MultiProcessCoordinator.Companion.getExclusiveFileLockWithRetryIfDeadlock.1(z z0, kotlin.coroutines.d d0) {
        z.this = z0;
        super(d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        this.result = object0;
        this.label |= 0x80000000;
        return z.access$getExclusiveFileLockWithRetryIfDeadlock(z.this, null, this);
    }
}

