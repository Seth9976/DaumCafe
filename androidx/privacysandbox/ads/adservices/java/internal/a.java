package androidx.privacysandbox.ads.adservices.java.internal;

import androidx.concurrent.futures.i;
import androidx.concurrent.futures.j;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.b0;

public final class a implements j {
    public final b0 a;
    public final Object b;

    public a(b0 b00, Object object0) {
        super();
        this.a = b00;
        this.b = object0;
    }

    @Override  // androidx.concurrent.futures.j
    public final Object attachCompleter(i i0) {
        A.checkNotNullParameter(this.a, "$this_asListenableFuture");
        A.checkNotNullParameter(i0, "completer");
        androidx.privacysandbox.ads.adservices.java.internal.CoroutineAdapterKt.asListenableFuture.1.1 coroutineAdapterKt$asListenableFuture$1$10 = new androidx.privacysandbox.ads.adservices.java.internal.CoroutineAdapterKt.asListenableFuture.1.1(i0, this.a);
        this.a.invokeOnCompletion(coroutineAdapterKt$asListenableFuture$1$10);
        return this.b;
    }
}

