package j6;

import G5.d;
import G5.i;
import G5.x;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.C0;
import kotlinx.coroutines.L;

public final class e implements i {
    public static final e INSTANCE;

    static {
        e.INSTANCE = new e();
    }

    public e() {
        super();
    }

    @Override  // G5.i
    public Object create(d d0) {
        return this.create(d0);
    }

    public final L create(d d0) {
        Object object0 = d0.get(x.qualified(F5.d.class, Executor.class));
        A.checkNotNullExpressionValue(object0, "c.get(Qualified.qualifie…a, Executor::class.java))");
        return C0.from(((Executor)object0));
    }
}

