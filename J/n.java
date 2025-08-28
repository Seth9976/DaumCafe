package j;

import android.content.Context;
import android.content.Intent;
import kotlin.jvm.internal.A;
import u0.h;

public final class n extends b {
    public n() {
        super();
    }

    @Override  // j.b
    public Intent createIntent(Context context0, Object object0) {
        return this.createIntent(context0, ((String)object0));
    }

    public Intent createIntent(Context context0, String s) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(s, "input");
        return m.Companion.createIntent$activity_release(new String[]{s});
    }

    @Override  // j.b
    public a getSynchronousResult(Context context0, Object object0) {
        return this.getSynchronousResult(context0, ((String)object0));
    }

    public a getSynchronousResult(Context context0, String s) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(s, "input");
        return h.checkSelfPermission(context0, s) == 0 ? new a(Boolean.TRUE) : null;
    }

    public Boolean parseResult(int v, Intent intent0) {
        if(intent0 != null && v == -1) {
            int[] arr_v = intent0.getIntArrayExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS");
            if(arr_v != null) {
                for(int v1 = 0; v1 < arr_v.length; ++v1) {
                    if(arr_v[v1] == 0) {
                        return true;
                    }
                }
            }
            return false;
        }
        return false;
    }

    @Override  // j.b
    public Object parseResult(int v, Intent intent0) {
        return this.parseResult(v, intent0);
    }
}

