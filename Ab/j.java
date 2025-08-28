package Ab;

import java.util.concurrent.Callable;
import net.daum.android.cafe.db.g;
import net.daum.android.cafe.util.V;

public final class j implements Callable {
    public final int b;
    public final o c;

    public j(o o0, int v) {
        this.b = v;
        this.c = o0;
        super();
    }

    @Override
    public final Object call() {
        if(this.b != 0) {
            V.deleteTempFiles(this.c.a);
            return true;
        }
        o o0 = this.c;
        if(o0.l > -1) {
            g.getInstance().RemoveTempWriteArticle(o0.l);
        }
        V.deleteTempFiles(o0.a);
        return true;
    }
}

