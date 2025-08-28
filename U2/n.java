package U2;

import android.view.animation.Animation;
import com.bumptech.glide.load.DataSource;

public final class n implements k {
    public final r a;
    public s b;

    public n(int v) {
        this(new m(v));
    }

    public n(r r0) {
        super();
        this.a = r0;
    }

    public n(Animation animation0) {
        this(new l(animation0));
    }

    @Override  // U2.k
    public j build(DataSource dataSource0, boolean z) {
        if(dataSource0 != DataSource.MEMORY_CACHE && z) {
            if(this.b == null) {
                this.b = new s(this.a);
            }
            return this.b;
        }
        return h.get();
    }
}

