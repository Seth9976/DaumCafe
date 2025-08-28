package x9;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import net.daum.android.cafe.activity.cafe.home.view.fancafe.CheerupWidgetView;

public final class f extends Handler {
    public final CheerupWidgetView a;

    public f(CheerupWidgetView cheerupWidgetView0, Looper looper0) {
        this.a = cheerupWidgetView0;
        super(looper0);
    }

    @Override  // android.os.Handler
    public void handleMessage(Message message0) {
        this.a.a();
    }
}

