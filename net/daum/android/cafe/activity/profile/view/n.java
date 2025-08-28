package net.daum.android.cafe.activity.profile.view;

import net.daum.android.cafe.activity.photo.GetPhotoDialog.Item;
import net.daum.android.cafe.activity.photo.c;

public final class n implements c {
    public final p a;

    public n(p p0) {
        super();
        this.a = p0;
    }

    @Override  // net.daum.android.cafe.activity.photo.c
    public void onFinish() {
        this.a.d = false;
    }

    @Override  // net.daum.android.cafe.activity.photo.c
    public void onSelected(GetPhotoDialog.Item getPhotoDialog$Item0) {
        p p0 = this.a;
        switch(o.a[getPhotoDialog$Item0.ordinal()]) {
            case 1: {
                p0.a.startGetProfilePhoto();
                return;
            }
            case 2: {
                p0.a.deletePhoto();
            }
        }
    }
}

