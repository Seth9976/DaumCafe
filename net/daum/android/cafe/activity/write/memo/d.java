package net.daum.android.cafe.activity.write.memo;

import java.util.concurrent.Callable;
import net.daum.android.cafe.db.g;

public final class d implements Callable {
    public final int b;

    public d(int v) {
        super();
        this.b = v;
    }

    @Override
    public final Object call() {
        g.getInstance().RemoveTempWriteArticle(this.b);
        return true;
    }
}

