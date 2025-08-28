package net.daum.android.cafe.activity.popular.view.popularpageselect;

import Ib.N0;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View.OnClickListener;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.fragment.app.J;
import androidx.lifecycle.J0;
import androidx.lifecycle.O0;
import androidx.lifecycle.P0;
import androidx.lifecycle.r;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.Lambda;
import kotlin.l;
import kotlin.n;
import n1.c;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.extension.FlowKt;
import net.daum.android.cafe.extension.ViewKt;
import net.daum.android.cafe.util.z;

@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 )2\u00020\u00012\u00020\u0002:\u0001)B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J$\u0010\u0019\u001A\u00020\u001A2\u0006\u0010\u001B\u001A\u00020\u001C2\b\u0010\u001D\u001A\u0004\u0018\u00010\u001E2\b\u0010\u001F\u001A\u0004\u0018\u00010 H\u0016J\u001A\u0010!\u001A\u00020\u00132\u0006\u0010\"\u001A\u00020\u001A2\b\u0010\u001F\u001A\u0004\u0018\u00010 H\u0016J\b\u0010#\u001A\u00020\u0013H\u0002J\u0010\u0010$\u001A\u00020\u00132\u0006\u0010%\u001A\u00020&H\u0002J\u0010\u0010\'\u001A\u00020\u00132\u0006\u0010(\u001A\u00020\u001AH\u0016R\u001B\u0010\u0005\u001A\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001A\u0004\b\u0007\u0010\bR\u0010\u0010\u000B\u001A\u0004\u0018\u00010\fX\u0082\u000E¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001A\u00020\f8BX\u0082\u0004¢\u0006\u0006\u001A\u0004\b\u000E\u0010\u000FR4\u0010\u0010\u001A\u001C\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0011j\n\u0012\u0004\u0012\u00020\u0012\u0018\u0001`\u0014X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006*"}, d2 = {"Lnet/daum/android/cafe/activity/popular/view/popularpageselect/PopularPageSelectFragment;", "Lnet/daum/android/cafe/v5/presentation/base/CafeNewBaseFragment;", "Landroid/view/View$OnClickListener;", "<init>", "()V", "viewModel", "Lnet/daum/android/cafe/activity/popular/view/popularpageselect/PopularPageSelectViewModel;", "getViewModel", "()Lnet/daum/android/cafe/activity/popular/view/popularpageselect/PopularPageSelectViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "_binding", "Lnet/daum/android/cafe/databinding/FragmentPopularPageSelectBinding;", "binding", "getBinding", "()Lnet/daum/android/cafe/databinding/FragmentPopularPageSelectBinding;", "movePageListener", "Lkotlin/Function1;", "", "", "Lnet/daum/android/cafe/extension/CafeConsumer;", "getMovePageListener", "()Lkotlin/jvm/functions/Function1;", "setMovePageListener", "(Lkotlin/jvm/functions/Function1;)V", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "view", "observeViewModel", "refreshPopularPageList", "select", "Lnet/daum/android/cafe/activity/popular/view/popularpageselect/PopularPageSelect;", "onClick", "v", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class PopularPageSelectFragment extends a implements View.OnClickListener {
    public static final int $stable;
    public static final d Companion;
    public static final String TAG;
    public final l q;
    public N0 r;
    public U7.l s;

    static {
        PopularPageSelectFragment.Companion = new d(null);
        PopularPageSelectFragment.$stable = 8;
        PopularPageSelectFragment.TAG = PopularPageSelectFragment.class.getSimpleName();
    }

    public PopularPageSelectFragment() {
        super();
        net.daum.android.cafe.activity.popular.view.popularpageselect.PopularPageSelectFragment.special..inlined.viewModels.default.2 popularPageSelectFragment$special$$inlined$viewModels$default$20 = new U7.a() {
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
        l l0 = n.lazy(LazyThreadSafetyMode.NONE, popularPageSelectFragment$special$$inlined$viewModels$default$20);
        this.q = FragmentViewModelLazyKt.createViewModelLazy(this, G.getOrCreateKotlinClass(PopularPageSelectViewModel.class), new U7.a() {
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

            public final c invoke() {
                U7.a a0 = this.$extrasProducer;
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
        }, new U7.a(l0) {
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
        public final class net.daum.android.cafe.activity.popular.view.popularpageselect.PopularPageSelectFragment.special..inlined.viewModels.default.1 extends Lambda implements U7.a {
            final J $this_viewModels;

            public net.daum.android.cafe.activity.popular.view.popularpageselect.PopularPageSelectFragment.special..inlined.viewModels.default.1(J j0) {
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

    public static final void access$refreshPopularPageList(PopularPageSelectFragment popularPageSelectFragment0, b b0) {
        N0 n00 = popularPageSelectFragment0.r;
        A.checkNotNull(n00);
        n00.tvDailyTitle.setText(b0.getDailyTitle());
        N0 n01 = popularPageSelectFragment0.r;
        A.checkNotNull(n01);
        n01.tvWeeklyTitle.setText(b0.getWeeklyTitle());
        N0 n02 = popularPageSelectFragment0.r;
        A.checkNotNull(n02);
        n02.tvMonthlyTitle.setText(b0.getMonthlyTitle());
        N0 n03 = popularPageSelectFragment0.r;
        A.checkNotNull(n03);
        String s = z.getTemplateMessage(popularPageSelectFragment0.requireContext(), Z0.popular_daily_title_description, new String[]{b0.getDailyDesc()}).toString();
        n03.tvDailyDesc.setText(s);
    }

    public final U7.l getMovePageListener() {
        return this.s;
    }

    @Override  // android.view.View$OnClickListener
    public void onClick(View view0) {
        A.checkNotNullParameter(view0, "v");
        if(view0.getTag() != null) {
            Object object0 = view0.getTag();
            A.checkNotNull(object0, "null cannot be cast to non-null type kotlin.String");
            int v = Integer.parseInt(((String)object0));
            U7.l l0 = this.s;
            if(l0 != null) {
                l0.invoke(v);
            }
        }
        ((PopularPageSelectViewModel)this.q.getValue()).event(Ga.a.INSTANCE);
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
        A.checkNotNullParameter(layoutInflater0, "inflater");
        super.onCreateView(layoutInflater0, viewGroup0, bundle0);
        N0 n00 = N0.inflate(layoutInflater0);
        this.r = n00;
        A.checkNotNull(n00);
        View view0 = n00.getRoot();
        A.checkNotNullExpressionValue(view0, "getRoot(...)");
        return view0;
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onViewCreated(View view0, Bundle bundle0) {
        A.checkNotNullParameter(view0, "view");
        super.onViewCreated(view0, bundle0);
        N0 n00 = N0.bind(view0);
        A.checkNotNullExpressionValue(n00, "bind(...)");
        A.checkNotNullExpressionValue(n00.rlDaily, "rlDaily");
        net.daum.android.cafe.activity.popular.view.popularpageselect.c c0 = new net.daum.android.cafe.activity.popular.view.popularpageselect.c(this, n00, 0);
        ViewKt.onClick$default(n00.rlDaily, 0L, 0, false, false, false, c0, 0x1F, null);
        A.checkNotNullExpressionValue(n00.rlWeekly, "rlWeekly");
        net.daum.android.cafe.activity.popular.view.popularpageselect.c c1 = new net.daum.android.cafe.activity.popular.view.popularpageselect.c(this, n00, 1);
        ViewKt.onClick$default(n00.rlWeekly, 0L, 0, false, false, false, c1, 0x1F, null);
        A.checkNotNullExpressionValue(n00.rlMonthly, "rlMonthly");
        net.daum.android.cafe.activity.popular.view.popularpageselect.c c2 = new net.daum.android.cafe.activity.popular.view.popularpageselect.c(this, n00, 2);
        ViewKt.onClick$default(n00.rlMonthly, 0L, 0, false, false, false, c2, 0x1F, null);
        FlowKt.launchWithLifecycle$default(((PopularPageSelectViewModel)this.q.getValue()).getPages(), this, null, new PopularPageSelectFragment.observeViewModel.1(this, null), 2, null);
    }

    public final void setMovePageListener(U7.l l0) {
        this.s = l0;
    }
}

