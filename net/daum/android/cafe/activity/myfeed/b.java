package net.daum.android.cafe.activity.myfeed;

import android.content.Context;
import androidx.activity.contextaware.d;
import net.daum.android.cafe.k;

public final class b implements d {
    public final MyFeedActivity a;

    public b(MyFeedActivity myFeedActivity0) {
        super();
        this.a = myFeedActivity0;
    }

    @Override  // androidx.activity.contextaware.d
    public void onContextAvailable(Context context0) {
        MyFeedActivity myFeedActivity0 = this.a;
        if(!myFeedActivity0.w) {
            myFeedActivity0.w = true;
            ((k)(((i)myFeedActivity0.generatedComponent()))).injectMyFeedActivity(myFeedActivity0);
        }
    }
}

