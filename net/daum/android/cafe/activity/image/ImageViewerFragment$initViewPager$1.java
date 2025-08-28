package net.daum.android.cafe.activity.image;

import O1.n;
import U7.l;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.jvm.internal.A;
import kotlin.r;
import net.daum.android.cafe.activity.CafeBaseFragment;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.Section;
import net.daum.android.cafe.external.tiara.t;
import net.daum.android.cafe.widget.cafelayout.CafeLayout;

public final class ImageViewerFragment.initViewPager.1 extends n {
    public final ImageViewerFragment a;

    public ImageViewerFragment.initViewPager.1(ImageViewerFragment imageViewerFragment0) {
        this.a = imageViewerFragment0;
        super();
    }

    @Override  // O1.n
    public void onPageScrollStateChanged(int v) {
        if(v != 0) {
            ImageViewerFragment imageViewerFragment0 = this.a;
            switch(v) {
                case 1: {
                    ImageViewerFragment.access$getBinding(imageViewerFragment0).imageCommentView.setMoreButtonEnabled(false);
                    return;
                }
                case 2: {
                    ImageViewerFragment.access$getBinding(imageViewerFragment0).imageCommentView.setMoreButtonEnabled(true);
                    return;
                }
                default: {
                    return;
                }
            }
        }
        t.click$default(Section.image_viewer, Page.image_viewer_page, Layer.swipe, null, null, null, 56, null);
    }

    @Override  // O1.n
    public void onPageSelected(int v) {
        int v1 = ImageViewerFragment.access$getActivityViewModel(this.a).getCurrentIndex();
        ImageViewerFragment.access$getActivityViewModel(this.a).setCurrentIndex(v);
        ImageViewerFragment.access$updateTitle(this.a);
        CafeLayout cafeLayout0 = ImageViewerFragment.access$getBinding(this.a).getRoot();
        net.daum.android.cafe.activity.image.ImageViewerFragment.initViewPager.1.onPageSelected.1 imageViewerFragment$initViewPager$1$onPageSelected$10 = new l(v1, v, null) {
            final int $position;
            final int $prevIndex;
            int label;

            {
                ImageViewerFragment.this = imageViewerFragment0;
                this.$prevIndex = v;
                this.$position = v1;
                super(1, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(d d0) {
                return new net.daum.android.cafe.activity.image.ImageViewerFragment.initViewPager.1.onPageSelected.1(ImageViewerFragment.this, this.$prevIndex, this.$position, d0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((d)object0));
            }

            public final Object invoke(d d0) {
                return ((net.daum.android.cafe.activity.image.ImageViewerFragment.initViewPager.1.onPageSelected.1)this.create(d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                net.daum.android.cafe.activity.image.t t0 = ImageViewerFragment.access$getThumbnailAdapter$p(ImageViewerFragment.this);
                net.daum.android.cafe.activity.image.t t1 = null;
                if(t0 == null) {
                    A.throwUninitializedPropertyAccessException("thumbnailAdapter");
                    t0 = null;
                }
                t0.notifyItemChanged(this.$prevIndex);
                net.daum.android.cafe.activity.image.t t2 = ImageViewerFragment.access$getThumbnailAdapter$p(ImageViewerFragment.this);
                if(t2 == null) {
                    A.throwUninitializedPropertyAccessException("thumbnailAdapter");
                }
                else {
                    t1 = t2;
                }
                t1.notifyItemChanged(this.$position);
                ImageViewerFragment.access$getBinding(ImageViewerFragment.this).rcvThumbnail.smoothScrollToPosition(this.$position);
                ImageViewerFragment.access$changeComment(ImageViewerFragment.this, this.$position);
                return L.INSTANCE;
            }
        };
        cafeLayout0.postDelayed(CafeBaseFragment.runnableSafely$default(this.a, 0L, imageViewerFragment$initViewPager$1$onPageSelected$10, 1, null), 300L);
    }
}

