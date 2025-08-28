package G5;

import c6.c;

public final class r implements c {
    public volatile Object a;
    public volatile c b;
    public static final Object c;

    static {
        r.c = new Object();
    }

    public r(c c0) {
        super();
        this.a = r.c;
        this.b = c0;
    }

    @Override  // c6.c
    public Object get() {
        Object object0 = this.a;
        Object object1 = r.c;
        if(object0 == object1) {
            __monitor_enter(this);
            try {
                object0 = this.a;
                if(object0 == object1) {
                    object0 = this.b.get();
                    this.a = object0;
                    this.b = null;
                }
            }
            catch(Throwable throwable0) {
                __monitor_exit(this);
                throw throwable0;
            }
            __monitor_exit(this);
        }
        return object0;
    }
}

