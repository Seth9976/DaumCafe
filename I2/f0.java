package I2;

public final class f0 {
    public final Class a;
    public final Class b;
    public final Y c;

    public f0(Class class0, Class class1, Y y0) {
        super();
        this.a = class0;
        this.b = class1;
        this.c = y0;
    }

    public boolean handles(Class class0) {
        return this.a.isAssignableFrom(class0);
    }

    // 去混淆评级： 低(20)
    public boolean handles(Class class0, Class class1) {
        return this.handles(class0) && this.b.isAssignableFrom(class1);
    }
}

