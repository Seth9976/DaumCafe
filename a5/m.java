package A5;

import F5.b;
import G5.d;
import G5.i;
import G5.x;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.C0;
import kotlinx.coroutines.L;

public final class m implements i {
    public static final m INSTANCE;

    static {
        m.INSTANCE = new m();
    }

    public m() {
        super();
    }

    @Override  // G5.i
    public Object create(d d0) {
        return this.create(d0);
    }

    public final L create(d d0) {
        Object object0 = d0.get(x.qualified(b.class, Executor.class));
        A.checkNotNullExpressionValue(object0, "c.get(Qualified.qualifie…a, Executor::class.java))");
        return C0.from(((Executor)object0));
    }
}

