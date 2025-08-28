package i;

import android.os.Bundle;
import android.support.v4.os.ResultReceiver;

public final class f implements Runnable {
    public final int b;
    public final Bundle c;
    public final ResultReceiver d;

    public f(ResultReceiver resultReceiver0, int v, Bundle bundle0) {
        super();
        this.d = resultReceiver0;
        this.b = v;
        this.c = bundle0;
    }

    @Override
    public void run() {
        this.d.a(this.b, this.c);
    }
}

