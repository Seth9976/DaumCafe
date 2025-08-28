package I5;

import D0.c;
import android.content.Context;
import com.google.firebase.crashlytics.internal.common.i;

public final class f {
    public final Context a;
    public c b;

    public f(Context context0) {
        super();
        this.a = context0;
        this.b = null;
    }

    public String getDevelopmentPlatform() {
        if(this.b == null) {
            this.b = new c(this);
        }
        return (String)this.b.a;
    }

    public String getDevelopmentPlatformVersion() {
        if(this.b == null) {
            this.b = new c(this);
        }
        return (String)this.b.b;
    }

    public static boolean isUnity(Context context0) {
        return i.getResourcesIdentifier(context0, "com.google.firebase.crashlytics.unity_version", "string") != 0;
    }
}

