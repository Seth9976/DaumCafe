package androidx.compose.animation.core;

public final class v {
    public static final int $stable = 8;
    public double a;
    public double b;

    public v(double f, double f1) {
        super();
        this.a = f;
        this.b = f1;
    }

    public final v copy(double f, double f1) {
        return new v(f, f1);
    }

    public static v copy$default(v v0, double f, double f1, int v1, Object object0) {
        if((v1 & 1) != 0) {
            f = v0.a;
        }
        if((v1 & 2) != 0) {
            f1 = v0.b;
        }
        return v0.copy(f, f1);
    }

    public final v div(double f) {
        this.a /= f;
        this.b /= f;
        return this;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof v)) {
            return false;
        }
        return Double.compare(this.a, ((v)object0).a) == 0 ? Double.compare(this.b, ((v)object0).b) == 0 : false;
    }

    public final double getImaginary() {
        return this.b;
    }

    public final double getReal() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return Double.hashCode(this.b) + Double.hashCode(this.a) * 0x1F;
    }

    public final v minus(double f) {
        this.a += -f;
        return this;
    }

    public final v minus(v v0) {
        v0.a *= -1.0;
        v0.b *= -1.0;
        this.a = v0.getReal() + this.a;
        this.b = v0.getImaginary() + this.b;
        return this;
    }

    public final v plus(double f) {
        this.a += f;
        return this;
    }

    public final v plus(v v0) {
        this.a = v0.getReal() + this.a;
        this.b = v0.getImaginary() + this.b;
        return this;
    }

    public final v times(double f) {
        this.a *= f;
        this.b *= f;
        return this;
    }

    public final v times(v v0) {
        this.a = v0.getReal() * this.getReal() - v0.getImaginary() * this.getImaginary();
        this.b = this.getImaginary() * v0.getReal() + v0.getImaginary() * this.getReal();
        return this;
    }

    @Override
    public String toString() {
        return "ComplexDouble(_real=" + this.a + ", _imaginary=" + this.b + ')';
    }

    public final v unaryMinus() {
        this.a *= -1.0;
        this.b *= -1.0;
        return this;
    }
}

