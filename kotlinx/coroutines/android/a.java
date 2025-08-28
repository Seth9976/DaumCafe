package kotlinx.coroutines.android;

import android.os.Looper;
import java.util.List;
import kotlinx.coroutines.c1;
import kotlinx.coroutines.internal.C;

public final class a implements C {
    public a() {
        super();
    }

    @Override  // kotlinx.coroutines.internal.C
    public c1 createDispatcher(List list0) {
        Looper looper0 = Looper.getMainLooper();
        if(looper0 == null) {
            throw new IllegalStateException("The main looper is not available");
        }
        return new HandlerContext(g.asHandler(looper0, true), null, 2, null);
    }

    @Override  // kotlinx.coroutines.internal.C
    public int getLoadPriority() {
        return 0x3FFFFFFF;
    }

    @Override  // kotlinx.coroutines.internal.C
    public String hintOnError() {
        return "For tests Dispatchers.setMain from kotlinx-coroutines-test module can be used";
    }
}

