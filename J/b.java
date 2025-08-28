package j;

import android.content.Context;
import android.content.Intent;
import kotlin.jvm.internal.A;

public abstract class b {
    public b() {
        super();
    }

    public abstract Intent createIntent(Context arg1, Object arg2);

    public a getSynchronousResult(Context context0, Object object0) {
        A.checkNotNullParameter(context0, "context");
        return null;
    }

    public abstract Object parseResult(int arg1, Intent arg2);
}

