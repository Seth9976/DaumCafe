package net.daum.android.cafe;

import android.app.Activity;
import android.os.Handler;
import com.google.common.collect.ImmutableMap;
import com.kakao.kphotopicker.PhotoEditor;
import dagger.internal.a;
import dagger.internal.e;
import dagger.internal.h;
import java.util.Map;
import n7.c;
import n7.f;
import net.daum.android.cafe.activity.articleview.article.ArticleViewActivity;
import net.daum.android.cafe.activity.articleview.article.K;
import net.daum.android.cafe.activity.articleview.article.common.r;
import net.daum.android.cafe.activity.cafe.CafeActivity;
import net.daum.android.cafe.activity.cafe.T;
import net.daum.android.cafe.activity.cafe.V;
import net.daum.android.cafe.activity.cafe.apply.ApplyWriteActivity;
import net.daum.android.cafe.activity.cafe.articlelist.B;
import net.daum.android.cafe.activity.cafe.view.CafeViewController;
import net.daum.android.cafe.activity.chat.ChatRoomActivity;
import net.daum.android.cafe.activity.comment.CommentsActivity;
import net.daum.android.cafe.activity.comment.w0;
import net.daum.android.cafe.activity.homemain.HomeMainActivity;
import net.daum.android.cafe.activity.homemain.v;
import net.daum.android.cafe.activity.homemain.x;
import net.daum.android.cafe.activity.image.ImageViewerActivity;
import net.daum.android.cafe.activity.init.InitActivity;
import net.daum.android.cafe.activity.init.g;
import net.daum.android.cafe.activity.myfeed.MyFeedActivity;
import net.daum.android.cafe.activity.myfeed.y;
import net.daum.android.cafe.activity.notice.J;
import net.daum.android.cafe.activity.notice.MyNoticeActivity;
import net.daum.android.cafe.activity.notice.cafeaction.s;
import net.daum.android.cafe.activity.notice.chat.w;
import net.daum.android.cafe.activity.notice.chat.z;
import net.daum.android.cafe.activity.notice.ocafe.q;
import net.daum.android.cafe.activity.photo.PickPhotoActivity;
import net.daum.android.cafe.activity.popular.table.PopularTableActivity;
import net.daum.android.cafe.activity.popular.view.popularpageselect.i;
import net.daum.android.cafe.activity.profile.ProfileActivity;
import net.daum.android.cafe.activity.search.SearchActivity;
import net.daum.android.cafe.activity.search.m;
import net.daum.android.cafe.activity.select.SelectHotplaceActivity;
import net.daum.android.cafe.activity.setting.R0;
import net.daum.android.cafe.activity.setting.SettingActivity;
import net.daum.android.cafe.activity.write.article.CafeWriteArticleActivity;
import net.daum.android.cafe.activity.write.article.E;
import net.daum.android.cafe.activity.write.article.P;
import net.daum.android.cafe.activity.write.article.WriteCafeSelectActivity;
import net.daum.android.cafe.activity.write.article.i0;
import net.daum.android.cafe.activity.write.memo.WriteMemoActivity;
import net.daum.android.cafe.download.CafeDownloadManager;
import net.daum.android.cafe.v5.di.L0;
import net.daum.android.cafe.v5.domain.feature.MainTabBarController;
import net.daum.android.cafe.v5.presentation.screen.home.create.HomeCreateActivity;
import net.daum.android.cafe.v5.presentation.screen.ocafe.N;
import net.daum.android.cafe.v5.presentation.screen.ocafe.certified.l;
import net.daum.android.cafe.v5.presentation.screen.ocafe.create.OcafeCreateOtableActivity;
import net.daum.android.cafe.v5.presentation.screen.ocafe.create.viewmodel.A;
import net.daum.android.cafe.v5.presentation.screen.ocafe.explore.OcafeTableExploreActivity;
import net.daum.android.cafe.v5.presentation.screen.ocafe.explore.contents.o;
import net.daum.android.cafe.v5.presentation.screen.ocafe.latest.OcafeLatestPostActivity;
import net.daum.android.cafe.v5.presentation.screen.ocafe.profile.OcafeProfileCreateOrEditActivity;
import net.daum.android.cafe.v5.presentation.screen.ocafe.profile.imageviewer.ProfileImageViewerActivity;
import net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.OcafeProfileActivity;
import net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.certified.OcafeProfileCertifiedActivity;
import net.daum.android.cafe.v5.presentation.screen.ocafe.profile.list.OcafeProfileListActivity;
import net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.OcafeSearchShotActivity;
import net.daum.android.cafe.v5.presentation.screen.otable.OcafeFavoriteEventHandler;
import net.daum.android.cafe.v5.presentation.screen.otable.OtableActivity;
import net.daum.android.cafe.v5.presentation.screen.otable.comment.g0;
import net.daum.android.cafe.v5.presentation.screen.otable.comment.k0;
import net.daum.android.cafe.v5.presentation.screen.otable.home.latest.S;
import net.daum.android.cafe.v5.presentation.screen.otable.home.t;
import net.daum.android.cafe.v5.presentation.screen.otable.post.E0;
import net.daum.android.cafe.v5.presentation.screen.otable.search.b0;
import net.daum.android.cafe.v5.presentation.screen.otable.search.h0;
import net.daum.android.cafe.v5.presentation.screen.otable.shot.u;
import net.daum.android.cafe.v5.presentation.screen.otable.write.H;
import net.daum.android.cafe.v5.presentation.screen.otable.write.OtableWriteActivity;
import net.daum.android.cafe.v5.presentation.screen.otable.write.selecttable.OtableWriteSelectTableActivity;
import net.daum.android.cafe.v5.presentation.screen.otable.write.setting.OtableWriteSettingActivity;

public final class k extends u0 {
    public final Activity a;
    public final F b;
    public final n c;
    public final k d;
    public final e e;
    public final e f;
    public final e g;
    public final e h;
    public final e i;
    public final e j;
    public final e k;
    public final e l;
    public final e m;
    public final e n;
    public final e o;
    public final e p;
    public final e q;
    public final e r;
    public final e s;
    public final e t;

    public k(F f0, n n0, Activity activity0) {
        super();
        this.d = this;
        this.b = f0;
        this.c = n0;
        this.a = activity0;
        this.e = a.provider(new j(f0, this, 1));
        this.f = a.provider(new j(f0, this, 0));
        this.g = a.provider(new j(f0, this, 2));
        this.h = a.provider(new j(f0, this, 3));
        this.i = a.provider(new j(f0, this, 4));
        this.j = a.provider(new j(f0, this, 6));
        this.k = a.provider(new j(f0, this, 5));
        this.l = a.provider(new j(f0, this, 7));
        this.m = a.provider(new j(f0, this, 8));
        this.n = a.provider(new j(f0, this, 9));
        this.o = h.provider(new j(f0, this, 11));
        this.p = a.provider(new j(f0, this, 13));
        this.q = a.provider(new j(f0, this, 12));
        this.r = h.provider(new j(f0, this, 14));
        this.s = h.provider(new j(f0, this, 15));
        this.t = h.provider(new j(f0, this, 10));
    }

    @Override  // net.daum.android.cafe.u0
    public c fragmentComponentBuilder() {
        return new p(this.b, this.c, this.d);
    }

    @Override  // net.daum.android.cafe.u0
    public o7.c getHiltInternalFactoryFactory() {
        return o7.e.newInstance(this.getViewModelKeys(), new I(this.b, this.c));
    }

    @Override  // net.daum.android.cafe.u0
    public f getViewModelComponentBuilder() {
        return new I(this.b, this.c);
    }

    @Override  // net.daum.android.cafe.u0
    public Map getViewModelKeys() {
        return dagger.internal.c.of(ImmutableMap.builderWithExpectedSize(0x4F).put(B.lazyClassKeyName, Boolean.TRUE).put(K.lazyClassKeyName, Boolean.TRUE).put(net.daum.android.cafe.activity.myfeed.bookmark.F.lazyClassKeyName, Boolean.TRUE).put(T.lazyClassKeyName, Boolean.TRUE).put(r.lazyClassKeyName, Boolean.TRUE).put(net.daum.android.cafe.activity.cafe.home.base.n.lazyClassKeyName, Boolean.TRUE).put(P.lazyClassKeyName, Boolean.TRUE).put(net.daum.android.cafe.v5.presentation.screen.ocafe.certified.f.lazyClassKeyName, Boolean.TRUE).put(l.lazyClassKeyName, Boolean.TRUE).put(w0.lazyClassKeyName, Boolean.TRUE).put(net.daum.android.cafe.v5.presentation.screen.home.create.p.lazyClassKeyName, Boolean.TRUE).put(v.lazyClassKeyName, Boolean.TRUE).put(net.daum.android.cafe.v5.presentation.screen.home.I.lazyClassKeyName, Boolean.TRUE).put(g.lazyClassKeyName, Boolean.TRUE).put(y.lazyClassKeyName, Boolean.TRUE).put(J.lazyClassKeyName, Boolean.TRUE).put(net.daum.android.cafe.activity.notice.cafeaction.p.lazyClassKeyName, Boolean.TRUE).put(s.lazyClassKeyName, Boolean.TRUE).put(w.lazyClassKeyName, Boolean.TRUE).put(z.lazyClassKeyName, Boolean.TRUE).put(q.lazyClassKeyName, Boolean.TRUE).put(net.daum.android.cafe.v5.presentation.screen.ocafe.profile.select.h.lazyClassKeyName, Boolean.TRUE).put(net.daum.android.cafe.v5.presentation.screen.ocafe.create.viewmodel.r.lazyClassKeyName, Boolean.TRUE).put(A.lazyClassKeyName, Boolean.TRUE).put(net.daum.android.cafe.v5.presentation.screen.drawer.J.lazyClassKeyName, Boolean.TRUE).put(net.daum.android.cafe.v5.presentation.screen.otable.k.lazyClassKeyName, Boolean.TRUE).put(net.daum.android.cafe.v5.presentation.screen.ocafe.latest.z.lazyClassKeyName, Boolean.TRUE).put(net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.blocked.h.lazyClassKeyName, Boolean.TRUE).put(net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.certified.l.lazyClassKeyName, Boolean.TRUE).put(net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.comments.s.lazyClassKeyName, Boolean.TRUE).put(net.daum.android.cafe.v5.presentation.screen.ocafe.profile.B.lazyClassKeyName, Boolean.TRUE).put(net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.createdtables.h.lazyClassKeyName, Boolean.TRUE).put(net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.joined.j.lazyClassKeyName, Boolean.TRUE).put(net.daum.android.cafe.v5.presentation.screen.ocafe.profile.list.l.lazyClassKeyName, Boolean.TRUE).put(net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.articles.q.lazyClassKeyName, Boolean.TRUE).put(net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.p.lazyClassKeyName, Boolean.TRUE).put(net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.query.e.lazyClassKeyName, Boolean.TRUE).put(net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.result.r.lazyClassKeyName, Boolean.TRUE).put(o.lazyClassKeyName, Boolean.TRUE).put(net.daum.android.cafe.v5.presentation.screen.ocafe.explore.B.lazyClassKeyName, Boolean.TRUE).put(net.daum.android.cafe.v5.presentation.screen.ocafe.explore.contents.v.lazyClassKeyName, Boolean.TRUE).put(N.lazyClassKeyName, Boolean.TRUE).put(u.lazyClassKeyName, Boolean.TRUE).put(g0.lazyClassKeyName, Boolean.TRUE).put(net.daum.android.cafe.v5.presentation.screen.otable.details.p.lazyClassKeyName, Boolean.TRUE).put(net.daum.android.cafe.v5.presentation.screen.otable.write.grammarcheck.c.lazyClassKeyName, Boolean.TRUE).put(t.lazyClassKeyName, Boolean.TRUE).put(S.lazyClassKeyName, Boolean.TRUE).put(net.daum.android.cafe.v5.presentation.screen.otable.details.modify.o.lazyClassKeyName, Boolean.TRUE).put(net.daum.android.cafe.v5.presentation.screen.otable.write.opengraph.c.lazyClassKeyName, Boolean.TRUE).put(net.daum.android.cafe.v5.presentation.screen.otable.home.popular.z.lazyClassKeyName, Boolean.TRUE).put(E0.lazyClassKeyName, Boolean.TRUE).put(net.daum.android.cafe.v5.presentation.screen.otable.restricted.n.lazyClassKeyName, Boolean.TRUE).put(net.daum.android.cafe.v5.presentation.screen.otable.search.v.lazyClassKeyName, Boolean.TRUE).put(net.daum.android.cafe.v5.presentation.screen.otable.search.S.lazyClassKeyName, Boolean.TRUE).put(b0.lazyClassKeyName, Boolean.TRUE).put(h0.lazyClassKeyName, Boolean.TRUE).put(net.daum.android.cafe.v5.presentation.screen.otable.details.A.lazyClassKeyName, Boolean.TRUE).put(net.daum.android.cafe.v5.presentation.screen.otable.P.lazyClassKeyName, Boolean.TRUE).put(k0.lazyClassKeyName, Boolean.TRUE).put(net.daum.android.cafe.v5.presentation.screen.otable.write.selecttable.t.lazyClassKeyName, Boolean.TRUE).put(net.daum.android.cafe.v5.presentation.screen.otable.write.setting.k.lazyClassKeyName, Boolean.TRUE).put(H.lazyClassKeyName, Boolean.TRUE).put(net.daum.android.cafe.activity.popular.view.k.lazyClassKeyName, Boolean.TRUE).put(i.lazyClassKeyName, Boolean.TRUE).put(net.daum.android.cafe.activity.popular.table.w.lazyClassKeyName, Boolean.TRUE).put(net.daum.android.cafe.activity.profile.n.lazyClassKeyName, Boolean.TRUE).put(net.daum.android.cafe.v5.presentation.screen.ocafe.profile.imageviewer.g.lazyClassKeyName, Boolean.TRUE).put(net.daum.android.cafe.activity.cafe.articlelist.read.h.lazyClassKeyName, Boolean.TRUE).put(m.lazyClassKeyName, Boolean.TRUE).put(net.daum.android.cafe.activity.search.result.comment.m.lazyClassKeyName, Boolean.TRUE).put(net.daum.android.cafe.activity.cafe.search.y.lazyClassKeyName, Boolean.TRUE).put(net.daum.android.cafe.activity.search.main.h.lazyClassKeyName, Boolean.TRUE).put(net.daum.android.cafe.activity.search.result.name.y.lazyClassKeyName, Boolean.TRUE).put(net.daum.android.cafe.activity.search.result.post.u.lazyClassKeyName, Boolean.TRUE).put(R0.lazyClassKeyName, Boolean.TRUE).put(net.daum.android.cafe.activity.myfeed.subscribe.K.lazyClassKeyName, Boolean.TRUE).put(i0.lazyClassKeyName, Boolean.TRUE).put(net.daum.android.cafe.activity.write.memo.q.lazyClassKeyName, Boolean.TRUE).build());
    }

    @Override  // net.daum.android.cafe.u0
    public void injectApplyWriteActivity(ApplyWriteActivity applyWriteActivity0) {
    }

    @Override  // net.daum.android.cafe.u0
    public void injectArticleViewActivity(ArticleViewActivity articleViewActivity0) {
    }

    @Override  // net.daum.android.cafe.u0
    public void injectCafeActivity(CafeActivity cafeActivity0) {
        V.injectBinding(cafeActivity0, ((Ib.a)this.f.get()));
        V.injectProgressDialog(cafeActivity0, ((Kd.c)this.g.get()));
        V.injectViewController(cafeActivity0, ((CafeViewController)this.h.get()));
        V.injectAddfileDownloadHelper(cafeActivity0, ((K8.c)this.i.get()));
    }

    @Override  // net.daum.android.cafe.u0
    public void injectCafeWriteArticleActivity(CafeWriteArticleActivity cafeWriteArticleActivity0) {
        E.injectPhotoEditor(cafeWriteArticleActivity0, ((PhotoEditor)this.p.get()));
        E.injectPhotoPicker(cafeWriteArticleActivity0, ((net.daum.android.cafe.external.editor.i)this.q.get()));
    }

    @Override  // net.daum.android.cafe.u0
    public void injectChatRoomActivity(ChatRoomActivity chatRoomActivity0) {
        I9.i.injectChatEventBus(chatRoomActivity0, ((I9.e)this.b.u.get()));
    }

    @Override  // net.daum.android.cafe.u0
    public void injectCommentsActivity(CommentsActivity commentsActivity0) {
    }

    @Override  // net.daum.android.cafe.u0
    public void injectHomeCreateActivity(HomeCreateActivity homeCreateActivity0) {
    }

    @Override  // net.daum.android.cafe.u0
    public void injectHomeMainActivity(HomeMainActivity homeMainActivity0) {
        x.injectMainTabBarController(homeMainActivity0, ((MainTabBarController)this.k.get()));
        x.injectOcafeFavoriteEventHandler(homeMainActivity0, ((OcafeFavoriteEventHandler)this.l.get()));
        x.injectUserStatusEventCollector(homeMainActivity0, ((net.daum.android.cafe.v5.presentation.screen.ocafe.y)this.m.get()));
        x.injectHomeMainComponentManager(homeMainActivity0, ((net.daum.android.cafe.v5.di.components.homemain.c)this.b.y.get()));
    }

    @Override  // net.daum.android.cafe.u0
    public void injectImageViewerActivity(ImageViewerActivity imageViewerActivity0) {
        net.daum.android.cafe.activity.image.m.injectCafeDownloadManager(imageViewerActivity0, ((CafeDownloadManager)this.n.get()));
    }

    @Override  // net.daum.android.cafe.u0
    public void injectInitActivity(InitActivity initActivity0) {
    }

    @Override  // net.daum.android.cafe.u0
    public void injectMyFeedActivity(MyFeedActivity myFeedActivity0) {
        net.daum.android.cafe.activity.myfeed.j.injectViewModelStoreOwner(myFeedActivity0, L0.provideHomeMainViewModelStoreOwner(((net.daum.android.cafe.v5.di.components.homemain.c)this.b.y.get())));
        net.daum.android.cafe.activity.myfeed.j.injectMainTabBarController(myFeedActivity0, ((MainTabBarController)this.k.get()));
    }

    @Override  // net.daum.android.cafe.u0
    public void injectMyNoticeActivity(MyNoticeActivity myNoticeActivity0) {
        net.daum.android.cafe.activity.notice.i.injectMainTabBarController(myNoticeActivity0, ((MainTabBarController)this.k.get()));
    }

    @Override  // net.daum.android.cafe.u0
    public void injectOcafeCreateOtableActivity(OcafeCreateOtableActivity ocafeCreateOtableActivity0) {
    }

    @Override  // net.daum.android.cafe.u0
    public void injectOcafeLatestPostActivity(OcafeLatestPostActivity ocafeLatestPostActivity0) {
    }

    @Override  // net.daum.android.cafe.u0
    public void injectOcafeProfileActivity(OcafeProfileActivity ocafeProfileActivity0) {
    }

    @Override  // net.daum.android.cafe.u0
    public void injectOcafeProfileCertifiedActivity(OcafeProfileCertifiedActivity ocafeProfileCertifiedActivity0) {
    }

    @Override  // net.daum.android.cafe.u0
    public void injectOcafeProfileCreateOrEditActivity(OcafeProfileCreateOrEditActivity ocafeProfileCreateOrEditActivity0) {
    }

    @Override  // net.daum.android.cafe.u0
    public void injectOcafeProfileListActivity(OcafeProfileListActivity ocafeProfileListActivity0) {
    }

    @Override  // net.daum.android.cafe.u0
    public void injectOcafeSearchShotActivity(OcafeSearchShotActivity ocafeSearchShotActivity0) {
    }

    @Override  // net.daum.android.cafe.u0
    public void injectOcafeTableExploreActivity(OcafeTableExploreActivity ocafeTableExploreActivity0) {
        net.daum.android.cafe.v5.presentation.screen.ocafe.explore.g.injectOcafeFavoriteEventHandler(ocafeTableExploreActivity0, ((OcafeFavoriteEventHandler)this.l.get()));
    }

    @Override  // net.daum.android.cafe.u0
    public void injectOtableActivity(OtableActivity otableActivity0) {
        net.daum.android.cafe.v5.presentation.screen.otable.w.injectHandler(otableActivity0, ((Handler)this.b.C.get()));
        net.daum.android.cafe.v5.presentation.screen.otable.w.injectOtableEventBus(otableActivity0, ((Qc.c)this.b.D.get()));
        net.daum.android.cafe.v5.presentation.screen.otable.w.injectOcafeFavoriteEventHandler(otableActivity0, ((OcafeFavoriteEventHandler)this.l.get()));
        net.daum.android.cafe.v5.presentation.screen.otable.w.injectUserStatusEventCollector(otableActivity0, ((net.daum.android.cafe.v5.presentation.screen.ocafe.y)this.m.get()));
    }

    @Override  // net.daum.android.cafe.u0
    public void injectOtableWriteActivity(OtableWriteActivity otableWriteActivity0) {
        net.daum.android.cafe.v5.presentation.screen.otable.write.u.injectPhotoEditor(otableWriteActivity0, ((PhotoEditor)this.p.get()));
        net.daum.android.cafe.v5.presentation.screen.otable.write.u.injectPhotoPicker(otableWriteActivity0, ((net.daum.android.cafe.external.editor.i)this.q.get()));
    }

    @Override  // net.daum.android.cafe.u0
    public void injectOtableWriteSelectTableActivity(OtableWriteSelectTableActivity otableWriteSelectTableActivity0) {
    }

    @Override  // net.daum.android.cafe.u0
    public void injectOtableWriteSettingActivity(OtableWriteSettingActivity otableWriteSettingActivity0) {
    }

    @Override  // net.daum.android.cafe.u0
    public void injectPickPhotoActivity(PickPhotoActivity pickPhotoActivity0) {
        net.daum.android.cafe.activity.photo.k.injectPickPhotoProcessorFactory(pickPhotoActivity0, ((net.daum.android.cafe.activity.photo.t)this.t.get()));
    }

    @Override  // net.daum.android.cafe.u0
    public void injectPopularTableActivity(PopularTableActivity popularTableActivity0) {
    }

    @Override  // net.daum.android.cafe.u0
    public void injectProfileActivity(ProfileActivity profileActivity0) {
    }

    @Override  // net.daum.android.cafe.u0
    public void injectProfileImageViewerActivity(ProfileImageViewerActivity profileImageViewerActivity0) {
    }

    @Override  // net.daum.android.cafe.u0
    public void injectSearchActivity(SearchActivity searchActivity0) {
    }

    @Override  // net.daum.android.cafe.u0
    public void injectSelectHotplaceActivity(SelectHotplaceActivity selectHotplaceActivity0) {
    }

    @Override  // net.daum.android.cafe.u0
    public void injectSettingActivity(SettingActivity settingActivity0) {
    }

    @Override  // net.daum.android.cafe.u0
    public void injectWriteCafeSelectActivity(WriteCafeSelectActivity writeCafeSelectActivity0) {
    }

    @Override  // net.daum.android.cafe.u0
    public void injectWriteMemoActivity(WriteMemoActivity writeMemoActivity0) {
        net.daum.android.cafe.activity.write.memo.m.injectPhotoEditor(writeMemoActivity0, ((PhotoEditor)this.p.get()));
    }

    @Override  // net.daum.android.cafe.u0
    public n7.e viewComponentBuilder() {
        return new G();  // 初始化器: Ljava/lang/Object;-><init>()V
    }
}

