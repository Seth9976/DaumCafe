package Y5;

import V5.e;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.HashMap;

public final class i {
    public final HashMap a;
    public final HashMap b;
    public final e c;

    public i(HashMap hashMap0, HashMap hashMap1, e e0) {
        super();
        this.a = hashMap0;
        this.b = hashMap1;
        this.c = e0;
    }

    public static h builder() {
        return new h();
    }

    public void encode(Object object0, OutputStream outputStream0) {
        new g(outputStream0, this.a, this.b, this.c).g(object0);
    }

    public byte[] encode(Object object0) {
        ByteArrayOutputStream byteArrayOutputStream0 = new ByteArrayOutputStream();
        try {
            this.encode(object0, byteArrayOutputStream0);
        }
        catch(IOException unused_ex) {
        }
        return byteArrayOutputStream0.toByteArray();
    }
}

