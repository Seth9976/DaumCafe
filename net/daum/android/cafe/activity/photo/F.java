package net.daum.android.cafe.activity.photo;

import android.content.Context;
import androidx.activity.contextaware.d;
import net.daum.android.cafe.k;

public final class f implements d {
    public final PickPhotoActivity a;

    public f(PickPhotoActivity pickPhotoActivity0) {
        super();
        this.a = pickPhotoActivity0;
    }

    @Override  // androidx.activity.contextaware.d
    public void onContextAvailable(Context context0) {
        PickPhotoActivity pickPhotoActivity0 = this.a;
        if(!pickPhotoActivity0.w) {
            pickPhotoActivity0.w = true;
            ((k)(((j)pickPhotoActivity0.generatedComponent()))).injectPickPhotoActivity(pickPhotoActivity0);
        }
    }
}

