package i3;

import com.google.android.datatransport.runtime.firebase.transport.LogEventDropped.Reason;

public final class e {
    public long a;
    public LogEventDropped.Reason b;

    public e() {
        super();
        this.a = 0L;
        this.b = LogEventDropped.Reason.REASON_UNKNOWN;
    }

    public f build() {
        return new f(this.a, this.b);
    }

    public e setEventsDroppedCount(long v) {
        this.a = v;
        return this;
    }

    public e setReason(LogEventDropped.Reason logEventDropped$Reason0) {
        this.b = logEventDropped$Reason0;
        return this;
    }
}

