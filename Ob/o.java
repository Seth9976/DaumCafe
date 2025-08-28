package ob;

import Ib.n3;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.setting.keyword.state.NotificationState;

public final class o {
    public o(s s0) {
        super();
    }

    public final q create(View view0, NotificationState notificationState0) {
        A.checkNotNullParameter(view0, "view");
        A.checkNotNullParameter(notificationState0, "state");
        n3 n30 = n3.inflate(LayoutInflater.from(view0.getContext()));
        A.checkNotNullExpressionValue(n30, "inflate(...)");
        Context context0 = n30.getRoot().getContext();
        A.checkNotNullExpressionValue(context0, "getContext(...)");
        String s = context0.getString((notificationState0.isYes() ? Z0.view_keyword_noti_setting_turn_off_notification : Z0.view_keyword_noti_setting_turn_on_notification));
        A.checkNotNullExpressionValue(s, "getString(...)");
        n30.notificationText.setText(s);
        return new q(n30, view0, notificationState0, null);
    }
}

