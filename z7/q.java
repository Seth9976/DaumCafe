package Z7;

import kotlin.f;

public final class q extends n implements j, z {
    public static final p Companion;
    public static final q e;

    static {
        q.Companion = new p(null);
        q.e = new q(1, 0);
    }

    public q(int v, int v1) {
        super(v, v1, 1);
    }

    public static final q access$getEMPTY$cp() {
        return q.e;
    }

    public boolean contains(int v) {
        return this.getFirst() <= v && v <= this.getLast();
    }

    @Override  // Z7.j, Z7.z
    public boolean contains(Comparable comparable0) {
        return this.contains(((Number)comparable0).intValue());
    }

    // 去混淆评级： 低(30)
    @Override  // Z7.n
    public boolean equals(Object object0) {
        return object0 instanceof q && (this.isEmpty() && ((q)object0).isEmpty() || this.getFirst() == ((q)object0).getFirst() && this.getLast() == ((q)object0).getLast());
    }

    @Override  // Z7.z
    public Comparable getEndExclusive() {
        return this.getEndExclusive();
    }

    public Integer getEndExclusive() {
        if(this.getLast() == 0x7FFFFFFF) {
            throw new IllegalStateException("Cannot return the exclusive upper bound of a range that includes MAX_VALUE.");
        }
        return (int)(this.getLast() + 1);
    }

    @f
    public static void getEndExclusive$annotations() {
    }

    @Override  // Z7.j
    public Comparable getEndInclusive() {
        return this.getEndInclusive();
    }

    public Integer getEndInclusive() {
        return this.getLast();
    }

    @Override  // Z7.j, Z7.z
    public Comparable getStart() {
        return this.getStart();
    }

    public Integer getStart() {
        return this.getFirst();
    }

    // 去混淆评级： 低(20)
    @Override  // Z7.n
    public int hashCode() {
        return this.isEmpty() ? -1 : this.getFirst() * 0x1F + this.getLast();
    }

    @Override  // Z7.n, Z7.j, Z7.z
    public boolean isEmpty() {
        return this.getFirst() > this.getLast();
    }

    @Override  // Z7.n
    public String toString() {
        return this.getFirst() + ".." + this.getLast();
    }
}

