package androidx.work;

import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0002\b\u0004\b\u0087\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001A\u00020\u00072\u0006\u0010\u0006\u001A\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000F\u0010\u000B\u001A\u00020\nH\u0016¢\u0006\u0004\b\u000B\u0010\fj\u0002\b\r¨\u0006\u000E"}, d2 = {"Landroidx/work/DirectExecutor;", "", "Ljava/util/concurrent/Executor;", "<init>", "(Ljava/lang/String;I)V", "Ljava/lang/Runnable;", "command", "Lkotlin/L;", "execute", "(Ljava/lang/Runnable;)V", "", "toString", "()Ljava/lang/String;", "INSTANCE", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
public final class DirectExecutor extends Enum implements Executor {
    private static final DirectExecutor[] $VALUES;
    public static final enum DirectExecutor INSTANCE;

    private static final DirectExecutor[] $values() [...] // Inlined contents

    static {
        DirectExecutor.INSTANCE = new DirectExecutor("INSTANCE", 0);
        DirectExecutor.$VALUES = new DirectExecutor[]{DirectExecutor.INSTANCE};
    }

    private DirectExecutor(String s, int v) {
        super(s, v);
    }

    @Override
    public void execute(Runnable runnable0) {
        A.checkNotNullParameter(runnable0, "command");
        runnable0.run();
    }

    @Override
    public String toString() {
        return "DirectExecutor";
    }

    public static DirectExecutor valueOf(String s) {
        return (DirectExecutor)Enum.valueOf(DirectExecutor.class, s);
    }

    public static DirectExecutor[] values() {
        return (DirectExecutor[])DirectExecutor.$VALUES.clone();
    }
}

