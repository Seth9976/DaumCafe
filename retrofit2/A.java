package retrofit2;

import jeb.synthetic.TWR;
import okhttp3.H0;
import okio.l;

public final class a implements s {
    public static final a a;

    static {
        a.a = new a();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // retrofit2.s
    public Object convert(Object object0) {
        return this.convert(((H0)object0));
    }

    public H0 convert(H0 h00) {
        H0 h01;
        try {
            l l0 = new l();
            h00.source().readAll(l0);
            h01 = H0.create(h00.contentType(), h00.contentLength(), l0);
        }
        catch(Throwable throwable0) {
            TWR.safeClose$NT(h00, throwable0);
            throw throwable0;
        }
        h00.close();
        return h01;
    }
}

