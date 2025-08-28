package hd;

import U7.a;
import U7.l;
import kotlin.L;
import net.daum.android.cafe.v5.domain.model.RecentShotQueryModel;

public final class g implements a {
    public final int b;
    public final l c;
    public final RecentShotQueryModel d;

    public g(l l0, RecentShotQueryModel recentShotQueryModel0, int v) {
        this.b = v;
        this.c = l0;
        this.d = recentShotQueryModel0;
        super();
    }

    @Override  // U7.a
    public final Object invoke() {
        if(this.b != 0) {
            String s = this.d.getQuery();
            this.c.invoke(s);
            return L.INSTANCE;
        }
        String s1 = this.d.getQuery();
        this.c.invoke(s1);
        return L.INSTANCE;
    }
}

