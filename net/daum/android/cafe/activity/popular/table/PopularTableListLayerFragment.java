package net.daum.android.cafe.activity.popular.table;

import Ib.B0;
import U7.a;
import U7.p;
import android.os.Bundle;
import android.view.View;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.a1;
import androidx.compose.runtime.a2;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.fragment.app.J;
import androidx.lifecycle.F;
import androidx.lifecycle.J0;
import androidx.lifecycle.O0;
import androidx.lifecycle.P0;
import androidx.lifecycle.r;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.coroutines.d;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.V;
import kotlinx.coroutines.flow.h;
import n1.c;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.Section;
import net.daum.android.cafe.external.tiara.n;
import net.daum.android.cafe.model.history.ReadUnreadCheckable;
import net.daum.android.cafe.v5.presentation.base.L;
import net.daum.android.cafe.v5.presentation.screen.composable.util.l;
import net.daum.android.cafe.v5.presentation.screen.composable.util.m;
import net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationBarTemplate;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0014\u001A\u00020\u0015H\u0017¢\u0006\u0002\u0010\u0016J\u001A\u0010\u0017\u001A\u00020\u00152\u0006\u0010\u0018\u001A\u00020\u00192\b\u0010\u001A\u001A\u0004\u0018\u00010\u001BH\u0016J\b\u0010\u001C\u001A\u00020\u0015H\u0002J\b\u0010\u001D\u001A\u00020\u0015H\u0002R\u001B\u0010\u0004\u001A\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001A\u0004\b\u0006\u0010\u0007R\u001E\u0010\n\u001A\u00020\u000B8\u0006@\u0006X\u0087.¢\u0006\u000E\n\u0000\u001A\u0004\b\f\u0010\r\"\u0004\b\u000E\u0010\u000FR\u0014\u0010\u0010\u001A\u00020\u0011X\u0094\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u0012\u0010\u0013¨\u0006\u001E²\u0006\n\u0010\u001F\u001A\u00020 X\u008A\u0084\u0002"}, d2 = {"Lnet/daum/android/cafe/activity/popular/table/PopularTableListLayerFragment;", "Lnet/daum/android/cafe/v5/presentation/base/CafeNewBaseComposeFragment;", "<init>", "()V", "viewModel", "Lnet/daum/android/cafe/activity/popular/table/PopularTableListViewModel;", "getViewModel", "()Lnet/daum/android/cafe/activity/popular/table/PopularTableListViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "navigator", "Lnet/daum/android/cafe/v5/presentation/screen/composable/util/CafeNavigator;", "getNavigator", "()Lnet/daum/android/cafe/v5/presentation/screen/composable/util/CafeNavigator;", "setNavigator", "(Lnet/daum/android/cafe/v5/presentation/screen/composable/util/CafeNavigator;)V", "tiaraSection", "Lnet/daum/android/cafe/external/tiara/TiaraSection;", "getTiaraSection", "()Lnet/daum/android/cafe/external/tiara/TiaraSection;", "ComposeView", "", "(Landroidx/compose/runtime/Composer;I)V", "onViewCreated", "view", "Landroid/view/View;", "savedInstanceState", "Landroid/os/Bundle;", "initNavigationBar", "initObserve", "app_prodRelease", "uiState", "Lnet/daum/android/cafe/activity/popular/table/PopularTableListUiState;"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class PopularTableListLayerFragment extends e {
    public static final int $stable = 8;
    public l navigator;
    public final kotlin.l u;
    public final n v;

    public PopularTableListLayerFragment() {
        super();
        net.daum.android.cafe.activity.popular.table.PopularTableListLayerFragment.special..inlined.viewModels.default.2 popularTableListLayerFragment$special$$inlined$viewModels$default$20 = new a() {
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
        kotlin.l l0 = kotlin.n.lazy(LazyThreadSafetyMode.NONE, popularTableListLayerFragment$special$$inlined$viewModels$default$20);
        this.u = FragmentViewModelLazyKt.createViewModelLazy(this, G.getOrCreateKotlinClass(PopularTableListViewModel.class), new a() {
            final kotlin.l $owner$delegate;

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
            final kotlin.l $owner$delegate;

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
            final kotlin.l $owner$delegate;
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
        this.v = new n(Section.top, Page.table_hot_post, Page.popular_list_view, false, false, 24, null);

        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001A\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/fragment/app/Fragment;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/fragment/app/FragmentViewModelLazyKt$viewModels$5"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
        public final class net.daum.android.cafe.activity.popular.table.PopularTableListLayerFragment.special..inlined.viewModels.default.1 extends Lambda implements a {
            final J $this_viewModels;

            public net.daum.android.cafe.activity.popular.table.PopularTableListLayerFragment.special..inlined.viewModels.default.1(J j0) {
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

    @Override  // net.daum.android.cafe.v5.presentation.base.n
    public void ComposeView(o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(0xE3A887A7);
        if((((v & 6) == 0 ? (((s)o1).changedInstance(this) ? 4 : 2) | v : v) & 3) != 2 || !((s)o1).getSkipping()) {
            a2 a20 = L.collectAsStateWithLifecycle(this.getViewModel(), null, null, o1, 0, 3);
            kotlin.L l0 = kotlin.L.INSTANCE;
            boolean z = ((s)o1).changedInstance(this);
            Object object0 = ((s)o1).rememberedValue();
            if(z || object0 == o.Companion.getEmpty()) {
                object0 = new p(null) {
                    int label;

                    {
                        PopularTableListLayerFragment.this = popularTableListLayerFragment0;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final d create(Object object0, d d0) {
                        return new net.daum.android.cafe.activity.popular.table.PopularTableListLayerFragment.ComposeView.1.1(PopularTableListLayerFragment.this, d0);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((V)object0), ((d)object1));
                    }

                    public final Object invoke(V v0, d d0) {
                        return ((net.daum.android.cafe.activity.popular.table.PopularTableListLayerFragment.ComposeView.1.1)this.create(v0, d0)).invokeSuspend(kotlin.L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        if(this.label != 0) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        }
                        kotlin.r.throwOnFailure(object0);
                        PopularTableListLayerFragment.this.getViewModel().fetchTableList();
                        return kotlin.L.INSTANCE;
                    }
                };
                ((s)o1).updateRememberedValue(object0);
            }
            EffectsKt.LaunchedEffect(l0, ((p)object0), ((s)o1), 6);
            CompositionLocalKt.CompositionLocalProvider(m.getLocalNavigator().provides(this.getNavigator()), b.rememberComposableLambda(0x6DD03AE7, true, new net.daum.android.cafe.activity.popular.table.p(this, a20), ((s)o1), 54), ((s)o1), a1.$stable | 0x30);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new Ad.b(this, v, 5));
        }

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
        final class net.daum.android.cafe.activity.popular.table.PopularTableListLayerFragment.ComposeView.2.1.1 extends FunctionReferenceImpl implements U7.l {
            public net.daum.android.cafe.activity.popular.table.PopularTableListLayerFragment.ComposeView.2.1.1(Object object0) {
                super(1, object0, PopularTableListViewModel.class, "contains", "contains(Lnet/daum/android/cafe/model/history/ReadUnreadCheckable;)Lkotlinx/coroutines/flow/Flow;", 0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((ReadUnreadCheckable)object0));
            }

            public final h invoke(ReadUnreadCheckable readUnreadCheckable0) {
                A.checkNotNullParameter(readUnreadCheckable0, "p0");
                return ((PopularTableListViewModel)this.receiver).contains(readUnreadCheckable0);
            }
        }


        @Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
        final class net.daum.android.cafe.activity.popular.table.PopularTableListLayerFragment.ComposeView.2.2.1 extends FunctionReferenceImpl implements a {
            public net.daum.android.cafe.activity.popular.table.PopularTableListLayerFragment.ComposeView.2.2.1(Object object0) {
                super(0, object0, PopularTableListViewModel.class, "fetchTableList", "fetchTableList()V", 0);
            }

            @Override  // U7.a
            public Object invoke() {
                this.invoke();
                return kotlin.L.INSTANCE;
            }

            public final void invoke() {
                ((PopularTableListViewModel)this.receiver).fetchTableList();
            }
        }


        @Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
        final class net.daum.android.cafe.activity.popular.table.PopularTableListLayerFragment.ComposeView.2.3.1 extends FunctionReferenceImpl implements a {
            public net.daum.android.cafe.activity.popular.table.PopularTableListLayerFragment.ComposeView.2.3.1(Object object0) {
                super(0, object0, PopularTableListViewModel.class, "fetchTableList", "fetchTableList()V", 0);
            }

            @Override  // U7.a
            public Object invoke() {
                this.invoke();
                return kotlin.L.INSTANCE;
            }

            public final void invoke() {
                ((PopularTableListViewModel)this.receiver).fetchTableList();
            }
        }

    }

    public final l getNavigator() {
        l l0 = this.navigator;
        if(l0 != null) {
            return l0;
        }
        A.throwUninitializedPropertyAccessException("navigator");
        return null;
    }

    public final PopularTableListViewModel getViewModel() {
        return (PopularTableListViewModel)this.u.getValue();
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public final n i() {
        return this.v;
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onViewCreated(View view0, Bundle bundle0) {
        A.checkNotNullParameter(view0, "view");
        super.onViewCreated(view0, bundle0);
        B0 b00 = this.n();
        b00.navigationBar.setTemplate(NavigationBarTemplate.POPULAR_TABLE_LIST_VIEW);
        q q0 = new q(this);
        b00.navigationBar.setMenuClickListener(q0);
        l l0 = this.getNavigator();
        F f0 = this.getViewLifecycleOwner();
        A.checkNotNullExpressionValue(f0, "getViewLifecycleOwner(...)");
        l.launchWithLifecycle$default(l0, f0, null, new PopularTableListLayerFragment.initObserve.1(this, null), 2, null);
    }

    public final void setNavigator(l l0) {
        A.checkNotNullParameter(l0, "<set-?>");
        this.navigator = l0;
    }
}

