package androidx.glance.appwidget.action;

import a1.d;
import a1.f;
import android.content.Context;
import android.content.Intent;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map.Entry;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.s;
import kotlin.t;

public final class b {
    public b(s s0) {
        super();
    }

    public final Intent createIntent$glance_appwidget_release(Context context0, Class class0, int v, f f0) {
        Intent intent0 = new Intent(context0, ActionCallbackBroadcastReceiver.class).setPackage(context0.getPackageName()).putExtra("ActionCallbackBroadcastReceiver:callbackClass", class0.getCanonicalName()).putExtra("ActionCallbackBroadcastReceiver:appWidgetId", v);
        Map map0 = f0.asMap();
        ArrayList arrayList0 = new ArrayList(map0.size());
        for(Object object0: map0.entrySet()) {
            arrayList0.add(t.to(((d)((Map.Entry)object0).getKey()).getName(), ((Map.Entry)object0).getValue()));
        }
        Pair[] arr_pair = (Pair[])arrayList0.toArray(new Pair[0]);
        intent0.putExtra("ActionCallbackBroadcastReceiver:parameters", androidx.core.os.f.bundleOf(((Pair[])Arrays.copyOf(arr_pair, arr_pair.length))));
        return intent0;
    }
}

