package he;

import java.util.logging.Handler;
import java.util.logging.LogRecord;
import kotlin.jvm.internal.A;

public final class f extends Handler {
    public static final f INSTANCE;

    static {
        f.INSTANCE = new f();  // 初始化器: Ljava/util/logging/Handler;-><init>()V
    }

    @Override
    public void close() {
    }

    @Override
    public void flush() {
    }

    @Override
    public void publish(LogRecord logRecord0) {
        A.checkNotNullParameter(logRecord0, "record");
        String s = logRecord0.getLoggerName();
        A.checkNotNullExpressionValue(s, "record.loggerName");
        int v = g.access$getAndroidLevel(logRecord0);
        String s1 = logRecord0.getMessage();
        A.checkNotNullExpressionValue(s1, "record.message");
        Throwable throwable0 = logRecord0.getThrown();
        e.INSTANCE.androidLog$okhttp(s, v, s1, throwable0);
    }
}

