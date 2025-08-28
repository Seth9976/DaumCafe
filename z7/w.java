package Z7;

public final class w implements z {
    public final double b;
    public final double c;

    public w(double f, double f1) {
        super();
        this.b = f;
        this.c = f1;
    }

    public boolean contains(double f) {
        return f >= this.b && f < this.c;
    }

    @Override  // Z7.z
    public boolean contains(Comparable comparable0) {
        return this.contains(((Number)comparable0).doubleValue());
    }

    // 去混淆评级： 低(30)
    @Override
    public boolean equals(Object object0) {
        return object0 instanceof w && (this.isEmpty() && ((w)object0).isEmpty() || this.b == ((w)object0).b && this.c == ((w)object0).c);
    }

    @Override  // Z7.z
    public Comparable getEndExclusive() {
        return this.getEndExclusive();
    }

    public Double getEndExclusive() {
        return this.c;
    }

    @Override  // Z7.z
    public Comparable getStart() {
        return this.getStart();
    }

    public Double getStart() {
        return this.b;
    }

    // 去混淆评级： 低(20)
    @Override
    public int hashCode() {
        return this.isEmpty() ? -1 : Double.hashCode(this.b) * 0x1F + Double.hashCode(this.c);
    }

    @Override  // Z7.z
    public boolean isEmpty() {
        return this.b >= this.c;
    }

    @Override
    public String toString() {
        return this.b + "..<" + this.c;
    }
}

