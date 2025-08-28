package me.saket.telephoto.subsamplingimage.internal;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory.Options;
import android.graphics.BitmapRegionDecoder;
import androidx.compose.ui.graphics.k1;
import g0.B;
import g0.u;
import g0.x;
import g0.y;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.A0;
import kotlinx.coroutines.V;
import kotlinx.coroutines.j;
import me.saket.telephoto.subsamplingimage.e;
import me.saket.telephoto.subsamplingimage.f;
import me.saket.telephoto.subsamplingimage.m;

public final class AndroidImageRegionDecoder implements s {
    public static final a Companion;
    public final m a;
    public final e b;
    public final BitmapRegionDecoder c;
    public final p d;
    public final A0 e;
    public final long f;
    public static final AndroidImageRegionDecoder.Companion.Factory.1 g;

    static {
        AndroidImageRegionDecoder.Companion = new a(null);
        AndroidImageRegionDecoder.g = AndroidImageRegionDecoder.Companion.Factory.1.INSTANCE;
    }

    public AndroidImageRegionDecoder(m m0, e e0, BitmapRegionDecoder bitmapRegionDecoder0, p p0, A0 a00, kotlin.jvm.internal.s s0) {
        super();
        this.a = m0;
        this.b = e0;
        this.c = bitmapRegionDecoder0;
        this.d = p0;
        this.e = a00;
        this.f = this.a(bitmapRegionDecoder0);
    }

    public final long a(BitmapRegionDecoder bitmapRegionDecoder0) {
        boolean z = true;
        switch(b.$EnumSwitchMapping$0[this.d.getOrientation().ordinal()]) {
            case 1: 
            case 2: {
                break;
            }
            default: {
                z = false;
            }
        }
        int v = z ? bitmapRegionDecoder0.getHeight() : bitmapRegionDecoder0.getWidth();
        return z ? B.IntSize(v, bitmapRegionDecoder0.getWidth()) : B.IntSize(v, bitmapRegionDecoder0.getHeight());
    }

    @Override  // me.saket.telephoto.subsamplingimage.internal.s
    public Object decodeRegion(h h0, d d0) {
        AndroidImageRegionDecoder androidImageRegionDecoder0;
        me.saket.telephoto.subsamplingimage.internal.AndroidImageRegionDecoder.decodeRegion.1 androidImageRegionDecoder$decodeRegion$10;
        if(d0 instanceof me.saket.telephoto.subsamplingimage.internal.AndroidImageRegionDecoder.decodeRegion.1) {
            androidImageRegionDecoder$decodeRegion$10 = (me.saket.telephoto.subsamplingimage.internal.AndroidImageRegionDecoder.decodeRegion.1)d0;
            int v = androidImageRegionDecoder$decodeRegion$10.label;
            if((v & 0x80000000) == 0) {
                androidImageRegionDecoder$decodeRegion$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    int label;
                    Object result;

                    {
                        AndroidImageRegionDecoder.this = androidImageRegionDecoder0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return AndroidImageRegionDecoder.this.decodeRegion(null, this);
                    }
                };
            }
            else {
                androidImageRegionDecoder$decodeRegion$10.label = v ^ 0x80000000;
            }
        }
        else {
            androidImageRegionDecoder$decodeRegion$10 = new ContinuationImpl(d0) {
                Object L$0;
                int label;
                Object result;

                {
                    AndroidImageRegionDecoder.this = androidImageRegionDecoder0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return AndroidImageRegionDecoder.this.decodeRegion(null, this);
                }
            };
        }
        Object object0 = androidImageRegionDecoder$decodeRegion$10.result;
        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        switch(androidImageRegionDecoder$decodeRegion$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                BitmapFactory.Options bitmapFactory$Options0 = new BitmapFactory.Options();
                bitmapFactory$Options0.inSampleSize = h0.getSampleSize-670NHiU();
                bitmapFactory$Options0.inPreferredConfig = f.toAndroidConfig-1JJdX4A(this.b.getConfig-_sVssgQ());
                me.saket.telephoto.subsamplingimage.internal.AndroidImageRegionDecoder.decodeRegion.bitmap.1 androidImageRegionDecoder$decodeRegion$bitmap$10 = new U7.p(w.rotateBy(h0.getBounds(), -this.d.getOrientation().getDegrees(), y.IntRect-VbeCjmY(u.Companion.getZero-nOcc-ac(), this.a(this.c))), bitmapFactory$Options0, null) {
                    final x $bounds;
                    final BitmapFactory.Options $options;
                    int label;

                    {
                        AndroidImageRegionDecoder.this = androidImageRegionDecoder0;
                        this.$bounds = x0;
                        this.$options = bitmapFactory$Options0;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final d create(Object object0, d d0) {
                        return new me.saket.telephoto.subsamplingimage.internal.AndroidImageRegionDecoder.decodeRegion.bitmap.1(AndroidImageRegionDecoder.this, this.$bounds, this.$options, d0);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((V)object0), ((d)object1));
                    }

                    public final Object invoke(V v0, d d0) {
                        return ((me.saket.telephoto.subsamplingimage.internal.AndroidImageRegionDecoder.decodeRegion.bitmap.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        Object object1;
                        if(this.label != 0) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        }
                        r.throwOnFailure(object0);
                        try {
                            androidx.tracing.a.beginSection("decodeRegion");
                            Bitmap bitmap0 = AndroidImageRegionDecoder.this.c.decodeRegion(k1.toAndroidRect(this.$bounds), this.$options);
                            if(bitmap0 == null) {
                                object1 = null;
                            }
                            else {
                                A.checkNotNull(bitmap0);
                                object1 = androidx.compose.ui.graphics.m.asImageBitmap(bitmap0);
                            }
                        }
                        catch(Throwable throwable0) {
                            androidx.tracing.a.endSection();
                            throw throwable0;
                        }
                        androidx.tracing.a.endSection();
                        return object1;
                    }
                };
                androidImageRegionDecoder$decodeRegion$10.L$0 = this;
                androidImageRegionDecoder$decodeRegion$10.label = 1;
                object0 = j.withContext(this.e, androidImageRegionDecoder$decodeRegion$bitmap$10, androidImageRegionDecoder$decodeRegion$10);
                if(object0 == object1) {
                    return object1;
                }
                androidImageRegionDecoder0 = this;
                break;
            }
            case 1: {
                androidImageRegionDecoder0 = (AndroidImageRegionDecoder)androidImageRegionDecoder$decodeRegion$10.L$0;
                r.throwOnFailure(object0);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        if(((androidx.compose.ui.graphics.A0)object0) == null) {
            throw new IllegalStateException(("BitmapRegionDecoder returned a null bitmap. Image format may not be supported: " + androidImageRegionDecoder0.a + ".").toString());
        }
        return (androidx.compose.ui.graphics.A0)object0;
    }

    @Override  // me.saket.telephoto.subsamplingimage.internal.s
    public ExifMetadata.ImageOrientation getImageOrientation() {
        return this.d.getOrientation();
    }

    @Override  // me.saket.telephoto.subsamplingimage.internal.s
    public long getImageSize-YbymL2g() {
        return this.f;
    }

    @Override  // me.saket.telephoto.subsamplingimage.internal.s
    public void recycle() {
        this.c.recycle();
        this.e.close();
    }
}

