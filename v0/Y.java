package V0;

import Q3.K;
import android.content.Context;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public final class y implements r {
    public final Context a;

    public y(Context context0) {
        super();
        this.a = context0.getApplicationContext();
    }

    @Override  // V0.r
    public void load(s s0) {
        b b0 = new b("EmojiCompatInitializer", 0);
        ThreadPoolExecutor threadPoolExecutor0 = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), b0);
        threadPoolExecutor0.allowCoreThreadTimeOut(true);
        threadPoolExecutor0.execute(new K(this, 1, s0, threadPoolExecutor0));
    }
}

