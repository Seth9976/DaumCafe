package net.daum.android.cafe.activity.image;

import androidx.activity.G;

public final class p extends G {
    public final ImageViewerFragment a;

    public p(ImageViewerFragment imageViewerFragment0) {
        this.a = imageViewerFragment0;
        super(true);
    }

    @Override  // androidx.activity.G
    public void handleOnBackPressed() {
        ImageViewerFragment imageViewerFragment0 = this.a;
        if(!imageViewerFragment0.o().imageCommentView.isCollapsed()) {
            imageViewerFragment0.o().imageCommentView.collapse();
            return;
        }
        imageViewerFragment0.f();
    }
}

