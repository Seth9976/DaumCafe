package androidx.compose.runtime;

import java.util.Arrays;
import kotlin.jvm.internal.A;

public final class k0 {
    public static final int $stable = 8;
    public int[] a;
    public int b;

    public k0() {
        super();
        this.a = new int[10];
    }

    public final void clear() {
        this.b = 0;
    }

    public final int getSize() {
        return this.b;
    }

    public final int indexOf(int v) {
        int v1 = this.b;
        for(int v2 = 0; v2 < v1; ++v2) {
            if(this.a[v2] == v) {
                return v2;
            }
        }
        return -1;
    }

    public final boolean isEmpty() {
        return this.b == 0;
    }

    public final boolean isNotEmpty() {
        return this.b != 0;
    }

    public final int peek() {
        return this.a[this.b - 1];
    }

    public final int peek(int v) {
        return this.a[v];
    }

    public final int peek2() {
        return this.a[this.b - 2];
    }

    public final int peekOr(int v) {
        return this.b <= 0 ? v : this.peek();
    }

    public final int pop() {
        int v = this.b - 1;
        this.b = v;
        return this.a[v];
    }

    public final void push(int v) {
        int[] arr_v = this.a;
        if(this.b >= arr_v.length) {
            int[] arr_v1 = Arrays.copyOf(arr_v, arr_v.length * 2);
            A.checkNotNullExpressionValue(arr_v1, "copyOf(this, newSize)");
            this.a = arr_v1;
        }
        int v1 = this.b;
        this.b = v1 + 1;
        this.a[v1] = v;
    }
}

