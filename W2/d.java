package w2;

import com.airbnb.lottie.G;

public final class d {
    public static G a;

    static {
        d.a = new c();
    }

    public d() {
        super();
    }

    public static void debug(String s) {
        ((c)d.a).debug(s);
    }

    public static void debug(String s, Throwable throwable0) {
        ((c)d.a).debug(s, throwable0);
    }

    public static void error(String s, Throwable throwable0) {
        ((c)d.a).error(s, throwable0);
    }

    public static void setInstance(G g0) {
        d.a = g0;
    }

    public static void warning(String s) {
        ((c)d.a).warning(s);
    }

    public static void warning(String s, Throwable throwable0) {
        ((c)d.a).warning(s, throwable0);
    }
}

