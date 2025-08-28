package net.daum.android.cafe.activity.cafe.search;

import U7.a;
import android.content.Context;
import g9.e;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.Z0;
import wd.b;
import xd.m;

public final class h {
    public h(s s0) {
        super();
    }

    public final void showAlertResetHistory(Context context0, a a0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(a0, "action");
        new m(context0, 0, 2, null).setTitle(Z0.SearchContent_alert_reset_all_search_query).setPositiveButton(Z0.delete, new Rc.a(a0, 3)).setNegativeButton(Z0.cancel, new e(17)).setCancelable(true).setOnCancelListener(new b()).show();
    }
}

