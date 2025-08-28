package r3;

public final class g {
    public boolean a;
    public final O listener;

    public g(O o0) {
        super();
        this.listener = o0;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(object0 != null) {
            Class class0 = object0.getClass();
            return g.class == class0 ? this.listener.equals(((g)object0).listener) : false;
        }
        return false;
    }

    @Override
    public int hashCode() {
        return this.listener.hashCode();
    }

    public void invoke(h h0) {
        if(!this.a) {
            h0.invokeListener(this.listener);
        }
    }

    public void release() {
        this.a = true;
    }
}

