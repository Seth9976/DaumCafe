package P2;

import D2.r;
import L2.c;
import com.bumptech.glide.load.engine.X;

public final class d implements e {
    public d() {
        super();
    }

    @Override  // P2.e
    public X transcode(X x0, r r0) {
        return new c(W2.c.toBytes(((O2.e)x0.get()).getBuffer()));
    }
}

