package net.daum.android.cafe.activity.articleview.article.common;

import U7.p;
import androidx.lifecycle.r0;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.collections.s0;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.N0;
import kotlinx.coroutines.flow.h;
import net.daum.android.cafe.activity.articleview.article.ArticleViewType;
import net.daum.android.cafe.activity.articleview.article.common.entity.ArticleBottomSheetMenuType;
import net.daum.android.cafe.activity.comment.LastReadCommentId;
import net.daum.android.cafe.activity.popular.read.ReadUnreadDelegate;
import net.daum.android.cafe.activity.popular.read.d;
import net.daum.android.cafe.model.Article;
import net.daum.android.cafe.model.Comment;
import net.daum.android.cafe.model.article.ArticleMeta;
import net.daum.android.cafe.model.history.ReadUnreadCheckable;
import net.daum.android.cafe.util.p0;
import net.daum.android.cafe.v5.data.repository.V;
import net.daum.android.cafe.v5.data.repository.VisitLogRepositoryImpl;
import net.daum.android.cafe.v5.presentation.base.CafeFlow;
import net.daum.android.cafe.v5.presentation.base.CafeStateViewModel;
import net.daum.android.cafe.v5.presentation.base.i;
import net.daum.android.cafe.v5.presentation.base.t;

@Metadata(d1 = {"\u0000\u00A2\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000B\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\b\u0007\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001j\u0002`\u00042\b\u0012\u0004\u0012\u00020\u00060\u0005B!\b\u0007\u0012\u0006\u0010\u0007\u001A\u00020\b\u0012\u0006\u0010\t\u001A\u00020\n\u0012\u0006\u0010\u000B\u001A\u00020\f\u00A2\u0006\u0004\b\r\u0010\u000EJ\u000E\u00100\u001A\u0002012\u0006\u0010&\u001A\u00020\'J\u0010\u00102\u001A\u0002032\u0006\u0010&\u001A\u00020\'H\u0002J\u0014\u00104\u001A\u0002032\f\u00105\u001A\b\u0012\u0004\u0012\u00020706J\u000E\u00108\u001A\u0002012\u0006\u00109\u001A\u00020\u001EJ\u0006\u0010:\u001A\u000203J\u000E\u0010;\u001A\u0002032\u0006\u0010<\u001A\u00020,J\u000E\u0010=\u001A\u0002032\u0006\u0010>\u001A\u00020?J\u000E\u0010@\u001A\u0002032\u0006\u0010&\u001A\u00020\'J\u0010\u0010A\u001A\u00020,2\u0006\u0010&\u001A\u00020\'H\u0002J\u0010\u0010B\u001A\u00020,2\u0006\u0010&\u001A\u00020\'H\u0002J\u0010\u0010C\u001A\u00020,2\u0006\u0010&\u001A\u00020\'H\u0002J\u0017\u0010D\u001A\b\u0012\u0004\u0012\u00020,0E2\u0006\u0010F\u001A\u00020\u0006H\u0096\u0001J\u0016\u0010G\u001A\u00020\u00102\u0006\u0010F\u001A\u00020\u0006H\u0096A\u00A2\u0006\u0002\u0010HJ\u0019\u0010I\u001A\n\u0012\u0006\u0012\u0004\u0018\u00010J0E2\u0006\u0010F\u001A\u00020\u0006H\u0096\u0001J\u0016\u0010K\u001A\u00020L2\u0006\u0010F\u001A\u00020\u0006H\u0096A\u00A2\u0006\u0002\u0010HJ \u0010M\u001A\u0002012\u0006\u0010F\u001A\u00020\u00062\b\u0010N\u001A\u0004\u0018\u00010JH\u0096A\u00A2\u0006\u0002\u0010OR\u000E\u0010\u0007\u001A\u00020\bX\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\t\u001A\u00020\nX\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u000B\u001A\u00020\fX\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u001A\u0010\u000F\u001A\u00020\u0010X\u0086\u000E\u00A2\u0006\u000E\n\u0000\u001A\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R$\u0010\u0017\u001A\u00020\u00162\u0006\u0010\u0015\u001A\u00020\u00168F@FX\u0086\u000E\u00A2\u0006\f\u001A\u0004\b\u0018\u0010\u0019\"\u0004\b\u001A\u0010\u001BR\u0017\u0010\u001C\u001A\b\u0012\u0004\u0012\u00020\u001E0\u001D\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001F\u0010 R\u0017\u0010!\u001A\b\u0012\u0004\u0012\u00020#0\"\u00A2\u0006\b\n\u0000\u001A\u0004\b$\u0010%R\u0013\u0010&\u001A\u0004\u0018\u00010\'8F\u00A2\u0006\u0006\u001A\u0004\b(\u0010)R\u0010\u0010*\u001A\u0004\u0018\u00010\'X\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u001A\u0010+\u001A\u00020,X\u0086\u000E\u00A2\u0006\u000E\n\u0000\u001A\u0004\b+\u0010-\"\u0004\b.\u0010/\u00A8\u0006P"}, d2 = {"Lnet/daum/android/cafe/activity/articleview/article/common/CafeArticleViewModel;", "Lnet/daum/android/cafe/v5/presentation/base/CafeStateViewModel;", "Lnet/daum/android/cafe/v5/presentation/base/CafeState;", "Lnet/daum/android/cafe/v5/presentation/base/CafeEvent;", "Lnet/daum/android/cafe/v5/presentation/base/BaseViewModel;", "Lnet/daum/android/cafe/activity/popular/read/ReadUnreadDelegate;", "Lnet/daum/android/cafe/model/history/ReadUnreadCheckable;", "handle", "Landroidx/lifecycle/SavedStateHandle;", "readUnreadDelegate", "Lnet/daum/android/cafe/activity/popular/read/ReadUnreadDelegateImpl;", "visitLogRepository", "Lnet/daum/android/cafe/v5/data/repository/VisitLogRepository;", "<init>", "(Landroidx/lifecycle/SavedStateHandle;Lnet/daum/android/cafe/activity/popular/read/ReadUnreadDelegateImpl;Lnet/daum/android/cafe/v5/data/repository/VisitLogRepository;)V", "previousLastReadCommentId", "Lnet/daum/android/cafe/activity/comment/LastReadCommentId;", "getPreviousLastReadCommentId", "()Lnet/daum/android/cafe/activity/comment/LastReadCommentId;", "setPreviousLastReadCommentId", "(Lnet/daum/android/cafe/activity/comment/LastReadCommentId;)V", "value", "Lnet/daum/android/cafe/model/article/ArticleMeta;", "articleMeta", "getArticleMeta", "()Lnet/daum/android/cafe/model/article/ArticleMeta;", "setArticleMeta", "(Lnet/daum/android/cafe/model/article/ArticleMeta;)V", "articleBottomSheetMenuClickEvent", "Lnet/daum/android/cafe/livedata/SingleLiveEvent;", "Lnet/daum/android/cafe/activity/articleview/article/common/entity/ArticleBottomSheetMenuType;", "getArticleBottomSheetMenuClickEvent", "()Lnet/daum/android/cafe/livedata/SingleLiveEvent;", "bottomTabBarState", "Lnet/daum/android/cafe/v5/presentation/base/CafeStateFlow;", "Lnet/daum/android/cafe/activity/articleview/article/composable/ArticleViewBottomTabBarState;", "getBottomTabBarState", "()Lnet/daum/android/cafe/v5/presentation/base/CafeStateFlow;", "article", "Lnet/daum/android/cafe/model/Article;", "getArticle", "()Lnet/daum/android/cafe/model/Article;", "_article", "isNightMode", "", "()Z", "setNightMode", "(Z)V", "setArticle", "", "loadPreviousLastReadCommentId", "Lkotlinx/coroutines/Job;", "onRenderCommentsManually", "comments", "", "Lnet/daum/android/cafe/model/Comment;", "onArticleBottomSheetMenuClick", "type", "visitCafeArticle", "setBottomTabBarVisible", "isVisible", "setBottomTabBarCommentCount", "commentCount", "", "setBottomTabBarArticle", "hasCommentWritePermission", "isBoardAdmin", "isMine", "contains", "Lkotlinx/coroutines/flow/Flow;", "content", "getPostLastCommentId", "(Lnet/daum/android/cafe/model/history/ReadUnreadCheckable;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPostLastCommentIdAsFlow", "", "insertReadPost", "", "insertReadPostAndComment", "latestReadCommentId", "(Lnet/daum/android/cafe/model/history/ReadUnreadCheckable;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class CafeArticleViewModel extends CafeStateViewModel implements ReadUnreadDelegate {
    public static final int $stable = 8;
    public final r0 r;
    public final d s;
    public final V t;
    public LastReadCommentId u;
    public final ac.d v;
    public final t w;
    public Article x;
    public boolean y;

    public CafeArticleViewModel(r0 r00, d d0, V v0) {
        A.checkNotNullParameter(r00, "handle");
        A.checkNotNullParameter(d0, "readUnreadDelegate");
        A.checkNotNullParameter(v0, "visitLogRepository");
        super(null, 1, null);
        this.r = r00;
        this.s = d0;
        this.t = v0;
        this.u = new LastReadCommentId(null, false, 3, null);
        this.v = new ac.d();
        V8.d d1 = new V8.d(null, false, false, 0, false, false, 0x3F, null);
        this.w = CafeFlow.Companion.stateFlow(d1);
    }

    public static final boolean access$hasCommentWritePermission(CafeArticleViewModel cafeArticleViewModel0, Article article0) {
        cafeArticleViewModel0.getClass();
        if(p0.hasRole(article0.getBoard().getShrtcmtwPerm(), article0.getMember().getRolecode())) {
            if(article0.getHidden() && !article0.getMember().isAdmin()) {
                String s = article0.getMember().getRolecode();
                A.checkNotNullExpressionValue(s, "getRolecode(...)");
                return Integer.parseInt(s) >= 0x1F && A.areEqual(article0.getMember().getUserid(), article0.getBoard().getUserid()) || A.areEqual(article0.getUserid(), article0.getMember().getUserid());
            }
            return true;
        }
        return false;
    }

    @Override  // net.daum.android.cafe.activity.popular.read.ReadUnreadDelegate
    public h contains(Object object0) {
        return this.contains(((ReadUnreadCheckable)object0));
    }

    public h contains(ReadUnreadCheckable readUnreadCheckable0) {
        A.checkNotNullParameter(readUnreadCheckable0, "content");
        return this.s.contains(readUnreadCheckable0);
    }

    public final Article getArticle() {
        return this.x;
    }

    public final ac.d getArticleBottomSheetMenuClickEvent() {
        return this.v;
    }

    public final ArticleMeta getArticleMeta() {
        Object object0 = this.r.get("articleMeta");
        A.checkNotNull(object0);
        return (ArticleMeta)object0;
    }

    public final t getBottomTabBarState() {
        return this.w;
    }

    @Override  // net.daum.android.cafe.activity.popular.read.ReadUnreadDelegate
    public Object getPostLastCommentId(Object object0, kotlin.coroutines.d d0) {
        return this.getPostLastCommentId(((ReadUnreadCheckable)object0), d0);
    }

    public Object getPostLastCommentId(ReadUnreadCheckable readUnreadCheckable0, kotlin.coroutines.d d0) {
        return this.s.getPostLastCommentId(readUnreadCheckable0, d0);
    }

    @Override  // net.daum.android.cafe.activity.popular.read.ReadUnreadDelegate
    public h getPostLastCommentIdAsFlow(Object object0) {
        return this.getPostLastCommentIdAsFlow(((ReadUnreadCheckable)object0));
    }

    public h getPostLastCommentIdAsFlow(ReadUnreadCheckable readUnreadCheckable0) {
        A.checkNotNullParameter(readUnreadCheckable0, "content");
        return this.s.getPostLastCommentIdAsFlow(readUnreadCheckable0);
    }

    public final LastReadCommentId getPreviousLastReadCommentId() {
        return this.u;
    }

    @Override  // net.daum.android.cafe.activity.popular.read.ReadUnreadDelegate
    public Object insertReadPost(Object object0, kotlin.coroutines.d d0) {
        return this.insertReadPost(((ReadUnreadCheckable)object0), d0);
    }

    public Object insertReadPost(ReadUnreadCheckable readUnreadCheckable0, kotlin.coroutines.d d0) {
        return this.s.insertReadPost(readUnreadCheckable0, d0);
    }

    @Override  // net.daum.android.cafe.activity.popular.read.ReadUnreadDelegate
    public Object insertReadPostAndComment(Object object0, String s, kotlin.coroutines.d d0) {
        return this.insertReadPostAndComment(((ReadUnreadCheckable)object0), s, d0);
    }

    public Object insertReadPostAndComment(ReadUnreadCheckable readUnreadCheckable0, String s, kotlin.coroutines.d d0) {
        return this.s.insertReadPostAndComment(readUnreadCheckable0, s, d0);
    }

    public final boolean isNightMode() {
        return this.y;
    }

    public final void onArticleBottomSheetMenuClick(ArticleBottomSheetMenuType articleBottomSheetMenuType0) {
        A.checkNotNullParameter(articleBottomSheetMenuType0, "type");
        this.v.setValue(articleBottomSheetMenuType0);
    }

    public final N0 onRenderCommentsManually(List list0) {
        A.checkNotNullParameter(list0, "comments");
        return CafeStateViewModel.launch$default(this, null, new p(list0, null) {
            final List $comments;
            Object L$0;
            Object L$1;
            int label;

            {
                CafeArticleViewModel.this = cafeArticleViewModel0;
                this.$comments = list0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.activity.articleview.article.common.CafeArticleViewModel.onRenderCommentsManually.1(CafeArticleViewModel.this, this.$comments, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((kotlinx.coroutines.V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(kotlinx.coroutines.V v0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.activity.articleview.article.common.CafeArticleViewModel.onRenderCommentsManually.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                String s1;
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        Article article0 = CafeArticleViewModel.this.getArticle();
                        if(article0 == null) {
                            return L.INSTANCE;
                        }
                        Comment comment0 = (Comment)s0.lastOrNull(this.$comments);
                        if(comment0 != null) {
                            String s = O7.a.boxInt(comment0.getRelatedParentCommentId()).toString();
                            if(s != null) {
                                ReadUnreadCheckable readUnreadCheckable0 = article0.getReadUnreadCheckable();
                                this.L$0 = null;
                                this.L$1 = s;
                                this.label = 1;
                                if(CafeArticleViewModel.this.insertReadPostAndComment(readUnreadCheckable0, s, this) == object1) {
                                    return object1;
                                }
                                s1 = s;
                                break;
                            }
                        }
                        return L.INSTANCE;
                    }
                    case 1: {
                        s1 = (String)this.L$1;
                        Article article1 = (Article)this.L$0;
                        r.throwOnFailure(object0);
                        break;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                LastReadCommentId lastReadCommentId0 = new LastReadCommentId(s1, false, 2, null);
                CafeArticleViewModel.this.setPreviousLastReadCommentId(lastReadCommentId0);
                return L.INSTANCE;
            }
        }, 1, null);
    }

    public final void setArticle(Article article0) {
        A.checkNotNullParameter(article0, "article");
        this.x = article0;
        CafeStateViewModel.launch$default(this, null, new CafeArticleViewModel.loadPreviousLastReadCommentId.1(this, article0, null), 1, null);
    }

    public final void setArticleMeta(ArticleMeta articleMeta0) {
        A.checkNotNullParameter(articleMeta0, "value");
        this.r.set("articleMeta", articleMeta0);
    }

    public final N0 setBottomTabBarArticle(Article article0) {
        A.checkNotNullParameter(article0, "article");
        return CafeStateViewModel.launch$default(this, null, new p(article0, null) {
            final Article $article;
            int label;

            {
                CafeArticleViewModel.this = cafeArticleViewModel0;
                this.$article = article0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.activity.articleview.article.common.CafeArticleViewModel.setBottomTabBarArticle.1(CafeArticleViewModel.this, this.$article, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((kotlinx.coroutines.V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(kotlinx.coroutines.V v0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.activity.articleview.article.common.CafeArticleViewModel.setBottomTabBarArticle.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        Object object2 = ((i)CafeArticleViewModel.this.getBottomTabBarState()).getValue();
                        boolean z = CafeArticleViewModel.access$hasCommentWritePermission(CafeArticleViewModel.this, this.$article);
                        V8.d d0 = V8.d.copy$default(((V8.d)object2), ArticleViewType.NORMAL, false, z, this.$article.getCommentCount(), this.$article.isAllowSnsShare(), false, 34, null);
                        this.label = 1;
                        return CafeArticleViewModel.this.emit(CafeArticleViewModel.this.getBottomTabBarState(), d0, this) == object1 ? object1 : L.INSTANCE;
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

    public final N0 setBottomTabBarCommentCount(int v) {
        return CafeStateViewModel.launch$default(this, null, new p(v, null) {
            final int $commentCount;
            int label;

            {
                CafeArticleViewModel.this = cafeArticleViewModel0;
                this.$commentCount = v;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.activity.articleview.article.common.CafeArticleViewModel.setBottomTabBarCommentCount.1(CafeArticleViewModel.this, this.$commentCount, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((kotlinx.coroutines.V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(kotlinx.coroutines.V v0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.activity.articleview.article.common.CafeArticleViewModel.setBottomTabBarCommentCount.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        V8.d d0 = V8.d.copy$default(((V8.d)((i)CafeArticleViewModel.this.getBottomTabBarState()).getValue()), null, false, false, this.$commentCount, false, false, 55, null);
                        this.label = 1;
                        return CafeArticleViewModel.this.emit(CafeArticleViewModel.this.getBottomTabBarState(), d0, this) == object1 ? object1 : L.INSTANCE;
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

    public final N0 setBottomTabBarVisible(boolean z) {
        return CafeStateViewModel.launch$default(this, null, new p(z, null) {
            final boolean $isVisible;
            int label;

            {
                CafeArticleViewModel.this = cafeArticleViewModel0;
                this.$isVisible = z;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.activity.articleview.article.common.CafeArticleViewModel.setBottomTabBarVisible.1(CafeArticleViewModel.this, this.$isVisible, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((kotlinx.coroutines.V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(kotlinx.coroutines.V v0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.activity.articleview.article.common.CafeArticleViewModel.setBottomTabBarVisible.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        V8.d d0 = V8.d.copy$default(((V8.d)((i)CafeArticleViewModel.this.getBottomTabBarState()).getValue()), null, this.$isVisible, false, 0, false, false, 61, null);
                        this.label = 1;
                        return CafeArticleViewModel.this.emit(CafeArticleViewModel.this.getBottomTabBarState(), d0, this) == object1 ? object1 : L.INSTANCE;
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

    public final void setNightMode(boolean z) {
        this.y = z;
    }

    public final void setPreviousLastReadCommentId(LastReadCommentId lastReadCommentId0) {
        A.checkNotNullParameter(lastReadCommentId0, "<set-?>");
        this.u = lastReadCommentId0;
    }

    public final N0 visitCafeArticle() {
        return CafeStateViewModel.launch$default(this, null, new p(null) {
            int label;

            {
                CafeArticleViewModel.this = cafeArticleViewModel0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.activity.articleview.article.common.CafeArticleViewModel.visitCafeArticle.1(CafeArticleViewModel.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((kotlinx.coroutines.V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(kotlinx.coroutines.V v0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.activity.articleview.article.common.CafeArticleViewModel.visitCafeArticle.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        String s = CafeArticleViewModel.this.getArticleMeta().getGrpcode();
                        A.checkNotNullExpressionValue(s, "getGrpcode(...)");
                        String s1 = CafeArticleViewModel.this.getArticleMeta().getFldid();
                        A.checkNotNullExpressionValue(s1, "getFldid(...)");
                        String s2 = CafeArticleViewModel.this.getArticleMeta().getDataid();
                        A.checkNotNullExpressionValue(s2, "getDataid(...)");
                        this.label = 1;
                        return ((VisitLogRepositoryImpl)CafeArticleViewModel.this.t).visitCafeArticle(s, s1, s2, this) == object1 ? object1 : L.INSTANCE;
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
}

