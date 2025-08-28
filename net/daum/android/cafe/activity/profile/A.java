package net.daum.android.cafe.activity.profile;

import android.content.Context;
import androidx.activity.contextaware.d;
import net.daum.android.cafe.k;

public final class a implements d {
    public final ProfileActivity a;

    public a(ProfileActivity profileActivity0) {
        super();
        this.a = profileActivity0;
    }

    @Override  // androidx.activity.contextaware.d
    public void onContextAvailable(Context context0) {
        ProfileActivity profileActivity0 = this.a;
        if(!profileActivity0.w) {
            profileActivity0.w = true;
            ((k)(((o)profileActivity0.generatedComponent()))).injectProfileActivity(profileActivity0);
        }
    }
}

