package net.daum.android.cafe.v5.presentation.screen.ocafe.profile.imageviewer;

import android.content.Context;
import androidx.activity.contextaware.d;
import net.daum.android.cafe.k;

public final class a implements d {
    public final ProfileImageViewerActivity a;

    public a(ProfileImageViewerActivity profileImageViewerActivity0) {
        super();
        this.a = profileImageViewerActivity0;
    }

    @Override  // androidx.activity.contextaware.d
    public void onContextAvailable(Context context0) {
        ProfileImageViewerActivity profileImageViewerActivity0 = this.a;
        if(!profileImageViewerActivity0.w) {
            profileImageViewerActivity0.w = true;
            ((k)(((q)profileImageViewerActivity0.generatedComponent()))).injectProfileImageViewerActivity(profileImageViewerActivity0);
        }
    }
}

