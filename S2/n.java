package s2;

import B.e;
import android.graphics.PointF;
import java.util.ArrayList;
import java.util.List;
import q2.a;
import w2.d;
import w2.i;

public final class n {
    public final ArrayList a;
    public PointF b;
    public boolean c;

    public n() {
        super();
        this.a = new ArrayList();
    }

    public n(PointF pointF0, boolean z, List list0) {
        super();
        this.b = pointF0;
        this.c = z;
        this.a = new ArrayList(list0);
    }

    public List getCurves() {
        return this.a;
    }

    public PointF getInitialPoint() {
        return this.b;
    }

    public void interpolateBetween(n n0, n n1, float f) {
        if(this.b == null) {
            this.b = new PointF();
        }
        this.c = n0.isClosed() || n1.isClosed();
        if(n0.getCurves().size() != n1.getCurves().size()) {
            d.warning(("Curves must have the same number of control points. Shape 1: " + n0.getCurves().size() + "\tShape 2: " + n1.getCurves().size()));
        }
        int v = Math.min(n0.getCurves().size(), n1.getCurves().size());
        ArrayList arrayList0 = this.a;
        if(arrayList0.size() < v) {
            for(int v1 = arrayList0.size(); v1 < v; ++v1) {
                arrayList0.add(new a());
            }
        }
        else if(arrayList0.size() > v) {
            for(int v2 = arrayList0.size() - 1; v2 >= v; --v2) {
                arrayList0.remove(arrayList0.size() - 1);
            }
        }
        PointF pointF0 = n0.getInitialPoint();
        PointF pointF1 = n1.getInitialPoint();
        this.setInitialPoint(i.lerp(pointF0.x, pointF1.x, f), i.lerp(pointF0.y, pointF1.y, f));
        for(int v3 = arrayList0.size() - 1; v3 >= 0; --v3) {
            a a0 = (a)n0.getCurves().get(v3);
            a a1 = (a)n1.getCurves().get(v3);
            PointF pointF2 = a0.getControlPoint1();
            PointF pointF3 = a0.getControlPoint2();
            PointF pointF4 = a0.getVertex();
            PointF pointF5 = a1.getControlPoint1();
            PointF pointF6 = a1.getControlPoint2();
            PointF pointF7 = a1.getVertex();
            ((a)arrayList0.get(v3)).setControlPoint1(i.lerp(pointF2.x, pointF5.x, f), i.lerp(pointF2.y, pointF5.y, f));
            ((a)arrayList0.get(v3)).setControlPoint2(i.lerp(pointF3.x, pointF6.x, f), i.lerp(pointF3.y, pointF6.y, f));
            ((a)arrayList0.get(v3)).setVertex(i.lerp(pointF4.x, pointF7.x, f), i.lerp(pointF4.y, pointF7.y, f));
        }
    }

    public boolean isClosed() {
        return this.c;
    }

    public void setClosed(boolean z) {
        this.c = z;
    }

    public void setInitialPoint(float f, float f1) {
        if(this.b == null) {
            this.b = new PointF();
        }
        this.b.set(f, f1);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("ShapeData{numCurves=");
        stringBuilder0.append(this.a.size());
        stringBuilder0.append("closed=");
        return e.s(stringBuilder0, this.c, '}');
    }
}

