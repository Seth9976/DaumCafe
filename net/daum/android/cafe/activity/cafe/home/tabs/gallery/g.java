package net.daum.android.cafe.activity.cafe.home.tabs.gallery;

import U7.a;
import kotlin.L;
import kotlin.jvm.internal.A;

public final class g implements a {
    public final int b;
    public final PhotoGalleryFragment c;

    public g(PhotoGalleryFragment photoGalleryFragment0, int v) {
        this.b = v;
        this.c = photoGalleryFragment0;
        super();
    }

    @Override  // U7.a
    public final Object invoke() {
        PhotoGalleryFragment photoGalleryFragment0 = this.c;
        if(this.b != 0) {
            photoGalleryFragment0.m().loadNextPage();
            return L.INSTANCE;
        }
        Object object0 = photoGalleryFragment0.requireParentFragment();
        A.checkNotNullExpressionValue(object0, "requireParentFragment(...)");
        return object0;
    }
}

