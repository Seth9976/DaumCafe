package Z7;

import P7.d;
import V7.a;
import java.util.Iterator;
import kotlin.collections.A0;

public class n implements a, Iterable {
    public static final m Companion;
    public final int b;
    public final int c;
    public final int d;

    static {
        n.Companion = new m(null);
    }

    public n(int v, int v1, int v2) {
        super();
        switch(v2) {
            case 0x80000000: {
                throw new IllegalArgumentException("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
            }
            case 0: {
                throw new IllegalArgumentException("Step must be non-zero.");
            }
            default: {
                this.b = v;
                this.c = d.getProgressionLastElement(v, v1, v2);
                this.d = v2;
            }
        }
    }

    // 去混淆评级： 低(30)
    @Override
    public boolean equals(Object object0) {
        return object0 instanceof n && (this.isEmpty() && ((n)object0).isEmpty() || this.b == ((n)object0).b && this.c == ((n)object0).c && this.d == ((n)object0).d);
    }

    public final int getFirst() {
        return this.b;
    }

    public final int getLast() {
        return this.c;
    }

    public final int getStep() {
        return this.d;
    }

    // 去混淆评级： 低(20)
    @Override
    public int hashCode() {
        return this.isEmpty() ? -1 : (this.b * 0x1F + this.c) * 0x1F + this.d;
    }

    public boolean isEmpty() {
        return this.d <= 0 ? this.b < this.c : this.b > this.c;
    }

    @Override
    public Iterator iterator() {
        return this.iterator();
    }

    public A0 iterator() {
        return new o(this.b, this.c, this.d);
    }

    @Override
    public String toString() {
        return this.d <= 0 ? this.b + " downTo " + this.c + " step " + -this.d : this.b + ".." + this.c + " step " + this.d;
    }
}

