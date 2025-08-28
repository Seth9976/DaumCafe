package androidx.work;

import F1.b;
import android.content.Context;
import java.util.Collections;
import java.util.List;

public final class WorkManagerInitializer implements b {
    public static final String a;

    static {
        WorkManagerInitializer.a = z.tagWithPrefix("WrkMgrInitializer");
    }

    public WorkManagerInitializer() {
        super();
    }

    public V create(Context context0) {
        z.get().debug(WorkManagerInitializer.a, "Initializing WorkManager with default configuration.");
        V.initialize(context0, new androidx.work.b().build());
        return V.getInstance(context0);
    }

    @Override  // F1.b
    public Object create(Context context0) {
        return this.create(context0);
    }

    @Override  // F1.b
    public List dependencies() {
        return Collections.emptyList();
    }
}

