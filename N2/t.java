package n2;

import android.graphics.PointF;
import com.airbnb.lottie.C;
import java.util.ArrayList;
import java.util.List;
import o2.a;
import o2.f;
import s2.m;
import s2.n;
import t2.c;

public final class t implements v, a {
    public final C a;
    public final String b;
    public final f c;
    public n d;

    public t(C c0, c c1, m m0) {
        super();
        this.a = c0;
        this.b = m0.getName();
        f f0 = m0.getCornerRadius().createAnimation();
        this.c = f0;
        c1.addAnimation(f0);
        f0.addUpdateListener(this);
    }

    public static int a(int v, int v1) {
        int v2 = v / v1;
        if((v ^ v1) < 0 && v2 * v1 != v) {
            --v2;
        }
        return v - v2 * v1;
    }

    @Override  // n2.v
    public String getName() {
        return this.b;
    }

    public f getRoundedCorners() {
        return this.c;
    }

    @Override  // n2.v
    public n modifyShape(n n0) {
        List list0 = n0.getCurves();
        if(list0.size() <= 2) {
            return n0;
        }
        float f = (float)(((Float)this.c.getValue()));
        if(f == 0.0f) {
            return n0;
        }
        List list1 = n0.getCurves();
        boolean z = n0.isClosed();
        int v = list1.size() - 1;
        int v1 = 0;
        while(v >= 0) {
            q2.a a0 = (q2.a)list1.get(v);
            q2.a a1 = (q2.a)list1.get(t.a(v - 1, list1.size()));
            PointF pointF0 = v != 0 || z ? a1.getVertex() : n0.getInitialPoint();
            v1 = !(v != 0 || z ? a1.getControlPoint2() : pointF0).equals(pointF0) || !a0.getControlPoint1().equals(pointF0) || !n0.isClosed() && (v == 0 || v == list1.size() - 1) ? v1 + 1 : v1 + 2;
            --v;
        }
        if(this.d == null || this.d.getCurves().size() != v1) {
            ArrayList arrayList0 = new ArrayList(v1);
            for(int v2 = 0; v2 < v1; ++v2) {
                arrayList0.add(new q2.a());
            }
            this.d = new n(new PointF(0.0f, 0.0f), false, arrayList0);
        }
        this.d.setClosed(z);
        n n1 = this.d;
        n1.setInitialPoint(n0.getInitialPoint().x, n0.getInitialPoint().y);
        List list2 = n1.getCurves();
        boolean z1 = n0.isClosed();
        int v4 = 0;
        for(int v3 = 0; v3 < list0.size(); ++v3) {
            q2.a a2 = (q2.a)list0.get(v3);
            q2.a a3 = (q2.a)list0.get(t.a(v3 - 1, list0.size()));
            q2.a a4 = (q2.a)list0.get(t.a(v3 - 2, list0.size()));
            PointF pointF1 = v3 != 0 || z1 ? a3.getVertex() : n0.getInitialPoint();
            PointF pointF2 = a4.getVertex();
            PointF pointF3 = a2.getVertex();
            if(!(v3 != 0 || z1 ? a3.getControlPoint2() : pointF1).equals(pointF1) || !a2.getControlPoint1().equals(pointF1) || !n0.isClosed() && (v3 == 0 || v3 == list0.size() - 1)) {
                q2.a a8 = (q2.a)list2.get(t.a(v4 - 1, list2.size()));
                q2.a a9 = (q2.a)list2.get(v4);
                a8.setControlPoint2(a3.getControlPoint2().x, a3.getControlPoint2().y);
                a8.setVertex(a3.getVertex().x, a3.getVertex().y);
                a9.setControlPoint1(a2.getControlPoint1().x, a2.getControlPoint1().y);
                ++v4;
            }
            else {
                float f1 = (float)Math.hypot(pointF3.x - pointF1.x, pointF3.y - pointF1.y);
                float f2 = Math.min(f / ((float)Math.hypot(pointF1.x - pointF2.x, pointF1.y - pointF2.y)), 0.5f);
                float f3 = Math.min(f / f1, 0.5f);
                float f4 = (pointF2.x - pointF1.x) * f2 + pointF1.x;
                float f5 = (pointF2.y - pointF1.y) * f2 + pointF1.y;
                float f6 = (pointF3.x - pointF1.x) * f3 + pointF1.x;
                float f7 = (pointF3.y - pointF1.y) * f3 + pointF1.y;
                float f8 = f4 - (f4 - pointF1.x) * 0.5519f;
                float f9 = f5 - (f5 - pointF1.y) * 0.5519f;
                float f10 = f6 - (f6 - pointF1.x) * 0.5519f;
                float f11 = f7 - (f7 - pointF1.y) * 0.5519f;
                q2.a a5 = (q2.a)list2.get(t.a(v4 - 1, list2.size()));
                q2.a a6 = (q2.a)list2.get(v4);
                a5.setControlPoint2(f4, f5);
                a5.setVertex(f4, f5);
                if(v3 == 0) {
                    n1.setInitialPoint(f4, f5);
                }
                a6.setControlPoint1(f8, f9);
                q2.a a7 = (q2.a)list2.get(v4 + 1);
                a6.setControlPoint2(f10, f11);
                a6.setVertex(f6, f7);
                a7.setControlPoint1(f6, f7);
                v4 += 2;
            }
        }
        return n1;
    }

    @Override  // o2.a
    public void onValueChanged() {
        this.a.invalidateSelf();
    }

    @Override  // n2.v
    public void setContents(List list0, List list1) {
    }
}

