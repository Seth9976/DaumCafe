package qe;

import com.google.gson.JsonIOException;
import com.google.gson.TypeAdapter;
import com.google.gson.d;
import com.google.gson.stream.JsonToken;
import java.io.Reader;
import jeb.synthetic.TWR;
import okhttp3.H0;
import retrofit2.s;
import v6.b;

public final class c implements s {
    public final d a;
    public final TypeAdapter b;

    public c(d d0, TypeAdapter typeAdapter0) {
        super();
        this.a = d0;
        this.b = typeAdapter0;
    }

    @Override  // retrofit2.s
    public Object convert(Object object0) {
        return this.convert(((H0)object0));
    }

    public Object convert(H0 h00) {
        Object object0;
        Reader reader0 = h00.charStream();
        b b0 = this.a.newJsonReader(reader0);
        try {
            object0 = this.b.read(b0);
            if(b0.peek() != JsonToken.END_DOCUMENT) {
                throw new JsonIOException("JSON document was not fully consumed.");
            }
        }
        catch(Throwable throwable0) {
            TWR.safeClose$NT(h00, throwable0);
            throw throwable0;
        }
        h00.close();
        return object0;
    }
}

