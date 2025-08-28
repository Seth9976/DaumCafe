package com.google.android.gms.common.api;

import t4.M0;

public abstract class y {
    public y() {
        super();
    }

    public final u createFailedResult(Status status0) {
        return new M0(status0);
    }

    public Status onFailure(Status status0) [...] // Inlined contents

    public abstract u onSuccess(v arg1);
}

