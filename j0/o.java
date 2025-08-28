package j0;

import androidx.compose.animation.j0;
import androidx.compose.ui.contentcapture.a;
import java.util.Arrays;

public final class o implements b {
    public int a;
    public final int[] b;
    public int[] c;
    public int[] d;
    public float[] e;
    public int[] f;
    public int[] g;
    public int h;
    public int i;
    public final f j;
    public final d k;

    public o(f f0, d d0) {
        super();
        this.a = 16;
        this.b = new int[16];
        this.c = new int[16];
        this.d = new int[16];
        this.e = new float[16];
        this.f = new int[16];
        this.g = new int[16];
        this.h = 0;
        this.i = -1;
        this.j = f0;
        this.k = d0;
        this.clear();
    }

    public final void a(n n0, int v) {
        int[] arr_v1;
        int v1 = n0.id % 16;
        int[] arr_v = this.b;
        int v2 = arr_v[v1];
        if(v2 == -1) {
            arr_v[v1] = v;
        }
        else {
            while(true) {
                arr_v1 = this.c;
                int v3 = arr_v1[v2];
                if(v3 == -1) {
                    break;
                }
                v2 = v3;
            }
            arr_v1[v2] = v;
        }
        this.c[v] = -1;
    }

    @Override  // j0.b
    public void add(n n0, float f, boolean z) {
        if(Float.compare(f, -0.001f) > 0 && f < 0.001f) {
            return;
        }
        int v = this.indexOf(n0);
        if(v == -1) {
            this.put(n0, f);
            return;
        }
        float[] arr_f = this.e;
        float f1 = arr_f[v] + f;
        arr_f[v] = f1;
        if(f1 > -0.001f && f1 < 0.001f) {
            arr_f[v] = 0.0f;
            this.remove(n0, z);
        }
    }

    public final void b(int v, n n0, float f) {
        this.d[v] = n0.id;
        this.e[v] = f;
        this.f[v] = -1;
        this.g[v] = -1;
        n0.addToRow(this.j);
        ++n0.usageInRowCount;
        ++this.h;
    }

    @Override  // j0.b
    public void clear() {
        int v = this.h;
        for(int v1 = 0; v1 < v; ++v1) {
            n n0 = this.getVariable(v1);
            if(n0 != null) {
                n0.removeFromRow(this.j);
            }
        }
        for(int v2 = 0; v2 < this.a; ++v2) {
            this.d[v2] = -1;
            this.c[v2] = -1;
        }
        for(int v3 = 0; v3 < 16; ++v3) {
            this.b[v3] = -1;
        }
        this.h = 0;
        this.i = -1;
    }

    @Override  // j0.b
    public boolean contains(n n0) {
        return this.indexOf(n0) != -1;
    }

    @Override  // j0.b
    public void display() {
        int v = this.h;
        System.out.print("{ ");
        for(int v1 = 0; v1 < v; ++v1) {
            n n0 = this.getVariable(v1);
            if(n0 != null) {
                System.out.print(n0 + " = " + this.getVariableValue(v1) + " ");
            }
        }
        System.out.println(" }");
    }

    @Override  // j0.b
    public void divideByAmount(float f) {
        int v = this.h;
        int v1 = this.i;
        for(int v2 = 0; v2 < v; ++v2) {
            this.e[v1] /= f;
            v1 = this.g[v1];
            if(v1 == -1) {
                break;
            }
        }
    }

    @Override  // j0.b
    public float get(n n0) {
        int v = this.indexOf(n0);
        return v == -1 ? 0.0f : this.e[v];
    }

    @Override  // j0.b
    public int getCurrentSize() {
        return this.h;
    }

    @Override  // j0.b
    public n getVariable(int v) {
        int v1 = this.h;
        if(v1 == 0) {
            return null;
        }
        int v2 = this.i;
        for(int v3 = 0; v3 < v1; ++v3) {
            if(v3 == v && v2 != -1) {
                return this.k.d[this.d[v2]];
            }
            v2 = this.g[v2];
            if(v2 == -1) {
                break;
            }
        }
        return null;
    }

    @Override  // j0.b
    public float getVariableValue(int v) {
        int v1 = this.h;
        int v2 = this.i;
        for(int v3 = 0; v3 < v1; ++v3) {
            if(v3 == v) {
                return this.e[v2];
            }
            v2 = this.g[v2];
            if(v2 == -1) {
                break;
            }
        }
        return 0.0f;
    }

    @Override  // j0.b
    public int indexOf(n n0) {
        if(this.h != 0 && n0 != null) {
            int v = n0.id;
            int v1 = this.b[v % 16];
            if(v1 == -1) {
                return -1;
            }
            if(this.d[v1] == v) {
                return v1;
            }
            do {
                v1 = this.c[v1];
            }
            while(v1 != -1 && this.d[v1] != v);
            if(v1 == -1) {
                return -1;
            }
            return this.d[v1] == v ? v1 : -1;
        }
        return -1;
    }

    @Override  // j0.b
    public void invert() {
        int v = this.h;
        int v1 = this.i;
        for(int v2 = 0; v2 < v; ++v2) {
            this.e[v1] *= -1.0f;
            v1 = this.g[v1];
            if(v1 == -1) {
                break;
            }
        }
    }

    @Override  // j0.b
    public void put(n n0, float f) {
        int v = 0;
        if(Float.compare(f, -0.001f) > 0 && f < 0.001f) {
            this.remove(n0, true);
            return;
        }
        if(this.h == 0) {
            this.b(0, n0, f);
            this.a(n0, 0);
            this.i = 0;
            return;
        }
        int v1 = this.indexOf(n0);
        if(v1 != -1) {
            this.e[v1] = f;
            return;
        }
        int v2 = this.a;
        if(this.h + 1 >= v2) {
            this.d = Arrays.copyOf(this.d, v2 * 2);
            this.e = Arrays.copyOf(this.e, v2 * 2);
            this.f = Arrays.copyOf(this.f, v2 * 2);
            this.g = Arrays.copyOf(this.g, v2 * 2);
            this.c = Arrays.copyOf(this.c, v2 * 2);
            for(int v3 = this.a; v3 < v2 * 2; ++v3) {
                this.d[v3] = -1;
                this.c[v3] = -1;
            }
            this.a = v2 * 2;
        }
        int v4 = this.h;
        int v5 = this.i;
        int v7 = -1;
        for(int v6 = 0; v6 < v4; ++v6) {
            int v8 = this.d[v5];
            int v9 = n0.id;
            if(v8 == v9) {
                this.e[v5] = f;
                return;
            }
            if(v8 < v9) {
                v7 = v5;
            }
            v5 = this.g[v5];
            if(v5 == -1) {
                break;
            }
        }
        while(true) {
            if(v >= this.a) {
                v = -1;
                break;
            }
            if(this.d[v] == -1) {
                break;
            }
            ++v;
        }
        this.b(v, n0, f);
        if(v7 == -1) {
            this.f[v] = -1;
            if(this.h > 0) {
                this.g[v] = this.i;
                this.i = v;
            }
            else {
                this.g[v] = -1;
            }
        }
        else {
            this.f[v] = v7;
            int[] arr_v = this.g;
            arr_v[v] = arr_v[v7];
            arr_v[v7] = v;
        }
        int v10 = this.g[v];
        if(v10 != -1) {
            this.f[v10] = v;
        }
        this.a(n0, v);
    }

    @Override  // j0.b
    public float remove(n n0, boolean z) {
        int v3;
        int[] arr_v2;
        int v = this.indexOf(n0);
        if(v == -1) {
            return 0.0f;
        }
        int v1 = n0.id;
        int[] arr_v = this.b;
        int v2 = arr_v[v1 % 16];
        if(v2 != -1) {
            if(this.d[v2] == v1) {
                int[] arr_v1 = this.c;
                arr_v[v1 % 16] = arr_v1[v2];
                arr_v1[v2] = -1;
            }
            else {
                while(true) {
                    arr_v2 = this.c;
                    v3 = arr_v2[v2];
                    if(v3 == -1 || this.d[v3] == v1) {
                        break;
                    }
                    v2 = v3;
                }
                if(v3 != -1 && this.d[v3] == v1) {
                    arr_v2[v2] = arr_v2[v3];
                    arr_v2[v3] = -1;
                }
            }
        }
        float f = this.e[v];
        if(this.i == v) {
            this.i = this.g[v];
        }
        this.d[v] = -1;
        int[] arr_v3 = this.f;
        int v4 = arr_v3[v];
        if(v4 != -1) {
            this.g[v4] = this.g[v];
        }
        int v5 = this.g[v];
        if(v5 != -1) {
            arr_v3[v5] = arr_v3[v];
        }
        --this.h;
        --n0.usageInRowCount;
        if(z) {
            n0.removeFromRow(this.j);
        }
        return f;
    }

    @Override  // j0.b
    public int sizeInBytes() {
        return 0;
    }

    @Override
    public String toString() {
        String s3;
        String s2;
        String s = this.hashCode() + " { ";
        int v = this.h;
        for(int v1 = 0; v1 < v; ++v1) {
            n n0 = this.getVariable(v1);
            if(n0 != null) {
                int v2 = this.indexOf(n0);
                String s1 = a.p((s + n0 + " = " + this.getVariableValue(v1) + " "), "[p: ");
                d d0 = this.k;
                if(this.f[v2] == -1) {
                    s2 = s1 + "none";
                }
                else {
                    StringBuilder stringBuilder0 = j0.s(s1);
                    stringBuilder0.append(d0.d[this.d[this.f[v2]]]);
                    s2 = stringBuilder0.toString();
                }
                if(this.g[v2] == -1) {
                    s3 = s2 + ", n: " + "none";
                }
                else {
                    StringBuilder stringBuilder1 = j0.s((s2 + ", n: "));
                    stringBuilder1.append(d0.d[this.d[this.g[v2]]]);
                    s3 = stringBuilder1.toString();
                }
                s = s3 + "]";
            }
        }
        return s + " }";
    }

    @Override  // j0.b
    public float use(c c0, boolean z) {
        float f = this.get(c0.a);
        this.remove(c0.a, z);
        o o0 = (o)c0.variables;
        int v = o0.getCurrentSize();
        int v1 = 0;
        for(int v2 = 0; v1 < v; ++v2) {
            int v3 = o0.d[v2];
            if(v3 != -1) {
                this.add(this.k.d[v3], o0.e[v2] * f, z);
                ++v1;
            }
        }
        return f;
    }
}

