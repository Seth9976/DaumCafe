package Q3;

import java.util.Arrays;
import java.util.Random;

public final class k0 implements l0 {
    public final Random a;
    public final int[] b;
    public final int[] c;

    public k0(int v) {
        this(v, new Random());
    }

    public k0(int v, long v1) {
        this(v, new Random(v1));
    }

    public k0(int v, Random random0) {
        int[] arr_v = new int[v];
        for(int v1 = 0; v1 < v; ++v1) {
            int v2 = random0.nextInt(v1 + 1);
            arr_v[v1] = arr_v[v2];
            arr_v[v2] = v1;
        }
        this(arr_v, random0);
    }

    public k0(int[] arr_v, long v) {
        this(Arrays.copyOf(arr_v, arr_v.length), new Random(v));
    }

    public k0(int[] arr_v, Random random0) {
        super();
        this.b = arr_v;
        this.a = random0;
        this.c = new int[arr_v.length];
        for(int v = 0; v < arr_v.length; ++v) {
            this.c[arr_v[v]] = v;
        }
    }

    @Override  // Q3.l0
    public l0 cloneAndClear() {
        return new k0(0, new Random(this.a.nextLong()));
    }

    @Override  // Q3.l0
    public l0 cloneAndInsert(int v, int v1) {
        Random random0;
        int[] arr_v2;
        int[] arr_v = new int[v1];
        int[] arr_v1 = new int[v1];
        for(int v3 = 0; true; ++v3) {
            arr_v2 = this.b;
            random0 = this.a;
            if(v3 >= v1) {
                break;
            }
            arr_v[v3] = random0.nextInt(arr_v2.length + 1);
            int v4 = random0.nextInt(v3 + 1);
            arr_v1[v3] = arr_v1[v4];
            arr_v1[v4] = v3 + v;
        }
        Arrays.sort(arr_v);
        int[] arr_v3 = new int[arr_v2.length + v1];
        int v5 = 0;
        int v6 = 0;
        for(int v2 = 0; v2 < arr_v2.length + v1; ++v2) {
            if(v5 >= v1 || v6 != arr_v[v5]) {
                int v7 = arr_v2[v6];
                arr_v3[v2] = v7;
                if(v7 >= v) {
                    arr_v3[v2] = v7 + v1;
                }
                ++v6;
            }
            else {
                arr_v3[v2] = arr_v1[v5];
                ++v5;
            }
        }
        return new k0(arr_v3, new Random(random0.nextLong()));
    }

    @Override  // Q3.l0
    public l0 cloneAndRemove(int v, int v1) {
        int v2 = v1 - v;
        int[] arr_v = this.b;
        int[] arr_v1 = new int[arr_v.length - v2];
        int v4 = 0;
        for(int v3 = 0; v3 < arr_v.length; ++v3) {
            int v5 = arr_v[v3];
            if(v5 < v || v5 >= v1) {
                if(v5 >= v) {
                    v5 -= v2;
                }
                arr_v1[v3 - v4] = v5;
            }
            else {
                ++v4;
            }
        }
        return new k0(arr_v1, new Random(this.a.nextLong()));
    }

    @Override  // Q3.l0
    public int getFirstIndex() {
        return this.b.length <= 0 ? -1 : this.b[0];
    }

    @Override  // Q3.l0
    public int getLastIndex() {
        return this.b.length <= 0 ? -1 : this.b[this.b.length - 1];
    }

    @Override  // Q3.l0
    public int getLength() {
        return this.b.length;
    }

    @Override  // Q3.l0
    public int getNextIndex(int v) {
        int v1 = this.c[v] + 1;
        return v1 >= this.b.length ? -1 : this.b[v1];
    }

    @Override  // Q3.l0
    public int getPreviousIndex(int v) {
        int v1 = this.c[v] - 1;
        return v1 < 0 ? -1 : this.b[v1];
    }
}

