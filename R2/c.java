package r2;

import java.util.Arrays;
import java.util.List;
import o2.f;
import o2.k;
import s2.d;
import x2.a;

public final class c extends p {
    public c(List list0) {
        for(int v = 0; v < list0.size(); ++v) {
            a a0 = (a)list0.get(v);
            d d0 = (d)a0.startValue;
            d d1 = (d)a0.endValue;
            if(d0 != null && d1 != null && d0.getPositions().length != d1.getPositions().length) {
                float[] arr_f = d0.getPositions();
                float[] arr_f1 = d1.getPositions();
                int v1 = arr_f.length + arr_f1.length;
                float[] arr_f2 = new float[v1];
                System.arraycopy(arr_f, 0, arr_f2, 0, arr_f.length);
                System.arraycopy(arr_f1, 0, arr_f2, arr_f.length, arr_f1.length);
                Arrays.sort(arr_f2);
                float f = NaNf;
                int v3 = 0;
                for(int v2 = 0; v2 < v1; ++v2) {
                    float f1 = arr_f2[v2];
                    if(f1 != f) {
                        arr_f2[v3] = f1;
                        ++v3;
                        f = arr_f2[v2];
                    }
                }
                float[] arr_f3 = Arrays.copyOfRange(arr_f2, 0, v3);
                a0 = a0.copyWith(d0.copyWithPositions(arr_f3), d1.copyWithPositions(arr_f3));
            }
            list0.set(v, a0);
        }
        super(list0);
    }

    @Override  // r2.p
    public f createAnimation() {
        return new k(this.a);
    }

    @Override  // r2.p
    public List getKeyframes() {
        return super.getKeyframes();
    }

    @Override  // r2.p
    public boolean isStatic() {
        return super.isStatic();
    }

    @Override  // r2.p
    public String toString() {
        return super.toString();
    }
}

