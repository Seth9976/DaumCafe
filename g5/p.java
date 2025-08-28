package G5;

import androidx.compose.animation.j0;

public final class p {
    public final x a;
    public final int b;
    public final int c;

    public p(int v, int v1, Class class0) {
        this(x.unqualified(class0), v, v1);
    }

    public p(x x0, int v, int v1) {
        super();
        this.a = (x)v.checkNotNull(x0, "Null dependency anInterface.");
        this.b = v;
        this.c = v1;
    }

    public static p deferred(x x0) {
        return new p(x0, 0, 2);
    }

    public static p deferred(Class class0) {
        return new p(0, 2, class0);
    }

    // 去混淆评级： 低(20)
    @Override
    public boolean equals(Object object0) {
        return object0 instanceof p && this.a.equals(((p)object0).a) && this.b == ((p)object0).b && this.c == ((p)object0).c;
    }

    public x getInterface() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003 ^ this.b) * 1000003 ^ this.c;
    }

    public boolean isDeferred() {
        return this.c == 2;
    }

    public boolean isDirectInjection() {
        return this.c == 0;
    }

    public boolean isRequired() {
        return this.b == 1;
    }

    public boolean isSet() {
        return this.b == 2;
    }

    @Deprecated
    public static p optional(Class class0) {
        return new p(0, 0, class0);
    }

    public static p optionalProvider(x x0) {
        return new p(x0, 0, 1);
    }

    public static p optionalProvider(Class class0) {
        return new p(0, 1, class0);
    }

    public static p required(x x0) {
        return new p(x0, 1, 0);
    }

    public static p required(Class class0) {
        return new p(1, 0, class0);
    }

    public static p requiredProvider(x x0) {
        return new p(x0, 1, 1);
    }

    public static p requiredProvider(Class class0) {
        return new p(1, 1, class0);
    }

    public static p setOf(x x0) {
        return new p(x0, 2, 0);
    }

    public static p setOf(Class class0) {
        return new p(2, 0, class0);
    }

    public static p setOfProvider(x x0) {
        return new p(x0, 2, 1);
    }

    public static p setOfProvider(Class class0) {
        return new p(2, 1, class0);
    }

    @Override
    public String toString() {
        String s;
        StringBuilder stringBuilder0 = new StringBuilder("Dependency{anInterface=");
        stringBuilder0.append(this.a);
        stringBuilder0.append(", type=");
        int v = this.b;
        if(v == 1) {
            s = "required";
        }
        else {
            s = v == 0 ? "optional" : "set";
        }
        stringBuilder0.append(s);
        stringBuilder0.append(", injection=");
        int v1 = this.c;
        switch(v1) {
            case 0: {
                return j0.r(stringBuilder0, "direct", "}");
            }
            case 1: {
                return j0.r(stringBuilder0, "provider", "}");
            }
            default: {
                if(v1 != 2) {
                    throw new AssertionError("Unsupported injection: " + v1);
                }
                return j0.r(stringBuilder0, "deferred", "}");
            }
        }
    }
}

