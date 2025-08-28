package j;

import android.content.Context;
import android.content.Intent;
import androidx.activity.result.ActivityResult;
import kotlin.jvm.internal.A;

public final class p extends b {
    public static final o Companion = null;
    public static final String EXTRA_ACTIVITY_OPTIONS_BUNDLE = "androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE";

    static {
        p.Companion = new o(null);
    }

    public p() {
        super();
    }

    public Intent createIntent(Context context0, Intent intent0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(intent0, "input");
        return intent0;
    }

    @Override  // j.b
    public Intent createIntent(Context context0, Object object0) {
        return this.createIntent(context0, ((Intent)object0));
    }

    public ActivityResult parseResult(int v, Intent intent0) {
        return new ActivityResult(v, intent0);
    }

    @Override  // j.b
    public Object parseResult(int v, Intent intent0) {
        return this.parseResult(v, intent0);
    }
}

