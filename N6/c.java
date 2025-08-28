package n6;

import java.util.HashSet;

public final class c {
    public final HashSet a;
    public static volatile c b;

    public c() {
        super();
        this.a = new HashSet();
    }

    public static c getInstance() {
        c c0 = c.b;
        if(c0 == null) {
            Class class0 = c.class;
            __monitor_enter(class0);
            try {
                c0 = c.b;
                if(c0 == null) {
                    c0 = new c();
                    c.b = c0;
                }
            }
            catch(Throwable throwable0) {
                __monitor_exit(class0);
                throw throwable0;
            }
            __monitor_exit(class0);
        }
        return c0;
    }

    public void registerVersion(String s, String s1) {
        HashSet hashSet0 = this.a;
        __monitor_enter(hashSet0);
        try {
            a a0 = new a(s, s1);
            this.a.add(a0);
        }
        catch(Throwable throwable0) {
            __monitor_exit(hashSet0);
            throw throwable0;
        }
        __monitor_exit(hashSet0);
    }
}

