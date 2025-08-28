package m0;

import B.e;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Collections;
import k0.i;

public abstract class o {
    public d a;
    public l b;
    public String c;
    public int d;
    public String e;
    public final ArrayList f;
    public int mVariesBy;

    public o() {
        super();
        this.d = 0;
        this.e = null;
        this.mVariesBy = 0;
        this.f = new ArrayList();
    }

    public void a(Object object0) {
    }

    public float get(float f) {
        return (float)this.b.getValues(f);
    }

    public d getCurveFit() {
        return this.a;
    }

    public float getSlope(float f) {
        return (float)this.b.getSlope(f);
    }

    public static o makeWidgetCycle(String s) {
        if(s.equals("pathRotate")) {
            return new m(s);
        }
        o o0 = new k();  // 初始化器: Lm0/o;-><init>()V
        o0.g = J.getId(s);
        return o0;
    }

    public void setPoint(int v, int v1, String s, int v2, float f, float f1, float f2, float f3) {
        n n0 = new n(f, f1, f2, f3, v);
        this.f.add(n0);
        if(v2 != -1) {
            this.mVariesBy = v2;
        }
        this.d = v1;
        this.e = s;
    }

    public void setPoint(int v, int v1, String s, int v2, float f, float f1, float f2, float f3, Object object0) {
        n n0 = new n(f, f1, f2, f3, v);
        this.f.add(n0);
        if(v2 != -1) {
            this.mVariesBy = v2;
        }
        this.d = v1;
        this.a(object0);
        this.e = s;
    }

    public void setProperty(i i0, float f) {
    }

    public void setType(String s) {
        this.c = s;
    }

    public void setup(float f) {
        ArrayList arrayList0 = this.f;
        int v = arrayList0.size();
        if(v == 0) {
            return;
        }
        Collections.sort(arrayList0, new j());  // 初始化器: Ljava/lang/Object;-><init>()V
        double[] arr_f = new double[v];
        double[][] arr2_f = new double[v][3];
        int v1 = this.d;
        String s = this.e;
        l l0 = new l();  // 初始化器: Ljava/lang/Object;-><init>()V
        u u0 = new u();
        l0.a = u0;
        u0.setType(v1, s);
        l0.b = new float[v];
        l0.c = new double[v];
        l0.d = new float[v];
        l0.e = new float[v];
        l0.f = new float[v];
        new float[v];
        this.b = l0;
        int v2 = 0;
        for(Object object0: arrayList0) {
            arr_f[v2] = ((double)((n)object0).d) * 0.01;
            double[] arr_f1 = arr2_f[v2];
            arr_f1[0] = (double)((n)object0).b;
            arr_f1[1] = (double)((n)object0).c;
            arr_f1[2] = (double)((n)object0).e;
            this.b.setPoint(v2, ((n)object0).a, ((n)object0).d, ((n)object0).c, ((n)object0).e, ((n)object0).b);
            ++v2;
        }
        this.b.setup(f);
        this.a = d.get(0, arr_f, arr2_f);
    }

    @Override
    public String toString() {
        String s = this.c;
        DecimalFormat decimalFormat0 = new DecimalFormat("##.##");
        for(Object object0: this.f) {
            StringBuilder stringBuilder0 = e.x(s, "[");
            stringBuilder0.append(((n)object0).a);
            stringBuilder0.append(" , ");
            stringBuilder0.append(decimalFormat0.format(((double)((n)object0).b)));
            stringBuilder0.append("] ");
            s = stringBuilder0.toString();
        }
        return s;
    }

    public boolean variesByPath() {
        return this.mVariesBy == 1;
    }
}

