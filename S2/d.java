package s2;

import B.e;
import java.util.Arrays;
import w2.b;
import w2.i;

public final class d {
    public final float[] a;
    public final int[] b;

    public d(float[] arr_f, int[] arr_v) {
        super();
        this.a = arr_f;
        this.b = arr_v;
    }

    public final void a(d d0) {
        for(int v = 0; true; ++v) {
            int[] arr_v = d0.b;
            if(v >= arr_v.length) {
                break;
            }
            this.a[v] = d0.a[v];
            this.b[v] = arr_v[v];
        }
    }

    public d copyWithPositions(float[] arr_f) {
        int v2;
        int[] arr_v = new int[arr_f.length];
        for(int v = 0; v < arr_f.length; ++v) {
            float f = arr_f[v];
            float[] arr_f1 = this.a;
            int v1 = Arrays.binarySearch(arr_f1, f);
            int[] arr_v1 = this.b;
            if(v1 >= 0) {
                v2 = arr_v1[v1];
            }
            else if(-(v1 + 1) == 0) {
                v2 = arr_v1[0];
            }
            else if(-(v1 + 1) == arr_v1.length - 1) {
                v2 = arr_v1[arr_v1.length - 1];
            }
            else {
                int v3 = -(v1 + 1) - 1;
                float f1 = arr_f1[v3];
                v2 = b.evaluate((f - f1) / (arr_f1[-(v1 + 1)] - f1), arr_v1[v3], arr_v1[-(v1 + 1)]);
            }
            arr_v[v] = v2;
        }
        return new d(arr_f, arr_v);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(object0 != null) {
            Class class0 = object0.getClass();
            return d.class == class0 && (Arrays.equals(this.a, ((d)object0).a) && Arrays.equals(this.b, ((d)object0).b));
        }
        return false;
    }

    public int[] getColors() {
        return this.b;
    }

    public float[] getPositions() {
        return this.a;
    }

    public int getSize() {
        return this.b.length;
    }

    @Override
    public int hashCode() {
        int v = Arrays.hashCode(this.a);
        return Arrays.hashCode(this.b) + v * 0x1F;
    }

    public void lerp(d d0, d d1, float f) {
        float[] arr_f;
        int[] arr_v2;
        if(d0.equals(d1)) {
            this.a(d0);
            return;
        }
        if(f <= 0.0f) {
            this.a(d0);
            return;
        }
        if(f >= 1.0f) {
            this.a(d1);
            return;
        }
        int[] arr_v = d0.b;
        int[] arr_v1 = d1.b;
        if(arr_v.length == d1.b.length) {
            for(int v = 0; true; ++v) {
                arr_v2 = this.b;
                arr_f = this.a;
                if(v >= arr_v.length) {
                    break;
                }
                arr_f[v] = i.lerp(d0.a[v], d1.a[v], f);
                arr_v2[v] = b.evaluate(f, arr_v[v], arr_v1[v]);
            }
            for(int v1 = arr_v.length; v1 < arr_f.length; ++v1) {
                arr_f[v1] = arr_f[arr_v.length - 1];
                arr_v2[v1] = arr_v2[arr_v.length - 1];
            }
            return;
        }
        StringBuilder stringBuilder0 = new StringBuilder("Cannot interpolate between gradients. Lengths vary (");
        stringBuilder0.append(arr_v.length);
        stringBuilder0.append(" vs ");
        throw new IllegalArgumentException(e.l(arr_v1.length, ")", stringBuilder0));
    }
}

