package net.daum.android.cafe.activity.image;

import Ib.d0;
import U7.l;
import io.reactivex.disposables.b;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.Section;
import net.daum.android.cafe.external.tiara.t;
import net.daum.android.cafe.model.Comments;
import net.daum.android.cafe.util.x0;

public final class n implements l {
    public final int b;
    public final ImageViewerFragment c;

    public n(ImageViewerFragment imageViewerFragment0, int v) {
        this.b = v;
        this.c = imageViewerFragment0;
        super();
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        ImageViewerFragment imageViewerFragment0 = this.c;
        switch(this.b) {
            case 0: {
                int v = (int)(((Integer)object0));
                imageViewerFragment0.o().rcvThumbnail.smoothScrollToPosition(v);
                if(imageViewerFragment0.n().getCurrentIndex() != v) {
                    t.click$default(Section.image_viewer, Page.image_viewer_page, Layer.thumb, null, null, null, 56, null);
                    imageViewerFragment0.o().viewPager.setCurrentItem(v, false);
                }
                return L.INSTANCE;
            }
            case 1: {
                Throwable throwable1 = (Throwable)object0;
                x0.showToast(imageViewerFragment0.getContext(), Z0.ImageViewerActivity_comment_error);
                return L.INSTANCE;
            }
            case 2: {
                b b0 = (b)object0;
                d0 d01 = imageViewerFragment0.o();
                A.checkNotNullExpressionValue(d01.progressLayout, "progressLayout");
                d01.progressLayout.setVisibility(0);
                return L.INSTANCE;
            }
            case 3: {
                Comments comments0 = (Comments)object0;
                d0 d02 = imageViewerFragment0.o();
                A.checkNotNullExpressionValue(d02.progressLayout, "progressLayout");
                d02.progressLayout.setVisibility(8);
                return L.INSTANCE;
            }
            default: {
                Throwable throwable0 = (Throwable)object0;
                d0 d00 = imageViewerFragment0.o();
                A.checkNotNullExpressionValue(d00.progressLayout, "progressLayout");
                d00.progressLayout.setVisibility(8);
                return L.INSTANCE;
            }
        }
    }
}

