package q2;

import androidx.collection.K;
import com.airbnb.lottie.j;

public final class g {
    public final K a;
    public static final g b;

    static {
        g.b = new g();
    }

    public g() {
        super();
        this.a = new K(20);
    }

    public void clear() {
        this.a.evictAll();
    }

    public j get(String s) {
        return s == null ? null : ((j)this.a.get(s));
    }

    public static g getInstance() {
        return g.b;
    }

    public void put(String s, j j0) {
        if(s == null) {
            return;
        }
        this.a.put(s, j0);
    }

    public void resize(int v) {
        this.a.resize(v);
    }
}

