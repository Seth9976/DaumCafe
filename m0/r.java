package m0;

import java.io.PrintStream;
import java.util.Arrays;

public final class r {
    public int[] a;
    public float[][] b;
    public int c;

    public void append(int v, float[] arr_f) {
        float[][] arr2_f = this.b;
        if(arr2_f[v] != null) {
            this.remove(v);
        }
        arr2_f[v] = arr_f;
        int v1 = this.c;
        this.c = v1 + 1;
        int[] arr_v = this.a;
        arr_v[v1] = v;
        Arrays.sort(arr_v);
    }

    public void clear() {
        Arrays.fill(this.a, 999);
        Arrays.fill(this.b, null);
        this.c = 0;
    }

    public void dump() {
        PrintStream printStream0 = System.out;
        printStream0.println("V: " + Arrays.toString(Arrays.copyOf(this.a, this.c)));
        printStream0.print("K: [");
        for(int v = 0; v < this.c; ++v) {
            System.out.print((v == 0 ? "" : ", ") + Arrays.toString(this.valueAt(v)));
        }
        System.out.println("]");
    }

    public int keyAt(int v) {
        return this.a[v];
    }

    public void remove(int v) {
        int v3;
        this.b[v] = null;
        int v2 = 0;
        for(int v1 = 0; true; ++v1) {
            v3 = this.c;
            if(v1 >= v3) {
                break;
            }
            int[] arr_v = this.a;
            if(v == arr_v[v1]) {
                arr_v[v1] = 999;
                ++v2;
            }
            if(v1 != v2) {
                arr_v[v1] = arr_v[v2];
            }
            ++v2;
        }
        this.c = v3 - 1;
    }

    public int size() {
        return this.c;
    }

    public float[] valueAt(int v) {
        return this.b[this.a[v]];
    }
}

