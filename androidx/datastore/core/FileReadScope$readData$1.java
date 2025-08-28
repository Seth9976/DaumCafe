package androidx.datastore.core;

import O7.d;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

@d(c = "androidx.datastore.core.FileReadScope", f = "FileStorage.kt", i = {0}, l = {0xA9, 0xB2}, m = "readData$suspendImpl", n = {"$this"}, s = {"L$0"})
@Metadata(k = 3, mv = {1, 8, 0}, xi = 0x30)
final class FileReadScope.readData.1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    Object result;

    public FileReadScope.readData.1(q q0, kotlin.coroutines.d d0) {
        q.this = q0;
        super(d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        this.result = object0;
        this.label |= 0x80000000;
        return q.a(q.this, this);
    }
}

