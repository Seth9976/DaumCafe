package kotlin.jvm.internal;

import java.util.NoSuchElementException;
import kotlin.collections.c0;

public final class a extends c0 {
    public final boolean[] b;
    public int c;

    public a(boolean[] arr_z) {
        A.checkNotNullParameter(arr_z, "array");
        super();
        this.b = arr_z;
    }

    @Override
    public boolean hasNext() {
        return this.c < this.b.length;
    }

    @Override  // kotlin.collections.c0
    public boolean nextBoolean() {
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

