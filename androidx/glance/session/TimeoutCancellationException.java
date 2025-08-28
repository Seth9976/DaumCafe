package androidx.glance.session;

import B.e;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u001C\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\b\n\u0002\b\b\b\u0000\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0015\u0012\u0006\u0010\u0003\u001A\u00020\u0004\u0012\u0006\u0010\u0005\u001A\u00020\u0006¢\u0006\u0002\u0010\u0007J\b\u0010\f\u001A\u00020\u0000H\u0016J\b\u0010\r\u001A\u00020\u0004H\u0016R\u0014\u0010\u0005\u001A\u00020\u0006X\u0080\u0004¢\u0006\b\n\u0000\u001A\u0004\b\b\u0010\tR\u0014\u0010\u0003\u001A\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001A\u0004\b\n\u0010\u000B¨\u0006\u000E"}, d2 = {"Landroidx/glance/session/TimeoutCancellationException;", "Ljava/util/concurrent/CancellationException;", "Lkotlinx/coroutines/CancellationException;", "message", "", "block", "", "(Ljava/lang/String;I)V", "getBlock$glance_release", "()I", "getMessage", "()Ljava/lang/String;", "fillInStackTrace", "toString", "glance_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
public final class TimeoutCancellationException extends CancellationException {
    public static final int $stable;
    private final int block;
    private final String message;

    public TimeoutCancellationException(String s, int v) {
        super(s);
        this.message = s;
        this.block = v;
    }

    public TimeoutCancellationException fillInStackTrace() [...] // Inlined contents

    @Override
    public Throwable fillInStackTrace() {
        return this;
    }

    public final int getBlock$glance_release() {
        return this.block;
    }

    @Override
    public String getMessage() {
        return this.message;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("TimeoutCancellationException(");
        stringBuilder0.append(this.getMessage());
        stringBuilder0.append(", ");
        return e.r(stringBuilder0, this.block, ')');
    }
}

