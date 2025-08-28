package G2;

import android.util.Log;

public final class g implements i {
    @Override  // G2.i
    public void handle(Throwable throwable0) {
        if(throwable0 != null && Log.isLoggable("GlideExecutor", 6)) {
            Log.e("GlideExecutor", "Request threw uncaught throwable", throwable0);
        }
    }
}

