package net.daum.android.cafe.activity.setting;

import android.content.Context;
import android.view.View.OnClickListener;
import android.view.View;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.push.NotificationController;

public final class d0 implements View.OnClickListener {
    public final int b;

    public d0(int v) {
        this.b = v;
        super();
    }

    @Override  // android.view.View$OnClickListener
    public final void onClick(View view0) {
        if(this.b != 0) {
            NotificationController.INSTANCE.moveToSystemNotificationGeneralSetting();
            return;
        }
        A.checkNotNullParameter(view0, "v");
        Context context0 = view0.getContext();
        A.checkNotNullExpressionValue(context0, "getContext(...)");
        NotificationController.INSTANCE.moveToSystemNotificationSetting(context0);
    }
}

