package net.daum.android.cafe;

import I9.h;
import Wa.k;
import g9.y;
import java.util.Map;
import k7.a;
import net.daum.android.cafe.activity.articleview.article.ArticleViewActivity;
import net.daum.android.cafe.activity.articleview.article.b;
import net.daum.android.cafe.activity.cafe.CafeActivity;
import net.daum.android.cafe.activity.cafe.U;
import net.daum.android.cafe.activity.cafe.apply.ApplyWriteActivity;
import net.daum.android.cafe.activity.chat.ChatRoomActivity;
import net.daum.android.cafe.activity.comment.CommentsActivity;
import net.daum.android.cafe.activity.comment.c;
import net.daum.android.cafe.activity.homemain.HomeMainActivity;
import net.daum.android.cafe.activity.homemain.w;
import net.daum.android.cafe.activity.image.ImageViewerActivity;
import net.daum.android.cafe.activity.image.l;
import net.daum.android.cafe.activity.init.InitActivity;
import net.daum.android.cafe.activity.myfeed.MyFeedActivity;
import net.daum.android.cafe.activity.myfeed.i;
import net.daum.android.cafe.activity.notice.MyNoticeActivity;
import net.daum.android.cafe.activity.photo.PickPhotoActivity;
import net.daum.android.cafe.activity.photo.j;
import net.daum.android.cafe.activity.popular.table.PopularTableActivity;
import net.daum.android.cafe.activity.popular.table.g;
import net.daum.android.cafe.activity.profile.ProfileActivity;
import net.daum.android.cafe.activity.profile.o;
import net.daum.android.cafe.activity.search.SearchActivity;
import net.daum.android.cafe.activity.search.n;
import net.daum.android.cafe.activity.select.SelectHotplaceActivity;
import net.daum.android.cafe.activity.setting.SettingActivity;
import net.daum.android.cafe.activity.setting.z0;
import net.daum.android.cafe.activity.write.article.CafeWriteArticleActivity;
import net.daum.android.cafe.activity.write.article.D;
import net.daum.android.cafe.activity.write.article.WriteCafeSelectActivity;
import net.daum.android.cafe.activity.write.article.Z;
import net.daum.android.cafe.activity.write.memo.WriteMemoActivity;
import net.daum.android.cafe.v5.presentation.screen.home.create.HomeCreateActivity;
import net.daum.android.cafe.v5.presentation.screen.home.create.u;
import net.daum.android.cafe.v5.presentation.screen.ocafe.create.OcafeCreateOtableActivity;
import net.daum.android.cafe.v5.presentation.screen.ocafe.explore.OcafeTableExploreActivity;
import net.daum.android.cafe.v5.presentation.screen.ocafe.explore.f;
import net.daum.android.cafe.v5.presentation.screen.ocafe.latest.OcafeLatestPostActivity;
import net.daum.android.cafe.v5.presentation.screen.ocafe.profile.OcafeProfileCreateOrEditActivity;
import net.daum.android.cafe.v5.presentation.screen.ocafe.profile.imageviewer.ProfileImageViewerActivity;
import net.daum.android.cafe.v5.presentation.screen.ocafe.profile.imageviewer.q;
import net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.OcafeProfileActivity;
import net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.certified.OcafeProfileCertifiedActivity;
import net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.e;
import net.daum.android.cafe.v5.presentation.screen.ocafe.profile.list.OcafeProfileListActivity;
import net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.OcafeSearchShotActivity;
import net.daum.android.cafe.v5.presentation.screen.otable.OtableActivity;
import net.daum.android.cafe.v5.presentation.screen.otable.v;
import net.daum.android.cafe.v5.presentation.screen.otable.write.OtableWriteActivity;
import net.daum.android.cafe.v5.presentation.screen.otable.write.selecttable.OtableWriteSelectTableActivity;
import net.daum.android.cafe.v5.presentation.screen.otable.write.selecttable.m;
import net.daum.android.cafe.v5.presentation.screen.otable.write.setting.OtableWriteSettingActivity;
import net.daum.android.cafe.v5.presentation.screen.otable.write.t;

public abstract class u0 implements h, k, y, a, b, U, c, w, l, net.daum.android.cafe.activity.init.c, i, net.daum.android.cafe.activity.notice.h, j, g, o, n, z0, D, Z, net.daum.android.cafe.activity.write.memo.l, u, net.daum.android.cafe.v5.presentation.screen.ocafe.create.l, f, net.daum.android.cafe.v5.presentation.screen.ocafe.latest.j, net.daum.android.cafe.v5.presentation.screen.ocafe.profile.f, q, net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.certified.g, e, net.daum.android.cafe.v5.presentation.screen.ocafe.profile.list.e, net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.e, v, m, net.daum.android.cafe.v5.presentation.screen.otable.write.setting.g, t, o7.a, o7.j, p7.l, p7.t, r7.a {
    public u0() {
        super();
    }

    @Override  // p7.l
    public abstract n7.c fragmentComponentBuilder();

    @Override  // o7.a
    public abstract o7.c getHiltInternalFactoryFactory();

    @Override  // o7.j
    public abstract n7.f getViewModelComponentBuilder();

    @Override  // o7.j
    public abstract Map getViewModelKeys();

    @Override  // g9.y
    public abstract void injectApplyWriteActivity(ApplyWriteActivity arg1);

    @Override  // net.daum.android.cafe.activity.articleview.article.b
    public abstract void injectArticleViewActivity(ArticleViewActivity arg1);

    @Override  // net.daum.android.cafe.activity.cafe.U
    public abstract void injectCafeActivity(CafeActivity arg1);

    @Override  // net.daum.android.cafe.activity.write.article.D
    public abstract void injectCafeWriteArticleActivity(CafeWriteArticleActivity arg1);

    @Override  // I9.h
    public abstract void injectChatRoomActivity(ChatRoomActivity arg1);

    @Override  // net.daum.android.cafe.activity.comment.c
    public abstract void injectCommentsActivity(CommentsActivity arg1);

    @Override  // net.daum.android.cafe.v5.presentation.screen.home.create.u
    public abstract void injectHomeCreateActivity(HomeCreateActivity arg1);

    @Override  // net.daum.android.cafe.activity.homemain.w
    public abstract void injectHomeMainActivity(HomeMainActivity arg1);

    @Override  // net.daum.android.cafe.activity.image.l
    public abstract void injectImageViewerActivity(ImageViewerActivity arg1);

    @Override  // net.daum.android.cafe.activity.init.c
    public abstract void injectInitActivity(InitActivity arg1);

    @Override  // net.daum.android.cafe.activity.myfeed.i
    public abstract void injectMyFeedActivity(MyFeedActivity arg1);

    @Override  // net.daum.android.cafe.activity.notice.h
    public abstract void injectMyNoticeActivity(MyNoticeActivity arg1);

    @Override  // net.daum.android.cafe.v5.presentation.screen.ocafe.create.l
    public abstract void injectOcafeCreateOtableActivity(OcafeCreateOtableActivity arg1);

    @Override  // net.daum.android.cafe.v5.presentation.screen.ocafe.latest.j
    public abstract void injectOcafeLatestPostActivity(OcafeLatestPostActivity arg1);

    @Override  // net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.e
    public abstract void injectOcafeProfileActivity(OcafeProfileActivity arg1);

    @Override  // net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.certified.g
    public abstract void injectOcafeProfileCertifiedActivity(OcafeProfileCertifiedActivity arg1);

    @Override  // net.daum.android.cafe.v5.presentation.screen.ocafe.profile.f
    public abstract void injectOcafeProfileCreateOrEditActivity(OcafeProfileCreateOrEditActivity arg1);

    @Override  // net.daum.android.cafe.v5.presentation.screen.ocafe.profile.list.e
    public abstract void injectOcafeProfileListActivity(OcafeProfileListActivity arg1);

    @Override  // net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.e
    public abstract void injectOcafeSearchShotActivity(OcafeSearchShotActivity arg1);

    @Override  // net.daum.android.cafe.v5.presentation.screen.ocafe.explore.f
    public abstract void injectOcafeTableExploreActivity(OcafeTableExploreActivity arg1);

    @Override  // net.daum.android.cafe.v5.presentation.screen.otable.v
    public abstract void injectOtableActivity(OtableActivity arg1);

    @Override  // net.daum.android.cafe.v5.presentation.screen.otable.write.t
    public abstract void injectOtableWriteActivity(OtableWriteActivity arg1);

    @Override  // net.daum.android.cafe.v5.presentation.screen.otable.write.selecttable.m
    public abstract void injectOtableWriteSelectTableActivity(OtableWriteSelectTableActivity arg1);

    @Override  // net.daum.android.cafe.v5.presentation.screen.otable.write.setting.g
    public abstract void injectOtableWriteSettingActivity(OtableWriteSettingActivity arg1);

    @Override  // net.daum.android.cafe.activity.photo.j
    public abstract void injectPickPhotoActivity(PickPhotoActivity arg1);

    @Override  // net.daum.android.cafe.activity.popular.table.g
    public abstract void injectPopularTableActivity(PopularTableActivity arg1);

    @Override  // net.daum.android.cafe.activity.profile.o
    public abstract void injectProfileActivity(ProfileActivity arg1);

    @Override  // net.daum.android.cafe.v5.presentation.screen.ocafe.profile.imageviewer.q
    public abstract void injectProfileImageViewerActivity(ProfileImageViewerActivity arg1);

    @Override  // net.daum.android.cafe.activity.search.n
    public abstract void injectSearchActivity(SearchActivity arg1);

    @Override  // Wa.k
    public abstract void injectSelectHotplaceActivity(SelectHotplaceActivity arg1);

    @Override  // net.daum.android.cafe.activity.setting.z0
    public abstract void injectSettingActivity(SettingActivity arg1);

    @Override  // net.daum.android.cafe.activity.write.article.Z
    public abstract void injectWriteCafeSelectActivity(WriteCafeSelectActivity arg1);

    @Override  // net.daum.android.cafe.activity.write.memo.l
    public abstract void injectWriteMemoActivity(WriteMemoActivity arg1);

    @Override  // p7.t
    public abstract n7.e viewComponentBuilder();
}

