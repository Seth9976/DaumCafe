package net.daum.android.cafe.activity.image.adapter.viewholder;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix.ScaleToFit;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View.OnClickListener;
import android.view.View.OnLongClickListener;
import android.widget.ImageView.ScaleType;
import android.widget.ImageView;
import da.b;
import ea.d;
import ea.e;
import ea.f;
import ea.g;
import ea.j;
import ea.l;
import java.util.ArrayList;
import java.util.Iterator;

public class PinchImageView extends ImageView {
    public static final float FLING_DAMPING_FACTOR = 0.9f;
    public static final int PINCH_MODE_FREE = 0;
    public static final int PINCH_MODE_SCALE = 2;
    public static final int PINCH_MODE_SCROLL = 1;
    public static final int SCALE_ANIMATOR_DURATION = 200;
    public float b;
    public float c;
    public View.OnClickListener d;
    public View.OnLongClickListener e;
    public b f;
    public final Matrix g;
    public RectF h;
    public int i;
    public int j;
    public int k;
    public ArrayList l;
    public ArrayList m;
    public int n;
    public f o;
    public final PointF p;
    public final PointF q;
    public float r;
    public l s;
    public e t;
    public final GestureDetector u;

    public PinchImageView(Context context0) {
        super(context0);
        this.b = 4.0f;
        this.c = 1.0f;
        this.g = new Matrix();
        this.i = 0;
        this.j = 0;
        this.k = 0;
        this.p = new PointF();
        this.q = new PointF();
        this.r = 0.0f;
        this.u = new GestureDetector(this.getContext(), new d(this));
        super.setScaleType(ImageView.ScaleType.MATRIX);
        this.j = this.getWidth();
        this.k = this.getHeight();
    }

    public PinchImageView(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
        this.b = 4.0f;
        this.c = 1.0f;
        this.g = new Matrix();
        this.i = 0;
        this.j = 0;
        this.k = 0;
        this.p = new PointF();
        this.q = new PointF();
        this.r = 0.0f;
        this.u = new GestureDetector(this.getContext(), new d(this));
        super.setScaleType(ImageView.ScaleType.MATRIX);
        this.j = this.getWidth();
        this.k = this.getHeight();
    }

    public PinchImageView(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
        this.b = 4.0f;
        this.c = 1.0f;
        this.g = new Matrix();
        this.i = 0;
        this.j = 0;
        this.k = 0;
        this.p = new PointF();
        this.q = new PointF();
        this.r = 0.0f;
        this.u = new GestureDetector(this.getContext(), new d(this));
        super.setScaleType(ImageView.ScaleType.MATRIX);
        this.j = this.getWidth();
        this.k = this.getHeight();
    }

    public static void a(PinchImageView pinchImageView0, float f, float f1) {
        float f11;
        float f7;
        if(pinchImageView0.d()) {
            Matrix matrix0 = g.matrixTake();
            pinchImageView0.getInnerMatrix(matrix0);
            boolean z = false;
            float f2 = g.getMatrixScale(matrix0)[0];
            Matrix matrix1 = pinchImageView0.g;
            float f3 = g.getMatrixScale(matrix1)[0] * f2;
            float f4 = (float)pinchImageView0.getWidth();
            float f5 = (float)pinchImageView0.getHeight();
            float f6 = pinchImageView0.e() ? pinchImageView0.getMaxScale() : pinchImageView0.getMaxDoubleTapZoomScale();
            if(!pinchImageView0.e()) {
                if(f3 <= f2) {
                    pinchImageView0.setViewPagerTouchEnabled(false);
                    f7 = pinchImageView0.getMaxDoubleTapZoomScale();
                }
                else {
                    pinchImageView0.setViewPagerTouchEnabled(true);
                    f7 = f2;
                }
            }
            else if(f3 < pinchImageView0.getMaxScale()) {
                f7 = pinchImageView0.getMaxScale();
            }
            else {
                f7 = pinchImageView0.c;
            }
            if(f7 > f6) {
                f7 = f6;
            }
            if(pinchImageView0.e()) {
                if(f7 >= f6) {
                    z = true;
                }
                f2 = f7;
            }
            else {
                if(f7 < f2) {
                    f7 = f2;
                }
                if(f3 < f6) {
                    f2 = f7;
                    z = true;
                }
            }
            Matrix matrix2 = g.matrixTake(matrix1);
            matrix2.postScale(f2 / f3, f2 / f3, f, f1);
            matrix2.postTranslate(f4 / 2.0f - f, f5 / 2.0f - f1);
            Matrix matrix3 = g.matrixTake(matrix0);
            matrix3.postConcat(matrix2);
            float f8 = 0.0f;
            RectF rectF0 = g.rectFTake(0.0f, 0.0f, pinchImageView0.getDrawable().getIntrinsicWidth(), pinchImageView0.getDrawable().getIntrinsicHeight());
            matrix3.mapRect(rectF0);
            float f9 = rectF0.right;
            float f10 = rectF0.left;
            if(f9 - f10 < f4) {
                f11 = f4 / 2.0f - (f9 + f10) / 2.0f;
            }
            else if(f10 > 0.0f) {
                f11 = -f10;
            }
            else {
                f11 = f9 < f4 ? f4 - f9 : 0.0f;
            }
            float f12 = rectF0.bottom;
            float f13 = rectF0.top;
            if(f12 - f13 < f5) {
                f8 = f5 / 2.0f - (f12 + f13) / 2.0f;
            }
            else if(f13 > 0.0f) {
                f8 = -f13;
            }
            else if(f12 < f5) {
                f8 = f5 - f12;
            }
            matrix2.postTranslate(f11, f8);
            pinchImageView0.b();
            l l0 = new l(pinchImageView0, matrix1, matrix2);
            pinchImageView0.s = l0;
            l0.start();
            g.rectFGiven(rectF0);
            g.matrixGiven(matrix3);
            g.matrixGiven(matrix2);
            g.matrixGiven(matrix0);
            b b0 = pinchImageView0.f;
            if(b0 != null) {
                b0.onDoubleTap(z);
            }
        }
    }

    public void addOuterMatrixChangedListener(j j0) {
        if(j0 == null) {
            return;
        }
        if(this.n == 0) {
            if(this.l == null) {
                this.l = new ArrayList();
            }
            this.l.add(j0);
            return;
        }
        if(this.m == null) {
            this.m = this.l == null ? new ArrayList() : new ArrayList(this.l);
        }
        this.m.add(j0);
    }

    public final void b() {
        l l0 = this.s;
        if(l0 != null) {
            l0.cancel();
            this.s = null;
        }
        e e0 = this.t;
        if(e0 != null) {
            e0.cancel();
            this.t = null;
        }
    }

    public final void c() {
        ArrayList arrayList0 = this.l;
        if(arrayList0 == null) {
            return;
        }
        ++this.n;
        Iterator iterator0 = arrayList0.iterator();
        if(!iterator0.hasNext()) {
            int v = this.n - 1;
            this.n = v;
            if(v == 0) {
                ArrayList arrayList1 = this.m;
                if(arrayList1 != null) {
                    this.l = arrayList1;
                    this.m = null;
                }
            }
            return;
        }
        Object object0 = iterator0.next();
        object0.getClass();
        throw new ClassCastException();
    }

    @Override  // android.view.View
    public boolean canScrollHorizontally(int v) {
        if(this.i == 2) {
            return true;
        }
        RectF rectF0 = this.getImageBound(null);
        if(rectF0 == null) {
            return false;
        }
        if(rectF0.isEmpty()) {
            return false;
        }
        return v <= 0 ? rectF0.left < 0.0f : rectF0.right > ((float)this.getWidth());
    }

    @Override  // android.view.View
    public boolean canScrollVertically(int v) {
        if(this.i == 2) {
            return true;
        }
        RectF rectF0 = this.getImageBound(null);
        if(rectF0 == null) {
            return false;
        }
        if(rectF0.isEmpty()) {
            return false;
        }
        return v <= 0 ? rectF0.top < 0.0f : rectF0.bottom > ((float)this.getHeight());
    }

    public final boolean d() {
        return this.getDrawable() != null && this.getDrawable().getIntrinsicWidth() > 0 && this.getDrawable().getIntrinsicHeight() > 0 && this.getWidth() > 0 && this.getHeight() > 0;
    }

    public final boolean e() {
        return ((double)(((float)this.getDrawable().getIntrinsicWidth()) / ((float)this.getWidth()))) < 0.2 && ((double)(((float)this.getDrawable().getIntrinsicHeight()) / ((float)this.getHeight()))) < 0.2;
    }

    public final void f(float f, float f1, float f2, float f3) {
        this.r = g.getMatrixScale(this.g)[0] / g.getDistance(f, f1, f2, f3);
        float[] arr_f = g.inverseMatrixPoint(g.getCenterPoint(f, f1, f2, f3), this.g);
        this.q.set(arr_f[0], arr_f[1]);
    }

    public final void g() {
        float f11;
        float f8;
        if(!this.d()) {
            return;
        }
        Matrix matrix0 = g.matrixTake();
        this.getCurrentImageMatrix(matrix0);
        int v = 0;
        float f = g.getMatrixScale(matrix0)[0];
        Matrix matrix1 = this.g;
        float f1 = g.getMatrixScale(matrix1)[0];
        float f2 = (float)this.getWidth();
        float f3 = (float)this.getHeight();
        float f4 = this.getMaxScale();
        float f5 = Float.compare(f, f4) <= 0 ? 1.0f : f4 / f;
        if(f1 * f5 < 1.0f && !this.e()) {
            f5 = 1.0f / f1;
        }
        int v1 = 1;
        if(Float.compare(f5, 1.0f) != 0) {
            v = 1;
        }
        Matrix matrix2 = g.matrixTake(matrix0);
        PointF pointF0 = this.p;
        matrix2.postScale(f5, f5, pointF0.x, pointF0.y);
        RectF rectF0 = g.rectFTake(0.0f, 0.0f, this.getDrawable().getIntrinsicWidth(), this.getDrawable().getIntrinsicHeight());
        matrix2.mapRect(rectF0);
        float f6 = rectF0.right;
        float f7 = rectF0.left;
        if(Float.compare(f6 - f7, f2) < 0) {
            f8 = f2 / 2.0f - (f6 + f7) / 2.0f;
        }
        else if(f7 > 0.0f) {
            f8 = -f7;
        }
        else {
            f8 = f6 < f2 ? f2 - f6 : 0.0f;
        }
        float f9 = rectF0.bottom;
        float f10 = rectF0.top;
        if(f9 - f10 < f3) {
            f11 = f3 / 2.0f - (f9 + f10) / 2.0f;
        }
        else if(f10 > 0.0f) {
            f11 = -f10;
        }
        else {
            f11 = f9 < f3 ? f3 - f9 : 0.0f;
        }
        if(f8 == 0.0f && f11 == 0.0f) {
            v1 = v;
        }
        if(v1 != 0) {
            Matrix matrix3 = g.matrixTake(matrix1);
            matrix3.postScale(f5, f5, pointF0.x, pointF0.y);
            matrix3.postTranslate(f8, f11);
            this.b();
            l l0 = new l(this, matrix1, matrix3);
            this.s = l0;
            l0.start();
            g.matrixGiven(matrix3);
        }
        g.rectFGiven(rectF0);
        g.matrixGiven(matrix2);
        g.matrixGiven(matrix0);
    }

    public Matrix getCurrentImageMatrix(Matrix matrix0) {
        Matrix matrix1 = this.getInnerMatrix(matrix0);
        matrix1.postConcat(this.g);
        return matrix1;
    }

    private float getCurrentScale() {
        Matrix matrix0 = g.matrixTake();
        this.getInnerMatrix(matrix0);
        return g.getMatrixScale(matrix0)[0] * g.getMatrixScale(this.g)[0];
    }

    public RectF getImageBound(RectF rectF0) {
        if(rectF0 == null) {
            rectF0 = new RectF();
        }
        else {
            rectF0.setEmpty();
        }
        if(!this.d()) {
            return rectF0;
        }
        Matrix matrix0 = g.matrixTake();
        this.getCurrentImageMatrix(matrix0);
        rectF0.set(0.0f, 0.0f, ((float)this.getDrawable().getIntrinsicWidth()), ((float)this.getDrawable().getIntrinsicHeight()));
        matrix0.mapRect(rectF0);
        g.matrixGiven(matrix0);
        return rectF0;
    }

    public Matrix getInnerMatrix(Matrix matrix0) {
        if(matrix0 == null) {
            matrix0 = new Matrix();
        }
        else {
            matrix0.reset();
        }
        if(this.d()) {
            RectF rectF0 = g.rectFTake(0.0f, 0.0f, this.getDrawable().getIntrinsicWidth(), this.getDrawable().getIntrinsicHeight());
            RectF rectF1 = g.rectFTake(0.0f, 0.0f, this.getWidth(), this.getHeight());
            matrix0.setRectToRect(rectF0, rectF1, Matrix.ScaleToFit.CENTER);
            g.rectFGiven(rectF1);
            g.rectFGiven(rectF0);
        }
        return matrix0;
    }

    private float getInnerScale() {
        Matrix matrix0 = g.matrixTake();
        this.getInnerMatrix(matrix0);
        return g.getMatrixScale(matrix0)[0];
    }

    public RectF getMask() {
        return this.h == null ? null : new RectF(this.h);
    }

    public float getMaxDoubleTapZoomScale() {
        return Math.min(this.getMaxScale(), Math.max(((float)this.getWidth()) / ((float)this.getDrawable().getIntrinsicWidth()), ((float)this.getHeight()) / ((float)this.getDrawable().getIntrinsicHeight())));
    }

    public float getMaxScale() {
        return this.b;
    }

    public Matrix getOuterMatrix(Matrix matrix0) {
        Matrix matrix1 = this.g;
        if(matrix0 == null) {
            return new Matrix(matrix1);
        }
        matrix0.set(matrix1);
        return matrix0;
    }

    public int getPinchMode() {
        return this.i;
    }

    public int getStatusBarHeight() {
        int v = this.getResources().getIdentifier("status_bar_height", "dimen", "android");
        return v <= 0 ? 0 : this.getResources().getDimensionPixelSize(v);
    }

    public final boolean h(float f, float f1) {
        if(!this.d()) {
            return false;
        }
        RectF rectF0 = g.rectFTake();
        this.getImageBound(rectF0);
        float f2 = (float)this.getWidth();
        float f3 = (float)this.getHeight();
        float f4 = rectF0.right;
        float f5 = rectF0.left;
        if(Float.compare(f4 - f5, f2) < 0) {
            f = 0.0f;
        }
        else if(f5 + f > 0.0f) {
            f = f5 < 0.0f ? -f5 : 0.0f;
            this.setViewPagerTouchEnabled(true);
        }
        else if(f4 + f < f2) {
            f = f4 > f2 ? f2 - f4 : 0.0f;
            this.setViewPagerTouchEnabled(true);
        }
        float f6 = rectF0.bottom;
        float f7 = rectF0.top;
        if(f6 - f7 < f3) {
            f1 = 0.0f;
        }
        else if(f7 + f1 <= 0.0f) {
            if(f6 + f1 < f3) {
                f1 = f6 > f3 ? f3 - f6 : 0.0f;
            }
        }
        else if(f7 < 0.0f) {
            f1 = -f7;
        }
        else {
            f1 = 0.0f;
        }
        g.rectFGiven(rectF0);
        this.g.postTranslate(f, f1);
        this.c();
        this.invalidate();
        return f != 0.0f || f1 != 0.0f;
    }

    @Override  // android.widget.ImageView
    public final void onDraw(Canvas canvas0) {
        if(this.d()) {
            if(this.j != this.getWidth() || this.k != this.getHeight()) {
                this.j = this.getWidth();
                this.k = this.getHeight();
                this.setFitToCenterImage();
            }
            Matrix matrix0 = g.matrixTake();
            this.setImageMatrix(this.getCurrentImageMatrix(matrix0));
            if(this.d()) {
                float f = Math.min(this.getWidth() / this.getDrawable().getIntrinsicWidth(), this.getHeight() / this.getDrawable().getIntrinsicHeight());
                this.c = f;
                if(Double.compare(f, 4.0) > 0) {
                    this.c = ((double)f) > 10.0 ? 4.0f : 1.0f;
                }
                if(((double)this.c) == 0.0) {
                    this.c = 1.0f;
                }
                this.b = 8.0f;
                if(this.e()) {
                    this.c = 4.0f;
                }
                float f1 = this.c;
                if(this.b <= f1) {
                    this.b = f1 * 2.0f;
                }
            }
            g.matrixGiven(matrix0);
        }
        if(this.h != null) {
            canvas0.save();
            canvas0.clipRect(this.h);
            super.onDraw(canvas0);
            canvas0.restore();
            return;
        }
        super.onDraw(canvas0);
    }

    @Override  // android.view.View
    public final void onSizeChanged(int v, int v1, int v2, int v3) {
        super.onSizeChanged(v, v1, v2, v3);
        if(this.d()) {
            this.g();
        }
    }

    @Override  // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent0) {
        super.onTouchEvent(motionEvent0);
        int v = motionEvent0.getAction();
        switch(v & 0xFF) {
            case 1: 
            case 3: {
                if(this.i == 2) {
                    this.g();
                }
                this.i = 0;
                break;
            }
            case 6: {
                if(this.i == 2 && motionEvent0.getPointerCount() > 2) {
                    switch(motionEvent0.getAction() >> 8) {
                        case 0: {
                            this.f(motionEvent0.getX(1), motionEvent0.getY(1), motionEvent0.getX(2), motionEvent0.getY(2));
                            break;
                        }
                        case 1: {
                            this.f(motionEvent0.getX(0), motionEvent0.getY(0), motionEvent0.getX(2), motionEvent0.getY(2));
                        }
                    }
                }
                break;
            }
            default: {
                PointF pointF0 = this.p;
                if((v & 0xFF) != 0) {
                    switch(v & 0xFF) {
                        case 2: {
                            if(this.s == null || !this.s.isRunning()) {
                                int v1 = this.i;
                                if(v1 == 1) {
                                    this.h(motionEvent0.getX() - pointF0.x, motionEvent0.getY() - pointF0.y);
                                    pointF0.set(motionEvent0.getX(), motionEvent0.getY());
                                }
                                else if(v1 == 2 && motionEvent0.getPointerCount() > 1) {
                                    float f = g.getDistance(motionEvent0.getX(0), motionEvent0.getY(0), motionEvent0.getX(1), motionEvent0.getY(1));
                                    float[] arr_f = g.getCenterPoint(motionEvent0.getX(0), motionEvent0.getY(0), motionEvent0.getX(1), motionEvent0.getY(1));
                                    pointF0.set(arr_f[0], arr_f[1]);
                                    PointF pointF1 = this.q;
                                    float f1 = this.r;
                                    if(this.d()) {
                                        Matrix matrix0 = g.matrixTake();
                                        matrix0.postScale(f1 * f, f1 * f, pointF1.x, pointF1.y);
                                        matrix0.postTranslate(pointF0.x - pointF1.x, pointF0.y - pointF1.y);
                                        this.g.set(matrix0);
                                        g.matrixGiven(matrix0);
                                        this.c();
                                        this.invalidate();
                                    }
                                }
                            }
                            break;
                        }
                        case 5: {
                            this.b();
                            this.i = 2;
                            this.setViewPagerTouchEnabled(false);
                            this.f(motionEvent0.getX(0), motionEvent0.getY(0), motionEvent0.getX(1), motionEvent0.getY(1));
                        }
                    }
                }
                else if(this.s == null || !this.s.isRunning()) {
                    this.b();
                    this.i = 1;
                    pointF0.set(motionEvent0.getX(), motionEvent0.getY());
                    this.setViewPagerTouchEnabled(false);
                }
            }
        }
        this.u.onTouchEvent(motionEvent0);
        return true;
    }

    public void outerMatrixTo(Matrix matrix0, long v) {
        if(matrix0 == null) {
            return;
        }
        this.i = 0;
        this.b();
        if(v <= 0L) {
            this.g.set(matrix0);
            this.c();
            this.invalidate();
            return;
        }
        l l0 = new l(this, this.g, matrix0, v);
        this.s = l0;
        l0.start();
    }

    public void removeOuterMatrixChangedListener(j j0) {
        if(j0 == null) {
            return;
        }
        if(this.n == 0) {
            ArrayList arrayList0 = this.l;
            if(arrayList0 != null) {
                arrayList0.remove(j0);
            }
        }
        else {
            if(this.m == null && this.l != null) {
                this.m = new ArrayList(this.l);
            }
            ArrayList arrayList1 = this.m;
            if(arrayList1 != null) {
                arrayList1.remove(j0);
            }
        }
    }

    public void reset() {
        this.g.reset();
        this.c();
        this.h = null;
        this.i = 0;
        this.p.set(0.0f, 0.0f);
        this.q.set(0.0f, 0.0f);
        this.r = 0.0f;
        f f0 = this.o;
        if(f0 != null) {
            f0.cancel();
            this.o = null;
        }
        this.b();
        this.invalidate();
    }

    public void setFitToCenterImage() {
        float f7;
        if(!this.d()) {
            return;
        }
        Matrix matrix0 = g.matrixTake();
        this.getInnerMatrix(matrix0);
        float f = g.getMatrixScale(matrix0)[0];
        Matrix matrix1 = this.g;
        float f1 = g.getMatrixScale(matrix1)[0] * f;
        float f2 = (float)this.getWidth();
        float f3 = (float)this.getHeight();
        Matrix matrix2 = g.matrixTake(matrix1);
        matrix2.postScale(f / f1, f / f1, 16842924.0f, 16842924.0f);
        matrix2.postTranslate(f2 / 2.0f - 16842924.0f, f3 / 2.0f - 16842924.0f);
        Matrix matrix3 = g.matrixTake(matrix0);
        matrix3.postConcat(matrix2);
        float f4 = 0.0f;
        RectF rectF0 = g.rectFTake(0.0f, 0.0f, this.getDrawable().getIntrinsicWidth(), this.getDrawable().getIntrinsicHeight());
        matrix3.mapRect(rectF0);
        float f5 = rectF0.right;
        float f6 = rectF0.left;
        if(f5 - f6 < f2) {
            f7 = f2 / 2.0f - (f5 + f6) / 2.0f;
        }
        else if(f6 > 0.0f) {
            f7 = -f6;
        }
        else {
            f7 = f5 < f2 ? f2 - f5 : 0.0f;
        }
        float f8 = rectF0.bottom;
        float f9 = rectF0.top;
        if(f8 - f9 < f3) {
            f4 = f3 / 2.0f - (f8 + f9) / 2.0f;
        }
        else if(f9 > 0.0f) {
            f4 = -f9;
        }
        else if(f8 < f3) {
            f4 = f3 - f8;
        }
        matrix2.postTranslate(f7, f4);
        this.b();
        l l0 = new l(this, matrix1, matrix2);
        this.s = l0;
        l0.start();
        g.rectFGiven(rectF0);
        g.matrixGiven(matrix3);
        g.matrixGiven(matrix2);
        g.matrixGiven(matrix0);
    }

    @Override  // android.view.View
    public void setOnClickListener(View.OnClickListener view$OnClickListener0) {
        this.d = view$OnClickListener0;
    }

    @Override  // android.view.View
    public void setOnLongClickListener(View.OnLongClickListener view$OnLongClickListener0) {
        this.e = view$OnLongClickListener0;
    }

    public void setPhotoViewPagerListener(b b0) {
        this.f = b0;
    }

    @Override  // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType imageView$ScaleType0) {
    }

    private void setViewPagerTouchEnabled(boolean z) {
        if(this.f == null) {
            return;
        }
        if(((float)this.getDrawable().getIntrinsicWidth()) * this.getCurrentScale() < ((float)this.getWidth())) {
            this.f.onDragEnd();
            return;
        }
        if(z) {
            this.f.onDragEnd();
            return;
        }
        this.f.onDragStart();
    }

    public void zoomMaskTo(RectF rectF0, long v) {
        if(rectF0 == null) {
            return;
        }
        f f0 = this.o;
        if(f0 != null) {
            f0.cancel();
            this.o = null;
        }
        if(v > 0L && this.h != null) {
            f f1 = new f(this, this.h, rectF0, v);
            this.o = f1;
            f1.start();
            return;
        }
        if(this.h == null) {
            this.h = new RectF();
        }
        this.h.set(rectF0);
        this.invalidate();
    }
}

