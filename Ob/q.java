package ob;

import Ib.n3;
import Jd.a;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.s;
import kotlin.reflect.d;
import net.daum.android.cafe.activity.setting.keyword.state.NotificationState;
import net.daum.android.cafe.extension.j;

public final class q extends a {
    public static final int $stable;
    public static final o Companion;
    public final NotificationState b;
    public p c;

    static {
        q.Companion = new o(null);
        q.$stable = 8;
    }

    public q(n3 n30, View view0, NotificationState notificationState0, s s0) {
        LinearLayout linearLayout0 = n30.getRoot();
        A.checkNotNullExpressionValue(linearLayout0, "getRoot(...)");
        super(linearLayout0, view0);
        this.b = notificationState0;
        boolean z = notificationState0.isYes();
        n30.notificationIcon.setActivated(z);
        A.checkNotNullExpressionValue(n30.notificationButton, "notificationButton");
        d d0 = G.getOrCreateKotlinClass(Button.class);
        j.applyAccessibilityInfo$default(n30.notificationButton, d0, null, null, null, null, null, 62, null);
        n n0 = new n(this, 0);
        n30.notificationButton.setOnClickListener(n0);
        A.checkNotNullExpressionValue(n30.subscriptionButton, "subscriptionButton");
        d d1 = G.getOrCreateKotlinClass(Button.class);
        j.applyAccessibilityInfo$default(n30.subscriptionButton, d1, null, null, null, null, null, 62, null);
        n n1 = new n(this, 1);
        n30.subscriptionButton.setOnClickListener(n1);
    }

    public static final q create(View view0, NotificationState notificationState0) {
        return q.Companion.create(view0, notificationState0);
    }

    public final q setOnClickListener(p p0) {
        A.checkNotNullParameter(p0, "onClickListener");
        this.c = p0;
        return this;
    }
}

