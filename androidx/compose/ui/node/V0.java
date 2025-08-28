package androidx.compose.ui.node;

import androidx.compose.runtime.collection.e;
import java.util.Arrays;
import kotlin.jvm.internal.A;

public final class v0 {
    public static final int $stable = 8;
    public int a;
    public int[] b;
    public e[] c;

    public v0() {
        super();
        this.b = new int[16];
        this.c = new e[16];
    }

    public final boolean isNotEmpty() {
        return this.a > 0 && this.b[this.a - 1] >= 0;
    }

    public final Object pop() {
        int v = this.a;
        if(v <= 0) {
            throw new IllegalStateException("Cannot call pop() on an empty stack. Guard with a call to isNotEmpty()");
        }
        int v1 = this.b[v - 1];
        e e0 = this.c[v - 1];
        A.checkNotNull(e0);
        if(v1 > 0) {
            --this.b[v - 1];
            return e0.getContent()[v1];
        }
        if(v1 == 0) {
            this.c[v - 1] = null;
            --this.a;
        }
        return e0.getContent()[v1];
    }

    public final void push(e e0) {
        if(e0.isEmpty()) {
            return;
        }
        int v = this.a;
        int[] arr_v = this.b;
        if(v >= arr_v.length) {
            int[] arr_v1 = Arrays.copyOf(arr_v, arr_v.length * 2);
            A.checkNotNullExpressionValue(arr_v1, "copyOf(this, newSize)");
            this.b = arr_v1;
            Object[] arr_object = Arrays.copyOf(this.c, this.c.length * 2);
            A.checkNotNullExpressionValue(arr_object, "copyOf(this, newSize)");
            this.c = (e[])arr_object;
        }
        this.b[v] = e0.getSize() - 1;
        this.c[v] = e0;
        ++this.a;
    }
}

