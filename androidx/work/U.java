package androidx.work;

public final class u extends w {
    public u() {
        super();
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(object0 != null) {
            Class class0 = object0.getClass();
            return u.class == class0;
        }
        return false;
    }

    @Override  // androidx.work.w
    public m getOutputData() {
        return m.EMPTY;
    }

    @Override
    public int hashCode() {
        return u.class.getName().hashCode();
    }

    @Override
    public String toString() {
        return "Retry";
    }
}

