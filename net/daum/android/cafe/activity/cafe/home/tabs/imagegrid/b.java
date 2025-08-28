package net.daum.android.cafe.activity.cafe.home.tabs.imagegrid;

import Ib.b0;
import U7.l;
import gb.m;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.activity.cafe.articlelist.InitLoadingStatus;
import net.daum.android.cafe.activity.cafe.articlelist.MoreLoadingStatus;
import net.daum.android.cafe.activity.cafe.home.tabs.best.a;
import net.daum.android.cafe.model.Articles;
import net.daum.android.cafe.widget.errorlayout.ErrorLayoutType;

public final class b implements l {
    public final int b;
    public final ImageGridArticleFragment c;

    public b(ImageGridArticleFragment imageGridArticleFragment0, int v) {
        this.b = v;
        this.c = imageGridArticleFragment0;
        super();
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        int v = -1;
        b0 b00 = null;
        ImageGridArticleFragment imageGridArticleFragment0 = this.c;
        switch(this.b) {
            case 0: {
                A.checkNotNull(((Articles)object0));
                imageGridArticleFragment0.u.setData(((Articles)object0));
                imageGridArticleFragment0.m((((Articles)object0).getArticle().isEmpty() ? ErrorLayoutType.EMPTY_ARTICLE : ErrorLayoutType.NONE));
                return L.INSTANCE;
            }
            case 1: {
                if(((InitLoadingStatus)object0) != null) {
                    v = c.$EnumSwitchMapping$0[((InitLoadingStatus)object0).ordinal()];
                }
                switch(v) {
                    case 1: {
                        b0 b01 = imageGridArticleFragment0.t;
                        if(b01 == null) {
                            A.throwUninitializedPropertyAccessException("binding");
                        }
                        else {
                            b00 = b01;
                        }
                        b00.fragmentFanmagazineLayoutRefresh.setRefreshing(true);
                        return L.INSTANCE;
                    }
                    case 2: {
                        b0 b02 = imageGridArticleFragment0.t;
                        if(b02 == null) {
                            A.throwUninitializedPropertyAccessException("binding");
                        }
                        else {
                            b00 = b02;
                        }
                        m m0 = new m(imageGridArticleFragment0, 8);
                        b00.fragmentFanmagazineLayoutRefresh.postDelayed(m0, 500L);
                        return L.INSTANCE;
                    }
                    default: {
                        return L.INSTANCE;
                    }
                }
            }
            case 2: {
                if(((MoreLoadingStatus)object0) != null) {
                    v = c.$EnumSwitchMapping$1[((MoreLoadingStatus)object0).ordinal()];
                }
                switch(v) {
                    case 1: {
                        int v1 = imageGridArticleFragment0.u.getItemCount();
                        imageGridArticleFragment0.u.setMoreItemRetryMode(true);
                        imageGridArticleFragment0.u.notifyItemChanged(v1 - 1);
                        b0 b03 = imageGridArticleFragment0.t;
                        if(b03 == null) {
                            A.throwUninitializedPropertyAccessException("binding");
                        }
                        else {
                            b00 = b03;
                        }
                        a a0 = new a(b00.fragmentFanmagazineList, v1 - 1, 2);
                        b00.fragmentFanmagazineList.post(a0);
                        break;
                    }
                    case 2: {
                        imageGridArticleFragment0.u.setMoreItems(true);
                        imageGridArticleFragment0.u.notifyDataSetChanged();
                        return L.INSTANCE;
                    label_37:
                        if(v == 3) {
                            imageGridArticleFragment0.u.setMoreItems(false);
                            imageGridArticleFragment0.u.notifyDataSetChanged();
                            return L.INSTANCE;
                        }
                        break;
                    }
                    default: {
                        goto label_37;
                    }
                }
                return L.INSTANCE;
            }
            case 3: {
                Void void0 = (Void)object0;
                b0 b04 = imageGridArticleFragment0.t;
                if(b04 == null) {
                    A.throwUninitializedPropertyAccessException("binding");
                }
                else {
                    b00 = b04;
                }
                b00.fragmentFanmagazineList.scrollToPosition(0);
                return L.INSTANCE;
            }
            default: {
                A.checkNotNull(((ErrorLayoutType)object0));
                imageGridArticleFragment0.m(((ErrorLayoutType)object0));
                return L.INSTANCE;
            }
        }
    }
}

