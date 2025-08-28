package androidx.emoji2.text;

import F1.a;
import F1.b;
import V0.u;
import V0.v;
import V0.w;
import V0.y;
import android.content.Context;
import androidx.lifecycle.F;
import androidx.lifecycle.ProcessLifecycleInitializer;
import java.util.Collections;
import java.util.List;

public class EmojiCompatInitializer implements b {
    public EmojiCompatInitializer() {
        super();
    }

    public Boolean create(Context context0) {
        w w0 = new w(new y(context0));  // 初始化器: LV0/m;-><init>(LV0/r;)V
        w0.setMetadataLoadStrategy(1);
        u.init(w0);
        androidx.lifecycle.y y0 = ((F)a.getInstance(context0).initializeComponent(ProcessLifecycleInitializer.class)).getLifecycle();
        y0.addObserver(new v(this, y0));
        return true;
    }

    @Override  // F1.b
    public Object create(Context context0) {
        return this.create(context0);
    }

    @Override  // F1.b
    public List dependencies() {
        return Collections.singletonList(ProcessLifecycleInitializer.class);
    }
}

