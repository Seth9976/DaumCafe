package androidx.glance.state;

import O7.d;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

@d(c = "androidx.glance.state.GlanceState", f = "GlanceStateDefinition.kt", i = {0, 0, 0, 0, 1, 1, 1}, l = {0xB5, 0x8E}, m = "getDataStore", n = {"context", "definition", "fileKey", "$this$withLock_u24default$iv", "fileKey", "$this$withLock_u24default$iv", "$this$getOrPut$iv"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2"})
@Metadata(k = 3, mv = {1, 8, 0}, xi = 0x30)
final class GlanceState.getDataStore.1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    Object result;

    public GlanceState.getDataStore.1(GlanceState glanceState0, kotlin.coroutines.d d0) {
        GlanceState.this = glanceState0;
        super(d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        this.result = object0;
        this.label |= 0x80000000;
        return GlanceState.access$getDataStore(GlanceState.this, null, null, null, this);
    }
}

