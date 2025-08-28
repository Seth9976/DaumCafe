package Z7;

public final class f implements h {
    public final double b;
    public final double c;

    public f(double f, double f1) {
        super();
        this.b = f;
        this.c = f1;
    }

    public boolean contains(double f) {
        return f >= this.b && f <= this.c;
    }

    @Override  // Z7.h
    public boolean contains(Comparable comparable0) {
        return this.contains(((Number)comparable0).doubleValue());
    }

    // 去混淆评级： 低(30)
    @Override
    public boolean equals(Object object0) {
        return object0 instanceof f && (this.isEmpty() && ((f)object0).isEmpty() || this.b == ((f)object0).b && this.c == ((f)object0).c);
    }

    @Override  // Z7.h
    public Comparable getEndInclusive() {
        return this.getEndInclusive();
    }

    public Double getEndInclusive() {
        return this.c;
    }

    @Override  // Z7.h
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

    @Override  // Z7.h
    public boolean isEmpty() {
        return this.b > this.c;
    }

    public boolean lessThanOrEquals(double f, double f1) {
        return f <= f1;
    }

    @Override  // Z7.h
    public boolean lessThanOrEquals(Comparable comparable0, Comparable comparable1) {
        return this.lessThanOrEquals(((Number)comparable0).doubleValue(), ((Number)comparable1).doubleValue());
    }

    @Override
    public String toString() {
        return this.b + ".." + this.c;
    }
}

