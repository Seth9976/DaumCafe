package net.daum.android.cafe.activity.search.result.post;

import Ib.U0;
import Ua.c;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.Spanned;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.activity.result.f;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.fragment.app.J;
import androidx.lifecycle.J0;
import androidx.lifecycle.Lifecycle.State;
import androidx.lifecycle.O0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.f1;
import j.p;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlin.l;
import kotlin.reflect.z;
import m3.k;
import net.daum.android.cafe.Q0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.CafeBaseFragment;
import net.daum.android.cafe.activity.articleview.article.ArticleViewActivity;
import net.daum.android.cafe.activity.cafe.CafeActivity;
import net.daum.android.cafe.activity.cafe.CafeFragmentType;
import net.daum.android.cafe.activity.cafe.home.L;
import net.daum.android.cafe.activity.cafe.home.tabs.recent.o;
import net.daum.android.cafe.activity.comment.CommentsActivity;
import net.daum.android.cafe.activity.comment.b;
import net.daum.android.cafe.activity.search.SearchActivityViewModel;
import net.daum.android.cafe.activity.search.result.ScrollLockLayoutManager;
import net.daum.android.cafe.activity.search.result.error.SearchResultErrorAcceptor.ErrorType;
import net.daum.android.cafe.activity.search.view.SearchErrorLayout;
import net.daum.android.cafe.extension.FlowKt;
import net.daum.android.cafe.extension.U;
import net.daum.android.cafe.extension.ViewKt;
import net.daum.android.cafe.extension.x;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.Section;
import net.daum.android.cafe.external.tiara.n;
import net.daum.android.cafe.model.article.ArticleMeta;
import net.daum.android.cafe.v5.presentation.base.P;
import net.daum.android.cafe.v5.presentation.base.r;
import net.daum.android.cafe.v5.presentation.screen.otable.OtableActivity;
import net.daum.android.cafe.v5.presentation.screen.otable.post.OtablePostViewType;
import net.daum.android.cafe.widget.progressdialog.ProgressLayout;
import u0.h;

@Metadata(d1 = {"\u0000\u00A6\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 Y2\u00020\u00012\u00020\u0002:\u0001YB\u0007\u00A2\u0006\u0004\b\u0003\u0010\u0004J&\u0010!\u001A\u0004\u0018\u00010\"2\u0006\u0010#\u001A\u00020$2\b\u0010%\u001A\u0004\u0018\u00010&2\b\u0010\'\u001A\u0004\u0018\u00010(H\u0016J\u001A\u0010)\u001A\u00020*2\u0006\u0010+\u001A\u00020\"2\b\u0010\'\u001A\u0004\u0018\u00010(H\u0016J\b\u0010,\u001A\u00020*H\u0002J\b\u0010-\u001A\u00020*H\u0002J\b\u0010.\u001A\u00020*H\u0002J\b\u0010/\u001A\u00020*H\u0002J\b\u00100\u001A\u00020*H\u0002J\b\u00101\u001A\u00020*H\u0002J\u0010\u00102\u001A\u00020*2\u0006\u00103\u001A\u000204H\u0002J\b\u00105\u001A\u00020*H\u0002J\b\u00106\u001A\u00020*H\u0002J\u0010\u00107\u001A\u00020*2\u0006\u00108\u001A\u000209H\u0002J\u0010\u0010:\u001A\u00020*2\u0006\u0010;\u001A\u00020<H\u0002J\u0018\u0010=\u001A\u00020*2\u0006\u0010>\u001A\u00020?2\u0006\u0010\u0019\u001A\u00020\u001AH\u0002J\u0010\u0010@\u001A\u00020A2\u0006\u0010B\u001A\u00020\u001AH\u0002J\b\u0010C\u001A\u00020*H\u0016J\u000F\u0010D\u001A\u0004\u0018\u00010*H\u0002\u00A2\u0006\u0002\u0010EJ\u000F\u0010F\u001A\u0004\u0018\u00010*H\u0002\u00A2\u0006\u0002\u0010EJ\b\u0010G\u001A\u00020*H\u0002J\u0010\u0010H\u001A\u00020*2\u0006\u0010I\u001A\u00020JH\u0002J\u0010\u0010K\u001A\u00020*2\u0006\u0010L\u001A\u00020MH\u0002J$\u0010N\u001A\u00020*2\b\u0010O\u001A\u0004\u0018\u00010\u001A2\b\u0010P\u001A\u0004\u0018\u00010\u001A2\u0006\u0010Q\u001A\u00020\u001AH\u0002J$\u0010R\u001A\u00020*2\b\u0010O\u001A\u0004\u0018\u00010\u001A2\b\u0010P\u001A\u0004\u0018\u00010\u001A2\u0006\u0010Q\u001A\u00020\u001AH\u0002J\u0010\u0010S\u001A\u00020*2\u0006\u0010L\u001A\u00020MH\u0002J\u0010\u0010T\u001A\u00020*2\u0006\u0010L\u001A\u00020UH\u0002J\u0010\u0010V\u001A\u00020*2\u0006\u0010L\u001A\u00020UH\u0002J\b\u0010W\u001A\u00020JH\u0016J\b\u0010X\u001A\u00020*H\u0016R\u001B\u0010\u0005\u001A\u00020\u00068BX\u0082\u0084\u0002\u00A2\u0006\f\n\u0004\b\t\u0010\n\u001A\u0004\b\u0007\u0010\bR\u001B\u0010\u000B\u001A\u00020\f8BX\u0082\u0084\u0002\u00A2\u0006\f\n\u0004\b\u000F\u0010\u0010\u001A\u0004\b\r\u0010\u000ER\u0010\u0010\u0011\u001A\u0004\u0018\u00010\u0012X\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u0014\u0010\u0013\u001A\u00020\u0014X\u0094\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0015\u0010\u0016R\u000E\u0010\u0017\u001A\u00020\u0018X\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u0014\u0010\u0019\u001A\u00020\u001A8BX\u0082\u0004\u00A2\u0006\u0006\u001A\u0004\b\u001B\u0010\u001CR\u001C\u0010\u001D\u001A\u0010\u0012\f\u0012\n  *\u0004\u0018\u00010\u001F0\u001F0\u001EX\u0082\u0004\u00A2\u0006\u0002\n\u0000\u00A8\u0006Z"}, d2 = {"Lnet/daum/android/cafe/activity/search/result/post/SearchPostResultFragment;", "Lnet/daum/android/cafe/v5/presentation/base/CafeNewBaseFragment;", "Lnet/daum/android/cafe/activity/cafe/home/TopScrollableView;", "<init>", "()V", "activityViewModel", "Lnet/daum/android/cafe/activity/search/SearchActivityViewModel;", "getActivityViewModel", "()Lnet/daum/android/cafe/activity/search/SearchActivityViewModel;", "activityViewModel$delegate", "Lkotlin/Lazy;", "viewModel", "Lnet/daum/android/cafe/activity/search/result/post/SearchPostResultViewModel;", "getViewModel", "()Lnet/daum/android/cafe/activity/search/result/post/SearchPostResultViewModel;", "viewModel$delegate", "Lkotlin/properties/ReadOnlyProperty;", "binding", "Lnet/daum/android/cafe/databinding/FragmentSearchCafeArticleBinding;", "tiaraSection", "Lnet/daum/android/cafe/external/tiara/TiaraSection;", "getTiaraSection", "()Lnet/daum/android/cafe/external/tiara/TiaraSection;", "resultAdapter", "Lnet/daum/android/cafe/activity/search/result/post/adapter/SearchPostResultAdapter;", "query", "", "getQuery", "()Ljava/lang/String;", "cafeCommentsActivityResultLauncher", "Landroidx/activity/result/ActivityResultLauncher;", "Landroid/content/Intent;", "kotlin.jvm.PlatformType", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "initObserve", "initView", "initAdapter", "initOnClick", "loadInit", "loadNext", "onLoadError", "error", "Lnet/daum/android/cafe/activity/search/result/error/SearchResultErrorAcceptor$ErrorType;", "showChangeSortOrderDialog", "showChangeSearchTargetDialog", "onSelectSearchSortOrder", "order", "Lnet/daum/android/cafe/activity/search/result/post/IntegratedPostSearchFilter$SortOrder;", "onSelectSearchTarget", "target", "Lnet/daum/android/cafe/activity/search/result/post/IntegratedPostSearchFilter$SearchTarget;", "renderData", "response", "Lnet/daum/android/cafe/activity/search/result/post/SearchPostResult;", "getResultCount", "Landroid/text/Spanned;", "count", "onDestroyView", "onLoadStart", "()Lkotlin/Unit;", "onLoadEnd", "showMoreItemRetryMode", "showOptionBar", "isVisible", "", "onClickCafeArticle", "post", "Lnet/daum/android/cafe/activity/search/result/post/SearchedPost$CafeArticle;", "openCafeArticle", "grpCode", "fldId", "dataId", "openArticleView", "onClickCafeArticleComment", "onClickTablePost", "Lnet/daum/android/cafe/activity/search/result/post/SearchedPost$TablePost;", "onClickTablePostComment", "scrollTop", "stopScroll", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class SearchPostResultFragment extends a implements L {
    public static final int $stable;
    public static final m Companion;
    public final l q;
    public final SearchPostResultFragment.special..inlined.cafeViewModels.default.1 r;
    public U0 s;
    public final n t;
    public final c u;
    public final f v;
    public static final z[] w;
    public static String x;

    static {
        SearchPostResultFragment.w = new z[]{com.google.common.base.z.t(SearchPostResultFragment.class, "viewModel", "getViewModel()Lnet/daum/android/cafe/activity/search/result/post/SearchPostResultViewModel;", 0)};
        SearchPostResultFragment.Companion = new m(null);
        SearchPostResultFragment.$stable = 8;
        String s = SearchPostResultFragment.class.getSimpleName();
        A.checkNotNullExpressionValue(s, "getSimpleName(...)");
        SearchPostResultFragment.x = s;
    }

    public SearchPostResultFragment() {
        super();
        this.q = FragmentViewModelLazyKt.createViewModelLazy(this, G.getOrCreateKotlinClass(SearchActivityViewModel.class), new U7.a() {
            final J $this_activityViewModels;

            {
                this.$this_activityViewModels = j0;
                super(0);
            }

            public final O0 invoke() {
                return this.$this_activityViewModels.requireActivity().getViewModelStore();
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        }, new U7.a(this) {
            final U7.a $extrasProducer;
            final J $this_activityViewModels;

            {
                this.$extrasProducer = a0;
                this.$this_activityViewModels = j0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final n1.c invoke() {
                U7.a a0 = this.$extrasProducer;
                if(a0 != null) {
                    n1.c c0 = (n1.c)a0.invoke();
                    return c0 == null ? this.$this_activityViewModels.requireActivity().getDefaultViewModelCreationExtras() : c0;
                }
                return this.$this_activityViewModels.requireActivity().getDefaultViewModelCreationExtras();
            }
        }, new U7.a() {
            final J $this_activityViewModels;

            {
                this.$this_activityViewModels = j0;
                super(0);
            }

            public final J0 invoke() {
                return this.$this_activityViewModels.requireActivity().getDefaultViewModelProviderFactory();
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        });
        o o0 = new o(this, 22);
        P p0 = new P(this);
        this.r = new SearchPostResultFragment.special..inlined.cafeViewModels.default.1(new Ref.ObjectRef(), this, p0, null, o0, null);
        this.t = new n(Section.top, Page.all_search_result, null, false, false, 28, null);
        this.u = new c(new net.daum.android.cafe.activity.search.result.post.o(this), new U7.l() {
            {
                super(1, object0, SearchPostResultFragment.class, "onClickCafeArticle", "onClickCafeArticle(Lnet/daum/android/cafe/activity/search/result/post/SearchedPost$CafeArticle;)V", 0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((net.daum.android.cafe.activity.search.result.post.A)object0));
                return kotlin.L.INSTANCE;
            }

            public final void invoke(net.daum.android.cafe.activity.search.result.post.A a0) {
                A.checkNotNullParameter(a0, "p0");
                SearchPostResultFragment.access$onClickCafeArticle(((SearchPostResultFragment)this.receiver), a0);
            }
        }, new U7.l() {
            {
                super(1, object0, SearchPostResultFragment.class, "onClickCafeArticleComment", "onClickCafeArticleComment(Lnet/daum/android/cafe/activity/search/result/post/SearchedPost$CafeArticle;)V", 0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((net.daum.android.cafe.activity.search.result.post.A)object0));
                return kotlin.L.INSTANCE;
            }

            public final void invoke(net.daum.android.cafe.activity.search.result.post.A a0) {
                A.checkNotNullParameter(a0, "p0");
                SearchPostResultFragment.access$onClickCafeArticleComment(((SearchPostResultFragment)this.receiver), a0);
            }
        }, new U7.l() {
            {
                super(1, object0, SearchPostResultFragment.class, "onClickTablePost", "onClickTablePost(Lnet/daum/android/cafe/activity/search/result/post/SearchedPost$TablePost;)V", 0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((D)object0));
                return kotlin.L.INSTANCE;
            }

            public final void invoke(D d0) {
                A.checkNotNullParameter(d0, "p0");
                SearchPostResultFragment.access$onClickTablePost(((SearchPostResultFragment)this.receiver), d0);
            }
        }, new U7.l() {
            {
                super(1, object0, SearchPostResultFragment.class, "onClickTablePostComment", "onClickTablePostComment(Lnet/daum/android/cafe/activity/search/result/post/SearchedPost$TablePost;)V", 0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((D)object0));
                return kotlin.L.INSTANCE;
            }

            public final void invoke(D d0) {
                A.checkNotNullParameter(d0, "p0");
                SearchPostResultFragment.access$onClickTablePostComment(((SearchPostResultFragment)this.receiver), d0);
            }
        });
        f f0 = this.registerForActivityResult(new p(), new k(this, 26));
        A.checkNotNullExpressionValue(f0, "registerForActivityResult(...)");
        this.v = f0;
    }

    public static final SearchActivityViewModel access$getActivityViewModel(SearchPostResultFragment searchPostResultFragment0) {
        return (SearchActivityViewModel)searchPostResultFragment0.q.getValue();
    }

    public static final U0 access$getBinding$p(SearchPostResultFragment searchPostResultFragment0) {
        return searchPostResultFragment0.s;
    }

    public static final String access$getQuery(SearchPostResultFragment searchPostResultFragment0) {
        return ((SearchActivityViewModel)searchPostResultFragment0.q.getValue()).getCurrentQuery();
    }

    public static final void access$loadInit(SearchPostResultFragment searchPostResultFragment0) {
        U0 u00 = searchPostResultFragment0.s;
        if(u00 != null) {
            ProgressLayout progressLayout0 = u00.progressBar;
            if(progressLayout0 != null) {
                progressLayout0.show();
            }
        }
        searchPostResultFragment0.n().loadInit(((SearchActivityViewModel)searchPostResultFragment0.q.getValue()).getCurrentQuery());
    }

    public static final void access$loadNext(SearchPostResultFragment searchPostResultFragment0) {
        U0 u00 = searchPostResultFragment0.s;
        if(u00 != null) {
            ProgressLayout progressLayout0 = u00.progressBar;
            if(progressLayout0 != null) {
                progressLayout0.show();
            }
        }
        searchPostResultFragment0.n().loadNext(((SearchActivityViewModel)searchPostResultFragment0.q.getValue()).getCurrentQuery());
    }

    public static final void access$onClickCafeArticle(SearchPostResultFragment searchPostResultFragment0, net.daum.android.cafe.activity.search.result.post.A a0) {
        searchPostResultFragment0.getClass();
        CafeBaseFragment.clickCode$default(searchPostResultFragment0, Layer.post_cafe_title, null, null, null, 14, null);
        String s = a0.getGrpCode();
        String s1 = a0.getFldId();
        String s2 = String.valueOf(a0.getDataId());
        if(a0.isSearchOpen()) {
            Context context0 = searchPostResultFragment0.requireContext();
            A.checkNotNullExpressionValue(context0, "requireContext(...)");
            ArticleMeta articleMeta0 = new ArticleMeta(s, s1, s2).setSearchCtx(0, searchPostResultFragment0.n().getSearchCtx());
            A.checkNotNullExpressionValue(articleMeta0, "setSearchCtx(...)");
            searchPostResultFragment0.startActivity(ArticleViewActivity.Companion.newIntentForSearch(context0, articleMeta0));
            return;
        }
        searchPostResultFragment0.o(s, s1, s2);
    }

    public static final void access$onClickCafeArticleComment(SearchPostResultFragment searchPostResultFragment0, net.daum.android.cafe.activity.search.result.post.A a0) {
        searchPostResultFragment0.getClass();
        String s = a0.getGrpCode();
        if(s != null) {
            String s1 = a0.getFldId();
            if(s1 != null) {
                Context context0 = searchPostResultFragment0.requireContext();
                A.checkNotNullExpressionValue(context0, "requireContext(...)");
                Intent intent0 = b.newIntent$default(CommentsActivity.Companion, context0, s, s1, String.valueOf(a0.getDataId()), null, null, 0, 0x60, null);
                searchPostResultFragment0.v.launch(intent0);
                CafeBaseFragment.clickCode$default(searchPostResultFragment0, Layer.post_cafe_comment, null, null, null, 14, null);
            }
        }
    }

    public static final void access$onClickTablePost(SearchPostResultFragment searchPostResultFragment0, D d0) {
        searchPostResultFragment0.getClass();
        Context context0 = searchPostResultFragment0.requireContext();
        A.checkNotNullExpressionValue(context0, "requireContext(...)");
        String s = searchPostResultFragment0.n().getSearchCtx();
        searchPostResultFragment0.startActivity(OtableActivity.Companion.newIntentForPost(context0, d0.getTableId(), d0.getPostId(), OtablePostViewType.OPEN_SEARCH, s));
        CafeBaseFragment.clickCode$default(searchPostResultFragment0, Layer.post_table_title, null, null, null, 14, null);
    }

    public static final void access$onClickTablePostComment(SearchPostResultFragment searchPostResultFragment0, D d0) {
        searchPostResultFragment0.getClass();
        Context context0 = searchPostResultFragment0.requireContext();
        A.checkNotNullExpressionValue(context0, "requireContext(...)");
        searchPostResultFragment0.startActivity(net.daum.android.cafe.v5.presentation.screen.otable.p.newIntentForComments$default(OtableActivity.Companion, context0, d0.getTableId(), d0.getPostId(), null, 8, null));
        CafeBaseFragment.clickCode$default(searchPostResultFragment0, Layer.post_table_comment, null, null, null, 14, null);
    }

    public static final kotlin.L access$onLoadEnd(SearchPostResultFragment searchPostResultFragment0) {
        U0 u00 = searchPostResultFragment0.s;
        if(u00 != null) {
            ProgressLayout progressLayout0 = u00.progressBar;
            if(progressLayout0 != null) {
                progressLayout0.hide();
                return kotlin.L.INSTANCE;
            }
        }
        return null;
    }

    public static final void access$onLoadError(SearchPostResultFragment searchPostResultFragment0, SearchResultErrorAcceptor.ErrorType searchResultErrorAcceptor$ErrorType0) {
        f1 f10 = null;
        if(searchPostResultFragment0.n().getCurrentPage() > 1) {
            int v = searchPostResultFragment0.u.getItemCount();
            searchPostResultFragment0.u.setMoreItemRetryMode(true);
            searchPostResultFragment0.u.notifyItemChanged(v - 1);
            U0 u00 = searchPostResultFragment0.s;
            if(u00 != null) {
                RecyclerView recyclerView0 = u00.rvResult;
                if(recyclerView0 != null) {
                    f10 = recyclerView0.getLayoutManager();
                }
            }
            U0 u01 = searchPostResultFragment0.s;
            if(u01 != null) {
                RecyclerView recyclerView1 = u01.rvResult;
                if(recyclerView1 != null) {
                    recyclerView1.post(new F9.n(((LinearLayoutManager)f10), v - 1, searchPostResultFragment0, 8));
                }
            }
        }
        else {
            U0 u02 = searchPostResultFragment0.s;
            if(u02 != null) {
                RelativeLayout relativeLayout0 = u02.rlOptionBar;
                if(relativeLayout0 != null) {
                    ViewKt.setVisibleOrGone(relativeLayout0, false);
                }
            }
            U0 u03 = searchPostResultFragment0.s;
            if(u03 != null) {
                f10 = u03.rvResult;
            }
            ViewKt.setGone(((View)f10));
            U0 u04 = searchPostResultFragment0.s;
            if(u04 != null) {
                SearchErrorLayout searchErrorLayout0 = u04.searchErrorLayout;
                if(searchErrorLayout0 != null) {
                    searchErrorLayout0.show(((SearchActivityViewModel)searchPostResultFragment0.q.getValue()).getCurrentQuery(), searchResultErrorAcceptor$ErrorType0);
                }
            }
        }
    }

    public static final void access$renderData(SearchPostResultFragment searchPostResultFragment0, net.daum.android.cafe.activity.search.result.post.k k0, String s) {
        U0 u00 = searchPostResultFragment0.s;
        if(u00 != null) {
            RelativeLayout relativeLayout0 = u00.rlOptionBar;
            if(relativeLayout0 != null) {
                ViewKt.setVisibleOrGone(relativeLayout0, true);
            }
        }
        if(k0.getPageableCount() < 1) {
            U0 u01 = searchPostResultFragment0.s;
            if(u01 != null) {
                TextView textView0 = u01.tvResultCount;
                if(textView0 != null) {
                    textView0.setText(searchPostResultFragment0.m("0"));
                }
            }
            U0 u02 = searchPostResultFragment0.s;
            if(u02 != null) {
                RecyclerView recyclerView0 = u02.rvResult;
                if(recyclerView0 != null) {
                    ViewKt.setGone(recyclerView0);
                }
            }
            U0 u03 = searchPostResultFragment0.s;
            if(u03 != null) {
                SearchErrorLayout searchErrorLayout0 = u03.searchErrorLayout;
                if(searchErrorLayout0 != null) {
                    searchErrorLayout0.showEmpty(s);
                }
            }
        }
        else {
            U0 u04 = searchPostResultFragment0.s;
            if(u04 != null) {
                SearchErrorLayout searchErrorLayout1 = u04.searchErrorLayout;
                if(searchErrorLayout1 != null) {
                    searchErrorLayout1.hide();
                }
            }
            U0 u05 = searchPostResultFragment0.s;
            if(u05 != null) {
                RecyclerView recyclerView1 = u05.rvResult;
                if(recyclerView1 != null) {
                    ViewKt.setVisible(recyclerView1);
                }
            }
            int v = searchPostResultFragment0.n().getCurrentPage();
            c c0 = searchPostResultFragment0.u;
            if(v < 2) {
                U0 u06 = searchPostResultFragment0.s;
                if(u06 != null) {
                    RecyclerView recyclerView2 = u06.rvResult;
                    if(recyclerView2 != null) {
                        recyclerView2.setLayoutManager(new LinearLayoutManager(searchPostResultFragment0.getContext(), 1, false));
                    }
                }
                U0 u07 = searchPostResultFragment0.s;
                if(u07 != null) {
                    TextView textView1 = u07.tvResultCount;
                    if(textView1 != null) {
                        textView1.setText(searchPostResultFragment0.m(x.getFormattedCount(k0.getTotalCount())));
                    }
                }
                c0.setData(k0.getList(), s);
            }
            else {
                c0.addData(k0.getList());
            }
            c0.setHasMore(k0.isMore());
        }
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public final n i() {
        return this.t;
    }

    public final Spanned m(String s) {
        String s1 = this.getString(Z0.Search_result_cnt, new Object[]{s});
        A.checkNotNullExpressionValue(s1, "getString(...)");
        return U.fromHtml$default(U.setFontColor(s1, s, h.getColor(this.requireContext(), Q0.type_red)), null, 1, null);
    }

    public final SearchPostResultViewModel n() {
        return (SearchPostResultViewModel)this.r.getValue(this, SearchPostResultFragment.w[0]);
    }

    public final void o(String s, String s1, String s2) {
        Context context0 = this.requireContext();
        A.checkNotNullExpressionValue(context0, "requireContext(...)");
        this.startActivity(CafeActivity.Companion.intent(context0).startFragment(CafeFragmentType.ARTICLE).grpCode(s).fldId(s1).dataId(s2).get());
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
        A.checkNotNullParameter(layoutInflater0, "inflater");
        U0 u00 = U0.inflate(layoutInflater0);
        this.s = u00;
        return u00 != null ? u00.getRoot() : null;
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onDestroyView() {
        super.onDestroyView();
        this.s = null;
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onViewCreated(View view0, Bundle bundle0) {
        A.checkNotNullParameter(view0, "view");
        super.onViewCreated(view0, bundle0);
        r r0 = ((SearchActivityViewModel)this.q.getValue()).getViewPagerEventFlow();
        SearchPostResultFragment.initObserve.1 searchPostResultFragment$initObserve$10 = new SearchPostResultFragment.initObserve.1(this, null);
        FlowKt.launchWithLifecycle(r0, this, Lifecycle.State.RESUMED, searchPostResultFragment$initObserve$10);
        FlowKt.launchWithLifecycle$default(((SearchActivityViewModel)this.q.getValue()).getSearchQueryFlow(), this, null, new SearchPostResultFragment.initObserve.2(this, null), 2, null);
        FlowKt.launchWithLifecycle$default(this.n().getRequestRefreshEvent(), this, null, new SearchPostResultFragment.initObserve.3(this, null), 2, null);
        FlowKt.launchWithLifecycle$default(this.n().isLoadingFlow(), this, null, new SearchPostResultFragment.initObserve.4(this, null), 2, null);
        FlowKt.launchWithLifecycle$default(this.n().getFilterFlow(), this, null, new SearchPostResultFragment.initObserve.5(this, null), 2, null);
        FlowKt.launchWithLifecycle$default(this.n().getSearchedResultFlow(), this, null, new SearchPostResultFragment.initObserve.6(this, null), 2, null);
        FlowKt.launchWithLifecycle$default(this.n().getApiErrorEvent(), this, null, new SearchPostResultFragment.initObserve.7(this, null), 2, null);
        FlowKt.launchWithLifecycle$default(((SearchActivityViewModel)this.q.getValue()).getErrorEventFlow(), this, null, new SearchPostResultFragment.initObserve.8(this, null), 2, null);
        U0 u00 = this.s;
        if(u00 != null) {
            Md.c c0 = new Md.c(u00.rvResult.getContext());
            u00.rvResult.addItemDecoration(c0);
            ScrollLockLayoutManager scrollLockLayoutManager0 = new ScrollLockLayoutManager(u00.rvResult.getContext(), 1, false);
            u00.rvResult.setLayoutManager(scrollLockLayoutManager0);
            U0 u01 = this.s;
            if(u01 != null) {
                RelativeLayout relativeLayout0 = u01.rlOptionBar;
                if(relativeLayout0 != null) {
                    ViewKt.setVisibleOrGone(relativeLayout0, true);
                }
            }
            U0 u02 = this.s;
            if(u02 != null) {
                u02.rvResult.setAdapter(this.u);
                ScrollLockLayoutManager scrollLockLayoutManager1 = new ScrollLockLayoutManager(u02.rvResult.getContext(), 1, false);
                u02.rvResult.setLayoutManager(scrollLockLayoutManager1);
                Spanned spanned0 = this.m("0");
                u02.tvResultCount.setText(spanned0);
            }
            U0 u03 = this.s;
            if(u03 != null) {
                TextView textView0 = u03.tvSearchOptionName;
                if(textView0 != null) {
                    ViewKt.onClick$default(textView0, 0L, 0, false, false, false, new net.daum.android.cafe.activity.search.result.post.l(this, 0), 0x1F, null);
                }
            }
            U0 u04 = this.s;
            if(u04 != null) {
                TextView textView1 = u04.tvSearchTargetName;
                if(textView1 != null) {
                    ViewKt.onClick$default(textView1, 0L, 0, false, false, false, new net.daum.android.cafe.activity.search.result.post.l(this, 1), 0x1F, null);
                }
            }
            t9.f.newInstance(u00.flRoot, u00.rvResult).attach();
            net.daum.android.cafe.activity.search.result.post.n n0 = new net.daum.android.cafe.activity.search.result.post.n(this);
            u00.searchErrorLayout.setListener(n0);
        }
    }

    @Override  // net.daum.android.cafe.activity.cafe.home.L
    public boolean scrollTop() {
        U0 u00 = this.s;
        if(u00 != null) {
            RecyclerView recyclerView0 = u00.rvResult;
            if(recyclerView0 != null) {
                recyclerView0.scrollToPosition(0);
            }
        }
        return true;
    }

    @Override  // net.daum.android.cafe.activity.cafe.home.L
    public void stopScroll() {
        U0 u00 = this.s;
        if(u00 != null) {
            RecyclerView recyclerView0 = u00.rvResult;
            if(recyclerView0 != null) {
                recyclerView0.stopScroll();
            }
        }
    }
}

