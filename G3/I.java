package g3;

import com.google.android.datatransport.runtime.backends.BackendResponse.Status;

public abstract class i {
    public i() {
        super();
    }

    public static i fatalError() {
        return new c(BackendResponse.Status.FATAL_ERROR, -1L);
    }

    public abstract long getNextRequestWaitMillis();

    public abstract BackendResponse.Status getStatus();

    public static i invalidPayload() {
        return new c(BackendResponse.Status.INVALID_PAYLOAD, -1L);
    }

    public static i ok(long v) {
        return new c(BackendResponse.Status.OK, v);
    }

    public static i transientError() {
        return new c(BackendResponse.Status.TRANSIENT_ERROR, -1L);
    }
}

