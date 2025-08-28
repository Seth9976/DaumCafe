package m0;

public final class l {
    public u a;
    public float[] b;
    public double[] c;
    public float[] d;
    public float[] e;
    public float[] f;
    public d g;
    public double[] h;
    public double[] i;

    public double getLastPhase() {
        return this.h[1];
    }

    public double getSlope(float f) {
        d d0 = this.g;
        if(d0 == null) {
            double[] arr_f = this.i;
            arr_f[0] = 0.0;
            arr_f[1] = 0.0;
            arr_f[2] = 0.0;
        }
        else {
            d0.getSlope(((double)f), this.i);
            this.g.getPos(((double)f), this.h);
        }
        double f1 = this.a.getValue(((double)f), this.h[1]);
        return this.a.getSlope(((double)f), this.h[1], this.i[1]) * this.h[2] + (f1 * this.i[2] + this.i[0]);
    }

    public double getValues(float f) {
        d d0 = this.g;
        if(d0 == null) {
            double[] arr_f = this.h;
            arr_f[0] = (double)this.e[0];
            arr_f[1] = (double)this.f[0];
            arr_f[2] = (double)this.b[0];
        }
        else {
            d0.getPos(((double)f), this.h);
        }
        double[] arr_f1 = this.h;
        double f1 = arr_f1[0];
        return this.a.getValue(((double)f), arr_f1[1]) * this.h[2] + f1;
    }

    public void setPoint(int v, int v1, float f, float f1, float f2, float f3) {
        this.c[v] = ((double)v1) / 100.0;
        this.d[v] = f;
        this.e[v] = f1;
        this.f[v] = f2;
        this.b[v] = f3;
    }

    public void setup(float f) {
        double[] arr_f = this.c;
        double[][] arr2_f = new double[arr_f.length][3];
        float[] arr_f1 = this.b;
        this.h = new double[arr_f1.length + 2];
        this.i = new double[arr_f1.length + 2];
        float[] arr_f2 = this.d;
        u u0 = this.a;
        if(Double.compare(arr_f[0], 0.0) > 0) {
            u0.addPoint(0.0, arr_f2[0]);
        }
        int v = arr_f.length - 1;
        if(arr_f[v] < 1.0) {
            u0.addPoint(1.0, arr_f2[v]);
        }
        for(int v1 = 0; v1 < arr2_f.length; ++v1) {
            double[] arr_f3 = arr2_f[v1];
            arr_f3[0] = (double)this.e[v1];
            arr_f3[1] = (double)this.f[v1];
            arr_f3[2] = (double)arr_f1[v1];
            u0.addPoint(arr_f[v1], arr_f2[v1]);
        }
        u0.normalize();
        if(arr_f.length > 1) {
            this.g = d.get(0, arr_f, arr2_f);
            return;
        }
        this.g = null;
    }
}

