package kotlin.jvm.internal;

import java.util.NoSuchElementException;
import kotlin.collections.v0;

public final class e extends v0 {
    public final float[] b;
    public int c;

    public e(float[] arr_f) {
        A.checkNotNullParameter(arr_f, "array");
        super();
        this.b = arr_f;
    }

    @Override
    public boolean hasNext() {
        return this.c < this.b.length;
    }

    @Override  // kotlin.collections.v0
    public float nextFloat() {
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

