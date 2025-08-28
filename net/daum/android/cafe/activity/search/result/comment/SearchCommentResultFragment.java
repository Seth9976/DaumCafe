package net.daum.android.cafe.activity.search.result.comment;

import Ib.V0;
import android.content.Context;
import android.os.Bundle;
import android.text.Spanned;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.fragment.app.J;
import androidx.lifecycle.J0;
import androidx.lifecycle.Lifecycle.State;
import androidx.lifecycle.O0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.f1;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlin.l;
import kotlin.reflect.z;
import net.daum.android.cafe.Q0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.CafeBaseFragment;
import net.daum.android.cafe.activity.cafe.home.L;
import net.daum.android.cafe.activity.search.SearchActivityViewModel;
import net.daum.android.cafe.activity.search.result.ScrollLockLayoutManager;
import net.daum.android.cafe.activity.search.result.comment.adapter.c;
import net.daum.android.cafe.activity.search.result.error.SearchResultErrorAcceptor.ErrorType;
import net.daum.android.cafe.activity.search.result.post.SearchPostResultFragment;
import net.daum.android.cafe.activity.search.result.post.y;
import net.daum.android.cafe.activity.search.view.SearchErrorLayout;
import net.daum.android.cafe.extension.FlowKt;
import net.daum.android.cafe.extension.U;
import net.daum.android.cafe.extension.ViewKt;
import net.daum.android.cafe.extension.x;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.Section;
import net.daum.android.cafe.external.tiara.n;
import net.daum.android.cafe.v5.presentation.base.O;
import net.daum.android.cafe.v5.presentation.base.r;
import net.daum.android.cafe.v5.presentation.screen.otable.OtableActivity;
import net.daum.android.cafe.widget.progressdialog.ProgressLayout;

@Metadata(d1 = {"\u0000\u008A\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 H2\u00020\u00012\u00020\u0002:\u0001HB\u0007\u00A2\u0006\u0004\b\u0003\u0010\u0004J&\u0010\u001D\u001A\u0004\u0018\u00010\u001E2\u0006\u0010\u001F\u001A\u00020 2\b\u0010!\u001A\u0004\u0018\u00010\"2\b\u0010#\u001A\u0004\u0018\u00010$H\u0016J\u001A\u0010%\u001A\u00020&2\u0006\u0010\'\u001A\u00020\u001E2\b\u0010#\u001A\u0004\u0018\u00010$H\u0016J\b\u0010(\u001A\u00020&H\u0002J\b\u0010)\u001A\u00020&H\u0002J\b\u0010*\u001A\u00020&H\u0002J\b\u0010+\u001A\u00020&H\u0002J\b\u0010,\u001A\u00020&H\u0002J\b\u0010-\u001A\u00020&H\u0002J\u0010\u0010.\u001A\u00020&2\u0006\u0010/\u001A\u000200H\u0002J\b\u00101\u001A\u00020&H\u0002J\u0010\u00102\u001A\u00020&2\u0006\u00103\u001A\u000204H\u0002J\u0018\u00105\u001A\u00020&2\u0006\u00106\u001A\u0002072\u0006\u0010\u0019\u001A\u00020\u001AH\u0002J\u0010\u00108\u001A\u0002092\u0006\u0010:\u001A\u00020\u001AH\u0002J\b\u0010;\u001A\u00020&H\u0016J\u000F\u0010<\u001A\u0004\u0018\u00010&H\u0002\u00A2\u0006\u0002\u0010=J\u000F\u0010>\u001A\u0004\u0018\u00010&H\u0002\u00A2\u0006\u0002\u0010=J\b\u0010?\u001A\u00020&H\u0002J\u0010\u0010@\u001A\u00020&2\u0006\u0010A\u001A\u00020BH\u0002J\u0010\u0010C\u001A\u00020&2\u0006\u0010D\u001A\u00020EH\u0002J\b\u0010F\u001A\u00020BH\u0016J\b\u0010G\u001A\u00020&H\u0016R\u001B\u0010\u0005\u001A\u00020\u00068BX\u0082\u0084\u0002\u00A2\u0006\f\n\u0004\b\t\u0010\n\u001A\u0004\b\u0007\u0010\bR\u001B\u0010\u000B\u001A\u00020\f8BX\u0082\u0084\u0002\u00A2\u0006\f\n\u0004\b\u000F\u0010\u0010\u001A\u0004\b\r\u0010\u000ER\u0010\u0010\u0011\u001A\u0004\u0018\u00010\u0012X\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u0014\u0010\u0013\u001A\u00020\u0014X\u0094\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0015\u0010\u0016R\u000E\u0010\u0017\u001A\u00020\u0018X\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u0014\u0010\u0019\u001A\u00020\u001A8BX\u0082\u0004\u00A2\u0006\u0006\u001A\u0004\b\u001B\u0010\u001C\u00A8\u0006I"}, d2 = {"Lnet/daum/android/cafe/activity/search/result/comment/SearchCommentResultFragment;", "Lnet/daum/android/cafe/v5/presentation/base/CafeNewBaseFragment;", "Lnet/daum/android/cafe/activity/cafe/home/TopScrollableView;", "<init>", "()V", "activityViewModel", "Lnet/daum/android/cafe/activity/search/SearchActivityViewModel;", "getActivityViewModel", "()Lnet/daum/android/cafe/activity/search/SearchActivityViewModel;", "activityViewModel$delegate", "Lkotlin/Lazy;", "viewModel", "Lnet/daum/android/cafe/activity/search/result/comment/SearchCommentResultViewModel;", "getViewModel", "()Lnet/daum/android/cafe/activity/search/result/comment/SearchCommentResultViewModel;", "viewModel$delegate", "Lkotlin/properties/ReadOnlyProperty;", "binding", "Lnet/daum/android/cafe/databinding/FragmentSearchCafeCommentBinding;", "tiaraSection", "Lnet/daum/android/cafe/external/tiara/TiaraSection;", "getTiaraSection", "()Lnet/daum/android/cafe/external/tiara/TiaraSection;", "resultAdapter", "Lnet/daum/android/cafe/activity/search/result/comment/adapter/SearchCommentResultAdapter;", "query", "", "getQuery", "()Ljava/lang/String;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "initObserve", "initView", "initAdapter", "initOnClick", "loadInit", "loadNext", "onLoadError", "error", "Lnet/daum/android/cafe/activity/search/result/error/SearchResultErrorAcceptor$ErrorType;", "showChangeSortOrderDialog", "onSelectSearchSortOrder", "order", "Lnet/daum/android/cafe/activity/search/result/comment/OcafeCommentSearchFilter$SortOrder;", "renderData", "response", "Lnet/daum/android/cafe/activity/search/result/comment/SearchCommentResult;", "getResultCount", "Landroid/text/Spanned;", "count", "onDestroyView", "onLoadStart", "()Lkotlin/Unit;", "onLoadEnd", "showMoreItemRetryMode", "showOptionBar", "isVisible", "", "onClickComment", "comment", "Lnet/daum/android/cafe/activity/search/result/post/SearchedComment;", "scrollTop", "stopScroll", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class SearchCommentResultFragment extends a implements L {
    public static final int $stable;
    public static final f Companion;
    public final l q;
    public final SearchCommentResultFragment.special..inlined.cafeViewModels.default.1 r;
    public V0 s;
    public final n t;
    public final c u;
    public static final z[] v;
    public static String w;

    static {
        SearchCommentResultFragment.v = new z[]{com.google.common.base.z.t(SearchCommentResultFragment.class, "viewModel", "getViewModel()Lnet/daum/android/cafe/activity/search/result/comment/SearchCommentResultViewModel;", 0)};
        SearchCommentResultFragment.Companion = new f(null);
        SearchCommentResultFragment.$stable = 8;
        String s = SearchPostResultFragment.class.getSimpleName();
        A.checkNotNullExpressionValue(s, "getSimpleName(...)");
        SearchCommentResultFragment.w = s;
    }

    public SearchCommentResultFragment() {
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
        O o0 = new O(this);
        this.r = new SearchCommentResultFragment.special..inlined.cafeViewModels.default.1(new Ref.ObjectRef(), this, o0, null, null, null);
        this.t = new n(Section.top, Page.all_search_result, null, false, false, 28, null);
        this.u = new c(new h(this), new U7.l() {
            {
                super(1, object0, SearchCommentResultFragment.class, "onClickComment", "onClickComment(Lnet/daum/android/cafe/activity/search/result/post/SearchedComment;)V", 0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((y)object0));
                return kotlin.L.INSTANCE;
            }

            public final void invoke(y y0) {
                A.checkNotNullParameter(y0, "p0");
                SearchCommentResultFragment.access$onClickComment(((SearchCommentResultFragment)this.receiver), y0);
            }
        });
    }

    public static final SearchActivityViewModel access$getActivityViewModel(SearchCommentResultFragment searchCommentResultFragment0) {
        return (SearchActivityViewModel)searchCommentResultFragment0.q.getValue();
    }

    public static final V0 access$getBinding$p(SearchCommentResultFragment searchCommentResultFragment0) {
        return searchCommentResultFragment0.s;
    }

    public static final String access$getQuery(SearchCommentResultFragment searchCommentResultFragment0) {
        return ((SearchActivityViewModel)searchCommentResultFragment0.q.getValue()).getCurrentQuery();
    }

    public static final void access$loadInit(SearchCommentResultFragment searchCommentResultFragment0) {
        V0 v00 = searchCommentResultFragment0.s;
        if(v00 != null) {
            ProgressLayout progressLayout0 = v00.progressBar;
            if(progressLayout0 != null) {
                progressLayout0.show();
            }
        }
        searchCommentResultFragment0.n().loadInit(((SearchActivityViewModel)searchCommentResultFragment0.q.getValue()).getCurrentQuery());
    }

    public static final void access$loadNext(SearchCommentResultFragment searchCommentResultFragment0) {
        V0 v00 = searchCommentResultFragment0.s;
        if(v00 != null) {
            ProgressLayout progressLayout0 = v00.progressBar;
            if(progressLayout0 != null) {
                progressLayout0.show();
            }
        }
        searchCommentResultFragment0.n().loadNext(((SearchActivityViewModel)searchCommentResultFragment0.q.getValue()).getCurrentQuery());
    }

    public static final void access$onClickComment(SearchCommentResultFragment searchCommentResultFragment0, y y0) {
        searchCommentResultFragment0.getClass();
        Context context0 = searchCommentResultFragment0.requireContext();
        A.checkNotNullExpressionValue(context0, "requireContext(...)");
        searchCommentResultFragment0.startActivity(OtableActivity.Companion.newIntentForComments(context0, y0.getTableId(), y0.getPostId(), y0.getCommentId()));
        CafeBaseFragment.clickCode$default(searchCommentResultFragment0, Layer.comment_table_list, null, null, null, 14, null);
    }

    public static final kotlin.L access$onLoadEnd(SearchCommentResultFragment searchCommentResultFragment0) {
        V0 v00 = searchCommentResultFragment0.s;
        if(v00 != null) {
            ProgressLayout progressLayout0 = v00.progressBar;
            if(progressLayout0 != null) {
                progressLayout0.hide();
                return kotlin.L.INSTANCE;
            }
        }
        return null;
    }

    public static final void access$onLoadError(SearchCommentResultFragment searchCommentResultFragment0, SearchResultErrorAcceptor.ErrorType searchResultErrorAcceptor$ErrorType0) {
        f1 f10 = null;
        if(searchCommentResultFragment0.n().getCurrentPage() > 1) {
            int v = searchCommentResultFragment0.u.getItemCount();
            searchCommentResultFragment0.u.setMoreItemRetryMode(true);
            searchCommentResultFragment0.u.notifyItemChanged(v - 1);
            V0 v00 = searchCommentResultFragment0.s;
            if(v00 != null) {
                RecyclerView recyclerView0 = v00.rvResult;
                if(recyclerView0 != null) {
                    f10 = recyclerView0.getLayoutManager();
                }
            }
            V0 v01 = searchCommentResultFragment0.s;
            if(v01 != null) {
                RecyclerView recyclerView1 = v01.rvResult;
                if(recyclerView1 != null) {
                    recyclerView1.post(new F9.n(((LinearLayoutManager)f10), v - 1, searchCommentResultFragment0, 6));
                }
            }
        }
        else {
            V0 v02 = searchCommentResultFragment0.s;
            if(v02 != null) {
                RelativeLayout relativeLayout0 = v02.rlOptionBar;
                if(relativeLayout0 != null) {
                    ViewKt.setVisibleOrGone(relativeLayout0, false);
                }
            }
            V0 v03 = searchCommentResultFragment0.s;
            if(v03 != null) {
                f10 = v03.rvResult;
            }
            ViewKt.setGone(((View)f10));
            V0 v04 = searchCommentResultFragment0.s;
            if(v04 != null) {
                SearchErrorLayout searchErrorLayout0 = v04.searchErrorLayout;
                if(searchErrorLayout0 != null) {
                    searchErrorLayout0.show(((SearchActivityViewModel)searchCommentResultFragment0.q.getValue()).getCurrentQuery(), searchResultErrorAcceptor$ErrorType0);
                }
            }
        }
    }

    public static final void access$renderData(SearchCommentResultFragment searchCommentResultFragment0, e e0, String s) {
        V0 v00 = searchCommentResultFragment0.s;
        if(v00 != null) {
            RelativeLayout relativeLayout0 = v00.rlOptionBar;
            if(relativeLayout0 != null) {
                ViewKt.setVisibleOrGone(relativeLayout0, true);
            }
        }
        if(e0.getPageableCount() < 1) {
            V0 v01 = searchCommentResultFragment0.s;
            if(v01 != null) {
                TextView textView0 = v01.tvResultCount;
                if(textView0 != null) {
                    textView0.setText(searchCommentResultFragment0.m("0"));
                }
            }
            V0 v02 = searchCommentResultFragment0.s;
            if(v02 != null) {
                RecyclerView recyclerView0 = v02.rvResult;
                if(recyclerView0 != null) {
                    ViewKt.setGone(recyclerView0);
                }
            }
            V0 v03 = searchCommentResultFragment0.s;
            if(v03 != null) {
                SearchErrorLayout searchErrorLayout0 = v03.searchErrorLayout;
                if(searchErrorLayout0 != null) {
                    searchErrorLayout0.showEmpty(s);
                }
            }
        }
        else {
            V0 v04 = searchCommentResultFragment0.s;
            if(v04 != null) {
                SearchErrorLayout searchErrorLayout1 = v04.searchErrorLayout;
                if(searchErrorLayout1 != null) {
                    searchErrorLayout1.hide();
                }
            }
            V0 v05 = searchCommentResultFragment0.s;
            if(v05 != null) {
                RecyclerView recyclerView1 = v05.rvResult;
                if(recyclerView1 != null) {
                    ViewKt.setVisible(recyclerView1);
                }
            }
            int v = searchCommentResultFragment0.n().getCurrentPage();
            c c0 = searchCommentResultFragment0.u;
            if(v < 2) {
                V0 v06 = searchCommentResultFragment0.s;
                if(v06 != null) {
                    RecyclerView recyclerView2 = v06.rvResult;
                    if(recyclerView2 != null) {
                        recyclerView2.setLayoutManager(new LinearLayoutManager(searchCommentResultFragment0.getContext(), 1, false));
                    }
                }
                V0 v07 = searchCommentResultFragment0.s;
                if(v07 != null) {
                    TextView textView1 = v07.tvResultCount;
                    if(textView1 != null) {
                        textView1.setText(searchCommentResultFragment0.m(x.getFormattedCount(e0.getTotalCount())));
                    }
                }
                c0.setData(e0.getList(), s);
            }
            else {
                c0.addData(e0.getList());
            }
            c0.setHasMore(e0.isMore());
        }
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public final n i() {
        return this.t;
    }

    public final Spanned m(String s) {
        String s1 = this.getString(Z0.Search_result_cnt, new Object[]{s});
        A.checkNotNullExpressionValue(s1, "getString(...)");
        return U.fromHtml$default(U.setFontColor(s1, s, u0.h.getColor(this.requireContext(), Q0.type_red)), null, 1, null);
    }

    public final SearchCommentResultViewModel n() {
        return (SearchCommentResultViewModel)this.r.getValue(this, SearchCommentResultFragment.v[0]);
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
        A.checkNotNullParameter(layoutInflater0, "inflater");
        V0 v00 = V0.inflate(layoutInflater0);
        this.s = v00;
        return v00 != null ? v00.getRoot() : null;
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
        SearchCommentResultFragment.initObserve.1 searchCommentResultFragment$initObserve$10 = new SearchCommentResultFragment.initObserve.1(this, null);
        FlowKt.launchWithLifecycle(r0, this, Lifecycle.State.RESUMED, searchCommentResultFragment$initObserve$10);
        FlowKt.launchWithLifecycle$default(((SearchActivityViewModel)this.q.getValue()).getSearchQueryFlow(), this, null, new SearchCommentResultFragment.initObserve.2(this, null), 2, null);
        FlowKt.launchWithLifecycle$default(this.n().getRequestRefreshEvent(), this, null, new SearchCommentResultFragment.initObserve.3(this, null), 2, null);
        FlowKt.launchWithLifecycle$default(this.n().isLoadingFlow(), this, null, new SearchCommentResultFragment.initObserve.4(this, null), 2, null);
        FlowKt.launchWithLifecycle$default(this.n().getFilterFlow(), this, null, new SearchCommentResultFragment.initObserve.5(this, null), 2, null);
        FlowKt.launchWithLifecycle$default(this.n().getSearchedResultEvent(), this, null, new SearchCommentResultFragment.initObserve.6(this, null), 2, null);
        FlowKt.launchWithLifecycle$default(this.n().getApiErrorEvent(), this, null, new SearchCommentResultFragment.initObserve.7(this, null), 2, null);
        FlowKt.launchWithLifecycle$default(((SearchActivityViewModel)this.q.getValue()).getErrorEventFlow(), this, null, new SearchCommentResultFragment.initObserve.8(this, null), 2, null);
        V0 v00 = this.s;
        if(v00 != null) {
            Md.c c0 = new Md.c(v00.rvResult.getContext());
            v00.rvResult.addItemDecoration(c0);
            ScrollLockLayoutManager scrollLockLayoutManager0 = new ScrollLockLayoutManager(v00.rvResult.getContext(), 1, false);
            v00.rvResult.setLayoutManager(scrollLockLayoutManager0);
            V0 v01 = this.s;
            if(v01 != null) {
                RelativeLayout relativeLayout0 = v01.rlOptionBar;
                if(relativeLayout0 != null) {
                    ViewKt.setVisibleOrGone(relativeLayout0, true);
                }
            }
            V0 v02 = this.s;
            if(v02 != null) {
                v02.rvResult.setAdapter(this.u);
                ScrollLockLayoutManager scrollLockLayoutManager1 = new ScrollLockLayoutManager(v02.rvResult.getContext(), 1, false);
                v02.rvResult.setLayoutManager(scrollLockLayoutManager1);
                Spanned spanned0 = this.m("0");
                v02.tvResultCount.setText(spanned0);
            }
            V0 v03 = this.s;
            if(v03 != null) {
                TextView textView0 = v03.tvSearchOptionName;
                if(textView0 != null) {
                    ViewKt.onClick$default(textView0, 0L, 0, false, false, false, new net.daum.android.cafe.activity.cafe.menu.view.a(this, 16), 0x1F, null);
                }
            }
            t9.f.newInstance(v00.flRoot, v00.rvResult).attach();
            g g0 = new g(this);
            v00.searchErrorLayout.setListener(g0);
        }
    }

    @Override  // net.daum.android.cafe.activity.cafe.home.L
    public boolean scrollTop() {
        V0 v00 = this.s;
        if(v00 != null) {
            RecyclerView recyclerView0 = v00.rvResult;
            if(recyclerView0 != null) {
                recyclerView0.scrollToPosition(0);
            }
        }
        return true;
    }

    @Override  // net.daum.android.cafe.activity.cafe.home.L
    public void stopScroll() {
        V0 v00 = this.s;
        if(v00 != null) {
            RecyclerView recyclerView0 = v00.rvResult;
            if(recyclerView0 != null) {
                recyclerView0.stopScroll();
            }
        }
    }
}

