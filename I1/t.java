package I1;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint.Cap;
import android.graphics.Paint.Join;
import android.graphics.Paint.Style;
import android.graphics.Paint;
import android.graphics.Path.FillType;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.Shader;
import androidx.collection.f;
import java.util.ArrayList;
import w0.d;

public final class t {
    public final Path a;
    public final Path b;
    public final Matrix c;
    public Paint d;
    public Paint e;
    public PathMeasure f;
    public final q g;
    public float h;
    public float i;
    public float j;
    public float k;
    public int l;
    public String m;
    public Boolean n;
    public final f o;
    public static final Matrix p;

    static {
        t.p = new Matrix();
    }

    public t() {
        super();
        this.c = new Matrix();
        this.h = 0.0f;
        this.i = 0.0f;
        this.j = 0.0f;
        this.k = 0.0f;
        this.l = 0xFF;
        this.m = null;
        this.n = null;
        this.o = new f();
        this.g = new q();
        this.a = new Path();
        this.b = new Path();
    }

    public t(t t0) {
        super();
        this.c = new Matrix();
        this.h = 0.0f;
        this.i = 0.0f;
        this.j = 0.0f;
        this.k = 0.0f;
        this.l = 0xFF;
        this.m = null;
        this.n = null;
        f f0 = new f();
        this.o = f0;
        this.g = new q(t0.g, f0);
        this.a = new Path(t0.a);
        this.b = new Path(t0.b);
        this.h = t0.h;
        this.i = t0.i;
        this.j = t0.j;
        this.k = t0.k;
        this.l = t0.l;
        this.m = t0.m;
        String s = t0.m;
        if(s != null) {
            f0.put(s, this);
        }
        this.n = t0.n;
    }

    public final void a(q q0, Matrix matrix0, Canvas canvas0, int v, int v1, ColorFilter colorFilter0) {
        q0.a.set(matrix0);
        Matrix matrix1 = q0.a;
        matrix1.preConcat(q0.j);
        canvas0.save();
        for(int v2 = 0; true; ++v2) {
            ArrayList arrayList0 = q0.b;
            if(v2 >= arrayList0.size()) {
                break;
            }
            r r0 = (r)arrayList0.get(v2);
            if(r0 instanceof q) {
                this.a(((q)r0), matrix1, canvas0, v, v1, colorFilter0);
            }
            else if(r0 instanceof s) {
                float f = ((float)v) / this.j;
                float f1 = ((float)v1) / this.k;
                Matrix matrix2 = this.c;
                matrix2.set(matrix1);
                matrix2.postScale(f, f1);
                float[] arr_f = {0.0f, 1.0f, 1.0f, 0.0f};
                matrix1.mapVectors(arr_f);
                float f2 = Math.min(f, f1);
                float f3 = Math.max(((float)Math.hypot(arr_f[0], arr_f[1])), ((float)Math.hypot(arr_f[2], arr_f[3])));
                float f4 = f3 > 0.0f ? Math.abs(arr_f[0] * arr_f[3] - arr_f[1] * arr_f[2]) / f3 : 0.0f;
                if(f4 != 0.0f) {
                    Path path0 = this.a;
                    ((s)r0).toPath(path0);
                    Path path1 = this.b;
                    path1.reset();
                    if(((s)r0).isClipPath()) {
                        path1.setFillType((((s)r0).c == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD));
                        path1.addPath(path0, matrix2);
                        canvas0.clipPath(path1);
                    }
                    else {
                        float f5 = ((p)(((s)r0))).i;
                        if(f5 != 0.0f || ((p)(((s)r0))).j != 1.0f) {
                            float f6 = ((p)(((s)r0))).k;
                            float f7 = (((p)(((s)r0))).j + f6) % 1.0f;
                            if(this.f == null) {
                                this.f = new PathMeasure();
                            }
                            this.f.setPath(path0, false);
                            float f8 = this.f.getLength();
                            float f9 = (f5 + f6) % 1.0f * f8;
                            float f10 = f7 * f8;
                            path0.reset();
                            if(f9 > f10) {
                                this.f.getSegment(f9, f8, path0, true);
                                this.f.getSegment(0.0f, f10, path0, true);
                            }
                            else {
                                this.f.getSegment(f9, f10, path0, true);
                            }
                            path0.rLineTo(0.0f, 0.0f);
                        }
                        path1.addPath(path0, matrix2);
                        if(((p)(((s)r0))).f.willDraw()) {
                            d d0 = ((p)(((s)r0))).f;
                            if(this.e == null) {
                                Paint paint0 = new Paint(1);
                                this.e = paint0;
                                paint0.setStyle(Paint.Style.FILL);
                            }
                            Paint paint1 = this.e;
                            if(d0.isGradient()) {
                                Shader shader0 = d0.getShader();
                                shader0.setLocalMatrix(matrix2);
                                paint1.setShader(shader0);
                                paint1.setAlpha(Math.round(((p)(((s)r0))).h * 255.0f));
                            }
                            else {
                                paint1.setShader(null);
                                paint1.setAlpha(0xFF);
                                int v3 = d0.getColor();
                                float f11 = ((p)(((s)r0))).h;
                                paint1.setColor(v3 & 0xFFFFFF | ((int)(((float)Color.alpha(v3)) * f11)) << 24);
                            }
                            paint1.setColorFilter(colorFilter0);
                            path1.setFillType((((p)(((s)r0))).c == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD));
                            canvas0.drawPath(path1, paint1);
                        }
                        if(((p)(((s)r0))).d.willDraw()) {
                            d d1 = ((p)(((s)r0))).d;
                            if(this.d == null) {
                                Paint paint2 = new Paint(1);
                                this.d = paint2;
                                paint2.setStyle(Paint.Style.STROKE);
                            }
                            Paint paint3 = this.d;
                            Paint.Join paint$Join0 = ((p)(((s)r0))).m;
                            if(paint$Join0 != null) {
                                paint3.setStrokeJoin(paint$Join0);
                            }
                            Paint.Cap paint$Cap0 = ((p)(((s)r0))).l;
                            if(paint$Cap0 != null) {
                                paint3.setStrokeCap(paint$Cap0);
                            }
                            paint3.setStrokeMiter(((p)(((s)r0))).n);
                            if(d1.isGradient()) {
                                Shader shader1 = d1.getShader();
                                shader1.setLocalMatrix(matrix2);
                                paint3.setShader(shader1);
                                paint3.setAlpha(Math.round(((p)(((s)r0))).g * 255.0f));
                            }
                            else {
                                paint3.setShader(null);
                                paint3.setAlpha(0xFF);
                                int v4 = d1.getColor();
                                float f12 = ((p)(((s)r0))).g;
                                paint3.setColor(v4 & 0xFFFFFF | ((int)(((float)Color.alpha(v4)) * f12)) << 24);
                            }
                            paint3.setColorFilter(colorFilter0);
                            paint3.setStrokeWidth(((p)(((s)r0))).e * (f4 * f2));
                            canvas0.drawPath(path1, paint3);
                        }
                    }
                }
            }
        }
        canvas0.restore();
    }

    public void draw(Canvas canvas0, int v, int v1, ColorFilter colorFilter0) {
        this.a(this.g, t.p, canvas0, v, v1, colorFilter0);
    }

    public float getAlpha() {
        return ((float)this.getRootAlpha()) / 255.0f;
    }

    public int getRootAlpha() {
        return this.l;
    }

    public boolean isStateful() {
        if(this.n == null) {
            this.n = Boolean.valueOf(this.g.isStateful());
        }
        return this.n.booleanValue();
    }

    public boolean onStateChanged(int[] arr_v) {
        return this.g.onStateChanged(arr_v);
    }

    public void setAlpha(float f) {
        this.setRootAlpha(((int)(f * 255.0f)));
    }

    public void setRootAlpha(int v) {
        this.l = v;
    }
}

