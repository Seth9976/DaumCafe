package androidx.work.impl;

import U7.l;
import androidx.work.impl.model.K;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/work/impl/model/K;", "spec", "", "invoke", "(Landroidx/work/impl/model/K;)Ljava/lang/String;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class WorkerUpdater.updateWorkImpl.type.1 extends Lambda implements l {
    public static final WorkerUpdater.updateWorkImpl.type.1 INSTANCE;

    static {
        WorkerUpdater.updateWorkImpl.type.1.INSTANCE = new WorkerUpdater.updateWorkImpl.type.1();
    }

    public WorkerUpdater.updateWorkImpl.type.1() {
        super(1);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(((K)object0));
    }

    public final String invoke(K k0) {
        A.checkNotNullParameter(k0, "spec");
        return k0.isPeriodic() ? "Periodic" : "OneTime";
    }
}

