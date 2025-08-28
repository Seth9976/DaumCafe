package nb;

import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.activity.setting.keyword.state.NotificationState;

public final class a {
    public a(s s0) {
        super();
    }

    public final NotificationState from(String s) {
        A.checkNotNullParameter(s, "pusnyn");
        return A.areEqual(s, "Y") ? NotificationState.YES : NotificationState.NO;
    }
}

