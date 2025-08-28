package net.daum.android.cafe.activity.image;

import android.content.Context;
import androidx.activity.contextaware.d;
import net.daum.android.cafe.k;

public final class a implements d {
    public final ImageViewerActivity a;

    public a(ImageViewerActivity imageViewerActivity0) {
        super();
        this.a = imageViewerActivity0;
    }

    @Override  // androidx.activity.contextaware.d
    public void onContextAvailable(Context context0) {
        ImageViewerActivity imageViewerActivity0 = this.a;
        if(!imageViewerActivity0.u) {
            imageViewerActivity0.u = true;
            ((k)(((l)imageViewerActivity0.generatedComponent()))).injectImageViewerActivity(imageViewerActivity0);
        }
    }
}

