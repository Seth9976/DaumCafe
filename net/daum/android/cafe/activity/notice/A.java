package net.daum.android.cafe.activity.notice;

import android.content.Context;
import androidx.activity.contextaware.d;
import net.daum.android.cafe.k;

public final class a implements d {
    public final MyNoticeActivity a;

    public a(MyNoticeActivity myNoticeActivity0) {
        super();
        this.a = myNoticeActivity0;
    }

    @Override  // androidx.activity.contextaware.d
    public void onContextAvailable(Context context0) {
        MyNoticeActivity myNoticeActivity0 = this.a;
        if(!myNoticeActivity0.w) {
            myNoticeActivity0.w = true;
            ((k)(((h)myNoticeActivity0.generatedComponent()))).injectMyNoticeActivity(myNoticeActivity0);
        }
    }
}

