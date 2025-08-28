package kotlin.time;

import java.io.Externalizable;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0003\u0018\u0000 \u001A2\u00020\u0001:\u0001\u001AB\u0017\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007B\t\b\u0016¢\u0006\u0004\b\u0006\u0010\bJ\u0010\u0010\u0011\u001A\u00020\u00122\u0006\u0010\u0013\u001A\u00020\u0014H\u0016J\u0010\u0010\u0015\u001A\u00020\u00122\u0006\u0010\u0016\u001A\u00020\u0017H\u0016J\b\u0010\u0018\u001A\u00020\u0019H\u0002R\u001A\u0010\u0002\u001A\u00020\u0003X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\t\u0010\n\"\u0004\b\u000B\u0010\fR\u001A\u0010\u0004\u001A\u00020\u0005X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\r\u0010\u000E\"\u0004\b\u000F\u0010\u0010¨\u0006\u001B"}, d2 = {"Lkotlin/time/InstantSerialized;", "Ljava/io/Externalizable;", "epochSeconds", "", "nanosecondsOfSecond", "", "<init>", "(JI)V", "()V", "getEpochSeconds", "()J", "setEpochSeconds", "(J)V", "getNanosecondsOfSecond", "()I", "setNanosecondsOfSecond", "(I)V", "writeExternal", "", "output", "Ljava/io/ObjectOutput;", "readExternal", "input", "Ljava/io/ObjectInput;", "readResolve", "", "Companion", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
final class InstantSerialized implements Externalizable {
    public static final t Companion;
    private long epochSeconds;
    private int nanosecondsOfSecond;
    private static final long serialVersionUID;

    static {
        InstantSerialized.Companion = new t(null);
    }

    public InstantSerialized() {
        this(0L, 0);
    }

    public InstantSerialized(long v, int v1) {
        super();
        this.epochSeconds = v;
        this.nanosecondsOfSecond = v1;
    }

    public final long getEpochSeconds() {
        return this.epochSeconds;
    }

    public final int getNanosecondsOfSecond() {
        return this.nanosecondsOfSecond;
    }

    @Override
    public void readExternal(ObjectInput objectInput0) {
        A.checkNotNullParameter(objectInput0, "input");
        this.epochSeconds = objectInput0.readLong();
        this.nanosecondsOfSecond = objectInput0.readInt();
    }

    private final Object readResolve() {
        return Instant.Companion.fromEpochSeconds(this.epochSeconds, this.nanosecondsOfSecond);
    }

    public final void setEpochSeconds(long v) {
        this.epochSeconds = v;
    }

    public final void setNanosecondsOfSecond(int v) {
        this.nanosecondsOfSecond = v;
    }

    @Override
    public void writeExternal(ObjectOutput objectOutput0) {
        A.checkNotNullParameter(objectOutput0, "output");
        objectOutput0.writeLong(this.epochSeconds);
        objectOutput0.writeInt(this.nanosecondsOfSecond);
    }
}

