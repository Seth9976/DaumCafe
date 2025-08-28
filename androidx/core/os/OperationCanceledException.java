package androidx.core.os;

import androidx.core.util.f;

public class OperationCanceledException extends RuntimeException {
    public OperationCanceledException() {
        this(null);
    }

    public OperationCanceledException(String s) {
        super(f.toString(s, "The operation has been canceled."));
    }
}

