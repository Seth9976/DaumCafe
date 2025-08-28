package coil.intercept;

import O7.d;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

@d(c = "coil.intercept.EngineInterceptor", f = "EngineInterceptor.kt", i = {0, 0, 0, 0, 0, 0, 0, 0}, l = {0xA5}, m = "fetch", n = {"this", "components", "request", "mappedData", "options", "eventListener", "fetcher", "searchIndex"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "I$0"})
@Metadata(k = 3, mv = {1, 9, 0}, xi = 0x30)
final class EngineInterceptor.fetch.1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    int label;
    Object result;

    public EngineInterceptor.fetch.1(EngineInterceptor engineInterceptor0, kotlin.coroutines.d d0) {
        EngineInterceptor.this = engineInterceptor0;
        super(d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        this.result = object0;
        this.label |= 0x80000000;
        return EngineInterceptor.access$fetch(EngineInterceptor.this, null, null, null, null, null, this);
    }
}

