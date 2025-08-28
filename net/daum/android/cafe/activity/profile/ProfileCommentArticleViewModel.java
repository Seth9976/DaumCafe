package net.daum.android.cafe.activity.profile;

import Pa.c;
import U7.l;
import ac.d;
import androidx.lifecycle.D0;
import androidx.lifecycle.S;
import androidx.lifecycle.X;
import androidx.lifecycle.r0;
import java.util.List;
import kotlin.L;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.activity.cafe.home.tabs.recent.o;
import net.daum.android.cafe.activity.profile.state.LoadingStatus;
import net.daum.android.cafe.exception.ExceptionCode;
import net.daum.android.cafe.exception.NestedCafeException;
import net.daum.android.cafe.extension.B;
import net.daum.android.cafe.model.profile.Article;
import net.daum.android.cafe.model.profile.ArticleResult;
import net.daum.android.cafe.model.profile.ProfileModel;
import net.daum.android.cafe.widget.errorlayout.ErrorLayoutType;

public final class ProfileCommentArticleViewModel extends D0 {
    public static final int $stable;
    public static final H Companion;
    public final r0 e;
    public final c f;
    public final d g;
    public final d h;
    public final X i;
    public final X j;
    public final d k;
    public final d l;
    public final X m;
    public final X n;
    public final d o;
    public final d p;

    static {
        ProfileCommentArticleViewModel.Companion = new H(null);
        ProfileCommentArticleViewModel.$stable = 8;
    }

    public ProfileCommentArticleViewModel(r0 r00) {
        A.checkNotNullParameter(r00, "handle");
        super();
        this.e = r00;
        this.f = new c();
        d d0 = new d();
        this.g = d0;
        this.h = d0;
        X x0 = new X();
        this.i = x0;
        this.j = x0;
        d d1 = new d();
        this.k = d1;
        this.l = d1;
        X x1 = new X();
        this.m = x1;
        this.n = x1;
        d d2 = new d();
        this.o = d2;
        this.p = d2;
        this.loadInit();
    }

    public static final void access$handleInitCommentList(ProfileCommentArticleViewModel profileCommentArticleViewModel0, ArticleResult articleResult0) {
        profileCommentArticleViewModel0.getClass();
        List list0 = articleResult0.getArticleList();
        X x0 = profileCommentArticleViewModel0.m;
        d d0 = profileCommentArticleViewModel0.g;
        if(!list0.isEmpty()) {
            d0.setValue(LoadingStatus.Idle);
            profileCommentArticleViewModel0.i.setValue(list0);
            x0.setValue(null);
            return;
        }
        d0.setValue(LoadingStatus.LoadInitError);
        x0.setValue(ErrorLayoutType.EMPTY_COMMENTED_ARTICLE);
    }

    public static final void access$handleInitError(ProfileCommentArticleViewModel profileCommentArticleViewModel0, Throwable throwable0) {
        profileCommentArticleViewModel0.g.setValue(LoadingStatus.LoadInitError);
        if(throwable0 instanceof NestedCafeException && A.areEqual("20005", ((NestedCafeException)throwable0).getNestException().getResultCode())) {
            profileCommentArticleViewModel0.k.call();
        }
        ErrorLayoutType errorLayoutType0 = ExceptionCode.getErrorLayoutType(throwable0);
        profileCommentArticleViewModel0.m.setValue(errorLayoutType0);
    }

    public static final void access$handleMoreCommentList(ProfileCommentArticleViewModel profileCommentArticleViewModel0, ArticleResult articleResult0) {
        profileCommentArticleViewModel0.g.setValue(LoadingStatus.Idle);
        List list0 = articleResult0.getArticleList();
        List list1 = (List)profileCommentArticleViewModel0.j.getValue();
        if(list1 != null) {
            Article article0 = (Article)s0.lastOrNull(list1);
            if(article0 != null) {
                Article article1 = (Article)s0.lastOrNull(list0);
                if(article1 != null && (!A.areEqual(article0.getFldid(), article1.getFldid()) || article0.getDataid() != article1.getDataid())) {
                    List list2 = B.join(((List)profileCommentArticleViewModel0.i.getValue()), list0);
                    profileCommentArticleViewModel0.i.setValue(list2);
                    return;
                }
            }
        }
        profileCommentArticleViewModel0.o.call();
    }

    public final S getCommentedListLiveData() {
        return this.j;
    }

    public final S getErrorLiveData() {
        return this.n;
    }

    public final S getHasNotMoreEvent() {
        return this.p;
    }

    public final S getLoadingEvent() {
        return this.h;
    }

    public final ProfileModel getProfileModel() {
        Object object0 = this.e.get("PROFILE_MODEL");
        A.checkNotNull(object0);
        return (ProfileModel)object0;
    }

    public final int getRowNum() {
        Integer integer0 = (Integer)this.e.remove("ROW_NUM");
        return integer0 == null ? 0 : ((int)integer0);
    }

    public final String getSearchCtx() {
        return (String)this.e.remove("SEARCH_CTX");
    }

    public final S getShowErrorDialogEvent() {
        return this.l;
    }

    public final void loadInit() {
        this.g.setValue(LoadingStatus.LoadInit);
        ProfileModel profileModel0 = this.getProfileModel();
        net.daum.android.cafe.activity.profile.ProfileCommentArticleViewModel.loadInit.1 profileCommentArticleViewModel$loadInit$10 = new l() {
            {
                super(1, object0, ProfileCommentArticleViewModel.class, "handleInitCommentList", "handleInitCommentList(Lnet/daum/android/cafe/model/profile/ArticleResult;)V", 0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((ArticleResult)object0));
                return L.INSTANCE;
            }

            public final void invoke(ArticleResult articleResult0) {
                A.checkNotNullParameter(articleResult0, "p0");
                ProfileCommentArticleViewModel.access$handleInitCommentList(((ProfileCommentArticleViewModel)this.receiver), articleResult0);
            }
        };
        net.daum.android.cafe.activity.profile.ProfileCommentArticleViewModel.loadInit.2 profileCommentArticleViewModel$loadInit$20 = new l() {
            {
                super(1, object0, ProfileCommentArticleViewModel.class, "handleInitError", "handleInitError(Ljava/lang/Throwable;)V", 0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((Throwable)object0));
                return L.INSTANCE;
            }

            public final void invoke(Throwable throwable0) {
                A.checkNotNullParameter(throwable0, "p0");
                ProfileCommentArticleViewModel.access$handleInitError(((ProfileCommentArticleViewModel)this.receiver), throwable0);
            }
        };
        this.f.loadCommentedList(profileModel0, profileCommentArticleViewModel$loadInit$10, profileCommentArticleViewModel$loadInit$20, true);
    }

    public final void loadMore() {
        this.g.setValue(LoadingStatus.LoadMore);
        ProfileModel profileModel0 = this.getProfileModel();
        net.daum.android.cafe.activity.profile.ProfileCommentArticleViewModel.loadMore.1 profileCommentArticleViewModel$loadMore$10 = new l() {
            {
                super(1, object0, ProfileCommentArticleViewModel.class, "handleMoreCommentList", "handleMoreCommentList(Lnet/daum/android/cafe/model/profile/ArticleResult;)V", 0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((ArticleResult)object0));
                return L.INSTANCE;
            }

            public final void invoke(ArticleResult articleResult0) {
                A.checkNotNullParameter(articleResult0, "p0");
                ProfileCommentArticleViewModel.access$handleMoreCommentList(((ProfileCommentArticleViewModel)this.receiver), articleResult0);
            }
        };
        o o0 = new o(this, 13);
        c.loadCommentedList$default(this.f, profileModel0, profileCommentArticleViewModel$loadMore$10, o0, false, 8, null);
    }

    public final void setProfileModel(ProfileModel profileModel0) {
        A.checkNotNullParameter(profileModel0, "value");
        this.e.set("PROFILE_MODEL", profileModel0);
    }

    public final void setRowNum(int v) {
        this.e.set("ROW_NUM", v);
    }

    public final void setSearchCtx(String s) {
        this.e.set("SEARCH_CTX", s);
    }
}

