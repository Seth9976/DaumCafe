package kotlin.io;

import U7.p;
import java.io.File;
import java.io.IOException;
import kotlin.jvm.internal.A;

public final class t implements p {
    public static final t INSTANCE;

    static {
        t.INSTANCE = new t();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((File)object0), ((IOException)object1));
    }

    public final Void invoke(File file0, IOException iOException0) {
        A.checkNotNullParameter(file0, "<unused var>");
        A.checkNotNullParameter(iOException0, "exception");
        throw iOException0;
    }
}

