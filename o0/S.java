package o0;

import android.util.SparseArray;
import android.view.View;
import androidx.constraintlayout.widget.a;
import m0.d;

public final class s extends G {
    public final SparseArray f;
    public float[] g;

    public s(String s, SparseArray sparseArray0) {
        super();
        String s1 = s.split(",")[1];
        this.f = sparseArray0;
    }

    @Override  // m0.A
    public void setPoint(int v, float f) {
        throw new RuntimeException("call of custom attribute setPoint");
    }

    public void setPoint(int v, a a0) {
        this.f.append(v, a0);
    }

    @Override  // o0.G
    public void setProperty(View view0, float f) {
        this.a.getPos(((double)f), this.g);
        b.setInterpolatedValue(((a)this.f.valueAt(0)), view0, this.g);
    }

    @Override  // m0.A
    public void setup(int v) {
        SparseArray sparseArray0 = this.f;
        int v1 = sparseArray0.size();
        int v2 = ((a)sparseArray0.valueAt(0)).numberOfInterpolatedValues();
        double[] arr_f = new double[v1];
        this.g = new float[v2];
        double[][] arr2_f = new double[v1][v2];
        for(int v3 = 0; v3 < v1; ++v3) {
            int v4 = sparseArray0.keyAt(v3);
            a a0 = (a)sparseArray0.valueAt(v3);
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

