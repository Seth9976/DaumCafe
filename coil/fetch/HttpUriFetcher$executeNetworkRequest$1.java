package coil.fetch;

import O7.d;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

@d(c = "coil.fetch.HttpUriFetcher", f = "HttpUriFetcher.kt", i = {}, l = {0xE0}, m = "executeNetworkRequest", n = {}, s = {})
@Metadata(k = 3, mv = {1, 9, 0}, xi = 0x30)
final class HttpUriFetcher.executeNetworkRequest.1 extends ContinuationImpl {
    int label;
    Object result;

    public HttpUriFetcher.executeNetworkRequest.1(HttpUriFetcher httpUriFetcher0, kotlin.coroutines.d d0) {
        HttpUriFetcher.this = httpUriFetcher0;
        super(d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        this.result = object0;
        this.label |= 0x80000000;
        return HttpUriFetcher.access$executeNetworkRequest(HttpUriFetcher.this, null, this);
    }
}

