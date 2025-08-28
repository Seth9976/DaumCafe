package j0;

import B.e;
import java.util.Arrays;

public final class m extends c {
    public n[] e;
    public n[] f;
    public int g;
    public final l h;

    public m(d d0) {
        super(d0);
        this.e = new n[0x80];
        this.f = new n[0x80];
        this.g = 0;
        this.h = new l(this);
    }

    @Override  // j0.c
    public void addError(n n0) {
        this.h.init(n0);
        this.h.reset();
        n0.e[n0.strength] = 1.0f;
        this.d(n0);
    }

    @Override  // j0.c
    public void clear() {
        this.g = 0;
        this.b = 0.0f;
    }

    public final void d(n n0) {
        int v3;
        n[] arr_n = this.e;
        if(this.g + 1 > arr_n.length) {
            n[] arr_n1 = (n[])Arrays.copyOf(arr_n, arr_n.length * 2);
            this.e = arr_n1;
            this.f = (n[])Arrays.copyOf(arr_n1, arr_n1.length * 2);
        }
        n[] arr_n2 = this.e;
        int v = this.g;
        arr_n2[v] = n0;
        this.g = v + 1;
        if(v + 1 > 1 && arr_n2[v].id > n0.id) {
            for(int v2 = 0; true; ++v2) {
                v3 = this.g;
                if(v2 >= v3) {
                    break;
                }
                this.f[v2] = this.e[v2];
            }
            Arrays.sort(this.f, 0, v3, new k());  // 初始化器: Ljava/lang/Object;-><init>()V
            for(int v1 = 0; v1 < this.g; ++v1) {
                this.e[v1] = this.f[v1];
            }
        }
        n0.inGoal = true;
        n0.addToRow(this);
    }

    public final void e(n n0) {
        int v1;
        for(int v = 0; v < this.g; ++v) {
            if(this.e[v] == n0) {
                while(true) {
                    v1 = this.g;
                    if(v >= v1 - 1) {
                        break;
                    }
                    this.e[v] = this.e[v + 1];
                    ++v;
                }
                this.g = v1 - 1;
                n0.inGoal = false;
                return;
            }
        }
    }

    @Override  // j0.c
    public n getPivotCandidate(g g0, boolean[] arr_z) {
        int v1 = -1;
        for(int v = 0; v < this.g; ++v) {
            n n0 = this.e[v];
            if(!arr_z[n0.id]) {
                l l0 = this.h;
                l0.init(n0);
                if(v1 != -1) {
                    if(l0.isSmallerThan(this.e[v1])) {
                        v1 = v;
                    }
                }
                else if(l0.isNegative()) {
                    v1 = v;
                }
            }
        }
        return v1 == -1 ? null : this.e[v1];
    }

    @Override  // j0.c
    public boolean isEmpty() {
        return this.g == 0;
    }

    @Override  // j0.c
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder(" goal -> (");
        String s = e.h(this.b, ") : ", stringBuilder0);
        for(int v = 0; v < this.g; ++v) {
            this.h.init(this.e[v]);
            s = s + this.h + " ";
        }
        return s;
    }

    @Override  // j0.c
    public void updateFromRow(g g0, c c0, boolean z) {
        n n0 = c0.a;
        if(n0 == null) {
            return;
        }
        b b0 = c0.variables;
        int v = b0.getCurrentSize();
        for(int v1 = 0; v1 < v; ++v1) {
            n n1 = b0.getVariable(v1);
            float f = b0.getVariableValue(v1);
            this.h.init(n1);
            if(this.h.addToGoal(n0, f)) {
                this.d(n1);
            }
            this.b = c0.b * f + this.b;
        }
        this.e(n0);
    }
}

