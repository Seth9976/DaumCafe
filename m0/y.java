package m0;

import androidx.constraintlayout.core.state.g;
import k0.a;

public final class y extends A {
    public final p f;
    public float[] g;

    public y(String s, p p0) {
        super();
        String s1 = s.split(",")[1];
        this.f = p0;
    }

    @Override  // m0.A
    public void setPoint(int v, float f) {
        throw new RuntimeException("don\'t call for custom attribute call setPoint(pos, ConstraintAttribute)");
    }

    public void setPoint(int v, a a0) {
        this.f.append(v, a0);
    }

    public void setProperty(g g0, float f) {
        this.a.getPos(((double)f), this.g);
        g0.setCustomValue(this.f.valueAt(0), this.g);
    }

    @Override  // m0.A
    public void setup(int v) {
        p p0 = this.f;
        int v1 = p0.size();
        int v2 = p0.valueAt(0).numberOfInterpolatedValues();
        double[] arr_f = new double[v1];
        this.g = new float[v2];
        double[][] arr2_f = new double[v1][v2];
        for(int v3 = 0; v3 < v1; ++v3) {
            int v4 = p0.keyAt(v3);
            a a0 = p0.valueAt(v3);
            arr_f[v3] = ((double)v4) * 0.01;
            a0.getValuesToInterpolate(this.g);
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

