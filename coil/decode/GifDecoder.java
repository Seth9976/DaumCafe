package coil.decode;

import U7.a;
import android.graphics.Bitmap.Config;
import android.graphics.Movie;
import coil.request.p;
import kotlin.coroutines.d;
import kotlin.io.c;
import kotlin.jvm.internal.s;
import kotlinx.coroutines.InterruptibleKt;
import okio.N;
import okio.n;

public final class GifDecoder implements j {
    public static final String ANIMATED_TRANSFORMATION_KEY = "coil#animated_transformation";
    public static final String ANIMATION_END_CALLBACK_KEY = "coil#animation_end_callback";
    public static final String ANIMATION_START_CALLBACK_KEY = "coil#animation_start_callback";
    public static final u Companion = null;
    public static final String REPEAT_COUNT_KEY = "coil#repeat_count";
    public final y a;
    public final p b;
    public final boolean c;

    static {
        GifDecoder.Companion = new u(null);
    }

    public GifDecoder(y y0, p p0) {
        this(y0, p0, false, 4, null);
    }

    public GifDecoder(y y0, p p0, boolean z) {
        super();
        this.a = y0;
        this.b = p0;
        this.c = z;
    }

    public GifDecoder(y y0, p p0, boolean z, int v, s s0) {
        if((v & 4) != 0) {
            z = true;
        }
        this(y0, p0, z);
    }

    @Override  // coil.decode.j
    public Object decode(d d0) {
        return InterruptibleKt.runInterruptible$default(null, new a() {
            {
                GifDecoder.this = gifDecoder0;
                super(0);
            }

            public final f invoke() {
                Bitmap.Config bitmap$Config0;
                Movie movie0;
                n n0 = GifDecoder.this.c ? N.buffer(new coil.decode.s(GifDecoder.this.a.source())) : GifDecoder.this.a.source();
                try {
                    movie0 = Movie.decodeStream(n0.inputStream());
                }
                catch(Throwable throwable0) {
                    c.closeFinally(n0, throwable0);
                    throw throwable0;
                }
                c.closeFinally(n0, null);
                if(movie0 == null || movie0.width() <= 0 || movie0.height() <= 0) {
                    throw new IllegalStateException("Failed to decode GIF.");
                }
                if(!movie0.isOpaque() || !GifDecoder.this.b.getAllowRgb565()) {
                    bitmap$Config0 = coil.util.j.isHardware(GifDecoder.this.b.getConfig()) ? Bitmap.Config.ARGB_8888 : GifDecoder.this.b.getConfig();
                }
                else {
                    bitmap$Config0 = Bitmap.Config.RGB_565;
                }
                f2.d d0 = new f2.d(movie0, bitmap$Config0, GifDecoder.this.b.getScale());
                Integer integer0 = coil.request.f.repeatCount(GifDecoder.this.b.getParameters());
                d0.setRepeatCount((integer0 == null ? -1 : ((int)integer0)));
                a a0 = coil.request.f.animationStartCallback(GifDecoder.this.b.getParameters());
                a a1 = coil.request.f.animationEndCallback(GifDecoder.this.b.getParameters());
                if(a0 != null || a1 != null) {
                    d0.registerAnimationCallback(coil.util.j.animatable2CompatCallbackOf(a0, a1));
                }
                coil.request.f.animatedTransformation(GifDecoder.this.b.getParameters());
                d0.setAnimatedTransformation(null);
                return new f(d0, false);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        }, d0, 1, null);
    }
}

