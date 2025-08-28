package m0;

import java.io.PrintStream;
import java.util.Arrays;
import k0.a;

public final class p {
    public final int[] a;
    public final a[] b;
    public int c;

    public p() {
        super();
        this.a = new int[101];
        this.b = new a[101];
        this.clear();
    }

    public void append(int v, a a0) {
        a[] arr_a = this.b;
        if(arr_a[v] != null) {
            this.remove(v);
        }
        arr_a[v] = a0;
        int v1 = this.c;
        this.c = v1 + 1;
        this.a[v1] = v;
        Arrays.sort(this.a);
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
            System.out.print((v == 0 ? "" : ", ") + this.valueAt(v));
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

    public a valueAt(int v) {
        return this.b[this.a[v]];
    }
}

