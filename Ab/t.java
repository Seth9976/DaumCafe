package Ab;

import java.util.concurrent.Callable;
import net.daum.android.cafe.model.write.TempWriteArticle;

public final class t implements Callable {
    public final int b;
    public final u c;
    public final TempWriteArticle d;

    public t(u u0, TempWriteArticle tempWriteArticle0, int v) {
        this.b = v;
        this.c = u0;
        this.d = tempWriteArticle0;
        super();
    }

    @Override
    public final Object call() {
        return this.c.a.saveTempWriteArticle(this.d);
    }
}

