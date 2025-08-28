package K2;

import W2.r;
import com.bumptech.glide.load.engine.X;

public class c implements X {
    public final Object b;

    public c(Object object0) {
        super();
        this.b = r.checkNotNull(object0);
    }

    @Override  // com.bumptech.glide.load.engine.X
    public final Object get() {
        return this.b;
    }

    @Override  // com.bumptech.glide.load.engine.X
    public Class getResourceClass() {
        return this.b.getClass();
    }

    @Override  // com.bumptech.glide.load.engine.X
    public final int getSize() {
        return 1;
    }

    @Override  // com.bumptech.glide.load.engine.X
    public void recycle() {
    }
}

