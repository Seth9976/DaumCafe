package X0;

public final class f {
    public final long denominator;
    public final long numerator;

    public f(double f) {
        this(((long)(f * 10000.0)), 10000L);
    }

    public f(long v, long v1) {
        super();
        if(v1 == 0L) {
            this.numerator = 0L;
            this.denominator = 1L;
            return;
        }
        this.numerator = v;
        this.denominator = v1;
    }

    public double calculate() {
        return ((double)this.numerator) / ((double)this.denominator);
    }

    @Override
    public String toString() {
        return this.numerator + "/" + this.denominator;
    }
}

