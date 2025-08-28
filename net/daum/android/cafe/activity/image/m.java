package net.daum.android.cafe.activity.image;

import dagger.internal.e;
import h7.b;
import net.daum.android.cafe.download.CafeDownloadManager;

public final class m implements b {
    public final e b;

    public m(e e0) {
        super();
        this.b = e0;
    }

    public static b create(e e0) {
        return new m(e0);
    }

    public static void injectCafeDownloadManager(ImageViewerActivity imageViewerActivity0, CafeDownloadManager cafeDownloadManager0) {
        imageViewerActivity0.cafeDownloadManager = cafeDownloadManager0;
    }

    @Override  // h7.b
    public void injectMembers(Object object0) {
        this.injectMembers(((ImageViewerActivity)object0));
    }

    public void injectMembers(ImageViewerActivity imageViewerActivity0) {
        m.injectCafeDownloadManager(imageViewerActivity0, ((CafeDownloadManager)this.b.get()));
    }
}

