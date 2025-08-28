package Z7;

import java.util.NoSuchElementException;
import kotlin.collections.A0;

public final class o extends A0 {
    public final int b;
    public final int c;
    public boolean d;
    public int e;

    public o(int v, int v1, int v2) {
        super();
        this.b = v2;
        this.c = v1;
        boolean z = false;
        if(v2 <= 0) {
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

    public final int getStep() {
        return this.b;
    }

    @Override
    public boolean hasNext() {
        return this.d;
    }

    @Override  // kotlin.collections.A0
    public int nextInt() {
        int v = this.e;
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

