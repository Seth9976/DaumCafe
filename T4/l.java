package t4;

public final class l {
    public final Object a;
    public final String b;

    public l(Object object0, String s) {
        super();
        this.a = object0;
        this.b = s;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof l ? this.a == ((l)object0).a && this.b.equals(((l)object0).b) : false;
    }

    @Override
    public int hashCode() {
        return this.b.hashCode() + System.identityHashCode(this.a) * 0x1F;
    }

    public String toIdString() {
        return this.b + "@" + System.identityHashCode(this.a);
    }
}

