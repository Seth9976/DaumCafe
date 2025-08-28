package Z7;

public final class x implements z {
    public final float b;
    public final float c;

    public x(float f, float f1) {
        super();
        this.b = f;
        this.c = f1;
    }

    public boolean contains(float f) {
        return f >= this.b && f < this.c;
    }

    @Override  // Z7.z
    public boolean contains(Comparable comparable0) {
        return this.contains(((Number)comparable0).floatValue());
    }

    // 去混淆评级： 低(30)
    @Override
    public boolean equals(Object object0) {
        return object0 instanceof x && (this.isEmpty() && ((x)object0).isEmpty() || this.b == ((x)object0).b && this.c == ((x)object0).c);
    }

    @Override  // Z7.z
    public Comparable getEndExclusive() {
        return this.getEndExclusive();
    }

    public Float getEndExclusive() {
        return this.c;
    }

    @Override  // Z7.z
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

    @Override  // Z7.z
    public boolean isEmpty() {
        return this.b >= this.c;
    }

    @Override
    public String toString() {
        return this.b + "..<" + this.c;
    }
}

