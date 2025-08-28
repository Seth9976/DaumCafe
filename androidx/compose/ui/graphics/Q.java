package androidx.compose.ui.graphics;

import android.graphics.Paint.Cap;
import android.graphics.Paint.Join;
import android.graphics.Paint.Style;
import android.graphics.Paint;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.os.Build.VERSION;

public abstract class q {
    public static final Q0 Paint() {
        return new o();
    }

    public static final Q0 asComposePaint(Paint paint0) {
        return new o(paint0);
    }

    public static final float getNativeAlpha(Paint paint0) {
        return ((float)paint0.getAlpha()) / 255.0f;
    }

    public static final boolean getNativeAntiAlias(Paint paint0) {
        return paint0.isAntiAlias();
    }

    public static final long getNativeColor(Paint paint0) {
        return e0.Color(paint0.getColor());
    }

    public static final int getNativeFilterQuality(Paint paint0) {
        return paint0.isFilterBitmap() ? q0.Companion.getLow-f-v9h1I() : q0.Companion.getNone-f-v9h1I();
    }

    public static final int getNativeStrokeCap(Paint paint0) {
        Paint.Cap paint$Cap0 = paint0.getStrokeCap();
        switch((paint$Cap0 == null ? -1 : p.$EnumSwitchMapping$1[paint$Cap0.ordinal()])) {
            case 1: {
                return B1.Companion.getButt-KaPHkGw();
            }
            case 2: {
                return B1.Companion.getRound-KaPHkGw();
            }
            case 3: {
                return B1.Companion.getSquare-KaPHkGw();
            }
            default: {
                return B1.Companion.getButt-KaPHkGw();
            }
        }
    }

    public static final int getNativeStrokeJoin(Paint paint0) {
        Paint.Join paint$Join0 = paint0.getStrokeJoin();
        switch((paint$Join0 == null ? -1 : p.$EnumSwitchMapping$2[paint$Join0.ordinal()])) {
            case 1: {
                return D1.Companion.getMiter-LxFBmk8();
            }
            case 2: {
                return D1.Companion.getBevel-LxFBmk8();
            }
            case 3: {
                return D1.Companion.getRound-LxFBmk8();
            }
            default: {
                return D1.Companion.getMiter-LxFBmk8();
            }
        }
    }

    public static final float getNativeStrokeMiterLimit(Paint paint0) {
        return paint0.getStrokeMiter();
    }

    public static final float getNativeStrokeWidth(Paint paint0) {
        return paint0.getStrokeWidth();
    }

    public static final int getNativeStyle(Paint paint0) {
        Paint.Style paint$Style0 = paint0.getStyle();
        return (paint$Style0 == null ? -1 : p.$EnumSwitchMapping$0[paint$Style0.ordinal()]) == 1 ? S0.Companion.getStroke-TiuSbCo() : S0.Companion.getFill-TiuSbCo();
    }

    public static final Paint makeNativePaint() {
        return new Paint(7);
    }

    public static final void setNativeAlpha(Paint paint0, float f) {
        paint0.setAlpha(((int)(((float)Math.rint(f * 255.0f)))));
    }

    public static final void setNativeAntiAlias(Paint paint0, boolean z) {
        paint0.setAntiAlias(z);
    }

    public static final void setNativeBlendMode-GB0RdKg(Paint paint0, int v) {
        if(Build.VERSION.SDK_INT >= 29) {
            O1.INSTANCE.setBlendMode-GB0RdKg(paint0, v);
            return;
        }
        paint0.setXfermode(new PorterDuffXfermode(c.toPorterDuffMode-s9anfk8(v)));
    }

    public static final void setNativeColor-4WTKRHQ(Paint paint0, long v) {
        paint0.setColor(e0.toArgb-8_81llA(v));
    }

    public static final void setNativeColorFilter(Paint paint0, d0 d00) {
        paint0.setColorFilter((d00 == null ? null : f.asAndroidColorFilter(d00)));
    }

    public static final void setNativeFilterQuality-50PEsBU(Paint paint0, int v) {
        paint0.setFilterBitmap(!q0.equals-impl0(v, q0.Companion.getNone-f-v9h1I()));
    }

    public static final void setNativePathEffect(Paint paint0, W0 w00) {
        paint0.setPathEffect((((s)w00) == null ? null : ((s)w00).getNativePathEffect()));
    }

    public static final void setNativeShader(Paint paint0, Shader shader0) {
        paint0.setShader(shader0);
    }

    public static final void setNativeStrokeCap-CSYIeUk(Paint paint0, int v) {
        Paint.Cap paint$Cap0;
        A1 a10 = B1.Companion;
        if(B1.equals-impl0(v, a10.getSquare-KaPHkGw())) {
            paint$Cap0 = Paint.Cap.SQUARE;
        }
        else if(B1.equals-impl0(v, a10.getRound-KaPHkGw())) {
            paint$Cap0 = Paint.Cap.ROUND;
        }
        else {
            paint$Cap0 = B1.equals-impl0(v, a10.getButt-KaPHkGw()) ? Paint.Cap.BUTT : Paint.Cap.BUTT;
        }
        paint0.setStrokeCap(paint$Cap0);
    }

    public static final void setNativeStrokeJoin-kLtJ_vA(Paint paint0, int v) {
        Paint.Join paint$Join0;
        C1 c10 = D1.Companion;
        if(D1.equals-impl0(v, c10.getMiter-LxFBmk8())) {
            paint$Join0 = Paint.Join.MITER;
        }
        else if(D1.equals-impl0(v, c10.getBevel-LxFBmk8())) {
            paint$Join0 = Paint.Join.BEVEL;
        }
        else {
            paint$Join0 = D1.equals-impl0(v, c10.getRound-LxFBmk8()) ? Paint.Join.ROUND : Paint.Join.MITER;
        }
        paint0.setStrokeJoin(paint$Join0);
    }

    public static final void setNativeStrokeMiterLimit(Paint paint0, float f) {
        paint0.setStrokeMiter(f);
    }

    public static final void setNativeStrokeWidth(Paint paint0, float f) {
        paint0.setStrokeWidth(f);
    }

    public static final void setNativeStyle--5YerkU(Paint paint0, int v) {
        paint0.setStyle((S0.equals-impl0(v, S0.Companion.getStroke-TiuSbCo()) ? Paint.Style.STROKE : Paint.Style.FILL));
    }
}

