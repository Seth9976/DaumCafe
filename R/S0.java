package r;

import android.content.Context;
import android.graphics.RectF;
import android.os.Build.VERSION;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.concurrent.ConcurrentHashMap;

public final class s0 {
    public int a;
    public float b;
    public float c;
    public float d;
    public int[] e;
    public boolean f;
    public final TextView g;
    public final Context h;

    static {
        new RectF();
        new ConcurrentHashMap();
    }

    public s0(TextView textView0) {
        super();
        this.a = 0;
        this.b = -1.0f;
        this.c = -1.0f;
        this.d = -1.0f;
        this.e = new int[0];
        this.f = false;
        this.g = textView0;
        this.h = textView0.getContext();
        if(Build.VERSION.SDK_INT >= 29) {
            new q0();
            return;
        }
        new p0();
    }

    public static int[] a(int[] arr_v) {
        if(arr_v.length == 0) {
            return arr_v;
        }
        Arrays.sort(arr_v);
        ArrayList arrayList0 = new ArrayList();
        for(int v1 = 0; v1 < arr_v.length; ++v1) {
            int v2 = arr_v[v1];
            if(v2 > 0 && Collections.binarySearch(arrayList0, v2) < 0) {
                arrayList0.add(v2);
            }
        }
        if(arr_v.length == arrayList0.size()) {
            return arr_v;
        }
        int v3 = arrayList0.size();
        int[] arr_v1 = new int[v3];
        for(int v = 0; v < v3; ++v) {
            arr_v1[v] = (int)(((Integer)arrayList0.get(v)));
        }
        return arr_v1;
    }

    public final boolean b() {
        return !(this.g instanceof G);
    }
}

