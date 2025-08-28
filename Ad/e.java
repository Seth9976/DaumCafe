package Ad;

import U7.l;
import Yb.g;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.myfeed.MyFeedActivity;
import net.daum.android.cafe.activity.notice.MyNoticeActivity;
import net.daum.android.cafe.model.profile.Follow;
import net.daum.android.cafe.util.x0;

public final class e implements l {
    public final int b;
    public final Context c;

    public e(Context context0, int v) {
        this.b = v;
        this.c = context0;
        super();
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        switch(this.b) {
            case 0: {
                A.checkNotNullParameter(((g)object0), "it");
                Intent intent0 = net.daum.android.cafe.activity.myfeed.e.newIntentForMainTab$default(MyFeedActivity.Companion, this.c, null, 2, null);
                this.c.startActivity(intent0);
                return L.INSTANCE;
            }
            case 1: {
                A.checkNotNullParameter(((g)object0), "it");
                Intent intent1 = net.daum.android.cafe.activity.notice.g.newIntentForMainTab$default(MyNoticeActivity.Companion, this.c, null, 2, null);
                this.c.startActivity(intent1);
                return L.INSTANCE;
            }
            case 2: {
                Follow follow0 = (Follow)object0;
                x0.showToast(this.c, Z0.FollowerView_delete_result_message);
                return L.INSTANCE;
            }
            default: {
                A.checkNotNullParameter(((View)object0), "it");
                return this.c.getString(Z0.acc_cafe_set_background);
            }
        }
    }
}

