package kotlin.text;

import V7.a;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.A;

public final class r implements a, Iterator {
    @Deprecated
    public static final int EXHAUSTED = 2;
    @Deprecated
    public static final int HAS_NEXT = 1;
    @Deprecated
    public static final int UNKNOWN;
    public final CharSequence b;
    public int c;
    public int d;
    public int e;
    public int f;

    static {
        new q(null);
    }

    public r(CharSequence charSequence0) {
        A.checkNotNullParameter(charSequence0, "string");
        super();
        this.b = charSequence0;
    }

    @Override
    public boolean hasNext() {
        int v = 2;
        switch(this.c) {
            case 0: {
                if(this.f < 0) {
                    this.c = 2;
                    return false;
                }
                CharSequence charSequence0 = this.b;
                int v1 = charSequence0.length();
                int v2 = this.d;
                int v3 = charSequence0.length();
                while(v2 < v3) {
                    int v4 = charSequence0.charAt(v2);
                    if(v4 != 10 && v4 != 13) {
                        ++v2;
                        continue;
                    }
                    if(v4 != 13 || v2 + 1 >= charSequence0.length() || charSequence0.charAt(v2 + 1) != 10) {
                        v = 1;
                    }
                    v1 = v2;
                    this.c = 1;
                    this.f = v;
                    this.e = v1;
                    return true;
                }
                v = -1;
                this.c = 1;
                this.f = v;
                this.e = v1;
                return true;
            }
            case 1: {
                return true;
            }
            default: {
                return false;
            }
        }
    }

    @Override
    public Object next() {
        return this.next();
    }

    public String next() {
        if(!this.hasNext()) {
            throw new NoSuchElementException();
        }
        this.c = 0;
        int v = this.d;
        this.d = this.f + this.e;
        return this.b.subSequence(v, this.e).toString();
    }

    @Override
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}

