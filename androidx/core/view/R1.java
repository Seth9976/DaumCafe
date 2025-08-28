package androidx.core.view;

import android.os.Build.VERSION;
import android.view.WindowInsets;
import android.view.WindowInsetsAnimation.Bounds;
import android.view.WindowInsetsAnimation.Callback;
import android.view.WindowInsetsAnimation;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

public final class r1 extends WindowInsetsAnimation.Callback {
    public final k1 a;
    public List b;
    public ArrayList c;
    public final HashMap d;

    public r1(k1 k10) {
        super(k10.getDispatchMode());
        this.d = new HashMap();
        this.a = k10;
    }

    public final u1 a(WindowInsetsAnimation windowInsetsAnimation0) {
        u1 u10 = (u1)this.d.get(windowInsetsAnimation0);
        if(u10 == null) {
            u10 = new u1(0, null, 0L);
            if(Build.VERSION.SDK_INT >= 30) {
                u10.a = new s1(windowInsetsAnimation0);
            }
            this.d.put(windowInsetsAnimation0, u10);
        }
        return u10;
    }

    @Override  // android.view.WindowInsetsAnimation$Callback
    public void onEnd(WindowInsetsAnimation windowInsetsAnimation0) {
        u1 u10 = this.a(windowInsetsAnimation0);
        this.a.onEnd(u10);
        this.d.remove(windowInsetsAnimation0);
    }

    @Override  // android.view.WindowInsetsAnimation$Callback
    public void onPrepare(WindowInsetsAnimation windowInsetsAnimation0) {
        u1 u10 = this.a(windowInsetsAnimation0);
        this.a.onPrepare(u10);
    }

    @Override  // android.view.WindowInsetsAnimation$Callback
    public WindowInsets onProgress(WindowInsets windowInsets0, List list0) {
        ArrayList arrayList0 = this.c;
        if(arrayList0 == null) {
            ArrayList arrayList1 = new ArrayList(list0.size());
            this.c = arrayList1;
            this.b = Collections.unmodifiableList(arrayList1);
        }
        else {
            arrayList0.clear();
        }
        for(int v = list0.size() - 1; v >= 0; --v) {
            WindowInsetsAnimation windowInsetsAnimation0 = q1.h(list0.get(v));
            u1 u10 = this.a(windowInsetsAnimation0);
            u10.setFraction(windowInsetsAnimation0.getFraction());
            this.c.add(u10);
        }
        K1 k10 = K1.toWindowInsetsCompat(windowInsets0);
        return this.a.onProgress(k10, this.b).toWindowInsets();
    }

    @Override  // android.view.WindowInsetsAnimation$Callback
    public WindowInsetsAnimation.Bounds onStart(WindowInsetsAnimation windowInsetsAnimation0, WindowInsetsAnimation.Bounds windowInsetsAnimation$Bounds0) {
        u1 u10 = this.a(windowInsetsAnimation0);
        j1 j10 = j1.toBoundsCompat(windowInsetsAnimation$Bounds0);
        return this.a.onStart(u10, j10).toBounds();
    }
}

