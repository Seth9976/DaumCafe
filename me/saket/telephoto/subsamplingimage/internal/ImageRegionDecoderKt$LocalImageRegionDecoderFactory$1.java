package me.saket.telephoto.subsamplingimage.internal;

import U7.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lme/saket/telephoto/subsamplingimage/internal/q;", "invoke", "()Lme/saket/telephoto/subsamplingimage/internal/q;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
final class ImageRegionDecoderKt.LocalImageRegionDecoderFactory.1 extends Lambda implements a {
    public static final ImageRegionDecoderKt.LocalImageRegionDecoderFactory.1 INSTANCE;

    static {
        ImageRegionDecoderKt.LocalImageRegionDecoderFactory.1.INSTANCE = new ImageRegionDecoderKt.LocalImageRegionDecoderFactory.1();
    }

    public ImageRegionDecoderKt.LocalImageRegionDecoderFactory.1() {
        super(0);
    }

    @Override  // U7.a
    public Object invoke() {
        return this.invoke();
    }

    public final q invoke() {
        return AndroidImageRegionDecoder.Companion.getFactory();
    }
}

