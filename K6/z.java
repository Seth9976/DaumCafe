package k6;

import Y5.i;
import java.io.OutputStream;

public abstract class z {
    public static final i a;

    static {
        z.a = i.builder().configureWith(d.CONFIG).build();
    }

    public static void encode(Object object0, OutputStream outputStream0) {
        z.a.encode(object0, outputStream0);
    }

    public static byte[] encode(Object object0) {
        return z.a.encode(object0);
    }
}

