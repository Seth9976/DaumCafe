package Hb;

import retrofit2.s;

public final class n implements s {
    public final int a;

    public n(int v) {
        this.a = v;
        super();
    }

    @Override  // retrofit2.s
    public final Object convert(Object object0) {
        if(this.a != 0) {
            return object0.toString();
        }
        return ((Boolean)object0).booleanValue() ? "Y" : "N";
    }
}

