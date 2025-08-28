package Z7;

import kotlin.f;
import kotlin.jvm.internal.A;

public final class e extends b implements j, z {
    public static final d Companion;
    public static final e e;

    static {
        e.Companion = new d(null);
        e.e = new e('\u0001', '\u0000');
    }

    public e(char c, char c1) {
        super(c, c1, 1);
    }

    public static final e access$getEMPTY$cp() {
        return e.e;
    }

    public boolean contains(char c) {
        return A.compare(this.getFirst(), c) <= 0 && A.compare(c, this.getLast()) <= 0;
    }

    @Override  // Z7.j, Z7.z
    public boolean contains(Comparable comparable0) {
        return this.contains(((Character)comparable0).charValue());
    }

    // 去混淆评级： 低(30)
    @Override  // Z7.b
    public boolean equals(Object object0) {
        return object0 instanceof e && (this.isEmpty() && ((e)object0).isEmpty() || this.getFirst() == ((e)object0).getFirst() && this.getLast() == ((e)object0).getLast());
    }

    public Character getEndExclusive() {
        if(this.getLast() == 0xFFFF) {
            throw new IllegalStateException("Cannot return the exclusive upper bound of a range that includes MAX_VALUE.");
        }
        return Character.valueOf(((char)(this.getLast() + 1)));
    }

    @Override  // Z7.z
    public Comparable getEndExclusive() {
        return this.getEndExclusive();
    }

    @f
    public static void getEndExclusive$annotations() {
    }

    public Character getEndInclusive() {
        return Character.valueOf(this.getLast());
    }

    @Override  // Z7.j
    public Comparable getEndInclusive() {
        return this.getEndInclusive();
    }

    public Character getStart() {
        return Character.valueOf(this.getFirst());
    }

    @Override  // Z7.j, Z7.z
    public Comparable getStart() {
        return this.getStart();
    }

    // 去混淆评级： 低(20)
    @Override  // Z7.b
    public int hashCode() {
        return this.isEmpty() ? -1 : this.getFirst() * 0x1F + this.getLast();
    }

    @Override  // Z7.b, Z7.j, Z7.z
    public boolean isEmpty() {
        return A.compare(this.getFirst(), this.getLast()) > 0;
    }

    @Override  // Z7.b
    public String toString() {
        return this.getFirst() + ".." + this.getLast();
    }
}

