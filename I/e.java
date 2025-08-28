package i;

import android.os.Bundle;
import android.os.Handler;
import android.support.v4.os.ResultReceiver;

public final class e extends b {
    public final ResultReceiver a;

    public e(ResultReceiver resultReceiver0) {
        this.a = resultReceiver0;
        super();
    }

    @Override  // i.b
    public void send(int v, Bundle bundle0) {
        ResultReceiver resultReceiver0 = this.a;
        Handler handler0 = resultReceiver0.c;
        if(handler0 != null) {
            handler0.post(new f(resultReceiver0, v, bundle0));
            return;
        }
        resultReceiver0.a(v, bundle0);
    }
}

