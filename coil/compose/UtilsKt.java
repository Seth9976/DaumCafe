package coil.compose;

import O.r;
import U7.a;
import U7.l;
import Z7.B;
import android.content.Context;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import coil.request.ImageRequest.Builder;
import coil.request.NullRequestDataException;
import coil.size.Scale;
import g0.c;
import kotlin.L;
import kotlin.jvm.internal.A;

public abstract class UtilsKt {
    public static final long a;

    static {
        UtilsKt.a = c.Companion.fixed-JhjzzOo(0, 0);
    }

    public static final float constrainHeight-K40F9xA(long v, float f) {
        return B.coerceIn(f, c.getMinHeight-impl(v), c.getMaxHeight-impl(v));
    }

    public static final float constrainWidth-K40F9xA(long v, float f) {
        return B.coerceIn(f, c.getMinWidth-impl(v), c.getMaxWidth-impl(v));
    }

    public static final long getZeroConstraints() {
        return UtilsKt.a;
    }

    public static final l onStateOf(l l0, l l1, l l2) {
        return l0 == null && l1 == null && l2 == null ? null : new l(l0, l1, l2) {
            final l $onError;
            final l $onLoading;
            final l $onSuccess;

            {
                this.$onLoading = l0;
                this.$onSuccess = l1;
                this.$onError = l2;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((f)object0));
                return L.INSTANCE;
            }

            public final void invoke(f f0) {
                if(f0 instanceof d) {
                    l l0 = this.$onLoading;
                    if(l0 != null) {
                        l0.invoke(f0);
                    }
                }
                else if(f0 instanceof e) {
                    l l1 = this.$onSuccess;
                    if(l1 != null) {
                        l1.invoke(f0);
                    }
                }
                else if(f0 instanceof coil.compose.c) {
                    l l2 = this.$onError;
                    if(l2 != null) {
                        l2.invoke(f0);
                    }
                }
            }
        };
    }

    // 去混淆评级： 低(20)
    public static final coil.request.l requestOf(Object object0, o o0, int v) {
        return object0 instanceof coil.request.l ? ((coil.request.l)object0) : new ImageRequest.Builder(((Context)((s)o0).consume(AndroidCompositionLocals_androidKt.getLocalContext()))).data(object0).build();
    }

    // 去混淆评级： 低(20)
    public static final float takeOrElse(float f, a a0) {
        return !Float.isInfinite(f) && !Float.isNaN(f) ? f : ((Number)a0.invoke()).floatValue();
    }

    public static final long toIntSize-uvyYCjk(long v) {
        return g0.B.IntSize(W7.d.roundToInt(r.getWidth-impl(v)), W7.d.roundToInt(r.getHeight-impl(v)));
    }

    // 去混淆评级： 低(40)
    public static final Scale toScale(androidx.compose.ui.layout.B b0) {
        return (A.areEqual(b0, androidx.compose.ui.layout.B.Companion.getFit()) ? true : A.areEqual(b0, androidx.compose.ui.layout.B.Companion.getInside())) ? Scale.FIT : Scale.FILL;
    }

    public static final l transformOf(Painter painter0, Painter painter1, Painter painter2) {
        return painter0 == null && painter1 == null && painter2 == null ? AsyncImagePainter.Companion.getDefaultTransform() : new l(painter0, painter2, painter1) {
            final Painter $error;
            final Painter $fallback;
            final Painter $placeholder;

            {
                this.$placeholder = painter0;
                this.$fallback = painter1;
                this.$error = painter2;
                super(1);
            }

            public final f invoke(f f0) {
                if(f0 instanceof d) {
                    Painter painter0 = this.$placeholder;
                    f0 = (d)f0;
                    if(painter0 != null) {
                        return ((d)f0).copy(painter0);
                    }
                }
                else if(f0 instanceof coil.compose.c) {
                    f0 = (coil.compose.c)f0;
                    if(((coil.compose.c)f0).getResult().getThrowable() instanceof NullRequestDataException) {
                        Painter painter1 = this.$fallback;
                        if(painter1 != null) {
                            return coil.compose.c.copy$default(((coil.compose.c)f0), painter1, null, 2, null);
                        }
                    }
                    else {
                        Painter painter2 = this.$error;
                        if(painter2 != null) {
                            return coil.compose.c.copy$default(((coil.compose.c)f0), painter2, null, 2, null);
                        }
                    }
                }
                return f0;
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((f)object0));
            }
        };
    }
}

