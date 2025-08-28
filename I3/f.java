package i3;

import com.google.android.datatransport.runtime.firebase.transport.LogEventDropped.Reason;

public final class f {
    public final long a;
    public final LogEventDropped.Reason b;
    public static final f c;

    static {
        f.c = new e().build();
    }

    public f(long v, LogEventDropped.Reason logEventDropped$Reason0) {
        super();
        this.a = v;
        this.b = logEventDropped$Reason0;
    }

    public static f getDefaultInstance() {
        return f.c;
    }

    @Y5.e(tag = 1)
    public long getEventsDroppedCount() {
        return this.a;
    }

    @Y5.e(tag = 3)
    public LogEventDropped.Reason getReason() {
        return this.b;
    }

    public static e newBuilder() {
        return new e();
    }
}

