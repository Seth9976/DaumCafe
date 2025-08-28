package com.google.common.util.concurrent;

import java.util.Objects;

public final class CycleDetectingLockFactory.PotentialDeadlockException extends CycleDetectingLockFactory.ExampleStackTrace {
    private final CycleDetectingLockFactory.ExampleStackTrace conflictingStackTrace;

    private CycleDetectingLockFactory.PotentialDeadlockException(D0 d00, D0 d01, CycleDetectingLockFactory.ExampleStackTrace cycleDetectingLockFactory$ExampleStackTrace0) {
        super(d00, d01);
        this.conflictingStackTrace = cycleDetectingLockFactory$ExampleStackTrace0;
        this.initCause(cycleDetectingLockFactory$ExampleStackTrace0);
    }

    public CycleDetectingLockFactory.PotentialDeadlockException(D0 d00, D0 d01, CycleDetectingLockFactory.ExampleStackTrace cycleDetectingLockFactory$ExampleStackTrace0, B0 b00) {
        this(d00, d01, cycleDetectingLockFactory$ExampleStackTrace0);
    }

    public CycleDetectingLockFactory.ExampleStackTrace getConflictingStackTrace() {
        return this.conflictingStackTrace;
    }

    @Override
    public String getMessage() {
        String s = super.getMessage();
        Objects.requireNonNull(s);
        StringBuilder stringBuilder0 = new StringBuilder(s);
        for(Throwable throwable0 = this.conflictingStackTrace; throwable0 != null; throwable0 = throwable0.getCause()) {
            stringBuilder0.append(", ");
            stringBuilder0.append(throwable0.getMessage());
        }
        return stringBuilder0.toString();
    }
}

