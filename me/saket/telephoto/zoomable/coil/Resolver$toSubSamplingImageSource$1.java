package me.saket.telephoto.zoomable.coil;

import O7.d;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

@d(c = "me.saket.telephoto.zoomable.coil.Resolver", f = "CoilImageSource.kt", i = {0, 1}, l = {0x98, 0x99}, m = "toSubSamplingImageSource", n = {"this", "source"}, s = {"L$0", "L$0"})
@Metadata(k = 3, mv = {1, 9, 0}, xi = 0x30)
final class Resolver.toSubSamplingImageSource.1 extends ContinuationImpl {
    Object L$0;
    int label;
    Object result;

    public Resolver.toSubSamplingImageSource.1(Resolver resolver0, kotlin.coroutines.d d0) {
        Resolver.this = resolver0;
        super(d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        this.result = object0;
        this.label |= 0x80000000;
        return Resolver.access$toSubSamplingImageSource(Resolver.this, null, this);
    }
}

