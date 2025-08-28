package kotlin.io.path;

import U7.q;
import java.nio.file.Path;
import kotlin.jvm.internal.A;

public final class r implements q {
    public static final r INSTANCE;

    static {
        r.INSTANCE = new r();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // U7.q
    public Object invoke(Object object0, Object object1, Object object2) {
        return this.invoke(((Path)object0), ((Path)object1), ((Exception)object2));
    }

    public final Void invoke(Path path0, Path path1, Exception exception0) {
        A.checkNotNullParameter(path0, "<unused var>");
        A.checkNotNullParameter(path1, "<unused var>");
        A.checkNotNullParameter(exception0, "exception");
        throw exception0;
    }
}

