package U2;

import com.bumptech.glide.load.DataSource;

public final class o implements k {
    public q a;

    public o(p p0) {
        super();
    }

    @Override  // U2.k
    public j build(DataSource dataSource0, boolean z) {
        if(dataSource0 != DataSource.MEMORY_CACHE && z) {
            if(this.a == null) {
                this.a = new q(null);
            }
            return this.a;
        }
        return h.get();
    }
}

