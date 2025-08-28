package retrofit2;

import java.util.concurrent.CompletableFuture;

public final class n extends CompletableFuture {
    public final h b;

    public n(h h0) {
        super();
        this.b = h0;
    }

    @Override
    public boolean cancel(boolean z) {
        if(z) {
            this.b.cancel();
        }
        return super.cancel(z);
    }
}

