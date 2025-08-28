package retrofit2;

import java.util.concurrent.CompletableFuture;

public final class l implements k {
    public final CompletableFuture b;

    public l(m m0, CompletableFuture completableFuture0) {
        super();
        this.b = completableFuture0;
    }

    @Override  // retrofit2.k
    public void onFailure(h h0, Throwable throwable0) {
        this.b.completeExceptionally(throwable0);
    }

    @Override  // retrofit2.k
    public void onResponse(h h0, d0 d00) {
        CompletableFuture completableFuture0 = this.b;
        if(d00.isSuccessful()) {
            completableFuture0.complete(d00.body());
            return;
        }
        completableFuture0.completeExceptionally(new HttpException(d00));
    }
}

