package androidx.work;

public abstract class z {
    public static final Object a;
    public static volatile z b;

    static {
        z.a = new Object();
    }

    public z(int v) {
        super();
    }

    public abstract void debug(String arg1, String arg2);

    public abstract void debug(String arg1, String arg2, Throwable arg3);

    public abstract void error(String arg1, String arg2);

    public abstract void error(String arg1, String arg2, Throwable arg3);

    public static z get() {
        Object object0 = z.a;
        __monitor_enter(object0);
        try {
            if(z.b == null) {
                z.b = new y(3);
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
        return z.b;
    }

    public abstract void info(String arg1, String arg2);

    public abstract void info(String arg1, String arg2, Throwable arg3);

    public static void setLogger(z z0) {
        __monitor_enter(z.a);
        z.b = z0;
        __monitor_exit(z.a);
    }

    public static String tagWithPrefix(String s) {
        StringBuilder stringBuilder0 = new StringBuilder(23);
        stringBuilder0.append("WM-");
        if(s.length() >= 20) {
            stringBuilder0.append(s.substring(0, 20));
            return stringBuilder0.toString();
        }
        stringBuilder0.append(s);
        return stringBuilder0.toString();
    }

    public abstract void verbose(String arg1, String arg2);

    public abstract void verbose(String arg1, String arg2, Throwable arg3);

    public abstract void warning(String arg1, String arg2);

    public abstract void warning(String arg1, String arg2, Throwable arg3);
}

