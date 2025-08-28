package w2;

import B.e;
import androidx.compose.animation.j0;
import androidx.core.os.u;

public final class f {
    public final String[] a;
    public final long[] b;
    public int c;
    public int d;

    public f() {
        super();
        this.a = new String[5];
        this.b = new long[5];
        this.c = 0;
        this.d = 0;
    }

    public void beginSection(String s) {
        int v = this.c;
        if(v == 5) {
            ++this.d;
            return;
        }
        this.a[v] = s;
        this.b[v] = System.nanoTime();
        u.beginSection(s);
        ++this.c;
    }

    public float endSection(String s) {
        int v = this.d;
        if(v > 0) {
            this.d = v - 1;
            return 0.0f;
        }
        int v1 = this.c - 1;
        this.c = v1;
        if(v1 == -1) {
            throw new IllegalStateException("Can\'t end trace section. There are none.");
        }
        String[] arr_s = this.a;
        if(!s.equals(arr_s[v1])) {
            throw new IllegalStateException(j0.r(e.y("Unbalanced trace call ", s, ". Expected "), arr_s[this.c], "."));
        }
        u.endSection();
        return ((float)(System.nanoTime() - this.b[this.c])) / 1000000.0f;
    }
}

