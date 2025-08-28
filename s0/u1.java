package s0;

import android.app.RemoteInput;
import android.content.Intent;

public abstract class u1 {
    public static int a(Intent intent0) {
        return RemoteInput.getResultsSource(intent0);
    }

    public static void b(Intent intent0, int v) {
        RemoteInput.setResultsSource(intent0, v);
    }
}

