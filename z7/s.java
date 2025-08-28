package Z7;

import P7.d;
import V7.a;
import java.util.Iterator;
import kotlin.collections.B0;

public class s implements a, Iterable {
    public static final r Companion;
    public final long b;
    public final long c;
    public final long d;

    static {
        s.Companion = new r(null);
    }

    public s(long v, long v1, long v2) {
        super();
        if(v2 == 0L) {
            throw new IllegalArgumentException("Step must be non-zero.");
        }
        if(v2 == 0x8000000000000000L) {
            throw new IllegalArgumentException("Step must be greater than Long.MIN_VALUE to avoid overflow on negation.");
        }
        this.b = v;
        this.c = d.getProgressionLastElement(v, v1, v2);
        this.d = v2;
    }

    // 去混淆评级： 低(30)
    @Override
    public boolean equals(Object object0) {
        return object0 instanceof s && (this.isEmpty() && ((s)object0).isEmpty() || this.b == ((s)object0).b && this.c == ((s)object0).c && this.d == ((s)object0).d);
    }

    public final long getFirst() {
        return this.b;
    }

    public final long getLast() {
        return this.c;
    }

    public final long getStep() {
        return this.d;
    }

    // 去混淆评级： 低(20)
    @Override
    public int hashCode() {
        return this.isEmpty() ? -1 : ((int)(((this.b ^ this.b >>> 0x20) * 0x1FL + (this.c ^ this.c >>> 0x20)) * 0x1FL + (this.d ^ this.d >>> 0x20)));
    }

    public boolean isEmpty() {
        return Long.compare(this.d, 0L) <= 0 ? this.b < this.c : this.b > this.c;
    }

    @Override
    public Iterator iterator() {
        return this.iterator();
    }

    public B0 iterator() {
        return new t(this.b, this.c, this.d);
    }

    @Override
    public String toString() {
        return Long.compare(this.d, 0L) <= 0 ? this.b + " downTo " + this.c + " step " + -this.d : this.b + ".." + this.c + " step " + this.d;
    }
}

