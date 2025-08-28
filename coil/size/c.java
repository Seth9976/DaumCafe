package coil.size;

public final class c extends e {
    public final int px;

    public c(int v) {
        super(null);
        this.px = v;
        if(v <= 0) {
            throw new IllegalArgumentException("px must be > 0.");
        }
    }

    // 去混淆评级： 低(20)
    @Override
    public boolean equals(Object object0) {
        return this == object0 ? true : object0 instanceof c && this.px == ((c)object0).px;
    }

    @Override
    public int hashCode() {
        return this.px;
    }

    @Override
    public String toString() {
        return String.valueOf(this.px);
    }
}

