package x9;

import bc.a;
import java.util.TimerTask;
import net.daum.android.cafe.activity.cafe.home.view.fancafe.CheerupWidgetView;

public final class b extends TimerTask {
    public final CheerupWidgetView b;

    public b(CheerupWidgetView cheerupWidgetView0) {
        this.b = cheerupWidgetView0;
        super();
    }

    @Override
    public void run() {
        a.i("CheerupWidget", new Object[]{"TIMER TICK!"});
        CheerupWidgetView cheerupWidgetView0 = this.b;
        if(cheerupWidgetView0.k && !cheerupWidgetView0.h) {
            if(CheerupWidgetView.v > 0) {
                cheerupWidgetView0.performHapticFeedback(1, 1);
            }
            cheerupWidgetView0.t.obtainMessage(1).sendToTarget();
        }
    }
}

