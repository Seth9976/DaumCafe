package net.daum.android.cafe.v5.presentation.screen.ocafe.profile.imageviewer;

import U7.l;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.RequestCode;
import net.daum.android.cafe.download.CafeDownloadManager;
import net.daum.android.cafe.util.Permission;
import net.daum.android.cafe.util.k0;

public final class n implements l {
    public final ProfileImageViewerActivity b;

    public n(ProfileImageViewerActivity profileImageViewerActivity0) {
        super();
        this.b = profileImageViewerActivity0;
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        A.checkNotNullParameter(((String)object0), "imageUrl");
        ProfileImageViewerActivity profileImageViewerActivity0 = this.b;
        profileImageViewerActivity0.getClass();
        if(k0.hasPermissionOrRequest(profileImageViewerActivity0, Permission.READ_WRITE_SHARED_STORAGE, RequestCode.IMAGE_VIEWER_ACTIVITY.getCode())) {
            CafeDownloadManager.Companion.newInstance(profileImageViewerActivity0).download(((String)object0));
        }
        return L.INSTANCE;
    }
}

