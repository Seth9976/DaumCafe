package ea;

import android.graphics.Matrix.ScaleToFit;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.widget.ImageView.ScaleType;
import androidx.compose.ui.contentcapture.a;

public final class g {
    public static final h a;
    public static final k b;

    static {
        g.a = new h(16);
        g.b = new k(16);
    }

    public g() {
        super();
    }

    public static void calculateRectTranslateMatrix(RectF rectF0, RectF rectF1, Matrix matrix0) {
        if(rectF0 != null && rectF1 != null && matrix0 != null && rectF0.width() != 0.0f && rectF0.height() != 0.0f) {
            matrix0.reset();
            matrix0.postTranslate(-rectF0.left, -rectF0.top);
            matrix0.postScale(rectF1.width() / rectF0.width(), rectF1.height() / rectF0.height());
            matrix0.postTranslate(rectF1.left, rectF1.top);
        }
    }

    public static void calculateScaledRectInContainer(RectF rectF0, float f, float f1, ImageView.ScaleType imageView$ScaleType0, RectF rectF1) {
        float f4;
        float f3;
        float f2 = 0.0f;
        if(rectF0 != null && rectF1 != null && f != 0.0f && f1 != 0.0f) {
            if(imageView$ScaleType0 == null) {
                imageView$ScaleType0 = ImageView.ScaleType.FIT_CENTER;
            }
            rectF1.setEmpty();
            if(ImageView.ScaleType.FIT_XY.equals(imageView$ScaleType0)) {
                rectF1.set(rectF0);
                return;
            }
            if(ImageView.ScaleType.CENTER.equals(imageView$ScaleType0)) {
                Matrix matrix0 = g.matrixTake();
                RectF rectF2 = g.rectFTake(0.0f, 0.0f, f, f1);
                matrix0.setTranslate((rectF0.width() - f) * 0.5f, (rectF0.height() - f1) * 0.5f);
                matrix0.mapRect(rectF1, rectF2);
                g.rectFGiven(rectF2);
                g.matrixGiven(matrix0);
                rectF1.left += rectF0.left;
                rectF1.right += rectF0.left;
                rectF1.top += rectF0.top;
                rectF1.bottom += rectF0.top;
                return;
            }
            if(ImageView.ScaleType.CENTER_CROP.equals(imageView$ScaleType0)) {
                Matrix matrix1 = g.matrixTake();
                RectF rectF3 = g.rectFTake(0.0f, 0.0f, f, f1);
                if(rectF0.height() * f > rectF0.width() * f1) {
                    f3 = rectF0.height() / f1;
                    f2 = a.a(f, f3, rectF0.width(), 0.5f);
                    f4 = 0.0f;
                }
                else {
                    f3 = rectF0.width() / f;
                    f4 = a.a(f1, f3, rectF0.height(), 0.5f);
                }
                matrix1.setScale(f3, f3);
                matrix1.postTranslate(f2, f4);
                matrix1.mapRect(rectF1, rectF3);
                g.rectFGiven(rectF3);
                g.matrixGiven(matrix1);
                rectF1.left += rectF0.left;
                rectF1.right += rectF0.left;
                rectF1.top += rectF0.top;
                rectF1.bottom += rectF0.top;
                return;
            }
            if(ImageView.ScaleType.CENTER_INSIDE.equals(imageView$ScaleType0)) {
                Matrix matrix2 = g.matrixTake();
                RectF rectF4 = g.rectFTake(0.0f, 0.0f, f, f1);
                float f5 = f > rectF0.width() || f1 > rectF0.height() ? Math.min(rectF0.width() / f, rectF0.height() / f1) : 1.0f;
                float f6 = a.a(f, f5, rectF0.width(), 0.5f);
                float f7 = a.a(f1, f5, rectF0.height(), 0.5f);
                matrix2.setScale(f5, f5);
                matrix2.postTranslate(f6, f7);
                matrix2.mapRect(rectF1, rectF4);
                g.rectFGiven(rectF4);
                g.matrixGiven(matrix2);
                rectF1.left += rectF0.left;
                rectF1.right += rectF0.left;
                rectF1.top += rectF0.top;
                rectF1.bottom += rectF0.top;
                return;
            }
            if(ImageView.ScaleType.FIT_CENTER.equals(imageView$ScaleType0)) {
                Matrix matrix3 = g.matrixTake();
                RectF rectF5 = g.rectFTake(0.0f, 0.0f, f, f1);
                RectF rectF6 = g.rectFTake(0.0f, 0.0f, f, f1);
                RectF rectF7 = g.rectFTake(0.0f, 0.0f, rectF0.width(), rectF0.height());
                matrix3.setRectToRect(rectF6, rectF7, Matrix.ScaleToFit.CENTER);
                matrix3.mapRect(rectF1, rectF5);
                g.rectFGiven(rectF7);
                g.rectFGiven(rectF6);
                g.rectFGiven(rectF5);
                g.matrixGiven(matrix3);
                rectF1.left += rectF0.left;
                rectF1.right += rectF0.left;
                rectF1.top += rectF0.top;
                rectF1.bottom += rectF0.top;
                return;
            }
            if(ImageView.ScaleType.FIT_START.equals(imageView$ScaleType0)) {
                Matrix matrix4 = g.matrixTake();
                RectF rectF8 = g.rectFTake(0.0f, 0.0f, f, f1);
                RectF rectF9 = g.rectFTake(0.0f, 0.0f, f, f1);
                RectF rectF10 = g.rectFTake(0.0f, 0.0f, rectF0.width(), rectF0.height());
                matrix4.setRectToRect(rectF9, rectF10, Matrix.ScaleToFit.START);
                matrix4.mapRect(rectF1, rectF8);
                g.rectFGiven(rectF10);
                g.rectFGiven(rectF9);
                g.rectFGiven(rectF8);
                g.matrixGiven(matrix4);
                rectF1.left += rectF0.left;
                rectF1.right += rectF0.left;
                rectF1.top += rectF0.top;
                rectF1.bottom += rectF0.top;
                return;
            }
            if(ImageView.ScaleType.FIT_END.equals(imageView$ScaleType0)) {
                Matrix matrix5 = g.matrixTake();
                RectF rectF11 = g.rectFTake(0.0f, 0.0f, f, f1);
                RectF rectF12 = g.rectFTake(0.0f, 0.0f, f, f1);
                RectF rectF13 = g.rectFTake(0.0f, 0.0f, rectF0.width(), rectF0.height());
                matrix5.setRectToRect(rectF12, rectF13, Matrix.ScaleToFit.END);
                matrix5.mapRect(rectF1, rectF11);
                g.rectFGiven(rectF13);
                g.rectFGiven(rectF12);
                g.rectFGiven(rectF11);
                g.matrixGiven(matrix5);
                rectF1.left += rectF0.left;
                rectF1.right += rectF0.left;
                rectF1.top += rectF0.top;
                rectF1.bottom += rectF0.top;
                return;
            }
            rectF1.set(rectF0);
        }
    }

    public static float[] getCenterPoint(float f, float f1, float f2, float f3) {
        return new float[]{(f + f2) / 2.0f, (f1 + f3) / 2.0f};
    }

    public static float getDistance(float f, float f1, float f2, float f3) {
        return (float)Math.sqrt((f1 - f3) * (f1 - f3) + (f - f2) * (f - f2));
    }

    public static float[] getMatrixScale(Matrix matrix0) {
        if(matrix0 != null) {
            float[] arr_f = new float[9];
            matrix0.getValues(arr_f);
            return new float[]{arr_f[0], arr_f[4]};
        }
        return new float[2];
    }

    public static float[] inverseMatrixPoint(float[] arr_f, Matrix matrix0) {
        if(arr_f != null && matrix0 != null) {
            float[] arr_f1 = new float[2];
            Matrix matrix1 = g.matrixTake();
            matrix0.invert(matrix1);
            matrix1.mapPoints(arr_f1, arr_f);
            g.matrixGiven(matrix1);
            return arr_f1;
        }
        return new float[2];
    }

    public static void matrixGiven(Matrix matrix0) {
        g.a.given(matrix0);
    }

    public static Matrix matrixTake() {
        return (Matrix)g.a.take();
    }

    public static Matrix matrixTake(Matrix matrix0) {
        Matrix matrix1 = (Matrix)g.a.take();
        if(matrix0 != null) {
            matrix1.set(matrix0);
        }
        return matrix1;
    }

    public static void rectFGiven(RectF rectF0) {
        g.b.given(rectF0);
    }

    public static RectF rectFTake() {
        return (RectF)g.b.take();
    }

    public static RectF rectFTake(float f, float f1, float f2, float f3) {
        RectF rectF0 = (RectF)g.b.take();
        rectF0.set(f, f1, f2, f3);
        return rectF0;
    }

    public static RectF rectFTake(RectF rectF0) {
        RectF rectF1 = (RectF)g.b.take();
        if(rectF0 != null) {
            rectF1.set(rectF0);
        }
        return rectF1;
    }
}

