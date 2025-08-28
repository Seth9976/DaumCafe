package androidx.work;

public final class v extends w {
    public final m a;

    public v() {
        this(m.EMPTY);
    }

    public v(m m0) {
        super();
        this.a = m0;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(object0 != null) {
            Class class0 = object0.getClass();
            return v.class == class0 ? this.a.equals(((v)object0).a) : false;
        }
        return false;
    }

    @Override  // androidx.work.w
    public m getOutputData() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.a.hashCode() + v.class.getName().hashCode() * 0x1F;
    }

    @Override
    public String toString() {
        return "Success {mOutputData=" + this.a + '}';
    }
}

