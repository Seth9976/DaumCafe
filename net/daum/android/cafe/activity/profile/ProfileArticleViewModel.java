package net.daum.android.cafe.activity.profile;

import Pa.b;
import U7.l;
import ac.d;
import androidx.lifecycle.D0;
import androidx.lifecycle.S;
import androidx.lifecycle.X;
import androidx.lifecycle.r0;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.activity.cafe.home.tabs.recent.o;
import net.daum.android.cafe.activity.profile.state.LoadingStatus;
import net.daum.android.cafe.exception.ExceptionCode;
import net.daum.android.cafe.exception.NestedCafeException;
import net.daum.android.cafe.extension.B;
import net.daum.android.cafe.model.profile.ArticleResult;
import net.daum.android.cafe.model.profile.ProfileModel;
import net.daum.android.cafe.widget.errorlayout.ErrorLayoutType;

public final class ProfileArticleViewModel extends D0 {
    public static final int $stable;
    public static final u Companion;
    public final r0 e;
    public final b f;
    public final d g;
    public final d h;
    public final X i;
    public final X j;
    public final d k;
    public final d l;
    public final X m;
    public final X n;
    public final AtomicInteger o;

    static {
        ProfileArticleViewModel.Companion = new u(null);
        ProfileArticleViewModel.$stable = 8;
    }

    public ProfileArticleViewModel(r0 r00) {
        A.checkNotNullParameter(r00, "handle");
        super();
        this.e = r00;
        this.f = new b();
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
        this.o = new AtomicInteger();
        this.init();
    }

    public final void a(ArticleResult articleResult0) {
        X x0 = this.m;
        AtomicInteger atomicInteger0 = this.o;
        d d0 = this.g;
        if(!articleResult0.getArticleList().isEmpty()) {
            d0.setValue(LoadingStatus.Idle);
            atomicInteger0.set(articleResult0.getTotalSize());
            this.i.setValue(articleResult0.getArticleList());
            x0.setValue(null);
            return;
        }
        d0.setValue(LoadingStatus.LoadInitError);
        x0.setValue(ErrorLayoutType.EMPTY_All_ARTICLE);
        atomicInteger0.set(0);
    }

    public static final void access$handleInitError(ProfileArticleViewModel profileArticleViewModel0, Throwable throwable0) {
        profileArticleViewModel0.g.setValue(LoadingStatus.LoadInitError);
        if(throwable0 instanceof NestedCafeException && A.areEqual("20005", ((NestedCafeException)throwable0).getNestException().getResultCode())) {
            profileArticleViewModel0.k.call();
        }
        ErrorLayoutType errorLayoutType0 = ExceptionCode.getErrorLayoutType(throwable0);
        profileArticleViewModel0.m.setValue(errorLayoutType0);
        profileArticleViewModel0.o.set(0);
    }

    public static final void access$handleMoreArticleList(ProfileArticleViewModel profileArticleViewModel0, ArticleResult articleResult0) {
        profileArticleViewModel0.g.setValue(LoadingStatus.Idle);
        profileArticleViewModel0.o.set(articleResult0.getTotalSize());
        List list0 = B.join(((List)profileArticleViewModel0.i.getValue()), articleResult0.getArticleList());
        profileArticleViewModel0.i.setValue(list0);
    }

    public final S getArticleListLiveData() {
        return this.j;
    }

    public final S getErrorLiveData() {
        return this.n;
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

    public final int getTotalSize() {
        return this.o.get();
    }

    public final void init() {
        this.a(this.getProfileModel().getArticles());
        this.f.setSecondPage();
    }

    public final void loadInit() {
        this.g.setValue(LoadingStatus.LoadInit);
        ProfileModel profileModel0 = this.getProfileModel();
        net.daum.android.cafe.activity.profile.ProfileArticleViewModel.loadInit.1 profileArticleViewModel$loadInit$10 = new l() {
            {
                super(1, object0, ProfileArticleViewModel.class, "handleInitArticleList", "handleInitArticleList(Lnet/daum/android/cafe/model/profile/ArticleResult;)V", 0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((ArticleResult)object0));
                return L.INSTANCE;
            }

            public final void invoke(ArticleResult articleResult0) {
                A.checkNotNullParameter(articleResult0, "p0");
                ((ProfileArticleViewModel)this.receiver).a(articleResult0);
            }
        };
        net.daum.android.cafe.activity.profile.ProfileArticleViewModel.loadInit.2 profileArticleViewModel$loadInit$20 = new l() {
            {
                super(1, object0, ProfileArticleViewModel.class, "handleInitError", "handleInitError(Ljava/lang/Throwable;)V", 0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((Throwable)object0));
                return L.INSTANCE;
            }

            public final void invoke(Throwable throwable0) {
                A.checkNotNullParameter(throwable0, "p0");
                ProfileArticleViewModel.access$handleInitError(((ProfileArticleViewModel)this.receiver), throwable0);
            }
        };
        this.f.loadArticleList(profileModel0, profileArticleViewModel$loadInit$10, profileArticleViewModel$loadInit$20, true);
    }

    public final void loadMore() {
        this.g.setValue(LoadingStatus.LoadMore);
        ProfileModel profileModel0 = this.getProfileModel();
        net.daum.android.cafe.activity.profile.ProfileArticleViewModel.loadMore.1 profileArticleViewModel$loadMore$10 = new l() {
            {
                super(1, object0, ProfileArticleViewModel.class, "handleMoreArticleList", "handleMoreArticleList(Lnet/daum/android/cafe/model/profile/ArticleResult;)V", 0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((ArticleResult)object0));
                return L.INSTANCE;
            }

            public final void invoke(ArticleResult articleResult0) {
                A.checkNotNullParameter(articleResult0, "p0");
                ProfileArticleViewModel.access$handleMoreArticleList(((ProfileArticleViewModel)this.receiver), articleResult0);
            }
        };
        o o0 = new o(this, 9);
        b.loadArticleList$default(this.f, profileModel0, profileArticleViewModel$loadMore$10, o0, false, 8, null);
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

