package net.daum.android.cafe.activity.profile;

import Ib.Q0;
import U7.l;
import kotlin.L;
import net.daum.android.cafe.activity.profile.state.LoadingStatus;
import net.daum.android.cafe.widget.errorlayout.ErrorLayoutType;

public final class y implements l {
    public final int b;
    public final Q0 c;

    public y(Q0 q00, int v) {
        this.b = v;
        this.c = q00;
        super();
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        if(this.b != 0) {
            Q0 q00 = this.c;
            if(((ErrorLayoutType)object0) != null) {
                q00.errorLayout.show(((ErrorLayoutType)object0));
                return L.INSTANCE;
            }
            q00.errorLayout.hide();
            return L.INSTANCE;
        }
        int v = ((LoadingStatus)object0) == null ? -1 : z.$EnumSwitchMapping$0[((LoadingStatus)object0).ordinal()];
        if(v == 1 || v == 2) {
            this.c.swipeRefreshLayout.setRefreshing(false);
        }
        return L.INSTANCE;
    }
}

