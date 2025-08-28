package retrofit2;

import java.util.concurrent.CompletableFuture;

public final class o implements k {
    public final CompletableFuture b;

    public o(p p0, CompletableFuture completableFuture0) {
        super();
        this.b = completableFuture0;
    }

    @Override  // retrofit2.k
    public void onFailure(h h0, Throwable throwable0) {
        this.b.completeExceptionally(throwable0);
    }

    @Override  // retrofit2.k
    public void onResponse(h h0, d0 d00) {
        this.b.complete(d00);
    }
}

