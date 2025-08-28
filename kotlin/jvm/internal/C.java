package kotlin.jvm.internal;

import java.util.NoSuchElementException;
import kotlin.collections.e0;

public final class c extends e0 {
    public final char[] b;
    public int c;

    public c(char[] arr_c) {
        A.checkNotNullParameter(arr_c, "array");
        super();
        this.b = arr_c;
    }

    @Override
    public boolean hasNext() {
        return this.c < this.b.length;
    }

    @Override  // kotlin.collections.e0
    public char nextChar() {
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

