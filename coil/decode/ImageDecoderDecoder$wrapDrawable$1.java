package coil.decode;

import O7.d;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

@d(c = "coil.decode.ImageDecoderDecoder", f = "ImageDecoderDecoder.kt", i = {0, 0}, l = {0x9E}, m = "wrapDrawable", n = {"this", "baseDrawable"}, s = {"L$0", "L$1"})
@Metadata(k = 3, mv = {1, 9, 0}, xi = 0x30)
final class ImageDecoderDecoder.wrapDrawable.1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    Object result;

    public ImageDecoderDecoder.wrapDrawable.1(ImageDecoderDecoder imageDecoderDecoder0, kotlin.coroutines.d d0) {
        ImageDecoderDecoder.this = imageDecoderDecoder0;
        super(d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        this.result = object0;
        this.label |= 0x80000000;
        return ImageDecoderDecoder.access$wrapDrawable(ImageDecoderDecoder.this, null, this);
    }
}

