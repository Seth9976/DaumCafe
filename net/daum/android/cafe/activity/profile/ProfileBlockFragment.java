package net.daum.android.cafe.activity.profile;

import Ib.Q0;
import Ja.e;
import Ma.b;
import U7.a;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.fragment.app.J;
import androidx.lifecycle.J0;
import androidx.lifecycle.O0;
import androidx.lifecycle.P0;
import androidx.lifecycle.r;
import kotlin.L;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.Lambda;
import kotlin.l;
import kotlin.n;
import l9.f;
import m3.k;
import n1.c;
import net.daum.android.cafe.activity.CafeBaseFragment;
import net.daum.android.cafe.activity.cafe.home.tabs.recent.o;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.Section;
import net.daum.android.cafe.external.tiara.t;
import net.daum.android.cafe.model.block.BlockMember;

@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u000F\u001A\u0004\u0018\u00010\u00102\u0006\u0010\u0011\u001A\u00020\u00122\b\u0010\u0013\u001A\u0004\u0018\u00010\u00142\b\u0010\u0015\u001A\u0004\u0018\u00010\u0016H\u0016J\u001A\u0010\u0017\u001A\u00020\u00182\u0006\u0010\u0019\u001A\u00020\u00102\b\u0010\u0015\u001A\u0004\u0018\u00010\u0016H\u0016J\u0010\u0010\u001A\u001A\u00020\u00182\u0006\u0010\u001B\u001A\u00020\u001CH\u0002J\u0018\u0010\u001D\u001A\u00020\u00182\u0006\u0010\u001E\u001A\u00020\u001F2\u0006\u0010 \u001A\u00020!H\u0002J\u0018\u0010\"\u001A\u00020\u00182\u0006\u0010\u001E\u001A\u00020\u001F2\u0006\u0010 \u001A\u00020!H\u0002J\u0010\u0010#\u001A\u00020\u00182\u0006\u0010\u001E\u001A\u00020\u001FH\u0002R\u001B\u0010\u0004\u001A\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001A\u0004\b\u0006\u0010\u0007R\u001B\u0010\n\u001A\u00020\u000B8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000E\u0010\t\u001A\u0004\b\f\u0010\r¨\u0006$"}, d2 = {"Lnet/daum/android/cafe/activity/profile/ProfileBlockFragment;", "Lnet/daum/android/cafe/activity/CafeBaseFragment;", "<init>", "()V", "activityViewModel", "Lnet/daum/android/cafe/activity/profile/ProfileActivityViewModel;", "getActivityViewModel", "()Lnet/daum/android/cafe/activity/profile/ProfileActivityViewModel;", "activityViewModel$delegate", "Lkotlin/Lazy;", "viewModel", "Lnet/daum/android/cafe/activity/profile/ProfileBlockViewModel;", "getViewModel", "()Lnet/daum/android/cafe/activity/profile/ProfileBlockViewModel;", "viewModel$delegate", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "onUnblockClick", "blockMember", "Lnet/daum/android/cafe/model/block/BlockMember;", "initView", "binding", "Lnet/daum/android/cafe/databinding/FragmentProfileBlockBinding;", "blockListAdapter", "Lnet/daum/android/cafe/activity/profile/adapter/ProfileBlockListAdapter;", "initViewModel", "initActivityViewModel", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class ProfileBlockFragment extends CafeBaseFragment {
    public static final int $stable = 8;
    public final l h;
    public final l i;

    public ProfileBlockFragment() {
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
        net.daum.android.cafe.activity.profile.ProfileBlockFragment.special..inlined.viewModels.default.2 profileBlockFragment$special$$inlined$viewModels$default$20 = new a() {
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
        l l0 = n.lazy(LazyThreadSafetyMode.NONE, profileBlockFragment$special$$inlined$viewModels$default$20);
        this.i = FragmentViewModelLazyKt.createViewModelLazy(this, G.getOrCreateKotlinClass(C.class), new a() {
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

        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001A\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/fragment/app/Fragment;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/fragment/app/FragmentViewModelLazyKt$viewModels$5"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
        public final class net.daum.android.cafe.activity.profile.ProfileBlockFragment.special..inlined.viewModels.default.1 extends Lambda implements a {
            final J $this_viewModels;

            public net.daum.android.cafe.activity.profile.ProfileBlockFragment.special..inlined.viewModels.default.1(J j0) {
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

    public static final void access$onUnblockClick(ProfileBlockFragment profileBlockFragment0, BlockMember blockMember0) {
        profileBlockFragment0.l().unblockMember(blockMember0);
        t.click$default(Section.cafe, Page.member_profile, Layer.unblock_btn, null, null, null, 56, null);
    }

    public final C l() {
        return (C)this.i.getValue();
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
        A.checkNotNullParameter(layoutInflater0, "inflater");
        super.onCreateView(layoutInflater0, viewGroup0, bundle0);
        return Q0.inflate(layoutInflater0).getRoot();
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onViewCreated(View view0, Bundle bundle0) {
        A.checkNotNullParameter(view0, "view");
        super.onViewCreated(view0, bundle0);
        Q0 q00 = Q0.bind(view0);
        A.checkNotNullExpressionValue(q00, "bind(...)");
        e e0 = new e(new U7.l() {
            {
                super(1, object0, ProfileBlockFragment.class, "onUnblockClick", "onUnblockClick(Lnet/daum/android/cafe/model/block/BlockMember;)V", 0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((BlockMember)object0));
                return L.INSTANCE;
            }

            public final void invoke(BlockMember blockMember0) {
                A.checkNotNullParameter(blockMember0, "p0");
                ProfileBlockFragment.access$onUnblockClick(((ProfileBlockFragment)this.receiver), blockMember0);
            }
        });
        k k0 = new k(this, 23);
        q00.swipeRefreshLayout.setOnRefreshListener(k0);
        f f0 = new f(this, 13);
        q00.errorLayout.setOnButtonClickListener(f0);
        q00.recyclerView.setAdapter(e0);
        Md.c c0 = new Md.c(this.getContext());
        q00.recyclerView.addItemDecoration(c0);
        q00.recyclerView.setItemAnimator(null);
        b b0 = new b();
        q00.recyclerView.addOnScrollListener(b0);
        this.l().getLoadingEvent().observe(this.getViewLifecycleOwner(), new net.daum.android.cafe.activity.profile.A(new y(q00, 0)));
        this.l().getBlockMemberListLiveData().observe(this.getViewLifecycleOwner(), new net.daum.android.cafe.activity.profile.A(new Bc.c(21, e0, this)));
        this.l().getProfileBlockEvent().observe(this.getViewLifecycleOwner(), new net.daum.android.cafe.activity.profile.A(new o(this, 10)));
        this.l().getErrorLiveData().observe(this.getViewLifecycleOwner(), new net.daum.android.cafe.activity.profile.A(new y(q00, 1)));
        ((ProfileActivityViewModel)this.h.getValue()).getProfileToBlockActionEvent().observe(this.getViewLifecycleOwner(), new net.daum.android.cafe.activity.profile.A(new Bc.c(22, q00, this)));
    }
}

