package j0;

import B.e;
import androidx.compose.animation.j0;
import java.util.Arrays;

public final class l {
    public n a;
    public final m b;

    public l(m m0) {
        super();
        this.b = m0;
    }

    public void add(n n0) {
        for(int v = 0; v < 9; ++v) {
            float[] arr_f = this.a.e;
            float f = arr_f[v] + n0.e[v];
            arr_f[v] = f;
            if(Math.abs(f) < 0.0001f) {
                this.a.e[v] = 0.0f;
            }
        }
    }

    public boolean addToGoal(n n0, float f) {
        boolean z = true;
        if(this.a.inGoal) {
            for(int v1 = 0; v1 < 9; ++v1) {
                float[] arr_f = this.a.e;
                float f1 = n0.e[v1] * f + arr_f[v1];
                arr_f[v1] = f1;
                if(Math.abs(f1) < 0.0001f) {
                    this.a.e[v1] = 0.0f;
                }
                else {
                    z = false;
                }
            }
            if(z) {
                this.b.e(this.a);
            }
            return false;
        }
        for(int v = 0; v < 9; ++v) {
            float f2 = n0.e[v];
            if(f2 == 0.0f) {
                this.a.e[v] = 0.0f;
            }
            else {
                this.a.e[v] = Math.abs(f2 * f) < 0.0001f ? 0.0f : f2 * f;
            }
        }
        return true;
    }

    public void init(n n0) {
        this.a = n0;
    }

    public final boolean isNegative() {
        for(int v = 8; v >= 0; --v) {
            float f = this.a.e[v];
            if(f > 0.0f) {
                return false;
            }
            if(f < 0.0f) {
                return true;
            }
        }
        return false;
    }

    public final boolean isNull() {
        for(int v = 0; v < 9; ++v) {
            if(this.a.e[v] != 0.0f) {
                return false;
            }
        }
        return true;
    }

    public final boolean isSmallerThan(n n0) {
        int v = 8;
        while(v >= 0) {
            float f = n0.e[v];
            float f1 = this.a.e[v];
            if(f1 == f) {
                --v;
                continue;
            }
            return f1 < f;
        }
        return false;
    }

    public void reset() {
        Arrays.fill(this.a.e, 0.0f);
    }

    @Override
    public String toString() {
        String s = "[ ";
        if(this.a != null) {
            for(int v = 0; v < 9; ++v) {
                StringBuilder stringBuilder0 = j0.s(s);
                s = e.h(this.a.e[v], " ", stringBuilder0);
            }
        }
        StringBuilder stringBuilder1 = e.x(s, "] ");
        stringBuilder1.append(this.a);
        return stringBuilder1.toString();
    }
}

