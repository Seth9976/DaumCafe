package Z7;

import java.util.NoSuchElementException;
import kotlin.collections.B0;

public final class t extends B0 {
    public final long b;
    public final long c;
    public boolean d;
    public long e;

    public t(long v, long v1, long v2) {
        super();
        this.b = v2;
        this.c = v1;
        boolean z = false;
        if(Long.compare(v2, 0L) <= 0) {
            if(v >= v1) {
                z = true;
            }
        }
        else if(v <= v1) {
            z = true;
        }
        this.d = z;
        if(!z) {
            v = v1;
        }
        this.e = v;
    }

    public final long getStep() {
        return this.b;
    }

    @Override
    public boolean hasNext() {
        return this.d;
    }

    @Override  // kotlin.collections.B0
    public long nextLong() {
        long v = this.e;
        if(v == this.c) {
            if(!this.d) {
                throw new NoSuchElementException();
            }
            this.d = false;
            return v;
        }
        this.e = this.b + v;
        return v;
    }
}

