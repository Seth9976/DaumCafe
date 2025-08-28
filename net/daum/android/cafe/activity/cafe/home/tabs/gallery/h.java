package net.daum.android.cafe.activity.cafe.home.tabs.gallery;

import Ib.J0;
import U7.l;
import gb.m;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.activity.cafe.articlelist.InitLoadingStatus;
import net.daum.android.cafe.activity.cafe.articlelist.MoreLoadingStatus;
import net.daum.android.cafe.activity.cafe.home.tabs.best.a;
import net.daum.android.cafe.model.photogallery.PhotoGallery;
import net.daum.android.cafe.widget.errorlayout.ErrorLayoutType;

public final class h implements l {
    public final int b;
    public final PhotoGalleryFragment c;

    public h(PhotoGalleryFragment photoGalleryFragment0, int v) {
        this.b = v;
        this.c = photoGalleryFragment0;
        super();
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        int v = -1;
        J0 j00 = null;
        PhotoGalleryFragment photoGalleryFragment0 = this.c;
        switch(this.b) {
            case 0: {
                A.checkNotNull(((PhotoGallery)object0));
                photoGalleryFragment0.p.setData(((PhotoGallery)object0));
                photoGalleryFragment0.l((((PhotoGallery)object0).getGallery().isEmpty() ? ErrorLayoutType.EMPTY_ARTICLE : ErrorLayoutType.NONE));
                return L.INSTANCE;
            }
            case 1: {
                if(((InitLoadingStatus)object0) != null) {
                    v = i.$EnumSwitchMapping$0[((InitLoadingStatus)object0).ordinal()];
                }
                switch(v) {
                    case 1: {
                        J0 j01 = photoGalleryFragment0.o;
                        if(j01 == null) {
                            A.throwUninitializedPropertyAccessException("binding");
                        }
                        else {
                            j00 = j01;
                        }
                        j00.fragmentPhotoArticleLayoutRefresh.setRefreshing(true);
                        return L.INSTANCE;
                    }
                    case 2: {
                        J0 j02 = photoGalleryFragment0.o;
                        if(j02 == null) {
                            A.throwUninitializedPropertyAccessException("binding");
                        }
                        else {
                            j00 = j02;
                        }
                        m m0 = new m(photoGalleryFragment0, 7);
                        j00.fragmentPhotoArticleLayoutRefresh.postDelayed(m0, 500L);
                        return L.INSTANCE;
                    }
                    default: {
                        return L.INSTANCE;
                    }
                }
            }
            case 2: {
                if(((MoreLoadingStatus)object0) != null) {
                    v = i.$EnumSwitchMapping$1[((MoreLoadingStatus)object0).ordinal()];
                }
                switch(v) {
                    case 1: {
                        photoGalleryFragment0.q.showLoadMoreRetryBtn(true);
                        int v1 = photoGalleryFragment0.r.getItemCount();
                        J0 j03 = photoGalleryFragment0.o;
                        if(j03 == null) {
                            A.throwUninitializedPropertyAccessException("binding");
                        }
                        else {
                            j00 = j03;
                        }
                        a a0 = new a(j00.fragmentPhotoArticleList, v1 - 1, 1);
                        j00.fragmentPhotoArticleList.post(a0);
                        break;
                    }
                    case 2: {
                        photoGalleryFragment0.q.setLoadMore(true);
                        return L.INSTANCE;
                    label_36:
                        if(v == 3) {
                            photoGalleryFragment0.q.setLoadMore(false);
                            return L.INSTANCE;
                        }
                        break;
                    }
                    default: {
                        goto label_36;
                    }
                }
                return L.INSTANCE;
            }
            case 3: {
                Void void0 = (Void)object0;
                J0 j04 = photoGalleryFragment0.o;
                if(j04 == null) {
                    A.throwUninitializedPropertyAccessException("binding");
                }
                else {
                    j00 = j04;
                }
                j00.fragmentPhotoArticleList.scrollToPosition(0);
                return L.INSTANCE;
            }
            default: {
                A.checkNotNull(((ErrorLayoutType)object0));
                photoGalleryFragment0.l(((ErrorLayoutType)object0));
                return L.INSTANCE;
            }
        }
    }
}

