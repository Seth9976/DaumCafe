package Z7;

import P7.d;
import V7.a;
import java.util.Iterator;
import kotlin.collections.e0;
import kotlin.jvm.internal.A;

public class b implements a, Iterable {
    public static final Z7.a Companion;
    public final char b;
    public final char c;
    public final int d;

    static {
        b.Companion = new Z7.a(null);
    }

    public b(char c, char c1, int v) {
        super();
        switch(v) {
            case 0x80000000: {
                throw new IllegalArgumentException("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
            }
            case 0: {
                throw new IllegalArgumentException("Step must be non-zero.");
            }
            default: {
                this.b = c;
                this.c = (char)d.getProgressionLastElement(c, c1, v);
                this.d = v;
            }
        }
    }

    // 去混淆评级： 低(30)
    @Override
    public boolean equals(Object object0) {
        return object0 instanceof b && (this.isEmpty() && ((b)object0).isEmpty() || this.b == ((b)object0).b && this.c == ((b)object0).c && this.d == ((b)object0).d);
    }

    public final char getFirst() {
        return this.b;
    }

    public final char getLast() {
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
        return this.d <= 0 ? A.compare(this.b, this.c) < 0 : A.compare(this.b, this.c) > 0;
    }

    @Override
    public Iterator iterator() {
        return this.iterator();
    }

    public e0 iterator() {
        return new c(this.b, this.c, this.d);
    }

    @Override
    public String toString() {
        return this.d <= 0 ? this.b + " downTo " + this.c + " step " + -this.d : this.b + ".." + this.c + " step " + this.d;
    }
}

