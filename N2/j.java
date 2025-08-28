package n2;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader.TileMode;
import androidx.collection.G;
import com.airbnb.lottie.C;
import com.airbnb.lottie.I;
import com.airbnb.lottie.model.content.GradientType;
import o2.f;
import o2.x;
import s2.d;
import t2.c;

public final class j extends b {
    public final f A;
    public x B;
    public final String r;
    public final boolean s;
    public final G t;
    public final G u;
    public final RectF v;
    public final GradientType w;
    public final int x;
    public final f y;
    public final f z;

    public j(C c0, c c1, s2.f f0) {
        super(c0, c1, f0.getCapType().toPaintCap(), f0.getJoinType().toPaintJoin(), f0.getMiterLimit(), f0.getOpacity(), f0.getWidth(), f0.getLineDashPattern(), f0.getDashOffset());
        this.t = new G();
        this.u = new G();
        this.v = new RectF();
        this.r = f0.getName();
        this.w = f0.getGradientType();
        this.s = f0.isHidden();
        this.x = (int)(c0.getComposition().getDuration() / 32.0f);
        f f1 = f0.getGradientColor().createAnimation();
        this.y = f1;
        f1.addUpdateListener(this);
        c1.addAnimation(f1);
        f f2 = f0.getStartPoint().createAnimation();
        this.z = f2;
        f2.addUpdateListener(this);
        c1.addAnimation(f2);
        f f3 = f0.getEndPoint().createAnimation();
        this.A = f3;
        f3.addUpdateListener(this);
        c1.addAnimation(f3);
    }

    public final int[] a(int[] arr_v) {
        x x0 = this.B;
        if(x0 != null) {
            Integer[] arr_integer = (Integer[])x0.getValue();
            int v = 0;
            if(arr_v.length == arr_integer.length) {
                while(v < arr_v.length) {
                    arr_v[v] = (int)arr_integer[v];
                    ++v;
                }
                return arr_v;
            }
            arr_v = new int[arr_integer.length];
            while(v < arr_integer.length) {
                arr_v[v] = (int)arr_integer[v];
                ++v;
            }
        }
        return arr_v;
    }

    @Override  // n2.b
    public void addValueCallback(Object object0, x2.c c0) {
        super.addValueCallback(object0, c0);
        if(object0 == I.GRADIENT_COLOR) {
            x x0 = this.B;
            c c1 = this.f;
            if(x0 != null) {
                c1.removeAnimation(x0);
            }
            if(c0 == null) {
                this.B = null;
                return;
            }
            x x1 = new x(c0);
            this.B = x1;
            x1.addUpdateListener(this);
            c1.addAnimation(this.B);
        }
    }

    public final int b() {
        int v = Math.round(this.z.getProgress() * ((float)this.x));
        int v1 = Math.round(this.A.getProgress() * ((float)this.x));
        int v2 = Math.round(this.y.getProgress() * ((float)this.x));
        int v3 = v == 0 ? 17 : 0x20F * v;
        if(v1 != 0) {
            v3 = v3 * 0x1F * v1;
        }
        return v2 == 0 ? v3 : v3 * 0x1F * v2;
    }

    @Override  // n2.b
    public void draw(Canvas canvas0, Matrix matrix0, int v) {
        LinearGradient linearGradient0;
        if(this.s) {
            return;
        }
        this.getBounds(this.v, matrix0, false);
        f f0 = this.y;
        f f1 = this.A;
        f f2 = this.z;
        if(this.w == GradientType.LINEAR) {
            long v1 = (long)this.b();
            G g0 = this.t;
            linearGradient0 = (LinearGradient)g0.get(v1);
            if(linearGradient0 == null) {
                PointF pointF0 = (PointF)f2.getValue();
                PointF pointF1 = (PointF)f1.getValue();
                d d0 = (d)f0.getValue();
                int[] arr_v = this.a(d0.getColors());
                linearGradient0 = new LinearGradient(pointF0.x, pointF0.y, pointF1.x, pointF1.y, arr_v, d0.getPositions(), Shader.TileMode.CLAMP);
                g0.put(v1, linearGradient0);
            }
        }
        else {
            long v2 = (long)this.b();
            G g1 = this.u;
            linearGradient0 = (RadialGradient)g1.get(v2);
            if(linearGradient0 == null) {
                PointF pointF2 = (PointF)f2.getValue();
                PointF pointF3 = (PointF)f1.getValue();
                d d1 = (d)f0.getValue();
                int[] arr_v1 = this.a(d1.getColors());
                RadialGradient radialGradient0 = new RadialGradient(pointF2.x, pointF2.y, ((float)Math.hypot(pointF3.x - pointF2.x, pointF3.y - pointF2.y)), arr_v1, d1.getPositions(), Shader.TileMode.CLAMP);
                g1.put(v2, radialGradient0);
                linearGradient0 = radialGradient0;
            }
        }
        linearGradient0.setLocalMatrix(matrix0);
        this.i.setShader(linearGradient0);
        super.draw(canvas0, matrix0, v);
    }

    @Override  // n2.b
    public String getName() {
        return this.r;
    }
}

