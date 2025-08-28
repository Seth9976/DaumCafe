package net.daum.android.cafe.activity.search.result.name;

import Ib.W0;
import U7.a;
import android.content.Context;
import android.os.Bundle;
import android.text.Spanned;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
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
import kotlin.reflect.d;
import kotlin.reflect.z;
import n1.c;
import net.daum.android.cafe.Q0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.CafeBaseFragment;
import net.daum.android.cafe.activity.cafe.home.L;
import net.daum.android.cafe.activity.cafe.home.tabs.recent.o;
import net.daum.android.cafe.activity.search.SearchActivityViewModel;
import net.daum.android.cafe.activity.search.result.ScrollLockLayoutManager;
import net.daum.android.cafe.activity.search.result.error.SearchResultErrorAcceptor.ErrorType;
import net.daum.android.cafe.activity.search.view.SearchErrorLayout;
import net.daum.android.cafe.extension.FlowKt;
import net.daum.android.cafe.extension.U;
import net.daum.android.cafe.extension.ViewKt;
import net.daum.android.cafe.extension.j;
import net.daum.android.cafe.extension.x;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.Section;
import net.daum.android.cafe.external.tiara.n;
import net.daum.android.cafe.v5.presentation.base.P;
import net.daum.android.cafe.v5.presentation.screen.otable.OtableActivity;
import net.daum.android.cafe.widget.progressdialog.ProgressLayout;
import t9.f;
import u0.h;

@Metadata(d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 L2\u00020\u00012\u00020\u0002:\u0001LB\u0007\u00A2\u0006\u0004\b\u0003\u0010\u0004J&\u0010\u001D\u001A\u0004\u0018\u00010\u001E2\u0006\u0010\u001F\u001A\u00020 2\b\u0010!\u001A\u0004\u0018\u00010\"2\b\u0010#\u001A\u0004\u0018\u00010$H\u0016J\u001A\u0010%\u001A\u00020&2\u0006\u0010\'\u001A\u00020\u001E2\b\u0010#\u001A\u0004\u0018\u00010$H\u0016J\b\u0010(\u001A\u00020&H\u0002J\b\u0010)\u001A\u00020&H\u0002J\b\u0010*\u001A\u00020&H\u0002J\b\u0010+\u001A\u00020&H\u0002J\b\u0010,\u001A\u00020&H\u0002J\b\u0010-\u001A\u00020&H\u0002J\b\u0010.\u001A\u00020&H\u0002J\u0010\u0010/\u001A\u00020&2\u0006\u00100\u001A\u000201H\u0002J\u0010\u00102\u001A\u00020&2\u0006\u00103\u001A\u000204H\u0002J\b\u00105\u001A\u00020&H\u0002J\b\u00106\u001A\u00020&H\u0002J\u0018\u00107\u001A\u00020&2\u0006\u00108\u001A\u0002092\u0006\u0010\u0019\u001A\u00020\u001AH\u0002J\u0010\u0010:\u001A\u00020;2\u0006\u0010<\u001A\u00020\u001AH\u0002J\b\u0010=\u001A\u00020&H\u0016J\b\u0010>\u001A\u00020&H\u0002J\b\u0010?\u001A\u00020&H\u0002J\u0010\u0010@\u001A\u00020&2\u0006\u0010A\u001A\u00020BH\u0002J\b\u0010C\u001A\u00020&H\u0002J\u0010\u0010D\u001A\u00020&2\u0006\u0010E\u001A\u00020FH\u0002J\u0010\u0010G\u001A\u00020&2\u0006\u0010H\u001A\u00020IH\u0002J\b\u0010J\u001A\u00020FH\u0016J\b\u0010K\u001A\u00020&H\u0016R\u001B\u0010\u0005\u001A\u00020\u00068BX\u0082\u0084\u0002\u00A2\u0006\f\n\u0004\b\t\u0010\n\u001A\u0004\b\u0007\u0010\bR\u001B\u0010\u000B\u001A\u00020\f8BX\u0082\u0084\u0002\u00A2\u0006\f\n\u0004\b\u000F\u0010\u0010\u001A\u0004\b\r\u0010\u000ER\u0010\u0010\u0011\u001A\u0004\u0018\u00010\u0012X\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u0014\u0010\u0013\u001A\u00020\u0014X\u0094\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0015\u0010\u0016R\u000E\u0010\u0017\u001A\u00020\u0018X\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u0014\u0010\u0019\u001A\u00020\u001A8BX\u0082\u0004\u00A2\u0006\u0006\u001A\u0004\b\u001B\u0010\u001C\u00A8\u0006M"}, d2 = {"Lnet/daum/android/cafe/activity/search/result/name/SearchNameResultFragment;", "Lnet/daum/android/cafe/v5/presentation/base/CafeNewBaseFragment;", "Lnet/daum/android/cafe/activity/cafe/home/TopScrollableView;", "<init>", "()V", "activityViewModel", "Lnet/daum/android/cafe/activity/search/SearchActivityViewModel;", "getActivityViewModel", "()Lnet/daum/android/cafe/activity/search/SearchActivityViewModel;", "activityViewModel$delegate", "Lkotlin/Lazy;", "viewModel", "Lnet/daum/android/cafe/activity/search/result/name/SearchNameResultViewModel;", "getViewModel", "()Lnet/daum/android/cafe/activity/search/result/name/SearchNameResultViewModel;", "viewModel$delegate", "Lkotlin/properties/ReadOnlyProperty;", "binding", "Lnet/daum/android/cafe/databinding/FragmentSearchCafeNameBinding;", "tiaraSection", "Lnet/daum/android/cafe/external/tiara/TiaraSection;", "getTiaraSection", "()Lnet/daum/android/cafe/external/tiara/TiaraSection;", "resultAdapter", "Lnet/daum/android/cafe/activity/search/result/name/adapter/SearchNameResultAdapter;", "query", "", "getQuery", "()Ljava/lang/String;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "initView", "initAccessibility", "initObserve", "initAdapter", "initOnClick", "showChangeSearchTargetDialog", "showChangeOptionDialog", "onSelectSearchTarget", "target", "Lnet/daum/android/cafe/activity/search/result/name/IntegratedNameSearchFilter$SearchTarget;", "onSelectSearchSortOrder", "order", "Lnet/daum/android/cafe/activity/search/result/name/IntegratedNameSearchFilter$SortOrder;", "loadInit", "loadNext", "renderData", "response", "Lnet/daum/android/cafe/activity/search/result/name/SearchNameResult;", "getResultCount", "Landroid/text/Spanned;", "count", "onDestroyView", "onLoadStart", "onLoadEnd", "onLoadError", "error", "Lnet/daum/android/cafe/activity/search/result/error/SearchResultErrorAcceptor$ErrorType;", "showMoreItemRetryMode", "showOptionBar", "isVisible", "", "onClickTableName", "tableName", "Lnet/daum/android/cafe/activity/search/result/name/SearchedName$TableName;", "scrollTop", "stopScroll", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class SearchNameResultFragment extends e implements L {
    public static final int $stable;
    public static final p Companion;
    public final l q;
    public final SearchNameResultFragment.special..inlined.cafeViewModels.default.1 r;
    public W0 s;
    public final n t;
    public final Ta.e u;
    public static final z[] v;
    public static String w;

    static {
        SearchNameResultFragment.v = new z[]{com.google.common.base.z.t(SearchNameResultFragment.class, "viewModel", "getViewModel()Lnet/daum/android/cafe/activity/search/result/name/SearchNameResultViewModel;", 0)};
        SearchNameResultFragment.Companion = new p(null);
        SearchNameResultFragment.$stable = 8;
        String s = SearchNameResultFragment.class.getSimpleName();
        A.checkNotNullExpressionValue(s, "getSimpleName(...)");
        SearchNameResultFragment.w = s;
    }

    public SearchNameResultFragment() {
        super();
        this.q = FragmentViewModelLazyKt.createViewModelLazy(this, G.getOrCreateKotlinClass(SearchActivityViewModel.class), new a() {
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
        }, new a(this) {
            final a $extrasProducer;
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

            public final c invoke() {
                a a0 = this.$extrasProducer;
                if(a0 != null) {
                    c c0 = (c)a0.invoke();
                    return c0 == null ? this.$this_activityViewModels.requireActivity().getDefaultViewModelCreationExtras() : c0;
                }
                return this.$this_activityViewModels.requireActivity().getDefaultViewModelCreationExtras();
            }
        }, new a() {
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
        o o0 = new o(this, 21);
        P p0 = new P(this);
        this.r = new SearchNameResultFragment.special..inlined.cafeViewModels.default.1(new Ref.ObjectRef(), this, p0, null, o0, null);
        this.t = new n(Section.top, Page.all_search_result, null, false, false, 28, null);
        this.u = new Ta.e(new s(this), new U7.l() {
            {
                super(1, object0, SearchNameResultFragment.class, "onClickTableName", "onClickTableName(Lnet/daum/android/cafe/activity/search/result/name/SearchedName$TableName;)V", 0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((D)object0));
                return kotlin.L.INSTANCE;
            }

            public final void invoke(D d0) {
                A.checkNotNullParameter(d0, "p0");
                SearchNameResultFragment.access$onClickTableName(((SearchNameResultFragment)this.receiver), d0);
            }
        });
    }

    public static final SearchActivityViewModel access$getActivityViewModel(SearchNameResultFragment searchNameResultFragment0) {
        return (SearchActivityViewModel)searchNameResultFragment0.q.getValue();
    }

    public static final W0 access$getBinding$p(SearchNameResultFragment searchNameResultFragment0) {
        return searchNameResultFragment0.s;
    }

    public static final String access$getQuery(SearchNameResultFragment searchNameResultFragment0) {
        return ((SearchActivityViewModel)searchNameResultFragment0.q.getValue()).getCurrentQuery();
    }

    public static final void access$loadInit(SearchNameResultFragment searchNameResultFragment0) {
        W0 w00 = searchNameResultFragment0.s;
        if(w00 != null) {
            ProgressLayout progressLayout0 = w00.progressBar;
            if(progressLayout0 != null) {
                progressLayout0.show();
            }
        }
        searchNameResultFragment0.n().loadInit(((SearchActivityViewModel)searchNameResultFragment0.q.getValue()).getCurrentQuery());
    }

    public static final void access$loadNext(SearchNameResultFragment searchNameResultFragment0) {
        W0 w00 = searchNameResultFragment0.s;
        if(w00 != null) {
            ProgressLayout progressLayout0 = w00.progressBar;
            if(progressLayout0 != null) {
                progressLayout0.show();
            }
        }
        searchNameResultFragment0.n().loadNext(((SearchActivityViewModel)searchNameResultFragment0.q.getValue()).getCurrentQuery());
    }

    public static final void access$onClickTableName(SearchNameResultFragment searchNameResultFragment0, D d0) {
        searchNameResultFragment0.getClass();
        Context context0 = searchNameResultFragment0.requireContext();
        A.checkNotNullExpressionValue(context0, "requireContext(...)");
        searchNameResultFragment0.startActivity(OtableActivity.Companion.newIntentForHome(context0, d0.getTableId()));
        CafeBaseFragment.clickCode$default(searchNameResultFragment0, Layer.name_table_title, null, null, null, 14, null);
    }

    public static final void access$onLoadEnd(SearchNameResultFragment searchNameResultFragment0) {
        W0 w00 = searchNameResultFragment0.s;
        if(w00 != null) {
            ProgressLayout progressLayout0 = w00.progressBar;
            if(progressLayout0 != null) {
                progressLayout0.hide();
            }
        }
    }

    public static final void access$onLoadError(SearchNameResultFragment searchNameResultFragment0, SearchResultErrorAcceptor.ErrorType searchResultErrorAcceptor$ErrorType0) {
        f1 f10 = null;
        if(searchNameResultFragment0.n().getCurrentPage() > 1) {
            int v = searchNameResultFragment0.u.getItemCount();
            searchNameResultFragment0.u.setMoreItemRetryMode(true);
            searchNameResultFragment0.u.notifyItemChanged(v - 1);
            W0 w00 = searchNameResultFragment0.s;
            if(w00 != null) {
                RecyclerView recyclerView0 = w00.rvResult;
                if(recyclerView0 != null) {
                    f10 = recyclerView0.getLayoutManager();
                }
            }
            W0 w01 = searchNameResultFragment0.s;
            if(w01 != null) {
                RecyclerView recyclerView1 = w01.rvResult;
                if(recyclerView1 != null) {
                    recyclerView1.post(new F9.n(((LinearLayoutManager)f10), v - 1, searchNameResultFragment0, 7));
                }
            }
        }
        else {
            W0 w02 = searchNameResultFragment0.s;
            if(w02 != null) {
                RelativeLayout relativeLayout0 = w02.rlOptionBar;
                if(relativeLayout0 != null) {
                    ViewKt.setVisibleOrGone(relativeLayout0, false);
                }
            }
            W0 w03 = searchNameResultFragment0.s;
            if(w03 != null) {
                f10 = w03.rvResult;
            }
            ViewKt.setGone(((View)f10));
            W0 w04 = searchNameResultFragment0.s;
            if(w04 != null) {
                SearchErrorLayout searchErrorLayout0 = w04.searchErrorLayout;
                if(searchErrorLayout0 != null) {
                    searchErrorLayout0.show(((SearchActivityViewModel)searchNameResultFragment0.q.getValue()).getCurrentQuery(), searchResultErrorAcceptor$ErrorType0);
                }
            }
        }
    }

    public static final void access$renderData(SearchNameResultFragment searchNameResultFragment0, net.daum.android.cafe.activity.search.result.name.n n0, String s) {
        W0 w00 = searchNameResultFragment0.s;
        if(w00 != null) {
            RelativeLayout relativeLayout0 = w00.rlOptionBar;
            if(relativeLayout0 != null) {
                ViewKt.setVisibleOrGone(relativeLayout0, true);
            }
        }
        if(n0.getPageableCount() < 1) {
            W0 w01 = searchNameResultFragment0.s;
            if(w01 != null) {
                TextView textView0 = w01.tvResultCount;
                if(textView0 != null) {
                    textView0.setText(searchNameResultFragment0.m("0"));
                }
            }
            W0 w02 = searchNameResultFragment0.s;
            if(w02 != null) {
                RecyclerView recyclerView0 = w02.rvResult;
                if(recyclerView0 != null) {
                    ViewKt.setGone(recyclerView0);
                }
            }
            W0 w03 = searchNameResultFragment0.s;
            if(w03 != null) {
                SearchErrorLayout searchErrorLayout0 = w03.searchErrorLayout;
                if(searchErrorLayout0 != null) {
                    searchErrorLayout0.showEmpty(s);
                }
            }
        }
        else {
            W0 w04 = searchNameResultFragment0.s;
            if(w04 != null) {
                SearchErrorLayout searchErrorLayout1 = w04.searchErrorLayout;
                if(searchErrorLayout1 != null) {
                    searchErrorLayout1.hide();
                }
            }
            W0 w05 = searchNameResultFragment0.s;
            if(w05 != null) {
                RecyclerView recyclerView1 = w05.rvResult;
                if(recyclerView1 != null) {
                    ViewKt.setVisible(recyclerView1);
                }
            }
            int v = searchNameResultFragment0.n().getCurrentPage();
            Ta.e e0 = searchNameResultFragment0.u;
            if(v < 2) {
                W0 w06 = searchNameResultFragment0.s;
                if(w06 != null) {
                    RecyclerView recyclerView2 = w06.rvResult;
                    if(recyclerView2 != null) {
                        recyclerView2.setLayoutManager(new LinearLayoutManager(searchNameResultFragment0.getContext(), 1, false));
                    }
                }
                e0.setData(n0.getList(), s, new r(searchNameResultFragment0));
                W0 w07 = searchNameResultFragment0.s;
                if(w07 != null) {
                    TextView textView1 = w07.tvResultCount;
                    if(textView1 != null) {
                        textView1.setText(searchNameResultFragment0.m(x.getFormattedCount(n0.getTotalCount())));
                    }
                }
            }
            else {
                e0.addData(n0.getList());
            }
            e0.setHasMore(n0.getHasMore());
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

    public final SearchNameResultViewModel n() {
        return (SearchNameResultViewModel)this.r.getValue(this, SearchNameResultFragment.v[0]);
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
        A.checkNotNullParameter(layoutInflater0, "inflater");
        W0 w00 = W0.inflate(layoutInflater0);
        this.s = w00;
        return w00 != null ? w00.getRoot() : null;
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
        W0 w00 = this.s;
        if(w00 != null) {
            Md.c c0 = new Md.c(this.getContext());
            w00.rvResult.addItemDecoration(c0);
            W0 w01 = this.s;
            if(w01 != null) {
                RelativeLayout relativeLayout0 = w01.rlOptionBar;
                if(relativeLayout0 != null) {
                    ViewKt.setVisibleOrGone(relativeLayout0, true);
                }
            }
            W0 w02 = this.s;
            if(w02 != null) {
                RecyclerView recyclerView0 = w02.rvResult;
                if(recyclerView0 != null) {
                    recyclerView0.setAdapter(this.u);
                    recyclerView0.setLayoutManager(new ScrollLockLayoutManager(recyclerView0.getContext(), 1, false));
                }
            }
            W0 w03 = this.s;
            if(w03 != null) {
                TextView textView0 = w03.tvResultCount;
                if(textView0 != null) {
                    textView0.setText(this.m("0"));
                }
            }
            W0 w04 = this.s;
            if(w04 != null) {
                TextView textView1 = w04.tvSearchOptionName;
                if(textView1 != null) {
                    ViewKt.onClick$default(textView1, 0L, 0, false, false, false, new net.daum.android.cafe.activity.search.result.name.o(this, 0), 0x1F, null);
                }
            }
            W0 w05 = this.s;
            if(w05 != null) {
                TextView textView2 = w05.tvSearchTargetName;
                if(textView2 != null) {
                    ViewKt.onClick$default(textView2, 0L, 0, false, false, false, new net.daum.android.cafe.activity.search.result.name.o(this, 1), 0x1F, null);
                }
            }
            f.newInstance(w00.flRoot, w00.rvResult).attach();
            q q0 = new q(this);
            w00.searchErrorLayout.setListener(q0);
        }
        W0 w06 = this.s;
        Class class0 = Button.class;
        if(w06 != null) {
            TextView textView3 = w06.tvSearchTargetName;
            if(textView3 != null) {
                d d0 = G.getOrCreateKotlinClass(class0);
                Context context0 = this.getContext();
                j.applyAccessibilityInfo$default(textView3, d0, null, (context0 == null ? null : context0.getString(Z0.acc_explanation_tap_twice_to_select_sort_range)), null, null, null, 58, null);
            }
        }
        W0 w07 = this.s;
        if(w07 != null) {
            TextView textView4 = w07.tvSearchOptionName;
            if(textView4 != null) {
                d d1 = G.getOrCreateKotlinClass(class0);
                Context context1 = this.getContext();
                j.applyAccessibilityInfo$default(textView4, d1, null, (context1 == null ? null : context1.getString(Z0.acc_explanation_tap_twice_to_select_sort_criteria)), null, null, null, 58, null);
            }
        }
        net.daum.android.cafe.v5.presentation.base.r r0 = ((SearchActivityViewModel)this.q.getValue()).getViewPagerEventFlow();
        SearchNameResultFragment.initObserve.1 searchNameResultFragment$initObserve$10 = new SearchNameResultFragment.initObserve.1(this, null);
        FlowKt.launchWithLifecycle(r0, this, Lifecycle.State.RESUMED, searchNameResultFragment$initObserve$10);
        FlowKt.launchWithLifecycle$default(((SearchActivityViewModel)this.q.getValue()).getSearchQueryFlow(), this, null, new SearchNameResultFragment.initObserve.2(this, null), 2, null);
        FlowKt.launchWithLifecycle$default(this.n().getRequestRefreshEvent(), this, null, new SearchNameResultFragment.initObserve.3(this, null), 2, null);
        FlowKt.launchWithLifecycle$default(this.n().isLoadingFlow(), this, null, new SearchNameResultFragment.initObserve.4(this, null), 2, null);
        FlowKt.launchWithLifecycle$default(this.n().getFilterFlow(), this, null, new SearchNameResultFragment.initObserve.5(this, null), 2, null);
        FlowKt.launchWithLifecycle$default(this.n().getSearchedResultEvent(), this, null, new SearchNameResultFragment.initObserve.6(this, null), 2, null);
        FlowKt.launchWithLifecycle$default(this.n().getApiErrorEvent(), this, null, new SearchNameResultFragment.initObserve.7(this, null), 2, null);
        FlowKt.launchWithLifecycle$default(((SearchActivityViewModel)this.q.getValue()).getErrorEventFlow(), this, null, new SearchNameResultFragment.initObserve.8(this, null), 2, null);
    }

    @Override  // net.daum.android.cafe.activity.cafe.home.L
    public boolean scrollTop() {
        W0 w00 = this.s;
        if(w00 != null) {
            RecyclerView recyclerView0 = w00.rvResult;
            if(recyclerView0 != null) {
                recyclerView0.scrollToPosition(0);
            }
        }
        return true;
    }

    @Override  // net.daum.android.cafe.activity.cafe.home.L
    public void stopScroll() {
        W0 w00 = this.s;
        if(w00 != null) {
            RecyclerView recyclerView0 = w00.rvResult;
            if(recyclerView0 != null) {
                recyclerView0.stopScroll();
            }
        }
    }
}

