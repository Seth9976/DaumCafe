package net.daum.android.cafe.activity.profile;

import Ld.e;
import U7.a;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.result.f;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.fragment.app.J;
import androidx.lifecycle.J0;
import androidx.lifecycle.O0;
import androidx.lifecycle.P0;
import androidx.lifecycle.r;
import androidx.recyclerview.widget.Q0;
import j.p;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.Lambda;
import kotlin.l;
import kotlin.n;
import n1.c;
import net.daum.android.cafe.V0;
import net.daum.android.cafe.activity.CafeBaseFragment;
import net.daum.android.cafe.activity.cafe.CafeActivity;
import net.daum.android.cafe.activity.cafe.CafeFragmentType;
import net.daum.android.cafe.activity.cafe.home.tabs.recent.o;
import net.daum.android.cafe.activity.comment.CommentsActivity;
import net.daum.android.cafe.activity.comment.b;
import net.daum.android.cafe.model.CafeInfo;
import net.daum.android.cafe.model.profile.Article;

@Metadata(d1 = {"\u0000\u0087\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000E\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u001F\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00A2\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u0013\u001A\u0004\u0018\u00010\u00142\u0006\u0010\u0015\u001A\u00020\u00162\b\u0010\u0017\u001A\u0004\u0018\u00010\u00182\b\u0010\u0019\u001A\u0004\u0018\u00010\u001AH\u0016J\u001A\u0010\u001B\u001A\u00020\u001C2\u0006\u0010\u001D\u001A\u00020\u00142\b\u0010\u0019\u001A\u0004\u0018\u00010\u001AH\u0016J\r\u0010\u001E\u001A\u00020\u001FH\u0002\u00A2\u0006\u0002\u0010 J \u0010!\u001A\u00020\u001C2\u0006\u0010\"\u001A\u00020#2\u0006\u0010$\u001A\u00020%2\u0006\u0010&\u001A\u00020\'H\u0002J(\u0010(\u001A\u00020\u001C2\u0006\u0010\"\u001A\u00020#2\u0006\u0010)\u001A\u00020*2\u0006\u0010+\u001A\u00020,2\u0006\u0010&\u001A\u00020\'H\u0002J\u0010\u0010-\u001A\u00020\u001C2\u0006\u0010\"\u001A\u00020#H\u0002J6\u0010.\u001A\u00020\u001C2\b\u0010/\u001A\u0004\u0018\u0001002\b\u00101\u001A\u0004\u0018\u0001002\u0006\u00102\u001A\u0002002\b\u00103\u001A\u0004\u0018\u0001002\u0006\u00104\u001A\u000205H\u0002J\u0018\u00106\u001A\u00020\u001C2\u0006\u00107\u001A\u0002082\u0006\u00104\u001A\u000205H\u0002R\u001B\u0010\u0004\u001A\u00020\u00058BX\u0082\u0084\u0002\u00A2\u0006\f\n\u0004\b\b\u0010\t\u001A\u0004\b\u0006\u0010\u0007R\u001B\u0010\n\u001A\u00020\u000B8BX\u0082\u0084\u0002\u00A2\u0006\f\n\u0004\b\u000E\u0010\t\u001A\u0004\b\f\u0010\rR\u001C\u0010\u000F\u001A\u0010\u0012\f\u0012\n \u0012*\u0004\u0018\u00010\u00110\u00110\u0010X\u0082\u0004\u00A2\u0006\u0002\n\u0000\u00A8\u00069"}, d2 = {"Lnet/daum/android/cafe/activity/profile/ProfileArticleFragment;", "Lnet/daum/android/cafe/activity/CafeBaseFragment;", "<init>", "()V", "activityViewModel", "Lnet/daum/android/cafe/activity/profile/ProfileActivityViewModel;", "getActivityViewModel", "()Lnet/daum/android/cafe/activity/profile/ProfileActivityViewModel;", "activityViewModel$delegate", "Lkotlin/Lazy;", "viewModel", "Lnet/daum/android/cafe/activity/profile/ProfileArticleViewModel;", "getViewModel", "()Lnet/daum/android/cafe/activity/profile/ProfileArticleViewModel;", "viewModel$delegate", "commentResultLauncher", "Landroidx/activity/result/ActivityResultLauncher;", "Landroid/content/Intent;", "kotlin.jvm.PlatformType", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "createOnClickListener", "net/daum/android/cafe/activity/profile/ProfileArticleFragment$createOnClickListener$1", "()Lnet/daum/android/cafe/activity/profile/ProfileArticleFragment$createOnClickListener$1;", "initView", "binding", "Lnet/daum/android/cafe/databinding/FragmentProfileArticleBinding;", "concatAdapter", "Landroidx/recyclerview/widget/ConcatAdapter;", "itemDecoration", "Lnet/daum/android/cafe/widget/recycler/ItemDecoration/SimpleDividerItemDecoration;", "initViewModel", "articleListAdapter", "Lnet/daum/android/cafe/activity/profile/adapter/ProfileArticleListAdapter;", "loadMoreAdapter", "Lnet/daum/android/cafe/widget/recycler/LoadMoreAdapter;", "initActivityViewModel", "startCafeActivity", "grpCode", "", "fldId", "dataId", "searchCtx", "rowNum", "", "startCommentsActivity", "article", "Lnet/daum/android/cafe/model/profile/Article;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class ProfileArticleFragment extends CafeBaseFragment {
    public static final int $stable = 8;
    public final l h;
    public final l i;
    public final f j;

    public ProfileArticleFragment() {
        super();
        this.h = FragmentViewModelLazyKt.createViewModelLazy(this, G.getOrCreateKotlinClass(ProfileActivityViewModel.class), new a() {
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
        net.daum.android.cafe.activity.profile.ProfileArticleFragment.special..inlined.viewModels.default.2 profileArticleFragment$special$$inlined$viewModels$default$20 = new a() {
            final a $ownerProducer;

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
        l l0 = n.lazy(LazyThreadSafetyMode.NONE, profileArticleFragment$special$$inlined$viewModels$default$20);
        this.i = FragmentViewModelLazyKt.createViewModelLazy(this, G.getOrCreateKotlinClass(ProfileArticleViewModel.class), new a() {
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
        }, new a(l0) {
            final a $extrasProducer;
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

            public final c invoke() {
                a a0 = this.$extrasProducer;
                if(a0 != null) {
                    c c0 = (c)a0.invoke();
                    if(c0 != null) {
                        return c0;
                    }
                }
                P0 p00 = FragmentViewModelLazyKt.access$viewModels$lambda-1(this.$owner$delegate);
                r r0 = p00 instanceof r ? ((r)p00) : null;
                return r0 != null ? r0.getDefaultViewModelCreationExtras() : n1.a.INSTANCE;
            }
        }, new a(l0) {
            final l $owner$delegate;
            final J $this_viewModels;

            {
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
        });
        f f0 = this.registerForActivityResult(new p(), new net.daum.android.cafe.activity.profile.p(this));
        A.checkNotNullExpressionValue(f0, "registerForActivityResult(...)");
        this.j = f0;

        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001A\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/fragment/app/Fragment;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/fragment/app/FragmentViewModelLazyKt$viewModels$5"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
        public final class net.daum.android.cafe.activity.profile.ProfileArticleFragment.special..inlined.viewModels.default.1 extends Lambda implements a {
            final J $this_viewModels;

            public net.daum.android.cafe.activity.profile.ProfileArticleFragment.special..inlined.viewModels.default.1(J j0) {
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

    }

    public static final ProfileActivityViewModel access$getActivityViewModel(ProfileArticleFragment profileArticleFragment0) {
        return (ProfileActivityViewModel)profileArticleFragment0.h.getValue();
    }

    public static final void access$startCafeActivity(ProfileArticleFragment profileArticleFragment0, String s, String s1, String s2, String s3, int v) {
        profileArticleFragment0.m(s, v, s1, s2, s3);
    }

    public static final void access$startCommentsActivity(ProfileArticleFragment profileArticleFragment0, Article article0, int v) {
        profileArticleFragment0.l().setRowNum(v);
        profileArticleFragment0.l().setSearchCtx(article0.getSearchCtx());
        Context context0 = profileArticleFragment0.requireContext();
        A.checkNotNullExpressionValue(context0, "requireContext(...)");
        String s = ((ProfileActivityViewModel)profileArticleFragment0.h.getValue()).getGrpCode();
        Intent intent0 = b.newIntent$default(CommentsActivity.Companion, context0, s, article0.getFldid(), String.valueOf(article0.getDataid()), null, null, 0, 0x30, null);
        profileArticleFragment0.j.launch(intent0);
    }

    public final ProfileArticleViewModel l() {
        return (ProfileArticleViewModel)this.i.getValue();
    }

    public final void m(String s, int v, String s1, String s2, String s3) {
        net.daum.android.cafe.model.Article article0 = new net.daum.android.cafe.model.Article();
        CafeInfo cafeInfo0 = new CafeInfo();
        cafeInfo0.setGrpcode(s);
        article0.setCafeInfo(cafeInfo0);
        article0.setMode("PROFILE");
        article0.setSearchCtx(s3);
        article0.setRownum(v);
        if(s1 == null) {
            s1 = "";
        }
        article0.setFldid(s1);
        article0.setDataid(Integer.parseInt(s2));
        Context context0 = this.requireContext();
        A.checkNotNullExpressionValue(context0, "requireContext(...)");
        CafeActivity.Companion.intent(context0).flags(0x20000000).startFragment(CafeFragmentType.PROFILE_ARTICLE).article(article0).start();
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
        A.checkNotNullParameter(layoutInflater0, "inflater");
        super.onCreateView(layoutInflater0, viewGroup0, bundle0);
        return layoutInflater0.inflate(V0.fragment_profile_article, viewGroup0, false);
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onViewCreated(View view0, Bundle bundle0) {
        A.checkNotNullParameter(view0, "view");
        super.onViewCreated(view0, bundle0);
        Ib.P0 p00 = Ib.P0.bind(view0);
        A.checkNotNullExpressionValue(p00, "bind(...)");
        Ja.c c0 = new Ja.c(new s(this));
        e e0 = new e(true, new net.daum.android.cafe.activity.cafe.menu.view.a(this, 7));
        androidx.recyclerview.widget.s s0 = new androidx.recyclerview.widget.s(new Q0[]{c0, e0});
        Md.c c1 = new Md.c(this.getContext());
        net.daum.android.cafe.activity.profile.p p0 = new net.daum.android.cafe.activity.profile.p(this);
        p00.swipeRefreshLayout.setOnRefreshListener(p0);
        l9.f f0 = new l9.f(this, 12);
        p00.errorLayout.setOnButtonClickListener(f0);
        p00.recyclerView.setAdapter(s0);
        p00.recyclerView.addItemDecoration(c1);
        p00.recyclerView.setItemAnimator(null);
        Ma.b b0 = new Ma.b();
        p00.recyclerView.addOnScrollListener(b0);
        this.l().getLoadingEvent().observe(this.getViewLifecycleOwner(), new t(new Bc.c(19, p00, e0)));
        this.l().getArticleListLiveData().observe(this.getViewLifecycleOwner(), new t(new ld.e(4, this, c1, c0, e0)));
        this.l().getShowErrorDialogEvent().observe(this.getViewLifecycleOwner(), new t(new o(this, 7)));
        this.l().getErrorLiveData().observe(this.getViewLifecycleOwner(), new t(new o(p00, 8)));
        ((ProfileActivityViewModel)this.h.getValue()).getProfileToArticleActionEvent().observe(this.getViewLifecycleOwner(), new t(new Bc.c(20, p00, this)));
    }
}

