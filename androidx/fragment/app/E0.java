package androidx.fragment.app;

import android.util.Log;
import androidx.activity.result.c;
import java.util.ArrayList;
import java.util.Map;

public final class e0 implements c {
    public final A0 b;

    public e0(A0 a00) {
        super();
        this.b = a00;
    }

    @Override  // androidx.activity.result.c
    public void onActivityResult(Object object0) {
        this.onActivityResult(((Map)object0));
    }

    public void onActivityResult(Map map0) {
        String[] arr_s = (String[])map0.keySet().toArray(new String[0]);
        ArrayList arrayList0 = new ArrayList(map0.values());
        int[] arr_v = new int[arrayList0.size()];
        for(int v = 0; v < arrayList0.size(); ++v) {
            arr_v[v] = ((Boolean)arrayList0.get(v)).booleanValue() ? 0 : -1;
        }
        A0 a00 = this.b;
        FragmentManager.LaunchedFragmentInfo fragmentManager$LaunchedFragmentInfo0 = (FragmentManager.LaunchedFragmentInfo)a00.H.pollFirst();
        if(fragmentManager$LaunchedFragmentInfo0 == null) {
            Log.w("FragmentManager", "No permissions were requested for " + this);
            return;
        }
        String s = fragmentManager$LaunchedFragmentInfo0.b;
        J j0 = a00.c.c(s);
        if(j0 == null) {
            Log.w("FragmentManager", "Permission request result delivered for unknown Fragment " + s);
            return;
        }
        j0.onRequestPermissionsResult(fragmentManager$LaunchedFragmentInfo0.c, arr_s, arr_v);
    }
}

