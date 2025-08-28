package a1;

import android.os.Bundle;

public final class l implements k {
    public static final int $stable = 8;
    public final Class a;
    public final f b;
    public final Bundle c;

    public l(Class class0, f f0, Bundle bundle0) {
        super();
        this.a = class0;
        this.b = f0;
        this.c = bundle0;
    }

    public final Class getActivityClass() {
        return this.a;
    }

    @Override  // a1.k
    public Bundle getActivityOptions() {
        return this.c;
    }

    @Override  // a1.k
    public f getParameters() {
        return this.b;
    }
}

