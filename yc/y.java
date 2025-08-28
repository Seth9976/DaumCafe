package yc;

import android.content.Context;
import net.daum.android.cafe.activity.profile.ProfileActivity;
import net.daum.android.cafe.activity.profile.d;

public final class y extends f {
    @Override  // yc.f
    public void startActivityByScheme(Context context0) {
        Long long0;
        d d0 = ProfileActivity.intent(context0).flags(0x24000000).grpcode(this.a.getQueryParameter("grpcode")).userid(this.a.getQueryParameter("userid"));
        try {
            long0 = null;
            long0 = Long.valueOf(this.a.getQueryParameter("datatime"));
        }
        catch(Exception unused_ex) {
        }
        d0.datetime(((long)long0)).start();
    }
}

