package coil.request;

import kotlinx.coroutines.L0;
import kotlinx.coroutines.b0;

public final class o implements d {
    public final b0 a;

    public o(b0 b00) {
        super();
        this.a = b00;
    }

    @Override  // coil.request.d
    public void dispose() {
        if(this.isDisposed()) {
            return;
        }
        L0.cancel$default(this.getJob(), null, 1, null);
    }

    @Override  // coil.request.d
    public b0 getJob() {
        return this.a;
    }

    @Override  // coil.request.d
    public boolean isDisposed() {
        return !this.getJob().isActive();
    }
}

