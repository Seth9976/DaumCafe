package m0;

import k0.b;
import k0.i;

public final class z extends A {
    public final q f;
    public float[] g;

    public z(String s, q q0) {
        super();
        String s1 = s.split(",")[1];
        this.f = q0;
    }

    @Override  // m0.A
    public void setPoint(int v, float f) {
        throw new RuntimeException("don\'t call for custom attribute call setPoint(pos, ConstraintAttribute)");
    }

    public void setPoint(int v, b b0) {
        this.f.append(v, b0);
    }

    public void setProperty(i i0, float f) {
        this.a.getPos(((double)f), this.g);
        this.f.valueAt(0).setInterpolatedValue(i0, this.g);
    }

    @Override  // m0.A
    public void setProperty(M m0, float f) {
        this.setProperty(((i)m0), f);
    }

    @Override  // m0.A
    public void setup(int v) {
        q q0 = this.f;
        int v1 = q0.size();
        int v2 = q0.valueAt(0).numberOfInterpolatedValues();
        double[] arr_f = new double[v1];
        this.g = new float[v2];
        double[][] arr2_f = new double[v1][v2];
        for(int v3 = 0; v3 < v1; ++v3) {
            int v4 = q0.keyAt(v3);
            b b0 = q0.valueAt(v3);
            arr_f[v3] = ((double)v4) * 0.01;
            b0.getValuesToInterpolate(this.g);
            for(int v5 = 0; true; ++v5) {
                float[] arr_f1 = this.g;
                if(v5 >= arr_f1.length) {
                    break;
                }
                arr2_f[v3][v5] = (double)arr_f1[v5];
            }
        }
        this.a = d.get(v, arr_f, arr2_f);
    }
}

