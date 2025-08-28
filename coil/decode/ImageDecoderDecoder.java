package coil.decode;

import android.graphics.ImageDecoder.Source;
import android.graphics.ImageDecoder;
import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build.VERSION;
import coil.request.f;
import coil.request.p;
import f2.e;
import java.nio.ByteBuffer;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Ref.BooleanRef;
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlin.jvm.internal.s;
import kotlin.r;
import kotlinx.coroutines.InterruptibleKt;
import kotlinx.coroutines.c1;
import kotlinx.coroutines.j0;
import okio.N;
import okio.V;
import okio.n;

public final class ImageDecoderDecoder implements j {
    public final y a;
    public final p b;
    public final boolean c;

    public ImageDecoderDecoder(y y0, p p0) {
        this(y0, p0, false, 4, null);
    }

    public ImageDecoderDecoder(y y0, p p0, boolean z) {
        super();
        this.a = y0;
        this.b = p0;
        this.c = z;
    }

    public ImageDecoderDecoder(y y0, p p0, boolean z, int v, s s0) {
        if((v & 4) != 0) {
            z = true;
        }
        this(y0, p0, z);
    }

    public final Object a(Drawable drawable0, d d0) {
        ImageDecoderDecoder.wrapDrawable.1 imageDecoderDecoder$wrapDrawable$10;
        if(d0 instanceof ImageDecoderDecoder.wrapDrawable.1) {
            imageDecoderDecoder$wrapDrawable$10 = (ImageDecoderDecoder.wrapDrawable.1)d0;
            int v = imageDecoderDecoder$wrapDrawable$10.label;
            if((v & 0x80000000) == 0) {
                imageDecoderDecoder$wrapDrawable$10 = new ImageDecoderDecoder.wrapDrawable.1(this, d0);
            }
            else {
                imageDecoderDecoder$wrapDrawable$10.label = v ^ 0x80000000;
            }
        }
        else {
            imageDecoderDecoder$wrapDrawable$10 = new ImageDecoderDecoder.wrapDrawable.1(this, d0);
        }
        Object object0 = imageDecoderDecoder$wrapDrawable$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(imageDecoderDecoder$wrapDrawable$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                if(!(drawable0 instanceof AnimatedImageDrawable)) {
                    return drawable0;
                }
                Integer integer0 = f.repeatCount(this.b.getParameters());
                ((AnimatedImageDrawable)drawable0).setRepeatCount((integer0 == null ? -1 : ((int)integer0)));
                U7.a a0 = f.animationStartCallback(this.b.getParameters());
                U7.a a1 = f.animationEndCallback(this.b.getParameters());
                if(a0 != null || a1 != null) {
                    c1 c10 = j0.getMain().getImmediate();
                    ImageDecoderDecoder.wrapDrawable.2 imageDecoderDecoder$wrapDrawable$20 = new ImageDecoderDecoder.wrapDrawable.2(drawable0, a0, a1, null);
                    imageDecoderDecoder$wrapDrawable$10.L$0 = this;
                    imageDecoderDecoder$wrapDrawable$10.L$1 = drawable0;
                    imageDecoderDecoder$wrapDrawable$10.label = 1;
                    if(kotlinx.coroutines.j.withContext(c10, imageDecoderDecoder$wrapDrawable$20, imageDecoderDecoder$wrapDrawable$10) == object1) {
                        return object1;
                    }
                }
                return new e(drawable0, this.b.getScale());
            }
            case 1: {
                drawable0 = (Drawable)imageDecoderDecoder$wrapDrawable$10.L$1;
                ImageDecoderDecoder imageDecoderDecoder0 = (ImageDecoderDecoder)imageDecoderDecoder$wrapDrawable$10.L$0;
                r.throwOnFailure(object0);
                return new e(drawable0, imageDecoderDecoder0.b.getScale());
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }

    public static final void access$configureImageDecoderProperties(ImageDecoderDecoder imageDecoderDecoder0, ImageDecoder imageDecoder0) {
        p p0 = imageDecoderDecoder0.b;
        imageDecoder0.setAllocator((coil.util.j.isHardware(p0.getConfig()) ? 3 : 1));
        imageDecoder0.setMemorySizePolicy(!p0.getAllowRgb565());
        if(p0.getColorSpace() != null) {
            imageDecoder0.setTargetColorSpace(p0.getColorSpace());
        }
        imageDecoder0.setUnpremultipliedRequired(!p0.getPremultipliedAlpha());
        f.animatedTransformation(p0.getParameters());
        imageDecoder0.setPostProcessor(null);
    }

    public static final ImageDecoder.Source access$toImageDecoderSource(ImageDecoderDecoder imageDecoderDecoder0, y y0) {
        imageDecoderDecoder0.getClass();
        V v0 = y0.fileOrNull();
        if(v0 != null) {
            return ImageDecoder.createSource(v0.toFile());
        }
        x x0 = y0.getMetadata();
        p p0 = imageDecoderDecoder0.b;
        if(x0 instanceof coil.decode.a) {
            return ImageDecoder.createSource(p0.getContext().getAssets(), ((coil.decode.a)x0).getFilePath());
        }
        if(x0 instanceof coil.decode.e) {
            return ImageDecoder.createSource(p0.getContext().getContentResolver(), ((coil.decode.e)x0).getUri());
        }
        if(x0 instanceof z && A.areEqual(((z)x0).getPackageName(), p0.getContext().getPackageName())) {
            return ImageDecoder.createSource(p0.getContext().getResources(), ((z)x0).getResId());
        }
        int v1 = Build.VERSION.SDK_INT;
        if(v1 >= 0x1F) {
            return ImageDecoder.createSource(y0.source().readByteArray());
        }
        return v1 == 30 ? ImageDecoder.createSource(ByteBuffer.wrap(y0.source().readByteArray())) : ImageDecoder.createSource(y0.file().toFile());
    }

    public static final Object access$wrapDrawable(ImageDecoderDecoder imageDecoderDecoder0, Drawable drawable0, d d0) {
        return imageDecoderDecoder0.a(drawable0, d0);
    }

    public static final y access$wrapImageSource(ImageDecoderDecoder imageDecoderDecoder0, y y0) {
        if(imageDecoderDecoder0.c) {
            n n0 = y0.source();
            return t.isGif(h.INSTANCE, n0) ? ImageSources.create(N.buffer(new coil.decode.s(y0.source())), imageDecoderDecoder0.b.getContext()) : y0;
        }
        return y0;
    }

    @Override  // coil.decode.j
    public Object decode(d d0) {
        Ref.BooleanRef ref$BooleanRef2;
        ImageDecoderDecoder imageDecoderDecoder0;
        coil.decode.ImageDecoderDecoder.decode.1 imageDecoderDecoder$decode$10;
        if(d0 instanceof coil.decode.ImageDecoderDecoder.decode.1) {
            imageDecoderDecoder$decode$10 = (coil.decode.ImageDecoderDecoder.decode.1)d0;
            int v = imageDecoderDecoder$decode$10.label;
            if((v & 0x80000000) == 0) {
                imageDecoderDecoder$decode$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    Object L$1;
                    int label;
                    Object result;

                    {
                        ImageDecoderDecoder.this = imageDecoderDecoder0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return ImageDecoderDecoder.this.decode(this);
                    }
                };
            }
            else {
                imageDecoderDecoder$decode$10.label = v ^ 0x80000000;
            }
        }
        else {
            imageDecoderDecoder$decode$10 = new ContinuationImpl(d0) {
                Object L$0;
                Object L$1;
                int label;
                Object result;

                {
                    ImageDecoderDecoder.this = imageDecoderDecoder0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return ImageDecoderDecoder.this.decode(this);
                }
            };
        }
        Object object0 = imageDecoderDecoder$decode$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(imageDecoderDecoder$decode$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                Ref.BooleanRef ref$BooleanRef1 = new Ref.BooleanRef();
                coil.decode.ImageDecoderDecoder.decode.drawable.1 imageDecoderDecoder$decode$drawable$10 = new U7.a(ref$BooleanRef1) {
                    final Ref.BooleanRef $isSampled;

                    {
                        ImageDecoderDecoder.this = imageDecoderDecoder0;
                        this.$isSampled = ref$BooleanRef0;
                        super(0);
                    }

                    public final Drawable invoke() {
                        Drawable drawable0;
                        Ref.ObjectRef ref$ObjectRef0 = new Ref.ObjectRef();
                        y y0 = ImageDecoderDecoder.access$wrapImageSource(ImageDecoderDecoder.this, ImageDecoderDecoder.this.a);
                        try {
                            drawable0 = ImageDecoder.decodeDrawable(ImageDecoderDecoder.access$toImageDecoderSource(ImageDecoderDecoder.this, y0), new w(ref$ObjectRef0, ImageDecoderDecoder.this, this.$isSampled));
                        }
                        catch(Throwable throwable0) {
                            ImageDecoder imageDecoder0 = (ImageDecoder)ref$ObjectRef0.element;
                            if(imageDecoder0 != null) {
                                imageDecoder0.close();
                            }
                            y0.close();
                            throw throwable0;
                        }
                        ImageDecoder imageDecoder1 = (ImageDecoder)ref$ObjectRef0.element;
                        if(imageDecoder1 != null) {
                            imageDecoder1.close();
                        }
                        y0.close();
                        return drawable0;
                    }

                    @Override  // U7.a
                    public Object invoke() {
                        return this.invoke();
                    }
                };
                imageDecoderDecoder$decode$10.L$0 = this;
                imageDecoderDecoder$decode$10.L$1 = ref$BooleanRef1;
                imageDecoderDecoder$decode$10.label = 1;
                Object object2 = InterruptibleKt.runInterruptible$default(null, imageDecoderDecoder$decode$drawable$10, imageDecoderDecoder$decode$10, 1, null);
                if(object2 == object1) {
                    return object1;
                }
                imageDecoderDecoder0 = this;
                ref$BooleanRef2 = ref$BooleanRef1;
                object0 = object2;
                break;
            }
            case 1: {
                ref$BooleanRef2 = (Ref.BooleanRef)imageDecoderDecoder$decode$10.L$1;
                imageDecoderDecoder0 = (ImageDecoderDecoder)imageDecoderDecoder$decode$10.L$0;
                r.throwOnFailure(object0);
                break;
            }
            case 2: {
                Ref.BooleanRef ref$BooleanRef0 = (Ref.BooleanRef)imageDecoderDecoder$decode$10.L$0;
                r.throwOnFailure(object0);
                return new coil.decode.f(((Drawable)object0), ref$BooleanRef0.element);
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        imageDecoderDecoder$decode$10.L$0 = ref$BooleanRef2;
        imageDecoderDecoder$decode$10.L$1 = null;
        imageDecoderDecoder$decode$10.label = 2;
        object0 = imageDecoderDecoder0.a(((Drawable)object0), imageDecoderDecoder$decode$10);
        return object0 == object1 ? object1 : new coil.decode.f(((Drawable)object0), ref$BooleanRef2.element);
    }
}

