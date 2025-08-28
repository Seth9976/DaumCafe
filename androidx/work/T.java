package androidx.work;

public final class t extends w {
    public final m a;

    public t() {
        this(m.EMPTY);
    }

    public t(m m0) {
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
            return t.class == class0 ? this.a.equals(((t)object0).a) : false;
        }
        return false;
    }

    @Override  // androidx.work.w
    public m getOutputData() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.a.hashCode() + t.class.getName().hashCode() * 0x1F;
    }

    @Override
    public String toString() {
        return "Failure {mOutputData=" + this.a + '}';
    }
}

