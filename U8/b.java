package U8;

import android.os.Handler;
import android.os.Message;
import kotlin.jvm.internal.A;

public final class b extends Handler {
    public final c a;

    public b(c c0) {
        this.a = c0;
        super();
    }

    @Override  // android.os.Handler
    public void handleMessage(Message message0) {
        A.checkNotNullParameter(message0, "msg");
        super.handleMessage(message0);
        String s = message0.getData().getString("src");
        if(s == null) {
            return;
        }
        c.access$showDownloadDialog(this.a, s, c.access$isCopy$p(this.a));
    }
}

