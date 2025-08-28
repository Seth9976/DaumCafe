package qe;

import com.google.gson.TypeAdapter;
import com.google.gson.d;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import okhttp3.B0;
import okhttp3.j0;
import okio.ByteString;
import okio.l;
import retrofit2.s;
import v6.c;

public final class b implements s {
    public final d a;
    public final TypeAdapter b;
    public static final j0 c;
    public static final Charset d;

    static {
        b.c = j0.get("application/json; charset=UTF-8");
        b.d = Charset.forName("UTF-8");
    }

    public b(d d0, TypeAdapter typeAdapter0) {
        super();
        this.a = d0;
        this.b = typeAdapter0;
    }

    @Override  // retrofit2.s
    public Object convert(Object object0) {
        return this.convert(object0);
    }

    public B0 convert(Object object0) {
        l l0 = new l();
        OutputStreamWriter outputStreamWriter0 = new OutputStreamWriter(l0.outputStream(), b.d);
        c c0 = this.a.newJsonWriter(outputStreamWriter0);
        this.b.write(c0, object0);
        c0.close();
        ByteString byteString0 = l0.readByteString();
        return B0.create(b.c, byteString0);
    }
}

