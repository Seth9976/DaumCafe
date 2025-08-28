package androidx.datastore.core.okio;

import O7.d;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

@d(c = "androidx.datastore.core.okio.OkioReadScope", f = "OkioStorage.kt", i = {0, 0, 1}, l = {180, 0xBB}, m = "readData$suspendImpl", n = {"$this", "$this$use$iv$iv", "$this$use$iv$iv"}, s = {"L$0", "L$1", "L$0"})
@Metadata(k = 3, mv = {1, 8, 0}, xi = 0x30)
final class OkioReadScope.readData.1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    Object result;

    public OkioReadScope.readData.1(b b0, kotlin.coroutines.d d0) {
        b.this = b0;
        super(d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        this.result = object0;
        this.label |= 0x80000000;
        return b.a(b.this, this);
    }
}

