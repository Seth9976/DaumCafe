package coil.decode;

import W7.d;
import android.graphics.ImageDecoder.ImageInfo;
import android.graphics.ImageDecoder.OnHeaderDecodedListener;
import android.graphics.ImageDecoder.Source;
import android.graphics.ImageDecoder;
import android.util.Size;
import coil.size.b;
import coil.size.j;
import kotlin.jvm.internal.Ref.BooleanRef;
import kotlin.jvm.internal.Ref.ObjectRef;

public final class w implements ImageDecoder.OnHeaderDecodedListener {
    public final Ref.ObjectRef a;
    public final ImageDecoderDecoder b;
    public final Ref.BooleanRef c;

    public w(Ref.ObjectRef ref$ObjectRef0, ImageDecoderDecoder imageDecoderDecoder0, Ref.BooleanRef ref$BooleanRef0) {
        this.a = ref$ObjectRef0;
        this.b = imageDecoderDecoder0;
        this.c = ref$BooleanRef0;
        super();
    }

    @Override  // android.graphics.ImageDecoder$OnHeaderDecodedListener
    public final void onHeaderDecoded(ImageDecoder imageDecoder0, ImageDecoder.ImageInfo imageDecoder$ImageInfo0, ImageDecoder.Source imageDecoder$Source0) {
        this.a.element = imageDecoder0;
        Size size0 = imageDecoder$ImageInfo0.getSize();
        int v = size0.getWidth();
        int v1 = size0.getHeight();
        ImageDecoderDecoder imageDecoderDecoder0 = this.b;
        j j0 = imageDecoderDecoder0.b.getSize();
        int v2 = b.isOriginal(j0) ? v : coil.util.j.toPx(j0.getWidth(), imageDecoderDecoder0.b.getScale());
        j j1 = imageDecoderDecoder0.b.getSize();
        int v3 = b.isOriginal(j1) ? v1 : coil.util.j.toPx(j1.getHeight(), imageDecoderDecoder0.b.getScale());
        if(v > 0 && v1 > 0 && (v != v2 || v1 != v3)) {
            double f = h.computeSizeMultiplier(v, v1, v2, v3, imageDecoderDecoder0.b.getScale());
            this.c.element = f < 1.0;
            if(f < 1.0 || !imageDecoderDecoder0.b.getAllowInexactSize()) {
                imageDecoder0.setTargetSize(d.roundToInt(((double)v) * f), d.roundToInt(f * ((double)v1)));
            }
        }
        ImageDecoderDecoder.access$configureImageDecoderProperties(imageDecoderDecoder0, imageDecoder0);
    }
}

