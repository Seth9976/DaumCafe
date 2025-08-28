package Z7;

import java.util.NoSuchElementException;
import kotlin.collections.e0;
import kotlin.jvm.internal.A;

public final class c extends e0 {
    public final int b;
    public final int c;
    public boolean d;
    public int e;

    public c(char c, char c1, int v) {
        super();
        this.b = v;
        this.c = c1;
        boolean z = false;
        if(v <= 0) {
            if(A.compare(c, c1) >= 0) {
                z = true;
            }
        }
        else if(A.compare(c, c1) <= 0) {
            z = true;
        }
        this.d = z;
        if(!z) {
            c = c1;
        }
        this.e = c;
    }

    public final int getStep() {
        return this.b;
    }

    @Override
    public boolean hasNext() {
        return this.d;
    }

    @Override  // kotlin.collections.e0
    public char nextChar() {
        int v = this.e;
        if(v == this.c) {
            if(!this.d) {
                throw new NoSuchElementException();
            }
            this.d = false;
            return (char)v;
        }
        this.e = this.b + v;
        return (char)v;
    }
}

