package kotlin.jvm.internal;

import java.util.NoSuchElementException;
import kotlin.collections.A0;

public final class f extends A0 {
    public final int[] b;
    public int c;

    public f(int[] arr_v) {
        A.checkNotNullParameter(arr_v, "array");
        super();
        this.b = arr_v;
    }

    @Override
    public boolean hasNext() {
        return this.c < this.b.length;
    }

    @Override  // kotlin.collections.A0
    public int nextInt() {
        try {
            int v = this.c;
            this.c = v + 1;
            return this.b[v];
        }
        catch(ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException0) {
            --this.c;
            throw new NoSuchElementException(arrayIndexOutOfBoundsException0.getMessage());
        }
    }
}

