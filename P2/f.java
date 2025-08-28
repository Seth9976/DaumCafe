package P2;

public final class f {
    public final Class a;
    public final Class b;
    public final e c;

    public f(Class class0, Class class1, e e0) {
        super();
        this.a = class0;
        this.b = class1;
        this.c = e0;
    }

    // 去混淆评级： 低(20)
    public boolean handles(Class class0, Class class1) {
        return this.a.isAssignableFrom(class0) && class1.isAssignableFrom(this.b);
    }
}

