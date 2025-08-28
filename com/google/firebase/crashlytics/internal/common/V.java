package com.google.firebase.crashlytics.internal.common;

import I5.g;
import N4.j;
import N4.m;
import java.io.File;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

public final class v implements Callable {
    public final Boolean b;
    public final w c;

    public v(w w0, Boolean boolean0) {
        super();
        this.c = w0;
        this.b = boolean0;
    }

    public j call() {
        Boolean boolean0 = this.b;
        w w0 = this.c;
        if(!boolean0.booleanValue()) {
            g.getLogger().v("Deleting cached crash reports...");
            for(Object object0: w0.c.g.getCommonFiles(B.t)) {
                ((File)object0).delete();
            }
            w0.c.m.removeAllReports();
            w0.c.r.trySetResult(null);
            return m.forResult(null);
        }
        g.getLogger().d("Sending cached crash reports...");
        w0.c.b.grantDataCollectionPermission(boolean0.booleanValue());
        Executor executor0 = w0.c.e.getExecutor();
        u u0 = new u(this, executor0);
        return w0.b.onSuccessTask(executor0, u0);
    }

    @Override
    public Object call() {
        return this.call();
    }
}

