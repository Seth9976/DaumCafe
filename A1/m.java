package a1;

import android.content.ComponentName;
import android.os.Bundle;

public final class m implements k {
    public static final int $stable = 8;
    public final ComponentName a;
    public final f b;
    public final Bundle c;

    public m(ComponentName componentName0, f f0, Bundle bundle0) {
        super();
        this.a = componentName0;
        this.b = f0;
        this.c = bundle0;
    }

    @Override  // a1.k
    public Bundle getActivityOptions() {
        return this.c;
    }

    public final ComponentName getComponentName() {
        return this.a;
    }

    @Override  // a1.k
    public f getParameters() {
        return this.b;
    }
}

