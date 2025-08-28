package net.daum.android.cafe.activity.setting.history.article;

import Ab.b;
import Ca.c;
import Ib.c0;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.OnBackPressedDispatcher;
import androidx.fragment.app.A0;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.fragment.app.J;
import androidx.lifecycle.F;
import androidx.lifecycle.J0;
import androidx.lifecycle.O0;
import androidx.lifecycle.P0;
import androidx.lifecycle.r;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.Lambda;
import kotlin.l;
import kotlin.n;
import l9.f;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.CafeBaseFragment;
import xd.m;

@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u000E\u001A\u00020\u000F2\b\u0010\u0010\u001A\u0004\u0018\u00010\u0011H\u0016J$\u0010\u0012\u001A\u00020\u00132\u0006\u0010\u0014\u001A\u00020\u00152\b\u0010\u0016\u001A\u0004\u0018\u00010\u00172\b\u0010\u0010\u001A\u0004\u0018\u00010\u0011H\u0016J\u001A\u0010\u0018\u001A\u00020\u000F2\u0006\u0010\u0019\u001A\u00020\u00132\b\u0010\u0010\u001A\u0004\u0018\u00010\u0011H\u0016J\b\u0010\u001A\u001A\u00020\u000FH\u0002J\b\u0010\u001B\u001A\u00020\u000FH\u0002J\b\u0010\u001C\u001A\u00020\u000FH\u0002J\u0010\u0010\u001D\u001A\u00020\u000F2\u0006\u0010\u001E\u001A\u00020\u001FH\u0002J\u0010\u0010 \u001A\u00020\u000F2\u0006\u0010\u001E\u001A\u00020\u001FH\u0002J\u0010\u0010!\u001A\u00020\u000F2\u0006\u0010\u001E\u001A\u00020\u001FH\u0002J \u0010\"\u001A\u00020\u000F2\u0006\u0010#\u001A\u00020$2\u0006\u0010%\u001A\u00020$2\u0006\u0010&\u001A\u00020\'H\u0002R\u000E\u0010\u0004\u001A\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u000E\u0010\u0006\u001A\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u001B\u0010\b\u001A\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001A\u0004\b\n\u0010\u000B¨\u0006("}, d2 = {"Lnet/daum/android/cafe/activity/setting/history/article/HistoryArticleFragment;", "Lnet/daum/android/cafe/activity/CafeBaseFragment;", "<init>", "()V", "historyArticleAdapter", "Lnet/daum/android/cafe/activity/setting/history/article/HistoryArticleAdapter;", "binding", "Lnet/daum/android/cafe/databinding/FragmentHistoryArticleBinding;", "viewModel", "Lnet/daum/android/cafe/activity/setting/history/article/HistoryArticleViewModel;", "getViewModel", "()Lnet/daum/android/cafe/activity/setting/history/article/HistoryArticleViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onViewCreated", "view", "initViewModel", "initBackPressed", "closeFragment", "openSearchArticle", "articleHistoryItem", "Lnet/daum/android/cafe/db/history/cafearticle/ArticleHistoryItem;", "openPopularArticle", "openArticle", "showConfirm", "titleResStringId", "", "confirmBtnResStringId", "callback", "Lio/reactivex/functions/Action;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class HistoryArticleFragment extends CafeBaseFragment {
    public static final int $stable = 8;
    public a h;
    public c0 i;
    public final l j;

    public HistoryArticleFragment() {
        super();
        c c0 = new c(22);
        net.daum.android.cafe.activity.setting.history.article.HistoryArticleFragment.special..inlined.viewModels.default.2 historyArticleFragment$special$$inlined$viewModels$default$20 = new U7.a() {
            final U7.a $ownerProducer;

            {
                this.$ownerProducer = a0;
                super(0);
            }

            public final P0 invoke() {
                return (P0)this.$ownerProducer.invoke();
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        };
        l l0 = n.lazy(LazyThreadSafetyMode.NONE, historyArticleFragment$special$$inlined$viewModels$default$20);
        this.j = FragmentViewModelLazyKt.createViewModelLazy(this, G.getOrCreateKotlinClass(k.class), new U7.a() {
            final l $owner$delegate;

            {
                this.$owner$delegate = l0;
                super(0);
            }

            public final O0 invoke() {
                return FragmentViewModelLazyKt.access$viewModels$lambda-1(this.$owner$delegate).getViewModelStore();
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        }, new U7.a(l0) {
            final U7.a $extrasProducer;
            final l $owner$delegate;

            {
                this.$extrasProducer = a0;
                this.$owner$delegate = l0;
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
                    if(c0 != null) {
                        return c0;
                    }
                }
                P0 p00 = FragmentViewModelLazyKt.access$viewModels$lambda-1(this.$owner$delegate);
                r r0 = p00 instanceof r ? ((r)p00) : null;
                return r0 != null ? r0.getDefaultViewModelCreationExtras() : n1.a.INSTANCE;
            }
        }, c0);

        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001A\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/fragment/app/Fragment;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/fragment/app/FragmentViewModelLazyKt$viewModels$5"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
        public final class net.daum.android.cafe.activity.setting.history.article.HistoryArticleFragment.special..inlined.viewModels.default.1 extends Lambda implements U7.a {
            final J $this_viewModels;

            public net.daum.android.cafe.activity.setting.history.article.HistoryArticleFragment.special..inlined.viewModels.default.1(J j0) {
                this.$this_viewModels = j0;
                super(0);
            }

            public final J invoke() {
                return this.$this_viewModels;
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        }


        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001A\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelProvider$Factory;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/fragment/app/FragmentViewModelLazyKt$viewModels$8"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
        public final class net.daum.android.cafe.activity.setting.history.article.HistoryArticleFragment.special..inlined.viewModels.default.5 extends Lambda implements U7.a {
            final l $owner$delegate;
            final J $this_viewModels;

            public net.daum.android.cafe.activity.setting.history.article.HistoryArticleFragment.special..inlined.viewModels.default.5(J j0, l l0) {
                this.$this_viewModels = j0;
                this.$owner$delegate = l0;
                super(0);
            }

            public final J0 invoke() {
                P0 p00 = FragmentViewModelLazyKt.access$viewModels$lambda-1(this.$owner$delegate);
                r r0 = p00 instanceof r ? ((r)p00) : null;
                if(r0 != null) {
                    J0 j00 = r0.getDefaultViewModelProviderFactory();
                    return j00 == null ? this.$this_viewModels.getDefaultViewModelProviderFactory() : j00;
                }
                return this.$this_viewModels.getDefaultViewModelProviderFactory();
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        }

    }

    public static final void access$closeFragment(HistoryArticleFragment historyArticleFragment0) {
        A0 a00 = historyArticleFragment0.getParentFragmentManager();
        A.checkNotNullExpressionValue(a00, "getParentFragmentManager(...)");
        if(a00.getBackStackEntryCount() > 0) {
            a00.popBackStackImmediate();
            return;
        }
        historyArticleFragment0.j();
    }

    public static final k access$getViewModel(HistoryArticleFragment historyArticleFragment0) {
        return (k)historyArticleFragment0.j.getValue();
    }

    public static final void access$showConfirm(HistoryArticleFragment historyArticleFragment0, int v, int v1, A7.a a0) {
        Context context0 = historyArticleFragment0.requireContext();
        A.checkNotNullExpressionValue(context0, "requireContext(...)");
        new m(context0, 0, 2, null).setTitle(v).setPositiveButton(v1, new b(a0, 26)).setNegativeButton(Z0.cancel, new net.daum.android.cafe.activity.profile.view.G(3)).setCancelable(true).show();
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onCreate(Bundle bundle0) {
        super.onCreate(bundle0);
        this.h = new a(new e(this));
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
        A.checkNotNullParameter(layoutInflater0, "inflater");
        super.onCreateView(layoutInflater0, viewGroup0, bundle0);
        View view0 = c0.inflate(layoutInflater0).getRoot();
        A.checkNotNullExpressionValue(view0, "getRoot(...)");
        return view0;
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onViewCreated(View view0, Bundle bundle0) {
        A.checkNotNullParameter(view0, "view");
        super.onViewCreated(view0, bundle0);
        c0 c00 = c0.bind(view0);
        A.checkNotNullExpressionValue(c00, "bind(...)");
        this.i = c00;
        c0 c01 = null;
        if(c00 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            c00 = null;
        }
        Bb.c c0 = new Bb.c(this, 19);
        c00.cafeLayout.setOnClickNavigationBarMenuListener(c0);
        c0 c02 = this.i;
        if(c02 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            c02 = null;
        }
        RecyclerView recyclerView0 = c02.recyclerView;
        recyclerView0.setLayoutManager(new LinearLayoutManager(recyclerView0.getContext()));
        a a0 = this.h;
        if(a0 == null) {
            A.throwUninitializedPropertyAccessException("historyArticleAdapter");
            a0 = null;
        }
        recyclerView0.setAdapter(a0);
        recyclerView0.addItemDecoration(new Md.c(recyclerView0.getContext()));
        c0 c03 = this.i;
        if(c03 == null) {
            A.throwUninitializedPropertyAccessException("binding");
        }
        else {
            c01 = c03;
        }
        f f0 = new f(this, 24);
        t9.f.newInstance(c01.frameLayout, recyclerView0, f0).noUseAutoHide().attach();
        ((k)this.j.getValue()).getArticles().observe(this.getViewLifecycleOwner(), new net.daum.android.cafe.activity.setting.history.article.f(new net.daum.android.cafe.activity.setting.history.article.b(this, 0)));
        ((k)this.j.getValue()).getShowArticleEvent().observe(this.getViewLifecycleOwner(), new net.daum.android.cafe.activity.setting.history.article.f(new net.daum.android.cafe.activity.setting.history.article.b(this, 1)));
        OnBackPressedDispatcher onBackPressedDispatcher0 = this.requireActivity().getOnBackPressedDispatcher();
        F f1 = this.getViewLifecycleOwner();
        A.checkNotNullExpressionValue(f1, "getViewLifecycleOwner(...)");
        onBackPressedDispatcher0.addCallback(f1, new net.daum.android.cafe.activity.setting.history.article.c(this));
    }
}

