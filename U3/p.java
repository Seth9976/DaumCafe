package U3;

public final class p {
    public final long a;
    public final long b;

    public p(long v, long v1) {
        super();
        this.a = v;
        this.b = v1;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(object0 != null) {
            Class class0 = object0.getClass();
            return p.class == class0 && (this.a == ((p)object0).a && this.b == ((p)object0).b);
        }
        return false;
    }

    @Override
    public int hashCode() {
        return ((int)this.a) * 0x1F + ((int)this.b);
    }
}

