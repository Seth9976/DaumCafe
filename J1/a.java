package j1;

import android.content.Context;
import androidx.work.WorkerParameters;
import androidx.work.e0;
import androidx.work.x;
import java.util.Map;

public final class a extends e0 {
    public final Map b;

    public a(Map map0) {
        super();
        this.b = map0;
    }

    @Override  // androidx.work.e0
    public x createWorker(Context context0, String s, WorkerParameters workerParameters0) {
        I7.a a0 = (I7.a)this.b.get(s);
        return a0 == null ? null : ((b)a0.get()).create(context0, workerParameters0);
    }
}

