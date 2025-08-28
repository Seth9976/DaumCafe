package G5;

public final class x {
    public final Class a;
    public final Class b;

    public x(Class class0, Class class1) {
        super();
        this.a = class0;
        this.b = class1;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(object0 != null) {
            Class class0 = object0.getClass();
            return x.class == class0 && this.b.equals(((x)object0).b) ? this.a.equals(((x)object0).a) : false;
        }
        return false;
    }

    @Override
    public int hashCode() {
        return this.a.hashCode() + this.b.hashCode() * 0x1F;
    }

    public static x qualified(Class class0, Class class1) {
        return new x(class0, class1);
    }

    @Override
    public String toString() {
        return this.a == w.class ? this.b.getName() : "@" + this.a.getName() + " " + this.b.getName();
    }

    public static x unqualified(Class class0) {
        return new x(w.class, class0);
    }
}

