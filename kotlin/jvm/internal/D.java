package kotlin.jvm.internal;

import java.util.NoSuchElementException;
import kotlin.collections.t0;

public final class d extends t0 {
    public final double[] b;
    public int c;

    public d(double[] arr_f) {
        A.checkNotNullParameter(arr_f, "array");
        super();
        this.b = arr_f;
    }

    @Override
    public boolean hasNext() {
        return this.c < this.b.length;
    }

    @Override  // kotlin.collections.t0
    public double nextDouble() {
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

