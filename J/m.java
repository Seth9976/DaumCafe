package j;

import Z7.B;
import android.content.Context;
import android.content.Intent;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.F0;
import kotlin.collections.G0;
import kotlin.collections.b0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.t;
import u0.h;

public final class m extends b {
    public static final String ACTION_REQUEST_PERMISSIONS = "androidx.activity.result.contract.action.REQUEST_PERMISSIONS";
    public static final l Companion = null;
    public static final String EXTRA_PERMISSIONS = "androidx.activity.result.contract.extra.PERMISSIONS";
    public static final String EXTRA_PERMISSION_GRANT_RESULTS = "androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS";

    static {
        m.Companion = new l(null);
    }

    public m() {
        super();
    }

    @Override  // j.b
    public Intent createIntent(Context context0, Object object0) {
        return this.createIntent(context0, ((String[])object0));
    }

    public Intent createIntent(Context context0, String[] arr_s) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(arr_s, "input");
        return m.Companion.createIntent$activity_release(arr_s);
    }

    @Override  // j.b
    public a getSynchronousResult(Context context0, Object object0) {
        return this.getSynchronousResult(context0, ((String[])object0));
    }

    public a getSynchronousResult(Context context0, String[] arr_s) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(arr_s, "input");
        if(arr_s.length == 0) {
            return new a(G0.emptyMap());
        }
        int v1 = 0;
        while(v1 < arr_s.length) {
            if(h.checkSelfPermission(context0, arr_s[v1]) == 0) {
                ++v1;
                continue;
            }
            return null;
        }
        LinkedHashMap linkedHashMap0 = new LinkedHashMap(B.coerceAtLeast(F0.mapCapacity(arr_s.length), 16));
        for(int v = 0; v < arr_s.length; ++v) {
            Pair pair0 = t.to(arr_s[v], Boolean.TRUE);
            linkedHashMap0.put(pair0.getFirst(), pair0.getSecond());
        }
        return new a(linkedHashMap0);
    }

    @Override  // j.b
    public Object parseResult(int v, Intent intent0) {
        return this.parseResult(v, intent0);
    }

    public Map parseResult(int v, Intent intent0) {
        if(v != -1) {
            return G0.emptyMap();
        }
        if(intent0 == null) {
            return G0.emptyMap();
        }
        String[] arr_s = intent0.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
        int[] arr_v = intent0.getIntArrayExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS");
        if(arr_v != null && arr_s != null) {
            ArrayList arrayList0 = new ArrayList(arr_v.length);
            for(int v1 = 0; v1 < arr_v.length; ++v1) {
                arrayList0.add(Boolean.valueOf(arr_v[v1] == 0));
            }
            return G0.toMap(s0.zip(b0.filterNotNull(arr_s), arrayList0));
        }
        return G0.emptyMap();
    }
}

