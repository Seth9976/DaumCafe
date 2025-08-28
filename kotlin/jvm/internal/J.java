package kotlin.jvm.internal;

import java.util.NoSuchElementException;
import kotlin.collections.B0;

public final class j extends B0 {
    public final long[] b;
    public int c;

    public j(long[] arr_v) {
        A.checkNotNullParameter(arr_v, "array");
        super();
        this.b = arr_v;
    }

    @Override
    public boolean hasNext() {
        return this.c < this.b.length;
    }

    @Override  // kotlin.collections.B0
    public long nextLong() {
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

