package x9;

import java.util.TimerTask;
import net.daum.android.cafe.activity.cafe.home.view.fancafe.CheerupWidgetView;

public final class e extends TimerTask {
    public final CheerupWidgetView b;

    public e(CheerupWidgetView cheerupWidgetView0) {
        this.b = cheerupWidgetView0;
        super();
    }

    @Override
    public void run() {
        CheerupWidgetView cheerupWidgetView0 = this.b;
        if(System.currentTimeMillis() >= cheerupWidgetView0.q + 1000L) {
            cheerupWidgetView0.u.obtainMessage(1).sendToTarget();
        }
    }
}

