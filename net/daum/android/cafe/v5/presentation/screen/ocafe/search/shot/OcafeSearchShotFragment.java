package net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot;

import Ib.B0;
import U7.p;
import android.os.Bundle;
import android.view.View;
import androidx.activity.compose.BackHandlerKt;
import androidx.activity.result.f;
import androidx.compose.material3.AppBarKt;
import androidx.compose.material3.TopAppBarDefaults;
import androidx.compose.material3.U2;
import androidx.compose.material3.W2;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.a1;
import androidx.compose.runtime.a2;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.lifecycle.F;
import hd.i;
import hd.j;
import kotlin.Metadata;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlin.r;
import kotlin.reflect.z;
import kotlinx.coroutines.V;
import net.daum.android.cafe.activity.webbrowser.a;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.Section;
import net.daum.android.cafe.external.tiara.n;
import net.daum.android.cafe.v5.data.repository.OcafeUserStatusController;
import net.daum.android.cafe.v5.data.repository.T;
import net.daum.android.cafe.v5.domain.model.OcafeSearchShotResultOrder;
import net.daum.android.cafe.v5.presentation.base.L;
import net.daum.android.cafe.v5.presentation.base.O;
import net.daum.android.cafe.v5.presentation.model.OcafeShotSearchPost;
import net.daum.android.cafe.v5.presentation.screen.composable.util.l;
import net.daum.android.cafe.v5.presentation.screen.composable.util.m;
import net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.result.OcafeSearchShotResultViewModel;
import net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.result.v;
import net.daum.android.cafe.v5.presentation.screen.ocafe.y;
import net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationBarTemplate;

@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010#\u001A\u00020$H\u0017¢\u0006\u0002\u0010%J\u0010\u0010&\u001A\u00020$2\u0006\u0010\'\u001A\u00020(H\u0002J\u001A\u0010)\u001A\u00020$2\u0006\u0010*\u001A\u00020+2\b\u0010,\u001A\u0004\u0018\u00010-H\u0016J\b\u0010.\u001A\u00020$H\u0002R\u001B\u0010\u0004\u001A\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001A\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001A\b\u0012\u0004\u0012\u00020\f0\u000BX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001A\u00020\u000EX\u0094\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u000F\u0010\u0010R\u001E\u0010\u0011\u001A\u00020\u00128\u0006@\u0006X\u0087.¢\u0006\u000E\n\u0000\u001A\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001E\u0010\u0017\u001A\u00020\u00188\u0006@\u0006X\u0087.¢\u0006\u000E\n\u0000\u001A\u0004\b\u0019\u0010\u001A\"\u0004\b\u001B\u0010\u001CR\u001E\u0010\u001D\u001A\u00020\u001E8\u0006@\u0006X\u0087.¢\u0006\u000E\n\u0000\u001A\u0004\b\u001F\u0010 \"\u0004\b!\u0010\"¨\u0006/²\u0006\n\u00100\u001A\u000201X\u008A\u0084\u0002"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/screen/ocafe/search/shot/OcafeSearchShotFragment;", "Lnet/daum/android/cafe/v5/presentation/base/CafeNewBaseComposeFragment;", "<init>", "()V", "viewModel", "Lnet/daum/android/cafe/v5/presentation/screen/ocafe/search/shot/result/OcafeSearchShotResultViewModel;", "getViewModel", "()Lnet/daum/android/cafe/v5/presentation/screen/ocafe/search/shot/result/OcafeSearchShotResultViewModel;", "viewModel$delegate", "Lkotlin/properties/ReadOnlyProperty;", "realNameCheckResultLauncher", "Landroidx/activity/result/ActivityResultLauncher;", "Landroid/content/Intent;", "tiaraSection", "Lnet/daum/android/cafe/external/tiara/TiaraSection;", "getTiaraSection", "()Lnet/daum/android/cafe/external/tiara/TiaraSection;", "navigator", "Lnet/daum/android/cafe/v5/presentation/screen/composable/util/CafeNavigator;", "getNavigator", "()Lnet/daum/android/cafe/v5/presentation/screen/composable/util/CafeNavigator;", "setNavigator", "(Lnet/daum/android/cafe/v5/presentation/screen/composable/util/CafeNavigator;)V", "userStatusEventCollector", "Lnet/daum/android/cafe/v5/presentation/screen/ocafe/OcafeUserStatusEventCollector;", "getUserStatusEventCollector", "()Lnet/daum/android/cafe/v5/presentation/screen/ocafe/OcafeUserStatusEventCollector;", "setUserStatusEventCollector", "(Lnet/daum/android/cafe/v5/presentation/screen/ocafe/OcafeUserStatusEventCollector;)V", "ocafeUserStatusController", "Lnet/daum/android/cafe/v5/data/repository/OcafeUserStatusController;", "getOcafeUserStatusController", "()Lnet/daum/android/cafe/v5/data/repository/OcafeUserStatusController;", "setOcafeUserStatusController", "(Lnet/daum/android/cafe/v5/data/repository/OcafeUserStatusController;)V", "ComposeView", "", "(Landroidx/compose/runtime/Composer;I)V", "toggleRecommendPost", "post", "Lnet/daum/android/cafe/v5/presentation/model/OcafeShotSearchPost;", "onViewCreated", "view", "Landroid/view/View;", "savedInstanceState", "Landroid/os/Bundle;", "initView", "app_prodRelease", "uiState", "Lnet/daum/android/cafe/v5/presentation/screen/ocafe/search/shot/result/SearchShotResultUiState;"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OcafeSearchShotFragment extends c {
    public static final int $stable;
    public l navigator;
    public OcafeUserStatusController ocafeUserStatusController;
    public final OcafeSearchShotFragment.special..inlined.cafeViewModels.default.1 u;
    public y userStatusEventCollector;
    public final f v;
    public final n w;
    public static final z[] x;

    static {
        OcafeSearchShotFragment.x = new z[]{com.google.common.base.z.t(OcafeSearchShotFragment.class, "viewModel", "getViewModel()Lnet/daum/android/cafe/v5/presentation/screen/ocafe/search/shot/result/OcafeSearchShotResultViewModel;", 0)};
        OcafeSearchShotFragment.$stable = 8;
    }

    public OcafeSearchShotFragment() {
        super();
        O o0 = new O(this);
        this.u = new OcafeSearchShotFragment.special..inlined.cafeViewModels.default.1(new Ref.ObjectRef(), this, o0, null, null, null);
        net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.f f0 = new net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.f(this, 2);
        this.v = a.createResultLauncher$default(a.INSTANCE, this, f0, null, 4, null);
        this.w = new n(Section.table, Page.shot_search, Page.table_shot_search, true, false, 16, null);
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.n
    public void ComposeView(o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(0x8BCE1C6E);
        if((((v & 6) == 0 ? (((s)o1).changedInstance(this) ? 4 : 2) | v : v) & 3) != 2 || !((s)o1).getSkipping()) {
            a2 a20 = L.collectAsStateWithLifecycle(this.p(), null, null, o1, 0, 3);
            i i0 = j.rememberSearchShotQueryState(((v)a20.getValue()).getSearchQuery(), o1, 0);
            W2 w20 = AppBarKt.rememberTopAppBarState(0.0f, 0.0f, 0.0f, o1, 0, 7);
            TopAppBarDefaults topAppBarDefaults0 = TopAppBarDefaults.INSTANCE;
            s s0 = (s)o1;
            boolean z = s0.changed(i0);
            Object object0 = s0.rememberedValue();
            if(z || object0 == o.Companion.getEmpty()) {
                object0 = new net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.f(i0, 0);
                s0.updateRememberedValue(object0);
            }
            U2 u20 = topAppBarDefaults0.exitUntilCollapsedScrollBehavior(w20, ((U7.a)object0), null, null, s0, TopAppBarDefaults.$stable << 12, 12);
            kotlin.L l0 = kotlin.L.INSTANCE;
            boolean z1 = s0.changedInstance(this);
            boolean z2 = s0.changed(i0);
            Object object1 = s0.rememberedValue();
            if((z1 | z2) != 0 || object1 == o.Companion.getEmpty()) {
                object1 = new p(i0, null) {
                    final i $state;
                    int label;

                    {
                        OcafeSearchShotFragment.this = ocafeSearchShotFragment0;
                        this.$state = i0;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final d create(Object object0, d d0) {
                        return new net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.OcafeSearchShotFragment.ComposeView.1.1(OcafeSearchShotFragment.this, this.$state, d0);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((V)object0), ((d)object1));
                    }

                    public final Object invoke(V v0, d d0) {
                        return ((net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.OcafeSearchShotFragment.ComposeView.1.1)this.create(v0, d0)).invokeSuspend(kotlin.L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        if(this.label != 0) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        }
                        r.throwOnFailure(object0);
                        OcafeSearchShotFragment.this.p().shotSearch(this.$state.getQuery().getText());
                        return kotlin.L.INSTANCE;
                    }
                };
                s0.updateRememberedValue(object1);
            }
            EffectsKt.LaunchedEffect(l0, ((p)object1), s0, 6);
            boolean z3 = i0.getHasFocus();
            boolean z4 = s0.changed(a20);
            boolean z5 = s0.changed(i0);
            boolean z6 = s0.changedInstance(this);
            Object object2 = s0.rememberedValue();
            if((z4 | z5 | z6) != 0 || object2 == o.Companion.getEmpty()) {
                object2 = new net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.i(i0, this, a20);
                s0.updateRememberedValue(object2);
            }
            BackHandlerKt.BackHandler(z3, ((U7.a)object2), s0, 0, 0);
            v v1 = (v)a20.getValue();
            boolean z7 = s0.changed(a20);
            boolean z8 = s0.changed(w20);
            Object object3 = s0.rememberedValue();
            if((z7 | z8) != 0 || object3 == o.Companion.getEmpty()) {
                object3 = new p(a20, null) {
                    final W2 $topBarState;
                    final a2 $uiState$delegate;
                    int label;

                    {
                        this.$topBarState = w20;
                        this.$uiState$delegate = a20;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final d create(Object object0, d d0) {
                        return new net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.OcafeSearchShotFragment.ComposeView.3.1(this.$topBarState, this.$uiState$delegate, d0);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((V)object0), ((d)object1));
                    }

                    public final Object invoke(V v0, d d0) {
                        return ((net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.OcafeSearchShotFragment.ComposeView.3.1)this.create(v0, d0)).invokeSuspend(kotlin.L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        if(this.label != 0) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        }
                        r.throwOnFailure(object0);
                        if(OcafeSearchShotFragment.access$ComposeView$lambda$1(this.$uiState$delegate).getSearchPage() == 1 || OcafeSearchShotFragment.access$ComposeView$lambda$1(this.$uiState$delegate).getSearchedCount() == 0) {
                            this.$topBarState.setHeightOffset(0.0f);
                        }
                        return kotlin.L.INSTANCE;
                    }
                };
                s0.updateRememberedValue(object3);
            }
            EffectsKt.LaunchedEffect(v1, ((p)object3), s0, 0);
            CompositionLocalKt.CompositionLocalProvider(m.getLocalNavigator().provides(this.getNavigator()), b.rememberComposableLambda(0xD1B25FAE, true, new net.daum.android.cafe.v5.presentation.screen.composable.common.v(6, u20, i0, this, a20), s0, 54), s0, a1.$stable | 0x30);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new Ad.b(this, v, 28));
        }

        @O7.d(c = "net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.OcafeSearchShotFragment$ComposeView$4$1$1$1", f = "OcafeSearchShotFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
        final class net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.OcafeSearchShotFragment.ComposeView.4.1.1.1 extends SuspendLambda implements p {
            final i $state;
            int label;

            public net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.OcafeSearchShotFragment.ComposeView.4.1.1.1(i i0, d d0) {
                this.$state = i0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.OcafeSearchShotFragment.ComposeView.4.1.1.1(this.$state, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.OcafeSearchShotFragment.ComposeView.4.1.1.1)this.create(v0, d0)).invokeSuspend(kotlin.L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                if(this.$state.getQuery().getText().length() == 0) {
                    this.$state.requestFocus();
                }
                return kotlin.L.INSTANCE;
            }
        }


        @Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
        final class net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.OcafeSearchShotFragment.ComposeView.4.2.1.2.1 extends FunctionReferenceImpl implements U7.a {
            public net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.OcafeSearchShotFragment.ComposeView.4.2.1.2.1(Object object0) {
                super(0, object0, OcafeSearchShotResultViewModel.class, "loadMore", "loadMore()V", 0);
            }

            @Override  // U7.a
            public Object invoke() {
                this.invoke();
                return kotlin.L.INSTANCE;
            }

            public final void invoke() {
                ((OcafeSearchShotResultViewModel)this.receiver).loadMore();
            }
        }


        @Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
        final class net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.OcafeSearchShotFragment.ComposeView.4.2.1.3.1 extends FunctionReferenceImpl implements U7.a {
            public net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.OcafeSearchShotFragment.ComposeView.4.2.1.3.1(Object object0) {
                super(0, object0, OcafeSearchShotResultViewModel.class, "retry", "retry()V", 0);
            }

            @Override  // U7.a
            public Object invoke() {
                this.invoke();
                return kotlin.L.INSTANCE;
            }

            public final void invoke() {
                ((OcafeSearchShotResultViewModel)this.receiver).retry();
            }
        }


        @Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
        final class net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.OcafeSearchShotFragment.ComposeView.4.2.1.4.1 extends FunctionReferenceImpl implements U7.a {
            public net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.OcafeSearchShotFragment.ComposeView.4.2.1.4.1(Object object0) {
                super(0, object0, OcafeSearchShotResultViewModel.class, "refresh", "refresh()V", 0);
            }

            @Override  // U7.a
            public Object invoke() {
                this.invoke();
                return kotlin.L.INSTANCE;
            }

            public final void invoke() {
                ((OcafeSearchShotResultViewModel)this.receiver).refresh();
            }
        }


        @Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
        final class net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.OcafeSearchShotFragment.ComposeView.4.2.1.5.1 extends FunctionReferenceImpl implements U7.l {
            public net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.OcafeSearchShotFragment.ComposeView.4.2.1.5.1(Object object0) {
                super(1, object0, OcafeSearchShotFragment.class, "toggleRecommendPost", "toggleRecommendPost(Lnet/daum/android/cafe/v5/presentation/model/OcafeShotSearchPost;)V", 0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((OcafeShotSearchPost)object0));
                return kotlin.L.INSTANCE;
            }

            public final void invoke(OcafeShotSearchPost ocafeShotSearchPost0) {
                A.checkNotNullParameter(ocafeShotSearchPost0, "p0");
                OcafeSearchShotFragment.access$toggleRecommendPost(((OcafeSearchShotFragment)this.receiver), ocafeShotSearchPost0);
            }
        }


        @Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
        final class net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.OcafeSearchShotFragment.ComposeView.4.2.1.7.1 extends FunctionReferenceImpl implements U7.l {
            public net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.OcafeSearchShotFragment.ComposeView.4.2.1.7.1(Object object0) {
                super(1, object0, OcafeSearchShotResultViewModel.class, "setSortOrder", "setSortOrder(Lnet/daum/android/cafe/v5/domain/model/OcafeSearchShotResultOrder;)V", 0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((OcafeSearchShotResultOrder)object0));
                return kotlin.L.INSTANCE;
            }

            public final void invoke(OcafeSearchShotResultOrder ocafeSearchShotResultOrder0) {
                A.checkNotNullParameter(ocafeSearchShotResultOrder0, "p0");
                ((OcafeSearchShotResultViewModel)this.receiver).setSortOrder(ocafeSearchShotResultOrder0);
            }
        }


        @Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
        final class net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.OcafeSearchShotFragment.ComposeView.4.2.1.8.1 extends FunctionReferenceImpl implements U7.a {
            public net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.OcafeSearchShotFragment.ComposeView.4.2.1.8.1(Object object0) {
                super(0, object0, OcafeSearchShotResultViewModel.class, "requestLogin", "requestLogin()V", 0);
            }

            @Override  // U7.a
            public Object invoke() {
                this.invoke();
                return kotlin.L.INSTANCE;
            }

            public final void invoke() {
                ((OcafeSearchShotResultViewModel)this.receiver).requestLogin();
            }
        }


        @Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
        final class net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.OcafeSearchShotFragment.ComposeView.4.2.1.9.1 extends FunctionReferenceImpl implements U7.a {
            public net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.OcafeSearchShotFragment.ComposeView.4.2.1.9.1(Object object0) {
                super(0, object0, OcafeSearchShotResultViewModel.class, "requestVerification", "requestVerification()V", 0);
            }

            @Override  // U7.a
            public Object invoke() {
                this.invoke();
                return kotlin.L.INSTANCE;
            }

            public final void invoke() {
                ((OcafeSearchShotResultViewModel)this.receiver).requestVerification();
            }
        }

    }

    public static final v access$ComposeView$lambda$1(a2 a20) {
        return (v)a20.getValue();
    }

    public static final void access$finish(OcafeSearchShotFragment ocafeSearchShotFragment0) {
        ocafeSearchShotFragment0.f();
    }

    public static final f access$getRealNameCheckResultLauncher$p(OcafeSearchShotFragment ocafeSearchShotFragment0) {
        return ocafeSearchShotFragment0.v;
    }

    public static final void access$toggleRecommendPost(OcafeSearchShotFragment ocafeSearchShotFragment0, OcafeShotSearchPost ocafeShotSearchPost0) {
        T.checkPublicProfile$default(ocafeSearchShotFragment0.getOcafeUserStatusController(), null, new net.daum.android.cafe.activity.setting.keyword.j(10, ocafeSearchShotFragment0, ocafeShotSearchPost0), 1, null);
    }

    public final l getNavigator() {
        l l0 = this.navigator;
        if(l0 != null) {
            return l0;
        }
        A.throwUninitializedPropertyAccessException("navigator");
        return null;
    }

    public final OcafeUserStatusController getOcafeUserStatusController() {
        OcafeUserStatusController ocafeUserStatusController0 = this.ocafeUserStatusController;
        if(ocafeUserStatusController0 != null) {
            return ocafeUserStatusController0;
        }
        A.throwUninitializedPropertyAccessException("ocafeUserStatusController");
        return null;
    }

    public final y getUserStatusEventCollector() {
        y y0 = this.userStatusEventCollector;
        if(y0 != null) {
            return y0;
        }
        A.throwUninitializedPropertyAccessException("userStatusEventCollector");
        return null;
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public final n i() {
        return this.w;
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onViewCreated(View view0, Bundle bundle0) {
        A.checkNotNullParameter(view0, "view");
        super.onViewCreated(view0, bundle0);
        B0 b00 = this.n();
        b00.navigationBar.setTemplate(NavigationBarTemplate.OTABLE_SHOT_SEARCH);
        net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.j j0 = new net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.j(this);
        b00.navigationBar.setMenuClickListener(j0);
        l l0 = this.getNavigator();
        F f0 = this.getViewLifecycleOwner();
        A.checkNotNullExpressionValue(f0, "getViewLifecycleOwner(...)");
        l.launchWithLifecycle$default(l0, f0, null, new OcafeSearchShotFragment.initView.2(this, null), 2, null);
        L.launchWithLifecycle$default(this.p(), this, null, new OcafeSearchShotFragment.initView.3(this, null), 2, null);
    }

    public final OcafeSearchShotResultViewModel p() {
        return (OcafeSearchShotResultViewModel)this.u.getValue(this, OcafeSearchShotFragment.x[0]);
    }

    public final void setNavigator(l l0) {
        A.checkNotNullParameter(l0, "<set-?>");
        this.navigator = l0;
    }

    public final void setOcafeUserStatusController(OcafeUserStatusController ocafeUserStatusController0) {
        A.checkNotNullParameter(ocafeUserStatusController0, "<set-?>");
        this.ocafeUserStatusController = ocafeUserStatusController0;
    }

    public final void setUserStatusEventCollector(y y0) {
        A.checkNotNullParameter(y0, "<set-?>");
        this.userStatusEventCollector = y0;
    }
}

