package Z7;

public final class g implements h {
    public final float b;
    public final float c;

    public g(float f, float f1) {
        super();
        this.b = f;
        this.c = f1;
    }

    public boolean contains(float f) {
        return f >= this.b && f <= this.c;
    }

    @Override  // Z7.h
    public boolean contains(Comparable comparable0) {
        return this.contains(((Number)comparable0).floatValue());
    }

    // 去混淆评级： 低(30)
    @Override
    public boolean equals(Object object0) {
        return object0 instanceof g && (this.isEmpty() && ((g)object0).isEmpty() || this.b == ((g)object0).b && this.c == ((g)object0).c);
    }

    @Override  // Z7.h
    public Comparable getEndInclusive() {
        return this.getEndInclusive();
    }

    public Float getEndInclusive() {
        return this.c;
    }

    @Override  // Z7.h
    public Comparable getStart() {
        return this.getStart();
    }

    public Float getStart() {
        return this.b;
    }

    // 去混淆评级： 低(20)
    @Override
    public int hashCode() {
        return this.isEmpty() ? -1 : Float.hashCode(this.b) * 0x1F + Float.hashCode(this.c);
    }

    @Override  // Z7.h
    public boolean isEmpty() {
        return this.b > this.c;
    }

    public boolean lessThanOrEquals(float f, float f1) {
        return f <= f1;
    }

    @Override  // Z7.h
    public boolean lessThanOrEquals(Comparable comparable0, Comparable comparable1) {
        return this.lessThanOrEquals(((Number)comparable0).floatValue(), ((Number)comparable1).floatValue());
    }

    @Override
    public String toString() {
        return this.b + ".." + this.c;
    }
}

