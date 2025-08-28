package z4;

import android.os.Looper;
import com.google.android.gms.internal.common.j;
import java.util.concurrent.Executor;

public final class a implements Executor {
    public final j b;

    public a(Looper looper0) {
        super();
        this.b = new j(looper0);
    }

    @Override
    public final void execute(Runnable runnable0) {
        this.b.post(runnable0);
    }
}

