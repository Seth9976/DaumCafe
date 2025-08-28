package U;

import androidx.compose.ui.input.pointer.x;
import java.util.Arrays;
import kotlin.jvm.internal.A;

public final class b {
    public static final int $stable = 8;
    public int a;
    public long[] b;

    public b() {
        super();
        this.b = new long[2];
    }

    public final boolean add(long v) {
        if(!this.contains(v)) {
            this.set(this.a, v);
            return true;
        }
        return false;
    }

    public final boolean add-0FcD4WY(long v) {
        return this.add(v);
    }

    public final void clear() {
        this.a = 0;
    }

    public final boolean contains(long v) {
        int v1 = this.a;
        for(int v2 = 0; v2 < v1; ++v2) {
            if(this.b[v2] == v) {
                return true;
            }
        }
        return false;
    }

    public final boolean contains-0FcD4WY(long v) {
        return this.contains(v);
    }

    public final long get-_I2yYro(int v) {
        return x.constructor-impl(this.b[v]);
    }

    public final int getLastIndex() {
        return this.getSize() - 1;
    }

    public final int getSize() {
        return this.a;
    }

    public final boolean isEmpty() {
        return this.a == 0;
    }

    public final boolean remove(long v) {
        int v1 = this.a;
        for(int v2 = 0; v2 < v1; ++v2) {
            if(v == this.get-_I2yYro(v2)) {
                this.removeAt(v2);
                return true;
            }
        }
        return false;
    }

    public final boolean remove-0FcD4WY(long v) {
        return this.remove(v);
    }

    public final boolean removeAt(int v) {
        int v1 = this.a;
        if(v < v1) {
            while(v < v1 - 1) {
                this.b[v] = this.b[v + 1];
                ++v;
            }
            --this.a;
            return true;
        }
        return false;
    }

    public final void set(int v, long v1) {
        long[] arr_v = this.b;
        if(v >= arr_v.length) {
            long[] arr_v1 = Arrays.copyOf(arr_v, Math.max(v + 1, arr_v.length * 2));
            A.checkNotNullExpressionValue(arr_v1, "copyOf(this, newSize)");
            this.b = arr_v1;
        }
        this.b[v] = v1;
        if(v >= this.a) {
            this.a = v + 1;
        }
    }

    public final void set-DmW0f2w(int v, long v1) {
        this.set(v, v1);
    }
}

