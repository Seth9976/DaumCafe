package g7;

import I7.a;
import com.kakao.kandinsky.history.HistoryDatabase;
import dagger.internal.b;
import dagger.internal.d;
import dagger.internal.e;
import kotlin.jvm.internal.A;

public final class i implements b {
    public final h a;
    public final a b;

    public i(h h0, e e0) {
        super();
        this.a = h0;
        this.b = e0;
    }

    @Override  // dagger.internal.b
    public final Object get() {
        HistoryDatabase historyDatabase0 = (HistoryDatabase)this.b.get();
        this.a.getClass();
        A.checkNotNullParameter(historyDatabase0, "database");
        return (t7.b)d.checkNotNullFromProvides(historyDatabase0.a());
    }
}

