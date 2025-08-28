package Z7;

import kotlin.f;

public final class v extends s implements j, z {
    public static final u Companion;
    public static final v e;

    static {
        v.Companion = new u(null);
        v.e = new v(1L, 0L);
    }

    public v(long v, long v1) {
        super(v, v1, 1L);
    }

    public static final v access$getEMPTY$cp() {
        return v.e;
    }

    public boolean contains(long v) {
        return this.getFirst() <= v && v <= this.getLast();
    }

    @Override  // Z7.j, Z7.z
    public boolean contains(Comparable comparable0) {
        return this.contains(((Number)comparable0).longValue());
    }

    // 去混淆评级： 低(30)
    @Override  // Z7.s
    public boolean equals(Object object0) {
        return object0 instanceof v && (this.isEmpty() && ((v)object0).isEmpty() || this.getFirst() == ((v)object0).getFirst() && this.getLast() == ((v)object0).getLast());
    }

    @Override  // Z7.z
    public Comparable getEndExclusive() {
        return this.getEndExclusive();
    }

    public Long getEndExclusive() {
        if(this.getLast() == 0x7FFFFFFFFFFFFFFFL) {
            throw new IllegalStateException("Cannot return the exclusive upper bound of a range that includes MAX_VALUE.");
        }
        return (long)(this.getLast() + 1L);
    }

    @f
    public static void getEndExclusive$annotations() {
    }

    @Override  // Z7.j
    public Comparable getEndInclusive() {
        return this.getEndInclusive();
    }

    public Long getEndInclusive() {
        return this.getLast();
    }

    @Override  // Z7.j, Z7.z
    public Comparable getStart() {
        return this.getStart();
    }

    public Long getStart() {
        return this.getFirst();
    }

    // 去混淆评级： 低(20)
    @Override  // Z7.s
    public int hashCode() {
        return this.isEmpty() ? -1 : ((int)(0x1FL * (this.getFirst() ^ this.getFirst() >>> 0x20) + (this.getLast() ^ this.getLast() >>> 0x20)));
    }

    @Override  // Z7.s, Z7.j, Z7.z
    public boolean isEmpty() {
        return this.getFirst() > this.getLast();
    }

    @Override  // Z7.s
    public String toString() {
        return this.getFirst() + ".." + this.getLast();
    }
}

