package kotlin.jvm.internal;

import java.util.NoSuchElementException;
import kotlin.collections.d0;

public final class b extends d0 {
    public final byte[] b;
    public int c;

    public b(byte[] arr_b) {
        A.checkNotNullParameter(arr_b, "array");
        super();
        this.b = arr_b;
    }

    @Override
    public boolean hasNext() {
        return this.c < this.b.length;
    }

    @Override  // kotlin.collections.d0
    public byte nextByte() {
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

