package n3;

import f3.E;
import f3.u;

public abstract class m {
    public m() {
        super();
    }

    public static m create(long v, E e0, u u0) {
        return new b(v, e0, u0);
    }

    public abstract u getEvent();

    public abstract long getId();

    public abstract E getTransportContext();
}

