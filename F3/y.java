package f3;

import Y5.i;
import java.io.OutputStream;

public abstract class y {
    public static final i a;

    static {
        y.a = i.builder().configureWith(h.CONFIG).build();
    }

    public static void encode(Object object0, OutputStream outputStream0) {
        y.a.encode(object0, outputStream0);
    }

    public static byte[] encode(Object object0) {
        return y.a.encode(object0);
    }
}

