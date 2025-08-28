package androidx.activity.result;

import android.content.Context;
import android.content.Intent;
import j.b;
import kotlin.L;
import kotlin.jvm.internal.A;

public final class e extends b {
    public final ActivityResultCallerLauncher a;

    public e(ActivityResultCallerLauncher activityResultCallerLauncher0) {
        this.a = activityResultCallerLauncher0;
        super();
    }

    @Override  // j.b
    public Intent createIntent(Context context0, Object object0) {
        return this.createIntent(context0, ((L)object0));
    }

    public Intent createIntent(Context context0, L l0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(l0, "input");
        return this.a.getCallerContract().createIntent(context0, this.a.getCallerInput());
    }

    @Override  // j.b
    public Object parseResult(int v, Intent intent0) {
        return this.a.getCallerContract().parseResult(v, intent0);
    }
}

