package j4;

import java.util.Arrays;
import net.daum.android.cafe.widget.errorlayout.d;

public final class w {
    public int a;
    public long[] b;

    public w() {
        this(0x20);
    }

    public w(int v) {
        super();
        this.b = new long[v];
    }

    public void add(long v) {
        int v1 = this.a;
        long[] arr_v = this.b;
        if(v1 == arr_v.length) {
            this.b = Arrays.copyOf(arr_v, v1 * 2);
        }
        int v2 = this.a;
        this.a = v2 + 1;
        this.b[v2] = v;
    }

    public long get(int v) {
        if(v >= 0 && v < this.a) {
            return this.b[v];
        }
        StringBuilder stringBuilder0 = d.f(v, "Invalid index ", ", size is ");
        stringBuilder0.append(this.a);
        throw new IndexOutOfBoundsException(stringBuilder0.toString());
    }

    public int size() {
        return this.a;
    }

    public long[] toArray() {
        return Arrays.copyOf(this.b, this.a);
    }
}

