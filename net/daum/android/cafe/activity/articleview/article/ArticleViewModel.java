package net.daum.android.cafe.activity.articleview.article;

import Gc.c;
import Gc.e;
import Gc.h;
import U7.p;
import U7.q;
import Yb.a;
import Yb.f;
import cc.d;
import kotlin.L;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.N0;
import kotlinx.coroutines.V;
import kotlinx.coroutines.flow.c0;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.j;
import net.daum.android.cafe.activity.comment.LastReadCommentId;
import net.daum.android.cafe.activity.popular.read.ReadUnreadDelegate;
import net.daum.android.cafe.model.Article;
import net.daum.android.cafe.model.Comments;
import net.daum.android.cafe.model.article.ArticleData;
import net.daum.android.cafe.model.article.ArticleMeta;
import net.daum.android.cafe.model.cafe.GrpcodeModel;
import net.daum.android.cafe.model.history.ReadUnreadCheckable;
import net.daum.android.cafe.util.W;
import net.daum.android.cafe.util.h0;
import net.daum.android.cafe.util.z;
import net.daum.android.cafe.v5.domain.model.CafeAsyncState.Error;
import net.daum.android.cafe.v5.domain.model.CafeAsyncState.Success;
import net.daum.android.cafe.v5.domain.model.CafeAsyncState;
import net.daum.android.cafe.v5.presentation.base.CafeFlow;
import net.daum.android.cafe.v5.presentation.base.CafeStateStoreFlow;
import net.daum.android.cafe.v5.presentation.base.CafeStateViewModel;
import net.daum.android.cafe.v5.presentation.base.i;
import net.daum.android.cafe.v5.presentation.base.t;

@Metadata(d1 = {"\u0000\u00B4\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000B\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001F\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0005\b\u0007\u0018\u00002\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\b\u0012\u0004\u0012\u00020\u00050\u0004:\u0001kBW\b\u0007\u0012\u0006\u0010\u0006\u001A\u00020\u0007\u0012\u0006\u0010\b\u001A\u00020\t\u0012\u0006\u0010\n\u001A\u00020\u000B\u0012\u0006\u0010\f\u001A\u00020\r\u0012\u0006\u0010\u000E\u001A\u00020\u000F\u0012\u0006\u0010\u0010\u001A\u00020\u0011\u0012\b\b\u0001\u0010\u0012\u001A\u00020\u0013\u0012\b\b\u0001\u0010\u0014\u001A\u00020\u0015\u0012\b\b\u0001\u0010\u0016\u001A\u00020\u0017\u00A2\u0006\u0004\b\u0018\u0010\u0019J\b\u00105\u001A\u000206H\u0002J\u0010\u00107\u001A\u0002082\b\b\u0002\u00109\u001A\u00020*J\u0010\u0010:\u001A\u0002082\u0006\u0010;\u001A\u00020<H\u0002J\u0010\u0010=\u001A\u0002082\u0006\u0010>\u001A\u00020\u0002H\u0002J\u000E\u0010?\u001A\u0002082\u0006\u0010@\u001A\u00020AJ\u000E\u0010B\u001A\u0002082\u0006\u0010C\u001A\u00020*J\u000E\u0010D\u001A\u0002082\u0006\u0010E\u001A\u00020!J\u0012\u00107\u001A\u0002082\b\u0010@\u001A\u0004\u0018\u00010AH\u0002J\u000E\u0010F\u001A\u0002082\u0006\u0010G\u001A\u00020!J\u0006\u0010H\u001A\u000208J\u0006\u0010I\u001A\u000208J\u0006\u0010J\u001A\u000208J\u0006\u0010K\u001A\u000208J\u000E\u0010L\u001A\u0002082\u0006\u0010M\u001A\u00020\u0017J\u0006\u0010N\u001A\u000208J\u000E\u0010O\u001A\u0002082\u0006\u0010P\u001A\u00020\u0017J\u0010\u0010Q\u001A\u0002082\u0006\u0010;\u001A\u00020<H\u0002J\u000E\u0010R\u001A\u0002082\u0006\u0010M\u001A\u00020\u0017J\u000E\u0010S\u001A\u0002082\u0006\u0010M\u001A\u00020\u0017J\u000E\u0010T\u001A\u0002082\u0006\u0010U\u001A\u00020\u0017J\u0006\u0010V\u001A\u000208J\u0006\u0010W\u001A\u000208J\u0006\u0010X\u001A\u000208J\u0006\u0010Y\u001A\u000208J\u0006\u0010Z\u001A\u000208J\u0006\u0010[\u001A\u000208J\u0006\u0010\\\u001A\u000208J\u0010\u0010]\u001A\u0002062\u0006\u0010;\u001A\u00020<H\u0002J\u000E\u0010^\u001A\u0002062\u0006\u0010_\u001A\u00020*J\u0017\u0010`\u001A\b\u0012\u0004\u0012\u00020*0a2\u0006\u0010b\u001A\u00020\u0005H\u0096\u0001J\u0016\u0010c\u001A\u00020\u001B2\u0006\u0010b\u001A\u00020\u0005H\u0096A\u00A2\u0006\u0002\u0010dJ\u0019\u0010e\u001A\n\u0012\u0006\u0012\u0004\u0018\u00010\u00170a2\u0006\u0010b\u001A\u00020\u0005H\u0096\u0001J\u0016\u0010f\u001A\u00020g2\u0006\u0010b\u001A\u00020\u0005H\u0096A\u00A2\u0006\u0002\u0010dJ \u0010h\u001A\u0002082\u0006\u0010b\u001A\u00020\u00052\b\u0010i\u001A\u0004\u0018\u00010\u0017H\u0096A\u00A2\u0006\u0002\u0010jR\u000E\u0010\u0006\u001A\u00020\u0007X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\b\u001A\u00020\tX\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\n\u001A\u00020\u000BX\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\f\u001A\u00020\rX\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u000E\u001A\u00020\u000FX\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u0010\u001A\u00020\u0011X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u001A\u0010\u001A\u001A\u00020\u001BX\u0086\u000E\u00A2\u0006\u000E\n\u0000\u001A\u0004\b\u001C\u0010\u001D\"\u0004\b\u001E\u0010\u001FR\u001E\u0010 \u001A\u0004\u0018\u00010!X\u0086\u000E\u00A2\u0006\u0010\n\u0002\u0010&\u001A\u0004\b\"\u0010#\"\u0004\b$\u0010%R#\u0010\'\u001A\u0014\u0012\u0010\u0012\u000E\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020*0)0(\u00A2\u0006\b\n\u0000\u001A\u0004\b+\u0010,R\u0019\u0010-\u001A\n\u0012\u0006\u0012\u0004\u0018\u00010.0(\u00A2\u0006\b\n\u0000\u001A\u0004\b/\u0010,R\u0017\u00100\u001A\b\u0012\u0004\u0012\u00020201\u00A2\u0006\b\n\u0000\u001A\u0004\b3\u00104\u00A8\u0006l"}, d2 = {"Lnet/daum/android/cafe/activity/articleview/article/ArticleViewModel;", "Lnet/daum/android/cafe/v5/presentation/base/CafeStateViewModel;", "Lnet/daum/android/cafe/activity/articleview/article/ArticleViewUiState;", "Lnet/daum/android/cafe/activity/articleview/article/ArticleViewUiEvent;", "Lnet/daum/android/cafe/activity/popular/read/ReadUnreadDelegate;", "Lnet/daum/android/cafe/model/history/ReadUnreadCheckable;", "getLoginStateUseCase", "Lnet/daum/android/cafe/login/domain/usecase/GetLoginStateUseCase;", "getGrpCodeFromGrpIdUseCase", "Lnet/daum/android/cafe/v5/domain/usecase/cafe/GetGrpCodeFromGrpIdUseCase;", "getArticleUseCase", "Lnet/daum/android/cafe/v5/domain/usecase/cafe/GetArticleUseCase;", "getBookmarkStateUseCase", "Lnet/daum/android/cafe/v5/domain/usecase/cafe/GetBookmarkStateUseCase;", "getCommentsUseCase", "Lnet/daum/android/cafe/v5/domain/usecase/cafe/GetCommentsUseCase;", "readUnreadDelegate", "Lnet/daum/android/cafe/activity/popular/read/ReadUnreadDelegateImpl;", "articleData", "Lnet/daum/android/cafe/model/article/ArticleData;", "viewType", "Lnet/daum/android/cafe/activity/articleview/article/ArticleViewType;", "grpId", "", "<init>", "(Lnet/daum/android/cafe/login/domain/usecase/GetLoginStateUseCase;Lnet/daum/android/cafe/v5/domain/usecase/cafe/GetGrpCodeFromGrpIdUseCase;Lnet/daum/android/cafe/v5/domain/usecase/cafe/GetArticleUseCase;Lnet/daum/android/cafe/v5/domain/usecase/cafe/GetBookmarkStateUseCase;Lnet/daum/android/cafe/v5/domain/usecase/cafe/GetCommentsUseCase;Lnet/daum/android/cafe/activity/popular/read/ReadUnreadDelegateImpl;Lnet/daum/android/cafe/model/article/ArticleData;Lnet/daum/android/cafe/activity/articleview/article/ArticleViewType;Ljava/lang/String;)V", "previousLastReadCommentId", "Lnet/daum/android/cafe/activity/comment/LastReadCommentId;", "getPreviousLastReadCommentId", "()Lnet/daum/android/cafe/activity/comment/LastReadCommentId;", "setPreviousLastReadCommentId", "(Lnet/daum/android/cafe/activity/comment/LastReadCommentId;)V", "prevOrientation", "", "getPrevOrientation", "()Ljava/lang/Integer;", "setPrevOrientation", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "bookmark", "Lkotlinx/coroutines/flow/StateFlow;", "Lkotlin/Pair;", "", "getBookmark", "()Lkotlinx/coroutines/flow/StateFlow;", "errorLayout", "Lnet/daum/android/cafe/widget/errorlayout/ErrorLayoutType;", "getErrorLayout", "bottomTabBarState", "Lnet/daum/android/cafe/v5/presentation/base/CafeStateFlow;", "Lnet/daum/android/cafe/activity/articleview/article/composable/ArticleViewBottomTabBarState;", "getBottomTabBarState", "()Lnet/daum/android/cafe/v5/presentation/base/CafeStateFlow;", "collectLoginState", "Lkotlinx/coroutines/Job;", "loadArticle", "", "clearWebView", "updateWhenLoadedArticle", "article", "Lnet/daum/android/cafe/model/Article;", "loadBookmarkState", "uiState", "loadArticleBeforePush", "articleMeta", "Lnet/daum/android/cafe/model/article/ArticleMeta;", "handleBookmarkStateResponse", "isBookmarked", "loadArticleAt", "newPage", "loadComments", "insertSeq", "toggleNightMode", "openCommentsActivity", "showCommentWriteForm", "openWriterProfile", "openCommentProfile", "commentSeq", "openBoard", "loadArticleImageList", "imageUrl", "sendImageSizeLog", "loadCommentImageList", "openCommentMenu", "downloadAddFile", "addFileUrl", "sendReport", "toggleBookmark", "visitCafe", "showShareDialog", "showMoreDialog", "handleOnBackPressed", "onCreateContextMenu", "loadAndUpdateLastReadCommentId", "setBottomTabBarVisible", "isVisible", "contains", "Lkotlinx/coroutines/flow/Flow;", "content", "getPostLastCommentId", "(Lnet/daum/android/cafe/model/history/ReadUnreadCheckable;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPostLastCommentIdAsFlow", "insertReadPost", "", "insertReadPostAndComment", "latestReadCommentId", "(Lnet/daum/android/cafe/model/history/ReadUnreadCheckable;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Factory", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class ArticleViewModel extends CafeStateViewModel implements ReadUnreadDelegate {
    public static final int $stable = 8;
    public final e0 A;
    public final t B;
    public final d r;
    public final h s;
    public final c t;
    public final Gc.d u;
    public final e v;
    public final net.daum.android.cafe.activity.popular.read.d w;
    public LastReadCommentId x;
    public Integer y;
    public final e0 z;

    public ArticleViewModel(d d0, h h0, c c0, Gc.d d1, e e0, net.daum.android.cafe.activity.popular.read.d d2, ArticleData articleData0, ArticleViewType articleViewType0, String s) {
        A.checkNotNullParameter(d0, "getLoginStateUseCase");
        A.checkNotNullParameter(h0, "getGrpCodeFromGrpIdUseCase");
        A.checkNotNullParameter(c0, "getArticleUseCase");
        A.checkNotNullParameter(d1, "getBookmarkStateUseCase");
        A.checkNotNullParameter(e0, "getCommentsUseCase");
        A.checkNotNullParameter(d2, "readUnreadDelegate");
        A.checkNotNullParameter(articleData0, "articleData");
        A.checkNotNullParameter(articleViewType0, "viewType");
        A.checkNotNullParameter(s, "grpId");
        super(new ArticleViewUiState(articleData0, articleViewType0, s, null, null, false, false, 120, null));
        this.r = d0;
        this.s = h0;
        this.t = c0;
        this.u = d1;
        this.v = e0;
        this.w = d2;
        this.x = new LastReadCommentId(null, false, 3, null);
        G g0 = new G(this.getStateFlow$app_prodRelease());
        Pair pair0 = new Pair(Boolean.FALSE, Boolean.FALSE);
        this.z = j.stateIn(g0, this.getScope(), c0.Companion.getLazily(), pair0);
        this.A = j.stateIn(new H(this.getStateFlow$app_prodRelease()), this.getScope(), c0.Companion.getLazily(), null);
        V8.d d3 = new V8.d(articleViewType0, false, false, 0, false, false, 62, null);
        this.B = CafeFlow.Companion.stateFlow(d3);
        CafeStateViewModel.launch$default(this, null, new ArticleViewModel.collectLoginState.1(this, null), 1, null);
    }

    public static final d access$getGetLoginStateUseCase$p(ArticleViewModel articleViewModel0) {
        return articleViewModel0.r;
    }

    public static final void access$loadBookmarkState(ArticleViewModel articleViewModel0, ArticleViewUiState articleViewUiState0) {
        articleViewModel0.getClass();
        f f0 = articleViewUiState0.getLoginState();
        if(f0 instanceof a) {
            ((a)f0).getData();
            articleViewModel0.launchInScopeWithState(articleViewModel0.mapIfSuccess(articleViewModel0.mapIfError(CafeStateStoreFlow.stateValueFlow$default(articleViewModel0, null, new E(articleViewModel0, z.makePcUrl(articleViewUiState0.getArticleMeta()), 1), 1, null), new ArticleViewModel.loadBookmarkState.1.2(null)), new ArticleViewModel.loadBookmarkState.1.3(null)));
        }
    }

    public static final void access$updateWhenLoadedArticle(ArticleViewModel articleViewModel0, Article article0) {
        articleViewModel0.getClass();
        CafeStateViewModel.launch$default(articleViewModel0, null, new ArticleViewModel.loadAndUpdateLastReadCommentId.1(articleViewModel0, article0, null), 1, null);
        W.updateCafePageInfo(article0.getGrpcode(), article0.getFldid(), article0.getDataidToString());
    }

    @Override  // net.daum.android.cafe.activity.popular.read.ReadUnreadDelegate
    public kotlinx.coroutines.flow.h contains(Object object0) {
        return this.contains(((ReadUnreadCheckable)object0));
    }

    public kotlinx.coroutines.flow.h contains(ReadUnreadCheckable readUnreadCheckable0) {
        A.checkNotNullParameter(readUnreadCheckable0, "content");
        return this.w.contains(readUnreadCheckable0);
    }

    public final void downloadAddFile(String s) {
        A.checkNotNullParameter(s, "addFileUrl");
        this.withState(new y(this, s, 2));
    }

    public final e0 getBookmark() {
        return this.z;
    }

    public final t getBottomTabBarState() {
        return this.B;
    }

    public final e0 getErrorLayout() {
        return this.A;
    }

    @Override  // net.daum.android.cafe.activity.popular.read.ReadUnreadDelegate
    public Object getPostLastCommentId(Object object0, kotlin.coroutines.d d0) {
        return this.getPostLastCommentId(((ReadUnreadCheckable)object0), d0);
    }

    public Object getPostLastCommentId(ReadUnreadCheckable readUnreadCheckable0, kotlin.coroutines.d d0) {
        return this.w.getPostLastCommentId(readUnreadCheckable0, d0);
    }

    @Override  // net.daum.android.cafe.activity.popular.read.ReadUnreadDelegate
    public kotlinx.coroutines.flow.h getPostLastCommentIdAsFlow(Object object0) {
        return this.getPostLastCommentIdAsFlow(((ReadUnreadCheckable)object0));
    }

    public kotlinx.coroutines.flow.h getPostLastCommentIdAsFlow(ReadUnreadCheckable readUnreadCheckable0) {
        A.checkNotNullParameter(readUnreadCheckable0, "content");
        return this.w.getPostLastCommentIdAsFlow(readUnreadCheckable0);
    }

    public final Integer getPrevOrientation() {
        return this.y;
    }

    public final LastReadCommentId getPreviousLastReadCommentId() {
        return this.x;
    }

    public final void handleBookmarkStateResponse(boolean z) {
        this.setState(new androidx.room.support.f(z, 2));
    }

    public final void handleOnBackPressed() {
        this.withState(new net.daum.android.cafe.activity.articleview.article.z(this, 2));
    }

    @Override  // net.daum.android.cafe.activity.popular.read.ReadUnreadDelegate
    public Object insertReadPost(Object object0, kotlin.coroutines.d d0) {
        return this.insertReadPost(((ReadUnreadCheckable)object0), d0);
    }

    public Object insertReadPost(ReadUnreadCheckable readUnreadCheckable0, kotlin.coroutines.d d0) {
        return this.w.insertReadPost(readUnreadCheckable0, d0);
    }

    @Override  // net.daum.android.cafe.activity.popular.read.ReadUnreadDelegate
    public Object insertReadPostAndComment(Object object0, String s, kotlin.coroutines.d d0) {
        return this.insertReadPostAndComment(((ReadUnreadCheckable)object0), s, d0);
    }

    public Object insertReadPostAndComment(ReadUnreadCheckable readUnreadCheckable0, String s, kotlin.coroutines.d d0) {
        return this.w.insertReadPostAndComment(readUnreadCheckable0, s, d0);
    }

    public final void loadArticle(boolean z) {
        CafeStateViewModel.launchWithState$default(this, null, new q(z, null) {
            final boolean $clearWebView;
            Object L$0;
            Object L$1;
            boolean Z$0;
            int label;

            {
                ArticleViewModel.this = articleViewModel0;
                this.$clearWebView = z;
                super(3, d0);
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((V)object0), ((ArticleViewUiState)object1), ((kotlin.coroutines.d)object2));
            }

            public final Object invoke(V v0, ArticleViewUiState articleViewUiState0, kotlin.coroutines.d d0) {
                net.daum.android.cafe.activity.articleview.article.ArticleViewModel.loadArticle.1 articleViewModel$loadArticle$10 = new net.daum.android.cafe.activity.articleview.article.ArticleViewModel.loadArticle.1(ArticleViewModel.this, this.$clearWebView, d0);
                articleViewModel$loadArticle$10.L$0 = articleViewUiState0;
                return articleViewModel$loadArticle$10.invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                ArticleViewUiState articleViewUiState1;
                ArticleViewUiState articleViewUiState0 = (ArticleViewUiState)this.L$0;
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        net.daum.android.cafe.activity.articleview.article.ArticleViewModel.loadArticle.1.uiState.1 articleViewModel$loadArticle$1$uiState$10 = new p(null) {
                            int I$0;
                            Object L$0;
                            Object L$1;
                            int label;

                            {
                                ArticleViewModel.this = articleViewModel0;
                                super(2, d0);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                                kotlin.coroutines.d d1 = new net.daum.android.cafe.activity.articleview.article.ArticleViewModel.loadArticle.1.uiState.1(ArticleViewModel.this, d0);
                                d1.L$0 = object0;
                                return d1;
                            }

                            @Override  // U7.p
                            public Object invoke(Object object0, Object object1) {
                                return this.invoke(((String)object0), ((kotlin.coroutines.d)object1));
                            }

                            public final Object invoke(String s, kotlin.coroutines.d d0) {
                                return ((net.daum.android.cafe.activity.articleview.article.ArticleViewModel.loadArticle.1.uiState.1)this.create(s, d0)).invokeSuspend(L.INSTANCE);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object object0) {
                                String s = (String)this.L$0;
                                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                                switch(this.label) {
                                    case 0: {
                                        r.throwOnFailure(object0);
                                        kotlinx.coroutines.flow.h h0 = ArticleViewModel.this.s.invoke(s);
                                        kotlinx.coroutines.flow.h h1 = ArticleViewModel.this.ignoreCommonError(h0);
                                        net.daum.android.cafe.activity.articleview.article.ArticleViewModel.loadArticle.1.uiState.1.invokeSuspend..inlined.firstState.1 articleViewModel$loadArticle$1$uiState$1$invokeSuspend$$inlined$firstState$10 = new p() {
                                            Object L$0;
                                            int label;

                                            {
                                                super(2, d0);
                                            }

                                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                                                kotlin.coroutines.d d1 = new net.daum.android.cafe.activity.articleview.article.ArticleViewModel.loadArticle.1.uiState.1.invokeSuspend..inlined.firstState.1(d0);
                                                d1.L$0 = object0;
                                                return d1;
                                            }

                                            @Override  // U7.p
                                            public Object invoke(Object object0, Object object1) {
                                                return this.invoke(((CafeAsyncState)object0), ((kotlin.coroutines.d)object1));
                                            }

                                            public final Object invoke(CafeAsyncState cafeAsyncState0, kotlin.coroutines.d d0) {
                                                return ((net.daum.android.cafe.activity.articleview.article.ArticleViewModel.loadArticle.1.uiState.1.invokeSuspend..inlined.firstState.1)this.create(cafeAsyncState0, d0)).invokeSuspend(L.INSTANCE);
                                            }

                                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                            public final Object invokeSuspend(Object object0) {
                                                CafeAsyncState cafeAsyncState0 = (CafeAsyncState)this.L$0;
                                                if(this.label != 0) {
                                                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                                }
                                                r.throwOnFailure(object0);
                                                return cafeAsyncState0 instanceof Success || cafeAsyncState0 instanceof Error ? O7.a.boxBoolean(true) : O7.a.boxBoolean(false);
                                            }
                                        };
                                        this.L$0 = null;
                                        this.L$1 = null;
                                        this.I$0 = 0;
                                        this.label = 1;
                                        object0 = j.first(h1, articleViewModel$loadArticle$1$uiState$1$invokeSuspend$$inlined$firstState$10, this);
                                        if(object0 == object1) {
                                            return object1;
                                        }
                                        break;
                                    }
                                    case 1: {
                                        kotlinx.coroutines.flow.h h2 = (kotlinx.coroutines.flow.h)this.L$1;
                                        r.throwOnFailure(object0);
                                        break;
                                    }
                                    default: {
                                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                    }
                                }
                                GrpcodeModel grpcodeModel0 = (GrpcodeModel)((CafeAsyncState)object0).getData();
                                if(grpcodeModel0 != null) {
                                    Object object2 = grpcodeModel0.getGrpcode();
                                    if(object2 != null) {
                                        return object2;
                                    }
                                }
                                return "";
                            }
                        };
                        this.L$0 = articleViewUiState0;
                        this.label = 1;
                        object0 = articleViewUiState0.ifBlankGrpCode(articleViewModel$loadArticle$1$uiState$10, this);
                        if(object0 == object1) {
                            return object1;
                        }
                        goto label_12;
                    }
                    case 1: {
                        r.throwOnFailure(object0);
                    label_12:
                        boolean z = h0.INSTANCE.isNightMode();
                        C c0 = new C(ArticleViewModel.this, ((ArticleViewUiState)object0), z, articleViewUiState0);
                        kotlinx.coroutines.flow.h h0 = CafeStateStoreFlow.stateValueFlow$default(ArticleViewModel.this, null, c0, 1, null);
                        net.daum.android.cafe.activity.articleview.article.ArticleViewModel.loadArticle.1.2 articleViewModel$loadArticle$1$20 = new q() {
                            Object L$0;
                            Object L$1;
                            int label;

                            {
                                super(3, d0);
                            }

                            @Override  // U7.q
                            public Object invoke(Object object0, Object object1, Object object2) {
                                return this.invoke(((ArticleViewUiState)object0), ((CafeAsyncState)object1), ((kotlin.coroutines.d)object2));
                            }

                            public final Object invoke(ArticleViewUiState articleViewUiState0, CafeAsyncState cafeAsyncState0, kotlin.coroutines.d d0) {
                                net.daum.android.cafe.activity.articleview.article.ArticleViewModel.loadArticle.1.2 articleViewModel$loadArticle$1$20 = new net.daum.android.cafe.activity.articleview.article.ArticleViewModel.loadArticle.1.2(d0);
                                articleViewModel$loadArticle$1$20.L$0 = articleViewUiState0;
                                articleViewModel$loadArticle$1$20.L$1 = cafeAsyncState0;
                                return articleViewModel$loadArticle$1$20.invokeSuspend(L.INSTANCE);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object object0) {
                                ArticleViewUiState articleViewUiState0 = (ArticleViewUiState)this.L$0;
                                CafeAsyncState cafeAsyncState0 = (CafeAsyncState)this.L$1;
                                if(this.label != 0) {
                                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                }
                                r.throwOnFailure(object0);
                                return ArticleViewUiState.copy$default(articleViewUiState0, null, null, null, null, cafeAsyncState0, false, false, 0x6F, null);
                            }
                        };
                        kotlinx.coroutines.flow.h h1 = ArticleViewModel.this.mapOnEach(h0, articleViewModel$loadArticle$1$20);
                        net.daum.android.cafe.activity.articleview.article.ArticleViewModel.loadArticle.1.3 articleViewModel$loadArticle$1$30 = new q() {
                            Object L$0;
                            Object L$1;
                            int label;

                            {
                                super(3, d0);
                            }

                            @Override  // U7.q
                            public Object invoke(Object object0, Object object1, Object object2) {
                                return this.invoke(((ArticleViewUiState)object0), ((Article)object1), ((kotlin.coroutines.d)object2));
                            }

                            public final Object invoke(ArticleViewUiState articleViewUiState0, Article article0, kotlin.coroutines.d d0) {
                                net.daum.android.cafe.activity.articleview.article.ArticleViewModel.loadArticle.1.3 articleViewModel$loadArticle$1$30 = new net.daum.android.cafe.activity.articleview.article.ArticleViewModel.loadArticle.1.3(d0);
                                articleViewModel$loadArticle$1$30.L$0 = articleViewUiState0;
                                articleViewModel$loadArticle$1$30.L$1 = article0;
                                return articleViewModel$loadArticle$1$30.invokeSuspend(L.INSTANCE);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object object0) {
                                ArticleViewUiState articleViewUiState0 = (ArticleViewUiState)this.L$0;
                                Article article0 = (Article)this.L$1;
                                if(this.label != 0) {
                                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                }
                                r.throwOnFailure(object0);
                                ArticleData articleData0 = articleViewUiState0.getArticleData();
                                articleData0.setArticle(article0);
                                return ArticleViewUiState.copy$default(articleViewUiState0, articleData0, null, null, null, null, false, false, 0x7E, null);
                            }
                        };
                        kotlinx.coroutines.flow.h h2 = ArticleViewModel.this.mapIfSuccess(h1, articleViewModel$loadArticle$1$30);
                        net.daum.android.cafe.activity.articleview.article.ArticleViewModel.loadArticle.1.4 articleViewModel$loadArticle$1$40 = new p(null) {
                            final boolean $isNightMode;
                            Object L$0;
                            int label;

                            {
                                this.$isNightMode = z;
                                super(2, d0);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                                kotlin.coroutines.d d1 = new net.daum.android.cafe.activity.articleview.article.ArticleViewModel.loadArticle.1.4(this.$isNightMode, d0);
                                d1.L$0 = object0;
                                return d1;
                            }

                            @Override  // U7.p
                            public Object invoke(Object object0, Object object1) {
                                return this.invoke(((ArticleViewUiState)object0), ((kotlin.coroutines.d)object1));
                            }

                            public final Object invoke(ArticleViewUiState articleViewUiState0, kotlin.coroutines.d d0) {
                                return ((net.daum.android.cafe.activity.articleview.article.ArticleViewModel.loadArticle.1.4)this.create(articleViewUiState0, d0)).invokeSuspend(L.INSTANCE);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object object0) {
                                ArticleViewUiState articleViewUiState0 = (ArticleViewUiState)this.L$0;
                                if(this.label != 0) {
                                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                }
                                r.throwOnFailure(object0);
                                return ArticleViewUiState.copy$default(articleViewUiState0, null, null, null, null, null, false, this.$isNightMode, 0x3F, null);
                            }
                        };
                        kotlinx.coroutines.flow.h h3 = ArticleViewModel.this.mapIfLoading(h2, articleViewModel$loadArticle$1$40);
                        D d0 = new D(ArticleViewModel.this, this.$clearWebView);
                        kotlinx.coroutines.flow.h h4 = ArticleViewModel.this.withState(h3, d0);
                        this.L$0 = null;
                        this.L$1 = (ArticleViewUiState)object0;
                        this.Z$0 = z;
                        this.label = 2;
                        if(ArticleViewModel.this.collectAndSetState(h4, this) == object1) {
                            return object1;
                        }
                        articleViewUiState1 = (ArticleViewUiState)object0;
                        break;
                    }
                    case 2: {
                        articleViewUiState1 = (ArticleViewUiState)this.L$1;
                        r.throwOnFailure(object0);
                        break;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                ArticleViewModel.access$loadBookmarkState(ArticleViewModel.this, articleViewUiState1);
                return L.INSTANCE;

                @O7.d(c = "net.daum.android.cafe.activity.articleview.article.ArticleViewModel$loadArticle$1$1$1", f = "ArticleViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
                @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lnet/daum/android/cafe/model/Article;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
                final class net.daum.android.cafe.activity.articleview.article.ArticleViewModel.loadArticle.1.1.1 extends SuspendLambda implements p {
                    final ArticleViewUiState $curState;
                    Object L$0;
                    int label;

                    public net.daum.android.cafe.activity.articleview.article.ArticleViewModel.loadArticle.1.1.1(ArticleViewUiState articleViewUiState0, kotlin.coroutines.d d0) {
                        this.$curState = articleViewUiState0;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                        kotlin.coroutines.d d1 = new net.daum.android.cafe.activity.articleview.article.ArticleViewModel.loadArticle.1.1.1(this.$curState, d0);
                        d1.L$0 = object0;
                        return d1;
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((Article)object0), ((kotlin.coroutines.d)object1));
                    }

                    public final Object invoke(Article article0, kotlin.coroutines.d d0) {
                        return ((net.daum.android.cafe.activity.articleview.article.ArticleViewModel.loadArticle.1.1.1)this.create(article0, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        Article article0 = (Article)this.L$0;
                        if(this.label != 0) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        }
                        r.throwOnFailure(object0);
                        article0.setSearchCtx(this.$curState.getArticleMeta().getSearchCtx());
                        return L.INSTANCE;
                    }
                }

            }

            private static final kotlinx.coroutines.flow.h invokeSuspend$lambda$0(ArticleViewModel articleViewModel0, ArticleViewUiState articleViewUiState0, boolean z, ArticleViewUiState articleViewUiState1) {
                return articleViewModel0.onSuccess(articleViewModel0.t.invoke(articleViewUiState0.getArticleMeta(), z), new net.daum.android.cafe.activity.articleview.article.ArticleViewModel.loadArticle.1.1.1(articleViewUiState1, null));
            }

            private static final L invokeSuspend$lambda$1(ArticleViewModel articleViewModel0, boolean z, ArticleViewUiState articleViewUiState0) {
                articleViewModel0.setEvent(new X(articleViewUiState0, z));
                ArticleViewModel.access$updateWhenLoadedArticle(articleViewModel0, articleViewUiState0.requireArticle());
                return L.INSTANCE;
            }
        }, 1, null);
    }

    public static void loadArticle$default(ArticleViewModel articleViewModel0, boolean z, int v, Object object0) {
        if((v & 1) != 0) {
            z = false;
        }
        articleViewModel0.loadArticle(z);
    }

    public final void loadArticleAt(int v) {
        this.withState(new F(v, this));
    }

    public final void loadArticleBeforePush(ArticleMeta articleMeta0) {
        A.checkNotNullParameter(articleMeta0, "articleMeta");
        this.withState(new net.daum.android.cafe.activity.articleview.article.A(this, articleMeta0));
    }

    public final void loadArticleImageList(String s) {
        A.checkNotNullParameter(s, "imageUrl");
        this.withState(new y(this, s, 3));
    }

    public final void loadCommentImageList(String s) {
        A.checkNotNullParameter(s, "commentSeq");
        this.withState(new y(s, this, 0));
    }

    public final void loadComments(int v) {
        CafeStateViewModel.launchWithState$default(this, null, new q(v, null) {
            final int $insertSeq;
            Object L$0;
            Object L$1;
            int label;

            {
                ArticleViewModel.this = articleViewModel0;
                this.$insertSeq = v;
                super(3, d0);
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((V)object0), ((ArticleViewUiState)object1), ((kotlin.coroutines.d)object2));
            }

            public final Object invoke(V v0, ArticleViewUiState articleViewUiState0, kotlin.coroutines.d d0) {
                net.daum.android.cafe.activity.articleview.article.ArticleViewModel.loadComments.1 articleViewModel$loadComments$10 = new net.daum.android.cafe.activity.articleview.article.ArticleViewModel.loadComments.1(ArticleViewModel.this, this.$insertSeq, d0);
                articleViewModel$loadComments$10.L$0 = articleViewUiState0;
                return articleViewModel$loadComments$10.invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                ArticleViewUiState articleViewUiState0 = (ArticleViewUiState)this.L$0;
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        ArticleMeta articleMeta0 = articleViewUiState0.getArticleMeta();
                        E e0 = new E(ArticleViewModel.this, articleMeta0, 0);
                        kotlinx.coroutines.flow.h h0 = CafeStateStoreFlow.stateValueFlow$default(ArticleViewModel.this, null, e0, 1, null);
                        net.daum.android.cafe.activity.articleview.article.ArticleViewModel.loadComments.1.2 articleViewModel$loadComments$1$20 = new q() {
                            Object L$0;
                            Object L$1;
                            int label;

                            {
                                super(3, d0);
                            }

                            @Override  // U7.q
                            public Object invoke(Object object0, Object object1, Object object2) {
                                return this.invoke(((ArticleViewUiState)object0), ((Comments)object1), ((kotlin.coroutines.d)object2));
                            }

                            public final Object invoke(ArticleViewUiState articleViewUiState0, Comments comments0, kotlin.coroutines.d d0) {
                                net.daum.android.cafe.activity.articleview.article.ArticleViewModel.loadComments.1.2 articleViewModel$loadComments$1$20 = new net.daum.android.cafe.activity.articleview.article.ArticleViewModel.loadComments.1.2(d0);
                                articleViewModel$loadComments$1$20.L$0 = articleViewUiState0;
                                articleViewModel$loadComments$1$20.L$1 = comments0;
                                return articleViewModel$loadComments$1$20.invokeSuspend(L.INSTANCE);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object object0) {
                                ArticleViewUiState articleViewUiState0 = (ArticleViewUiState)this.L$0;
                                Comments comments0 = (Comments)this.L$1;
                                if(this.label != 0) {
                                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                }
                                r.throwOnFailure(object0);
                                ArticleData articleData0 = articleViewUiState0.getArticleData();
                                Article article0 = articleData0.getArticle();
                                if(article0 != null) {
                                    article0.setComment(comments0.getComment());
                                }
                                articleData0.setComments(comments0.getComment(), comments0.totalSize);
                                return ArticleViewUiState.copy$default(articleViewUiState0, articleData0, null, null, null, null, false, false, 0x7E, null);
                            }
                        };
                        kotlinx.coroutines.flow.h h1 = ArticleViewModel.this.mapIfSuccess(h0, articleViewModel$loadComments$1$20);
                        F f0 = new F(ArticleViewModel.this, this.$insertSeq);
                        kotlinx.coroutines.flow.h h2 = ArticleViewModel.this.withState(h1, f0);
                        this.L$0 = null;
                        this.L$1 = null;
                        this.label = 1;
                        return ArticleViewModel.this.collectAndSetState(h2, this) == object1 ? object1 : L.INSTANCE;
                    }
                    case 1: {
                        ArticleMeta articleMeta1 = (ArticleMeta)this.L$1;
                        r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }

            private static final kotlinx.coroutines.flow.h invokeSuspend$lambda$0(ArticleViewModel articleViewModel0, ArticleMeta articleMeta0) {
                String s = articleMeta0.getGrpcode();
                A.checkNotNullExpressionValue(s, "getGrpcode(...)");
                String s1 = articleMeta0.getFldid();
                A.checkNotNullExpressionValue(s1, "getFldid(...)");
                String s2 = articleMeta0.getDataid();
                A.checkNotNullExpressionValue(s2, "getDataid(...)");
                return articleViewModel0.ignoreCommonError(articleViewModel0.v.invoke(s, s1, s2));
            }

            private static final L invokeSuspend$lambda$1(ArticleViewModel articleViewModel0, int v, ArticleViewUiState articleViewUiState0) {
                articleViewModel0.setEvent(new d0(articleViewUiState0.getArticleData(), v));
                return L.INSTANCE;
            }
        }, 1, null);
    }

    public final void onCreateContextMenu() {
        this.withState(new net.daum.android.cafe.activity.articleview.article.z(this, 4));
    }

    public final void openBoard() {
        this.withState(new net.daum.android.cafe.activity.articleview.article.z(this, 1));
    }

    public final void openCommentMenu(String s) {
        A.checkNotNullParameter(s, "commentSeq");
        this.withState(new y(s, this, 4));
    }

    public final void openCommentProfile(String s) {
        A.checkNotNullParameter(s, "commentSeq");
        this.withState(new y(s, this, 1));
    }

    public final void openCommentsActivity() {
        this.withState(new net.daum.android.cafe.activity.articleview.article.z(this, 11));
    }

    public final void openWriterProfile() {
        this.withState(new net.daum.android.cafe.activity.articleview.article.z(this, 10));
    }

    public final void sendReport() {
        this.withState(new net.daum.android.cafe.activity.articleview.article.z(this, 0));
    }

    public final N0 setBottomTabBarVisible(boolean z) {
        return CafeStateViewModel.launch$default(this, null, new p(z, null) {
            final boolean $isVisible;
            int label;

            {
                ArticleViewModel.this = articleViewModel0;
                this.$isVisible = z;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.activity.articleview.article.ArticleViewModel.setBottomTabBarVisible.1(ArticleViewModel.this, this.$isVisible, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(V v0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.activity.articleview.article.ArticleViewModel.setBottomTabBarVisible.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        V8.d d0 = V8.d.copy$default(((V8.d)((i)ArticleViewModel.this.getBottomTabBarState()).getValue()), null, this.$isVisible, false, 0, false, false, 61, null);
                        this.label = 1;
                        return ArticleViewModel.this.emit(ArticleViewModel.this.getBottomTabBarState(), d0, this) == object1 ? object1 : L.INSTANCE;
                    }
                    case 1: {
                        r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        }, 1, null);
    }

    public final void setPrevOrientation(Integer integer0) {
        this.y = integer0;
    }

    public final void setPreviousLastReadCommentId(LastReadCommentId lastReadCommentId0) {
        A.checkNotNullParameter(lastReadCommentId0, "<set-?>");
        this.x = lastReadCommentId0;
    }

    public final void showCommentWriteForm() {
        this.withState(new net.daum.android.cafe.activity.articleview.article.z(this, 6));
    }

    public final void showMoreDialog() {
        this.withState(new net.daum.android.cafe.activity.articleview.article.z(this, 8));
    }

    public final void showShareDialog() {
        this.withState(new net.daum.android.cafe.activity.articleview.article.z(this, 5));
    }

    public final void toggleBookmark() {
        this.withState(new net.daum.android.cafe.activity.articleview.article.z(this, 3));
    }

    public final void toggleNightMode() {
        this.setState(new net.daum.android.cafe.activity.articleview.article.z(this, 9));
    }

    public final void visitCafe() {
        this.withState(new net.daum.android.cafe.activity.articleview.article.z(this, 7));
    }
}

