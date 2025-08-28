package retrofit2;

import java.lang.reflect.Type;
import java.util.concurrent.CompletableFuture;

public final class m implements j {
    public final Type a;

    public m(Type type0) {
        super();
        this.a = type0;
    }

    @Override  // retrofit2.j
    public Object adapt(h h0) {
        return this.adapt(h0);
    }

    public CompletableFuture adapt(h h0) {
        CompletableFuture completableFuture0 = new n(h0);
        h0.enqueue(new l(this, completableFuture0));
        return completableFuture0;
    }

    @Override  // retrofit2.j
    public Type responseType() {
        return this.a;
    }
}

