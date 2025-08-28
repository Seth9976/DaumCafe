package coil.decode;

import Z7.B;
import android.graphics.Bitmap.Config;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory.Options;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import coil.request.p;
import coil.util.a;
import coil.util.q;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.f;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.r;
import kotlinx.coroutines.InterruptibleKt;
import kotlinx.coroutines.sync.SemaphoreImpl;
import kotlinx.coroutines.sync.SemaphoreKt;
import kotlinx.coroutines.sync.d;
import okio.N;

public final class BitmapFactoryDecoder implements j {
    public static final b Companion = null;
    public static final int DEFAULT_MAX_PARALLELISM = 4;
    public final y a;
    public final p b;
    public final d c;
    public final ExifOrientationPolicy d;

    static {
        BitmapFactoryDecoder.Companion = new b(null);
    }

    @f
    public BitmapFactoryDecoder(y y0, p p0) {
        this(y0, p0, null, null, 12, null);
    }

    @f
    public BitmapFactoryDecoder(y y0, p p0, d d0) {
        this(y0, p0, d0, null, 8, null);
    }

    public BitmapFactoryDecoder(y y0, p p0, d d0, int v, s s0) {
        if((v & 4) != 0) {
            d0 = SemaphoreKt.Semaphore$default(0x7FFFFFFF, 0, 2, null);
        }
        this(y0, p0, d0);
    }

    public BitmapFactoryDecoder(y y0, p p0, d d0, ExifOrientationPolicy exifOrientationPolicy0) {
        super();
        this.a = y0;
        this.b = p0;
        this.c = d0;
        this.d = exifOrientationPolicy0;
    }

    public BitmapFactoryDecoder(y y0, p p0, d d0, ExifOrientationPolicy exifOrientationPolicy0, int v, s s0) {
        if((v & 4) != 0) {
            d0 = SemaphoreKt.Semaphore$default(0x7FFFFFFF, 0, 2, null);
        }
        if((v & 8) != 0) {
            exifOrientationPolicy0 = ExifOrientationPolicy.RESPECT_PERFORMANCE;
        }
        this(y0, p0, d0, exifOrientationPolicy0);
    }

    public static final coil.decode.f access$decode(BitmapFactoryDecoder bitmapFactoryDecoder0, BitmapFactory.Options bitmapFactory$Options0) {
        Bitmap bitmap0;
        n n2;
        y y0 = bitmapFactoryDecoder0.a;
        c c0 = new c(y0.source());
        okio.n n0 = N.buffer(c0);
        boolean z = true;
        bitmapFactory$Options0.inJustDecodeBounds = true;
        BitmapFactory.decodeStream(n0.peek().inputStream(), null, bitmapFactory$Options0);
        Exception exception0 = c0.getException();
        if(exception0 != null) {
            throw exception0;
        }
        bitmapFactory$Options0.inJustDecodeBounds = false;
        n n1 = n.INSTANCE;
        l l0 = n1.getExifData(bitmapFactory$Options0.outMimeType, n0, bitmapFactoryDecoder0.d);
        Exception exception1 = c0.getException();
        if(exception1 != null) {
            throw exception1;
        }
        bitmapFactory$Options0.inMutable = false;
        p p0 = bitmapFactoryDecoder0.b;
        if(p0.getColorSpace() != null) {
            bitmapFactory$Options0.inPreferredColorSpace = p0.getColorSpace();
        }
        bitmapFactory$Options0.inPremultiplied = p0.getPremultipliedAlpha();
        Bitmap.Config bitmap$Config0 = !l0.isFlipped() && !coil.decode.p.isRotated(l0) ? p0.getConfig() : a.toSoftware(p0.getConfig());
        if(p0.getAllowRgb565() && bitmap$Config0 == Bitmap.Config.ARGB_8888 && A.areEqual(bitmapFactory$Options0.outMimeType, "image/jpeg")) {
            bitmap$Config0 = Bitmap.Config.RGB_565;
        }
        Bitmap.Config bitmap$Config1 = Bitmap.Config.RGBA_F16;
        if(bitmapFactory$Options0.outConfig == bitmap$Config1 && bitmap$Config0 != Bitmap.Config.HARDWARE) {
            bitmap$Config0 = bitmap$Config1;
        }
        bitmapFactory$Options0.inPreferredConfig = bitmap$Config0;
        x x0 = y0.getMetadata();
        if(x0 instanceof z && coil.size.b.isOriginal(p0.getSize())) {
            bitmapFactory$Options0.inSampleSize = 1;
            bitmapFactory$Options0.inScaled = true;
            bitmapFactory$Options0.inDensity = ((z)x0).getDensity();
            bitmapFactory$Options0.inTargetDensity = p0.getContext().getResources().getDisplayMetrics().densityDpi;
            n2 = n1;
        }
        else if(bitmapFactory$Options0.outWidth > 0 && bitmapFactory$Options0.outHeight > 0) {
            int v = coil.decode.p.isSwapped(l0) ? bitmapFactory$Options0.outHeight : bitmapFactory$Options0.outWidth;
            int v1 = coil.decode.p.isSwapped(l0) ? bitmapFactory$Options0.outWidth : bitmapFactory$Options0.outHeight;
            coil.size.j j0 = p0.getSize();
            int v2 = coil.size.b.isOriginal(j0) ? v : q.toPx(j0.getWidth(), p0.getScale());
            coil.size.j j1 = p0.getSize();
            int v3 = coil.size.b.isOriginal(j1) ? v1 : q.toPx(j1.getHeight(), p0.getScale());
            int v4 = h.calculateInSampleSize(v, v1, v2, v3, p0.getScale());
            bitmapFactory$Options0.inSampleSize = v4;
            n2 = n1;
            double f = h.computeSizeMultiplier(((double)v) / ((double)v4), ((double)v1) / ((double)v4), v2, v3, p0.getScale());
            if(p0.getAllowInexactSize()) {
                f = B.coerceAtMost(f, 1.0);
            }
            int v5 = f == 1.0 ? 1 : 0;
            bitmapFactory$Options0.inScaled = v5 ^ 1;
            if(v5 == 0) {
                if(Double.compare(f, 1.0) > 0) {
                    bitmapFactory$Options0.inDensity = W7.d.roundToInt(2147483647.0 / f);
                    bitmapFactory$Options0.inTargetDensity = 0x7FFFFFFF;
                }
                else {
                    bitmapFactory$Options0.inDensity = 0x7FFFFFFF;
                    bitmapFactory$Options0.inTargetDensity = W7.d.roundToInt(2147483647.0 * f);
                }
            }
        }
        else {
            n2 = n1;
            bitmapFactory$Options0.inSampleSize = 1;
            bitmapFactory$Options0.inScaled = false;
        }
        try {
            bitmap0 = BitmapFactory.decodeStream(n0.inputStream(), null, bitmapFactory$Options0);
        }
        catch(Throwable throwable0) {
            kotlin.io.c.closeFinally(n0, throwable0);
            throw throwable0;
        }
        kotlin.io.c.closeFinally(n0, null);
        Exception exception2 = c0.getException();
        if(exception2 != null) {
            throw exception2;
        }
        if(bitmap0 == null) {
            throw new IllegalStateException("BitmapFactory returned a null bitmap. Often this means BitmapFactory could not decode the image data read from the input source (e.g. network, disk, or memory) as it\'s not encoded as a valid image format.");
        }
        bitmap0.setDensity(p0.getContext().getResources().getDisplayMetrics().densityDpi);
        Bitmap bitmap1 = n2.reverseTransformations(bitmap0, l0);
        BitmapDrawable bitmapDrawable0 = new BitmapDrawable(p0.getContext().getResources(), bitmap1);
        if(bitmapFactory$Options0.inSampleSize <= 1 && !bitmapFactory$Options0.inScaled) {
            z = false;
        }
        return new coil.decode.f(bitmapDrawable0, z);
    }

    @Override  // coil.decode.j
    public Object decode(kotlin.coroutines.d d0) {
        Object object3;
        Throwable throwable1;
        d d3;
        Object object2;
        BitmapFactoryDecoder bitmapFactoryDecoder0;
        d d1;
        coil.decode.BitmapFactoryDecoder.decode.1 bitmapFactoryDecoder$decode$10;
        if(d0 instanceof coil.decode.BitmapFactoryDecoder.decode.1) {
            bitmapFactoryDecoder$decode$10 = (coil.decode.BitmapFactoryDecoder.decode.1)d0;
            int v = bitmapFactoryDecoder$decode$10.label;
            if((v & 0x80000000) == 0) {
                bitmapFactoryDecoder$decode$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    Object L$1;
                    int label;
                    Object result;

                    {
                        BitmapFactoryDecoder.this = bitmapFactoryDecoder0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return BitmapFactoryDecoder.this.decode(this);
                    }
                };
            }
            else {
                bitmapFactoryDecoder$decode$10.label = v ^ 0x80000000;
            }
        }
        else {
            bitmapFactoryDecoder$decode$10 = new ContinuationImpl(d0) {
                Object L$0;
                Object L$1;
                int label;
                Object result;

                {
                    BitmapFactoryDecoder.this = bitmapFactoryDecoder0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return BitmapFactoryDecoder.this.decode(this);
                }
            };
        }
        Object object0 = bitmapFactoryDecoder$decode$10.result;
        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        switch(bitmapFactoryDecoder$decode$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                bitmapFactoryDecoder$decode$10.L$0 = this;
                bitmapFactoryDecoder$decode$10.L$1 = this.c;
                bitmapFactoryDecoder$decode$10.label = 1;
                d1 = (SemaphoreImpl)this.c;
                if(((SemaphoreImpl)d1).acquire(bitmapFactoryDecoder$decode$10) == object1) {
                    return object1;
                }
                bitmapFactoryDecoder0 = this;
                goto label_26;
            }
            case 1: {
                d d2 = (d)bitmapFactoryDecoder$decode$10.L$1;
                bitmapFactoryDecoder0 = (BitmapFactoryDecoder)bitmapFactoryDecoder$decode$10.L$0;
                r.throwOnFailure(object0);
                d1 = d2;
                try {
                label_26:
                    coil.decode.BitmapFactoryDecoder.decode.2.1 bitmapFactoryDecoder$decode$2$10 = new U7.a() {
                        {
                            BitmapFactoryDecoder.this = bitmapFactoryDecoder0;
                            super(0);
                        }

                        public final coil.decode.f invoke() {
                            BitmapFactory.Options bitmapFactory$Options0 = new BitmapFactory.Options();
                            return BitmapFactoryDecoder.access$decode(BitmapFactoryDecoder.this, bitmapFactory$Options0);
                        }

                        @Override  // U7.a
                        public Object invoke() {
                            return this.invoke();
                        }
                    };
                    bitmapFactoryDecoder$decode$10.L$0 = d1;
                    bitmapFactoryDecoder$decode$10.L$1 = null;
                    bitmapFactoryDecoder$decode$10.label = 2;
                    object2 = InterruptibleKt.runInterruptible$default(null, bitmapFactoryDecoder$decode$2$10, bitmapFactoryDecoder$decode$10, 1, null);
                }
                catch(Throwable throwable0) {
                    d3 = d1;
                    throwable1 = throwable0;
                    break;
                }
                if(object2 == object1) {
                    return object1;
                }
                d3 = d1;
                object0 = object2;
                object3 = (coil.decode.f)object0;
                goto label_48;
            }
            case 2: {
                d3 = (d)bitmapFactoryDecoder$decode$10.L$0;
                try {
                    r.throwOnFailure(object0);
                    object3 = (coil.decode.f)object0;
                    goto label_48;
                }
                catch(Throwable throwable1) {
                }
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        ((SemaphoreImpl)d3).release();
        throw throwable1;
    label_48:
        ((SemaphoreImpl)d3).release();
        return object3;
    }
}

