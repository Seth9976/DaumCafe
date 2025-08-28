package q2;

import android.annotation.SuppressLint;
import android.graphics.PointF;

public final class a {
    public final PointF a;
    public final PointF b;
    public final PointF c;

    public a() {
        super();
        this.a = new PointF();
        this.b = new PointF();
        this.c = new PointF();
    }

    public a(PointF pointF0, PointF pointF1, PointF pointF2) {
        super();
        this.a = pointF0;
        this.b = pointF1;
        this.c = pointF2;
    }

    public PointF getControlPoint1() {
        return this.a;
    }

    public PointF getControlPoint2() {
        return this.b;
    }

    public PointF getVertex() {
        return this.c;
    }

    public void setControlPoint1(float f, float f1) {
        this.a.set(f, f1);
    }

    public void setControlPoint2(float f, float f1) {
        this.b.set(f, f1);
    }

    public void setFrom(a a0) {
        this.setVertex(a0.c.x, a0.c.y);
        this.setControlPoint1(a0.a.x, a0.a.y);
        this.setControlPoint2(a0.b.x, a0.b.y);
    }

    public void setVertex(float f, float f1) {
        this.c.set(f, f1);
    }

    @Override
    @SuppressLint({"DefaultLocale"})
    public String toString() {
        return String.format("v=%.2f,%.2f cp1=%.2f,%.2f cp2=%.2f,%.2f", this.c.x, this.c.y, this.a.x, this.a.y, this.b.x, this.b.y);
    }
}

