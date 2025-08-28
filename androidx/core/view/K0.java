package androidx.core.view;

import O2.a;
import android.os.Build.VERSION;
import android.view.View;
import android.view.WindowInsetsController;

public final class k0 {
    public final a a;

    public k0(View view0) {
        super();
        if(Build.VERSION.SDK_INT >= 30) {
            j0 j00 = new j0(view0);  // 初始化器: LO2/a;-><init>(Ljava/lang/Object;)V
            j00.b = view0;
            this.a = j00;
            return;
        }
        this.a = new a(view0);
    }

    public k0(WindowInsetsController windowInsetsController0) {
        super();
        j0 j00 = new j0(null);  // 初始化器: LO2/a;-><init>(Ljava/lang/Object;)V
        j00.c = windowInsetsController0;
        this.a = j00;
    }

    public void hide() {
        this.a.c();
    }

    public void show() {
        this.a.e();
    }
}

