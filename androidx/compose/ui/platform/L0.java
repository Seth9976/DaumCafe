package androidx.compose.ui.platform;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;

public final class l0 implements u1 {
    public static final int $stable = 8;
    public final Context a;

    public l0(Context context0) {
        super();
        this.a = context0;
    }

    @Override  // androidx.compose.ui.platform.u1
    public void openUri(String s) {
        try {
            Intent intent0 = new Intent("android.intent.action.VIEW", Uri.parse(s));
            this.a.startActivity(intent0);
        }
        catch(ActivityNotFoundException activityNotFoundException0) {
            throw new IllegalArgumentException("Can\'t open " + s + '.', activityNotFoundException0);
        }
    }
}

