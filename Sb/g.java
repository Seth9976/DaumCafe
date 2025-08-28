package Sb;

import com.google.gson.TypeAdapter;
import com.google.gson.d;
import jeb.synthetic.TWR;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.external.retrofit.converter.ConvertException;
import okhttp3.H0;
import retrofit2.s;
import v6.b;

public final class g implements s {
    public static final int $stable = 8;
    public final d a;
    public final TypeAdapter b;

    public g(d d0, TypeAdapter typeAdapter0) {
        A.checkNotNullParameter(d0, "gson");
        A.checkNotNullParameter(typeAdapter0, "adapter");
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
        A.checkNotNullParameter(h00, "value");
        f f0 = new f(h00.charStream());
        try {
            try {
                b b0 = this.a.newJsonReader(f0);
                object0 = this.b.read(b0);
            }
            catch(Exception exception0) {
                throw new ConvertException(exception0, f0.recorded());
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

