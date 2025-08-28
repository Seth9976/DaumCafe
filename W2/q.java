package W2;

public final class q {
    public Class a;
    public Class b;
    public Class c;

    public q() {
        super();
    }

    public q(Class class0, Class class1) {
        super();
        this.set(class0, class1);
    }

    public q(Class class0, Class class1, Class class2) {
        super();
        this.set(class0, class1, class2);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(object0 != null) {
            Class class0 = object0.getClass();
            if(q.class != class0 || !this.a.equals(((q)object0).a)) {
                return false;
            }
            return this.b.equals(((q)object0).b) ? t.bothNullOrEqual(this.c, ((q)object0).c) : false;
        }
        return false;
    }

    @Override
    public int hashCode() {
        int v = this.a.hashCode();
        int v1 = this.b.hashCode();
        return this.c == null ? (v1 + v * 0x1F) * 0x1F : (v1 + v * 0x1F) * 0x1F + this.c.hashCode();
    }

    public void set(Class class0, Class class1) {
        this.set(class0, class1, null);
    }

    public void set(Class class0, Class class1, Class class2) {
        this.a = class0;
        this.b = class1;
        this.c = class2;
    }

    @Override
    public String toString() {
        return "MultiClassKey{first=" + this.a + ", second=" + this.b + '}';
    }
}

