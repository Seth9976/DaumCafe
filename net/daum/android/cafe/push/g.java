package net.daum.android.cafe.push;

import kotlin.jvm.internal.A;
import net.daum.android.cafe.activity.cafe.menu.view.a;
import net.daum.android.cafe.model.push.PushGroup;

public final class g {
    public static final int $stable;

    public g() {
        super();
    }

    public final PushGroup getPushGroup(String s) {
        A.checkNotNullParameter(s, "pushGroup");
        a a0 = new a(s, 20);
        return PushGroup.Companion.valueOfOrDefault(s, a0);
    }

    public final String getPushGroupName(PushGroup pushGroup0) {
        A.checkNotNullParameter(pushGroup0, "pushGroup");
        return pushGroup0.name();
    }
}

