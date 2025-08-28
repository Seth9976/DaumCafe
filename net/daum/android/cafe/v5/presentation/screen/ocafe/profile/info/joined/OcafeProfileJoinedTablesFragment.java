package net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.joined;

import B.e;
import U7.p;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.LazyListStateKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.I;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.a2;
import androidx.compose.runtime.n;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.fragment.app.J;
import androidx.lifecycle.J0;
import androidx.lifecycle.O0;
import kotlin.Metadata;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.d;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlin.l;
import kotlin.r;
import kotlin.reflect.z;
import kotlinx.coroutines.V;
import kotlinx.coroutines.flow.U;
import n1.c;
import net.daum.android.cafe.extension.FlowKt;
import net.daum.android.cafe.v5.domain.model.OcafeProfileLookupModel;
import net.daum.android.cafe.v5.presentation.base.L;
import net.daum.android.cafe.v5.presentation.base.O;
import net.daum.android.cafe.v5.presentation.base.i;
import net.daum.android.cafe.v5.presentation.event.ViewPagerEvent;
import net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.OcafeProfileViewModel;
import net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.joined.composable.b;
import net.daum.android.cafe.v5.presentation.screen.otable.OtableActivity;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0010\u001A\u00020\u0011H\u0017¢\u0006\u0002\u0010\u0012J\u001A\u0010\u0013\u001A\u00020\u00112\u0006\u0010\u0014\u001A\u00020\u00152\b\u0010\u0016\u001A\u0004\u0018\u00010\u0017H\u0016J\b\u0010\u0018\u001A\u00020\u0011H\u0002J\b\u0010\u0019\u001A\u00020\u0011H\u0002J\u0010\u0010\u001A\u001A\u00020\u00112\u0006\u0010\u001B\u001A\u00020\u001CH\u0002R\u001B\u0010\u0004\u001A\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001A\u0004\b\u0006\u0010\u0007R\u001B\u0010\n\u001A\u00020\u000B8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000E\u0010\u000F\u001A\u0004\b\f\u0010\r¨\u0006\u001D²\u0006\n\u0010\u001E\u001A\u00020\u001FX\u008A\u0084\u0002"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/screen/ocafe/profile/info/joined/OcafeProfileJoinedTablesFragment;", "Lnet/daum/android/cafe/v5/presentation/base/CafeNewBaseComposeFragment;", "<init>", "()V", "activityViewModel", "Lnet/daum/android/cafe/v5/presentation/screen/ocafe/profile/info/OcafeProfileViewModel;", "getActivityViewModel", "()Lnet/daum/android/cafe/v5/presentation/screen/ocafe/profile/info/OcafeProfileViewModel;", "activityViewModel$delegate", "Lkotlin/Lazy;", "viewModel", "Lnet/daum/android/cafe/v5/presentation/screen/ocafe/profile/info/joined/OcafeProfileJoinedTablesViewModel;", "getViewModel", "()Lnet/daum/android/cafe/v5/presentation/screen/ocafe/profile/info/joined/OcafeProfileJoinedTablesViewModel;", "viewModel$delegate", "Lkotlin/properties/ReadOnlyProperty;", "ComposeView", "", "(Landroidx/compose/runtime/Composer;I)V", "onViewCreated", "view", "Landroid/view/View;", "savedInstanceState", "Landroid/os/Bundle;", "onRefresh", "observeViewModel", "onClickTable", "table", "Lnet/daum/android/cafe/v5/presentation/screen/ocafe/profile/info/joined/OcafeProfileJoinedTable;", "app_prodRelease", "uiState", "Lnet/daum/android/cafe/v5/presentation/screen/ocafe/profile/info/joined/OcafeProfileJoinedTablesUiState;"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OcafeProfileJoinedTablesFragment extends a {
    public static final int $stable;
    public final l u;
    public final OcafeProfileJoinedTablesFragment.special..inlined.cafeViewModels.default.1 v;
    public static final z[] w;

    static {
        OcafeProfileJoinedTablesFragment.w = new z[]{com.google.common.base.z.t(OcafeProfileJoinedTablesFragment.class, "viewModel", "getViewModel()Lnet/daum/android/cafe/v5/presentation/screen/ocafe/profile/info/joined/OcafeProfileJoinedTablesViewModel;", 0)};
        OcafeProfileJoinedTablesFragment.$stable = 8;
    }

    public OcafeProfileJoinedTablesFragment() {
        super();
        this.u = FragmentViewModelLazyKt.createViewModelLazy(this, G.getOrCreateKotlinClass(OcafeProfileViewModel.class), new U7.a() {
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

            public final c invoke() {
                U7.a a0 = this.$extrasProducer;
                if(a0 != null) {
                    c c0 = (c)a0.invoke();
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
        this.v = new OcafeProfileJoinedTablesFragment.special..inlined.cafeViewModels.default.1(new Ref.ObjectRef(), this, o0, null, null, null);
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.n
    public void ComposeView(o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(0xFB9CC7EC);
        if((((v & 6) == 0 ? (((s)o1).changedInstance(this) ? 4 : 2) | v : v) & 3) != 2 || !((s)o1).getSkipping()) {
            Object object0 = ((s)o1).rememberedValue();
            n n0 = o.Companion;
            if(object0 == n0.getEmpty()) {
                object0 = e.f(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, ((s)o1)), ((s)o1));
            }
            V v1 = ((I)object0).getCoroutineScope();
            LazyListState lazyListState0 = LazyListStateKt.rememberLazyListState(0, 0, ((s)o1), 0, 3);
            a2 a20 = L.collectAsStateWithLifecycle(((OcafeProfileJoinedTablesViewModel)this.v.getValue(this, OcafeProfileJoinedTablesFragment.w[0])), null, null, ((s)o1), 0, 3);
            U u0 = ((OcafeProfileViewModel)this.u.getValue()).getViewPagerEvent();
            boolean z = ((s)o1).changedInstance(v1);
            boolean z1 = ((s)o1).changed(lazyListState0);
            Object object1 = ((s)o1).rememberedValue();
            if((z | z1) != 0 || object1 == n0.getEmpty()) {
                object1 = new p(lazyListState0, null) {
                    final LazyListState $listState;
                    final V $scope;
                    int label;

                    {
                        this.$scope = v0;
                        this.$listState = lazyListState0;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final d create(Object object0, d d0) {
                        return new net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.joined.OcafeProfileJoinedTablesFragment.ComposeView.1.1(this.$scope, this.$listState, d0);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((ViewPagerEvent)object0), ((d)object1));
                    }

                    public final Object invoke(ViewPagerEvent viewPagerEvent0, d d0) {
                        return ((net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.joined.OcafeProfileJoinedTablesFragment.ComposeView.1.1)this.create(viewPagerEvent0, d0)).invokeSuspend(kotlin.L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        if(this.label != 0) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        }
                        r.throwOnFailure(object0);
                        net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.joined.OcafeProfileJoinedTablesFragment.ComposeView.1.1.1 ocafeProfileJoinedTablesFragment$ComposeView$1$1$10 = new p(null) {
                            final LazyListState $listState;
                            int label;

                            {
                                this.$listState = lazyListState0;
                                super(2, d0);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final d create(Object object0, d d0) {
                                return new net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.joined.OcafeProfileJoinedTablesFragment.ComposeView.1.1.1(this.$listState, d0);
                            }

                            @Override  // U7.p
                            public Object invoke(Object object0, Object object1) {
                                return this.invoke(((V)object0), ((d)object1));
                            }

                            public final Object invoke(V v0, d d0) {
                                return ((net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.joined.OcafeProfileJoinedTablesFragment.ComposeView.1.1.1)this.create(v0, d0)).invokeSuspend(kotlin.L.INSTANCE);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object object0) {
                                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                                switch(this.label) {
                                    case 0: {
                                        r.throwOnFailure(object0);
                                        this.label = 1;
                                        return LazyListState.scrollToItem$default(this.$listState, 0, 0, this, 2, null) == object1 ? object1 : kotlin.L.INSTANCE;
                                    }
                                    case 1: {
                                        r.throwOnFailure(object0);
                                        return kotlin.L.INSTANCE;
                                    }
                                    default: {
                                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                    }
                                }
                            }
                        };
                        kotlinx.coroutines.l.launch$default(this.$scope, null, null, ocafeProfileJoinedTablesFragment$ComposeView$1$1$10, 3, null);
                        return kotlin.L.INSTANCE;
                    }
                };
                ((s)o1).updateRememberedValue(object1);
            }
            FlowKt.collectAsEventWithLifecycle(u0, null, null, ((p)object1), ((s)o1), 0, 3);
            Object object2 = a20.getValue();
            boolean z2 = ((s)o1).changedInstance(this);
            Object object3 = ((s)o1).rememberedValue();
            if(z2 || object3 == n0.getEmpty()) {
                object3 = new U7.a() {
                    {
                        super(0, object0, OcafeProfileJoinedTablesFragment.class, "onRefresh", "onRefresh()V", 0);
                    }

                    @Override  // U7.a
                    public Object invoke() {
                        this.invoke();
                        return kotlin.L.INSTANCE;
                    }

                    public final void invoke() {
                        OcafeProfileJoinedTablesFragment.access$onRefresh(((OcafeProfileJoinedTablesFragment)this.receiver));
                    }
                };
                ((s)o1).updateRememberedValue(object3);
            }
            boolean z3 = ((s)o1).changedInstance(this);
            Object object4 = ((s)o1).rememberedValue();
            if(z3 || object4 == n0.getEmpty()) {
                object4 = new U7.l() {
                    {
                        super(1, object0, OcafeProfileJoinedTablesFragment.class, "onClickTable", "onClickTable(Lnet/daum/android/cafe/v5/presentation/screen/ocafe/profile/info/joined/OcafeProfileJoinedTable;)V", 0);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke(((net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.joined.c)object0));
                        return kotlin.L.INSTANCE;
                    }

                    public final void invoke(net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.joined.c c0) {
                        A.checkNotNullParameter(c0, "p0");
                        OcafeProfileJoinedTablesFragment.access$onClickTable(((OcafeProfileJoinedTablesFragment)this.receiver), c0);
                    }
                };
                ((s)o1).updateRememberedValue(object4);
            }
            b.OcafeProfileJoinedTablesScreen(((f)object2), lazyListState0, ((U7.a)object3), ((U7.l)object4), ((s)o1), 0);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new Ad.b(this, v, 27));
        }
    }

    public static final OcafeProfileJoinedTablesViewModel access$getViewModel(OcafeProfileJoinedTablesFragment ocafeProfileJoinedTablesFragment0) {
        ocafeProfileJoinedTablesFragment0.getClass();
        return (OcafeProfileJoinedTablesViewModel)ocafeProfileJoinedTablesFragment0.v.getValue(ocafeProfileJoinedTablesFragment0, OcafeProfileJoinedTablesFragment.w[0]);
    }

    public static final void access$onClickTable(OcafeProfileJoinedTablesFragment ocafeProfileJoinedTablesFragment0, net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.joined.c c0) {
        ocafeProfileJoinedTablesFragment0.getClass();
        Context context0 = ocafeProfileJoinedTablesFragment0.requireContext();
        A.checkNotNullExpressionValue(context0, "requireContext(...)");
        ocafeProfileJoinedTablesFragment0.startActivity(OtableActivity.Companion.newIntentForHome(context0, c0.getTableId()));
    }

    public static final void access$onRefresh(OcafeProfileJoinedTablesFragment ocafeProfileJoinedTablesFragment0) {
        ocafeProfileJoinedTablesFragment0.getClass();
        ((OcafeProfileJoinedTablesViewModel)ocafeProfileJoinedTablesFragment0.v.getValue(ocafeProfileJoinedTablesFragment0, OcafeProfileJoinedTablesFragment.w[0])).fetchJoinedTables(((OcafeProfileLookupModel)((i)((OcafeProfileViewModel)ocafeProfileJoinedTablesFragment0.u.getValue()).getProfileLookup()).getValue()));
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onViewCreated(View view0, Bundle bundle0) {
        A.checkNotNullParameter(view0, "view");
        super.onViewCreated(view0, bundle0);
        FlowKt.launchWithLifecycle$default(((OcafeProfileViewModel)this.u.getValue()).getProfileLookup(), this, null, new OcafeProfileJoinedTablesFragment.observeViewModel.1(this, null), 2, null);
    }
}

