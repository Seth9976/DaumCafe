package retrofit2;

import java.lang.reflect.Type;
import java.util.concurrent.Executor;

public final class t implements j {
    public final Type a;
    public final Executor b;

    public t(Type type0, Executor executor0) {
        super();
        this.a = type0;
        this.b = executor0;
    }

    @Override  // retrofit2.j
    public Object adapt(h h0) {
        return this.adapt(h0);
    }

    public h adapt(h h0) {
        Executor executor0 = this.b;
        return executor0 != null ? new v(executor0, h0) : h0;
    }

    @Override  // retrofit2.j
    public Type responseType() {
        return this.a;
    }
}

