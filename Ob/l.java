package ob;

import kotlin.jvm.internal.A;
import m3.k;
import net.daum.android.cafe.activity.setting.keyword.state.NotificationState;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.Section;
import net.daum.android.cafe.external.tiara.t;
import net.daum.android.cafe.model.Keyword;

public final class l implements p {
    public final m a;
    public final Keyword b;

    public l(m m0, Keyword keyword0) {
        super();
        this.a = m0;
        this.b = keyword0;
    }

    @Override  // ob.p
    public void onClickNotification(NotificationState notificationState0) {
        A.checkNotNullParameter(notificationState0, "state");
        ((k)m.access$getOnActionListener$p(this.a)).updatePushSetting(this.b.getId(), notificationState0);
        if(notificationState0.isNo()) {
            t.click$default(Section.top, Page.setting_page, Layer.noti_keyword_push_off, null, null, null, 56, null);
        }
    }

    @Override  // ob.p
    public void onClickUnsubscribe() {
        m.access$showUnsubscribeDialog(this.a, this.b);
    }
}

