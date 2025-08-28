package kotlin.jvm.internal;

import java.util.NoSuchElementException;
import kotlin.collections.V0;

public final class k extends V0 {
    public final short[] b;
    public int c;

    public k(short[] arr_v) {
        A.checkNotNullParameter(arr_v, "array");
        super();
        this.b = arr_v;
    }

    @Override
    public boolean hasNext() {
        return this.c < this.b.length;
    }

    @Override  // kotlin.collections.V0
    public short nextShort() {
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

