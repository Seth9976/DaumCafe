package m3;

import A7.c;
import Ad.d;
import Ca.b;
import Dd.a;
import G1.o;
import Ib.J0;
import Ib.T0;
import Ib.U;
import Ib.b0;
import N4.g;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import androidx.activity.result.ActivityResult;
import androidx.room.S;
import f3.E;
import java.util.ArrayList;
import java.util.Map;
import kotlin.jvm.internal.A;
import n3.r;
import net.daum.android.cafe.V0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.articleview.article.common.CafeArticleViewFragment;
import net.daum.android.cafe.activity.cafe.home.FanCafeHomeDelegate;
import net.daum.android.cafe.activity.cafe.home.GeneralCafeHomeDelegate;
import net.daum.android.cafe.activity.cafe.home.base.CafeHomeEventType;
import net.daum.android.cafe.activity.cafe.home.base.CafeHomeFragment;
import net.daum.android.cafe.activity.cafe.home.base.CafeHomeViewModel;
import net.daum.android.cafe.activity.cafe.home.tabs.best.BestArticleFragment;
import net.daum.android.cafe.activity.cafe.home.tabs.gallery.PhotoGalleryFragment;
import net.daum.android.cafe.activity.cafe.home.tabs.imagegrid.ImageGridArticleFragment;
import net.daum.android.cafe.activity.cafe.home.tabs.recent.RecentArticleFragment;
import net.daum.android.cafe.activity.cafe.menu.view.CafeMenuLayout;
import net.daum.android.cafe.activity.homemain.HomeMainActivity;
import net.daum.android.cafe.activity.homemain.m;
import net.daum.android.cafe.activity.init.InitActivity;
import net.daum.android.cafe.activity.myfeed.MyFeedActivity;
import net.daum.android.cafe.activity.myfeed.MyFeedFragment;
import net.daum.android.cafe.activity.myfeed.MyFeedViewModel;
import net.daum.android.cafe.activity.myhome.l;
import net.daum.android.cafe.activity.notice.MyNoticeActivity;
import net.daum.android.cafe.activity.notice.MyNoticeFragment;
import net.daum.android.cafe.activity.notice.MyNoticeViewModel;
import net.daum.android.cafe.activity.notice.cafeaction.NoticeCafeActionSubTabFragment;
import net.daum.android.cafe.activity.profile.ProfileBlockFragment;
import net.daum.android.cafe.activity.profile.ProfileFollowerViewModel;
import net.daum.android.cafe.activity.profile.ProfileFollowingViewModel;
import net.daum.android.cafe.activity.search.result.post.SearchPostResultFragment;
import net.daum.android.cafe.activity.setting.keyword.KeywordNotiSettingViewModel;
import net.daum.android.cafe.activity.setting.keyword.h;
import net.daum.android.cafe.activity.setting.keyword.state.NotificationState;
import net.daum.android.cafe.activity.write.memo.WriteFragment;
import net.daum.android.cafe.activity.write.memo.WriteMemoActivity;
import net.daum.android.cafe.extension.y;
import net.daum.android.cafe.model.ArticleInfo;
import net.daum.android.cafe.model.chat.ChatInfo;
import net.daum.android.cafe.model.commentwrite.CommentInputData;
import net.daum.android.cafe.model.write.AttachableImage;
import net.daum.android.cafe.util.V;
import net.daum.android.cafe.util.v0;
import net.daum.android.cafe.util.x0;
import net.daum.android.cafe.widget.cafelayout.tabbar.main.MainTab;
import u5.j;
import u5.p;

public final class k implements c, d, a, o, g, androidx.activity.result.c, net.daum.android.cafe.widget.cafelayout.navigationbar.g, o3.a, ob.k, p {
    public final int b;
    public final Object c;

    public k(Object object0, int v) {
        this.b = v;
        this.c = object0;
        super();
    }

    @Override  // A7.c
    public Object apply(Object object0, Object object1) {
        A.checkNotNullParameter(object0, "p0");
        A.checkNotNullParameter(object1, "p1");
        return (androidx.core.util.g)((b)this.c).invoke(object0, object1);
    }

    @Override  // o3.a
    public Object execute() {
        switch(this.b) {
            case 0: {
                return ((r)(((n3.c)this.c))).loadClientMetrics();
            }
            case 1: {
                ((r)((n)this.c).i).resetClientMetrics();
                return null;
            }
            case 2: {
                return ((r)(((n3.d)this.c))).cleanUp();
            }
            default: {
                m3.p p0 = (m3.p)this.c;
                for(Object object0: ((r)p0.b).loadActiveContexts()) {
                    p0.c.schedule(((E)object0), 1);
                }
                return null;
            }
        }
    }

    @Override  // androidx.activity.result.c
    public void onActivityResult(Object object0) {
        Object object1 = this.c;
        switch(this.b) {
            case 16: {
                ((Boolean)object0).booleanValue();
                ((InitActivity)object1).h();
                return;
            }
            case 19: {
                A.checkNotNullParameter(((ActivityResult)object0), "result");
                if(((ActivityResult)object0).getResultCode() == -1) {
                    ((l)object1).refresh();
                }
                return;
            }
            case 26: {
                A.checkNotNullParameter(((ActivityResult)object0), "it");
                if(((ActivityResult)object0).getResultCode() == -1) {
                    Intent intent0 = ((ActivityResult)object0).getData();
                    ArticleInfo articleInfo0 = intent0 == null ? null : ((ArticleInfo)y.getSerializableExtraCompat(intent0, "return_article_info", ArticleInfo.class));
                    if(articleInfo0 != null) {
                        ((SearchPostResultFragment)object1).o(articleInfo0.getGrpcode(), articleInfo0.getFldid(), articleInfo0.getDataid());
                    }
                }
                return;
            }
            default: {
                A.checkNotNullParameter(((ActivityResult)object0), "it");
                Map map0 = ((WriteMemoActivity)object1).getPhotoEditor().onActivityResult(((ActivityResult)object0).getResultCode(), ((ActivityResult)object0).getData());
                if(map0 != null) {
                    ArrayList arrayList0 = new ArrayList(map0.values());
                    AttachableImage attachableImage0 = ((WriteMemoActivity)object1).A;
                    if(attachableImage0 == null) {
                        x0.showToast(((WriteMemoActivity)object1), Z0.ResizePhotoException_attach_fail);
                        return;
                    }
                    if(!arrayList0.isEmpty()) {
                        Object object2 = arrayList0.get(0);
                        A.checkNotNullExpressionValue(object2, "get(...)");
                        attachableImage0.setWorkedPathAndSize(((String)object2), V.getFileSize(((String)object2)));
                        WriteFragment writeFragment0 = ((WriteMemoActivity)object1).z;
                        if(writeFragment0 != null) {
                            writeFragment0.applyEditedPhoto(attachableImage0);
                        }
                    }
                }
            }
        }
    }

    @Override  // Ad.d
    public boolean onClick(Context context0, MainTab mainTab0, boolean z) {
        Object object0 = this.c;
        switch(this.b) {
            case 15: {
                A.checkNotNullParameter(context0, "<unused var>");
                A.checkNotNullParameter(mainTab0, "tab");
                if(z) {
                    ((HomeMainActivity)object0).i().onReselectMainTab(mainTab0);
                    return true;
                }
                ((HomeMainActivity)object0).startActivity(m.newIntentForUserSelectedTab$default(HomeMainActivity.Companion, ((HomeMainActivity)object0), mainTab0, null, null, 12, null));
                return true;
            }
            case 17: {
                A.checkNotNullParameter(context0, "<unused var>");
                A.checkNotNullParameter(mainTab0, "tab");
                if(z && mainTab0 == MainTab.MY_FEED) {
                    ((MyFeedActivity)object0).getClass();
                    ((MyFeedViewModel)((MyFeedActivity)object0).y.getValue(((MyFeedActivity)object0), MyFeedActivity.z[0])).onReselect();
                    return true;
                }
                return false;
            }
            default: {
                A.checkNotNullParameter(context0, "<unused var>");
                A.checkNotNullParameter(mainTab0, "tab");
                if(z && mainTab0 == MainTab.MY_NOTICE) {
                    ((MyNoticeViewModel)((MyNoticeActivity)object0).y.getValue()).onTabReselected();
                    return true;
                }
                return false;
            }
        }
    }

    @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.g
    public void onClickTitle(View view0) {
        Object object0 = this.c;
        if(this.b != 7) {
            ChatInfo chatInfo0 = ((net.daum.android.cafe.activity.chat.controller.m)object0).a.getChatInfo();
            if(!((net.daum.android.cafe.activity.chat.controller.m)object0).a(chatInfo0)) {
                O9.a.goToTargetProfile(((net.daum.android.cafe.activity.chat.controller.m)object0).b, chatInfo0);
            }
            return;
        }
        A.checkNotNullParameter(view0, "it");
        net.daum.android.cafe.activity.cafe.home.d d0 = ((CafeHomeFragment)object0).t;
        net.daum.android.cafe.activity.cafe.home.d d1 = null;
        if(d0 == null) {
            A.throwUninitializedPropertyAccessException("cafeHomeDelegate");
            d0 = null;
        }
        net.daum.android.cafe.activity.cafe.home.d d2 = ((CafeHomeFragment)object0).t;
        if(d2 == null) {
            A.throwUninitializedPropertyAccessException("cafeHomeDelegate");
        }
        else {
            d1 = d2;
        }
        d0.setExpand(d1.isCollapsed());
    }

    @Override  // u5.p
    public void onConfigureTab(j j0, int v) {
        String s;
        String s2;
        String s1;
        Object object0 = this.c;
        switch(this.b) {
            case 5: {
                A.checkNotNullParameter(j0, "tab");
                switch(v) {
                    case 0: {
                        s1 = ((FanCafeHomeDelegate)object0).a.getString(Z0.latest);
                        break;
                    }
                    case 1: {
                        s1 = ((FanCafeHomeDelegate)object0).a.getString(Z0.popular);
                        break;
                    }
                    default: {
                        s1 = ((FanCafeHomeDelegate)object0).a.getString(Z0.gallery);
                    }
                }
                j0.setText(s1);
                j0.setCustomView(V0.tab_52);
                return;
            }
            case 6: {
                A.checkNotNullParameter(j0, "tab");
                switch(v) {
                    case 0: {
                        s2 = ((GeneralCafeHomeDelegate)object0).a.getString(Z0.latest);
                        break;
                    }
                    case 1: {
                        s2 = ((GeneralCafeHomeDelegate)object0).a.getString(Z0.popular);
                        break;
                    }
                    default: {
                        s2 = ((GeneralCafeHomeDelegate)object0).a.getString(Z0.gallery);
                    }
                }
                j0.setText(s2);
                j0.setCustomView(V0.tab_52);
                return;
            }
            case 18: {
                A.checkNotNullParameter(j0, "tab");
                j0.setCustomView(V0.tab_52);
                j0.setText((v == 0 ? ((MyFeedFragment)object0).getString(Z0.subscription) : ((MyFeedFragment)object0).getString(Z0.bookmark)));
                return;
            }
            default: {
                Context context0 = ((MyNoticeFragment)object0).requireContext();
                A.checkNotNullExpressionValue(context0, "requireContext(...)");
                A.checkNotNull(j0);
                switch(v) {
                    case 0: {
                        s = ((MyNoticeFragment)object0).getString(Z0.cafe);
                        A.checkNotNullExpressionValue(s, "getString(...)");
                        break;
                    }
                    case 1: {
                        s = ((MyNoticeFragment)object0).getString(Z0.table);
                        A.checkNotNullExpressionValue(s, "getString(...)");
                        break;
                    }
                    default: {
                        s = ((MyNoticeFragment)object0).getString(Z0.MyNoticeView_chat);
                        A.checkNotNullExpressionValue(s, "getString(...)");
                    }
                }
                v0.setTabLayoutWithCount(context0, j0, s, ((MyNoticeFragment)object0).q(v));
            }
        }
    }

    @Override  // G1.o
    public void onRefresh() {
        switch(this.b) {
            case 8: {
                BestArticleFragment bestArticleFragment0 = (BestArticleFragment)this.c;
                U u0 = bestArticleFragment0.s;
                if(u0 == null) {
                    A.throwUninitializedPropertyAccessException("binding");
                    u0 = null;
                }
                u0.fragmentBestArticleLayoutRefreshList.setRefreshing(true);
                ((CafeHomeViewModel)bestArticleFragment0.r.getValue()).setEvent(CafeHomeEventType.RefreshBannerAd);
                bestArticleFragment0.n().reloadData();
                return;
            }
            case 9: {
                PhotoGalleryFragment photoGalleryFragment0 = (PhotoGalleryFragment)this.c;
                J0 j00 = photoGalleryFragment0.o;
                if(j00 == null) {
                    A.throwUninitializedPropertyAccessException("binding");
                    j00 = null;
                }
                j00.fragmentPhotoArticleLayoutRefresh.setRefreshing(true);
                ((CafeHomeViewModel)photoGalleryFragment0.m.getValue()).setEvent(CafeHomeEventType.RefreshBannerAd);
                photoGalleryFragment0.m().reloadData();
                return;
            }
            case 10: {
                ImageGridArticleFragment imageGridArticleFragment0 = (ImageGridArticleFragment)this.c;
                b0 b00 = imageGridArticleFragment0.t;
                if(b00 == null) {
                    A.throwUninitializedPropertyAccessException("binding");
                    b00 = null;
                }
                b00.fragmentFanmagazineLayoutRefresh.setRefreshing(true);
                ((CafeHomeViewModel)imageGridArticleFragment0.r.getValue()).setEvent(CafeHomeEventType.RefreshBannerAd);
                imageGridArticleFragment0.n().reloadData();
                return;
            }
            case 11: {
                RecentArticleFragment recentArticleFragment0 = (RecentArticleFragment)this.c;
                T0 t00 = recentArticleFragment0.t;
                if(t00 == null) {
                    A.throwUninitializedPropertyAccessException("binding");
                    t00 = null;
                }
                t00.fragmentRecentArticleLayoutRefreshList.setRefreshing(true);
                ((CafeHomeViewModel)recentArticleFragment0.r.getValue()).setEvent(CafeHomeEventType.RefreshBannerAd);
                recentArticleFragment0.n().reloadData();
                return;
            }
            case 13: {
                CafeMenuLayout cafeMenuLayout0 = (CafeMenuLayout)this.c;
                if(cafeMenuLayout0.e.length() > 0) {
                    net.daum.android.cafe.activity.cafe.menu.view.b b0 = cafeMenuLayout0.g;
                    if(b0 != null) {
                        ((net.daum.android.cafe.activity.cafe.view.d)b0).onRequestGetBoardList(cafeMenuLayout0.e);
                    }
                }
                return;
            }
            case 22: {
                ((NoticeCafeActionSubTabFragment)this.c).onRefresh();
                return;
            }
            case 23: {
                ((ProfileBlockFragment)this.c).l().getList();
                return;
            }
            case 24: {
                ((ProfileFollowerViewModel)this.c).loadInit();
                return;
            }
            default: {
                ((ProfileFollowingViewModel)this.c).loadInit();
            }
        }
    }

    @Override  // N4.g
    public void onSuccess(Object object0) {
        ((S)this.c).invoke(object0);
    }

    @Override  // Dd.a
    public void success(int v, CommentInputData commentInputData0, boolean z) {
        A.checkNotNullParameter(commentInputData0, "inputData");
        ((CafeArticleViewFragment)this.c).o().refreshAfterWriteSuccess(v, commentInputData0, z);
        ((CafeArticleViewFragment)this.c).s(false);
    }

    @Override  // ob.k
    public void updatePushSetting(int v, NotificationState notificationState0) {
        A.checkNotNullParameter(notificationState0, "type");
        KeywordNotiSettingViewModel keywordNotiSettingViewModel0 = ((h)this.c).h;
        if(keywordNotiSettingViewModel0 != null) {
            keywordNotiSettingViewModel0.updatePushSetting(v, notificationState0);
        }
    }
}

