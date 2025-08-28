package k5;

import android.os.Build.VERSION;
import android.view.View;

public final class h {
    public final d a;
    public final b b;
    public final View c;

    public h(View view0) {
        this(((b)view0), view0);
    }

    public h(b b0, View view0) {
        super();
        d d0;
        int v = Build.VERSION.SDK_INT;
        if(v >= 34) {
            d0 = new f();  // 初始化器: Ljava/lang/Object;-><init>()V
        }
        else {
            d0 = v < 33 ? null : new d();  // 初始化器: Ljava/lang/Object;-><init>()V
        }
        this.a = d0;
        this.b = b0;
        this.c = view0;
    }

    public boolean shouldListenForBackCallbacks() {
        return this.a != null;
    }

    public void startListeningForBackCallbacks() {
        d d0 = this.a;
        if(d0 != null) {
            d0.startListeningForBackCallbacks(this.b, this.c, false);
        }
    }

    public void startListeningForBackCallbacksWithPriorityOverlay() {
        d d0 = this.a;
        if(d0 != null) {
            d0.startListeningForBackCallbacks(this.b, this.c, true);
        }
    }

    public void stopListeningForBackCallbacks() {
        d d0 = this.a;
        if(d0 != null) {
            d0.stopListeningForBackCallbacks(this.c);
        }
    }
}

