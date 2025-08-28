package X5;

import V5.a;
import java.io.IOException;
import java.io.StringWriter;
import java.io.Writer;

public final class c implements a {
    public final e a;

    public c(e e0) {
        super();
        this.a = e0;
    }

    @Override  // V5.a
    public String encode(Object object0) {
        StringWriter stringWriter0 = new StringWriter();
        try {
            this.encode(object0, stringWriter0);
        }
        catch(IOException unused_ex) {
        }
        return stringWriter0.toString();
    }

    @Override  // V5.a
    public void encode(Object object0, Writer writer0) {
        f f0 = new f(writer0, this.a.a, this.a.b, this.a.c, this.a.d);
        f0.a(object0, false);
        f0.b();
        f0.c.flush();
    }
}

