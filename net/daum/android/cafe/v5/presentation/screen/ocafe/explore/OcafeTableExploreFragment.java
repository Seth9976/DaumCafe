package net.daum.android.cafe.v5.presentation.screen.ocafe.explore;

import Ib.B0;
import U7.a;
import android.os.Bundle;
import android.view.View;
import androidx.activity.result.f;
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
import j.p;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlin.r;
import kotlin.reflect.z;
import kotlinx.coroutines.V;
import net.daum.android.cafe.activity.CafeBaseFragment;
import net.daum.android.cafe.extension.FlowKt;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.Section;
import net.daum.android.cafe.external.tiara.TiaraSectionKt;
import net.daum.android.cafe.external.tiara.n;
import net.daum.android.cafe.favorite.FavoriteState;
import net.daum.android.cafe.v5.data.repository.OcafeUserStatusController;
import net.daum.android.cafe.v5.data.repository.T;
import net.daum.android.cafe.v5.presentation.base.L;
import net.daum.android.cafe.v5.presentation.base.O;
import net.daum.android.cafe.v5.presentation.model.OtableExploreNewPostItem;
import net.daum.android.cafe.v5.presentation.screen.composable.util.g;
import net.daum.android.cafe.v5.presentation.screen.composable.util.l;
import net.daum.android.cafe.v5.presentation.screen.composable.util.m;
import net.daum.android.cafe.v5.presentation.screen.ocafe.y;
import net.daum.android.cafe.v5.presentation.screen.otable.OcafeFavoriteViewModel;
import net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationBarTemplate;

@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00A2\u0006\u0004\b\u0002\u0010\u0003J\r\u0010)\u001A\u00020*H\u0017\u00A2\u0006\u0002\u0010+J\u001A\u0010,\u001A\u00020*2\u0006\u0010-\u001A\u00020.2\b\u0010/\u001A\u0004\u0018\u000100H\u0016J\b\u00101\u001A\u00020*H\u0002J\b\u00102\u001A\u00020*H\u0002J\b\u00103\u001A\u000204H\u0002J\b\u00105\u001A\u00020*H\u0002J\u0010\u00106\u001A\u00020*2\u0006\u00107\u001A\u000208H\u0002J\u0010\u00109\u001A\u00020*2\u0006\u0010:\u001A\u00020;H\u0002J\u0018\u0010<\u001A\u00020*2\u0006\u00107\u001A\u0002082\u0006\u0010=\u001A\u00020>H\u0002J\u0018\u0010?\u001A\u00020*2\u0006\u00107\u001A\u0002082\u0006\u0010=\u001A\u00020>H\u0002R\u001B\u0010\u0004\u001A\u00020\u00058BX\u0082\u0084\u0002\u00A2\u0006\f\n\u0004\b\b\u0010\t\u001A\u0004\b\u0006\u0010\u0007R\u001B\u0010\n\u001A\u00020\u000B8BX\u0082\u0084\u0002\u00A2\u0006\f\n\u0004\b\u000E\u0010\t\u001A\u0004\b\f\u0010\rR\u0014\u0010\u000F\u001A\u00020\u0010X\u0094\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0011\u0010\u0012R\u001E\u0010\u0013\u001A\u00020\u00148\u0006@\u0006X\u0087.\u00A2\u0006\u000E\n\u0000\u001A\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001E\u0010\u0019\u001A\u00020\u001A8\u0006@\u0006X\u0087.\u00A2\u0006\u000E\n\u0000\u001A\u0004\b\u001B\u0010\u001C\"\u0004\b\u001D\u0010\u001ER\u001E\u0010\u001F\u001A\u00020 8\u0006@\u0006X\u0087.\u00A2\u0006\u000E\n\u0000\u001A\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u001C\u0010%\u001A\u0010\u0012\f\u0012\n (*\u0004\u0018\u00010\'0\'0&X\u0082\u0004\u00A2\u0006\u0002\n\u0000\u00A8\u0006@\u00B2\u0006\n\u0010A\u001A\u00020BX\u008A\u0084\u0002"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/screen/ocafe/explore/OcafeTableExploreFragment;", "Lnet/daum/android/cafe/v5/presentation/base/CafeNewBaseComposeFragment;", "<init>", "()V", "viewModel", "Lnet/daum/android/cafe/v5/presentation/screen/ocafe/explore/OcafeTableExploreViewModel;", "getViewModel", "()Lnet/daum/android/cafe/v5/presentation/screen/ocafe/explore/OcafeTableExploreViewModel;", "viewModel$delegate", "Lkotlin/properties/ReadOnlyProperty;", "ocafeFavoriteViewModel", "Lnet/daum/android/cafe/v5/presentation/screen/otable/OcafeFavoriteViewModel;", "getOcafeFavoriteViewModel", "()Lnet/daum/android/cafe/v5/presentation/screen/otable/OcafeFavoriteViewModel;", "ocafeFavoriteViewModel$delegate", "tiaraSection", "Lnet/daum/android/cafe/external/tiara/TiaraSection;", "getTiaraSection", "()Lnet/daum/android/cafe/external/tiara/TiaraSection;", "navigator", "Lnet/daum/android/cafe/v5/presentation/screen/composable/util/CafeNavigator;", "getNavigator", "()Lnet/daum/android/cafe/v5/presentation/screen/composable/util/CafeNavigator;", "setNavigator", "(Lnet/daum/android/cafe/v5/presentation/screen/composable/util/CafeNavigator;)V", "userStatusEventCollector", "Lnet/daum/android/cafe/v5/presentation/screen/ocafe/OcafeUserStatusEventCollector;", "getUserStatusEventCollector", "()Lnet/daum/android/cafe/v5/presentation/screen/ocafe/OcafeUserStatusEventCollector;", "setUserStatusEventCollector", "(Lnet/daum/android/cafe/v5/presentation/screen/ocafe/OcafeUserStatusEventCollector;)V", "ocafeUserStatusController", "Lnet/daum/android/cafe/v5/data/repository/OcafeUserStatusController;", "getOcafeUserStatusController", "()Lnet/daum/android/cafe/v5/data/repository/OcafeUserStatusController;", "setOcafeUserStatusController", "(Lnet/daum/android/cafe/v5/data/repository/OcafeUserStatusController;)V", "otableActivityResultLauncher", "Landroidx/activity/result/ActivityResultLauncher;", "Landroid/content/Intent;", "kotlin.jvm.PlatformType", "ComposeView", "", "(Landroidx/compose/runtime/Composer;I)V", "onViewCreated", "view", "Landroid/view/View;", "savedInstanceState", "Landroid/os/Bundle;", "initView", "initObserve", "collectCheckCreateTableFeature", "Lkotlinx/coroutines/Job;", "scrollTop", "onClickTable", "tableId", "", "onClickPost", "post", "Lnet/daum/android/cafe/v5/presentation/model/OtableExploreNewPostItem;", "onClickFavorite", "favoriteState", "Lnet/daum/android/cafe/favorite/FavoriteState;", "onClickSubscribe", "app_prodRelease", "uiState", "Lnet/daum/android/cafe/v5/presentation/screen/ocafe/explore/TableExploreUiState;"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OcafeTableExploreFragment extends d {
    public static final int $stable;
    public l navigator;
    public OcafeUserStatusController ocafeUserStatusController;
    public final OcafeTableExploreFragment.special..inlined.cafeViewModels.default.1 u;
    public y userStatusEventCollector;
    public final OcafeTableExploreFragment.special..inlined.cafeActivityViewModels.default.1 v;
    public final n w;
    public final f x;
    public static final z[] y;

    static {
        OcafeTableExploreFragment.y = new z[]{com.google.common.base.z.t(OcafeTableExploreFragment.class, "viewModel", "getViewModel()Lnet/daum/android/cafe/v5/presentation/screen/ocafe/explore/OcafeTableExploreViewModel;", 0), com.google.common.base.z.t(OcafeTableExploreFragment.class, "ocafeFavoriteViewModel", "getOcafeFavoriteViewModel()Lnet/daum/android/cafe/v5/presentation/screen/otable/OcafeFavoriteViewModel;", 0)};
        OcafeTableExploreFragment.$stable = 8;
    }

    public OcafeTableExploreFragment() {
        super();
        O o0 = new O(this);
        this.u = new OcafeTableExploreFragment.special..inlined.cafeViewModels.default.1(new Ref.ObjectRef(), this, o0, null, null, null);
        this.v = new OcafeTableExploreFragment.special..inlined.cafeActivityViewModels.default.1(new Ref.ObjectRef(), this, null, null);
        this.w = new n(Section.top, Page.table_explore, null, true, false, 20, null);
        f f0 = this.registerForActivityResult(new p(), new j(this));
        A.checkNotNullExpressionValue(f0, "registerForActivityResult(...)");
        this.x = f0;
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.n
    public void ComposeView(o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(0x5FCFB6BB);
        if((((v & 6) == 0 ? (((s)o1).changedInstance(this) ? 4 : 2) | v : v) & 3) != 2 || !((s)o1).getSkipping()) {
            a2 a20 = L.collectAsStateWithLifecycle(this.q(), null, null, o1, 0, 3);
            kotlin.L l0 = kotlin.L.INSTANCE;
            boolean z = ((s)o1).changedInstance(this);
            Object object0 = ((s)o1).rememberedValue();
            if(z || object0 == o.Companion.getEmpty()) {
                object0 = new U7.p(null) {
                    int label;

                    {
                        OcafeTableExploreFragment.this = ocafeTableExploreFragment0;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                        return new net.daum.android.cafe.v5.presentation.screen.ocafe.explore.OcafeTableExploreFragment.ComposeView.1.1(OcafeTableExploreFragment.this, d0);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
                    }

                    public final Object invoke(V v0, kotlin.coroutines.d d0) {
                        return ((net.daum.android.cafe.v5.presentation.screen.ocafe.explore.OcafeTableExploreFragment.ComposeView.1.1)this.create(v0, d0)).invokeSuspend(kotlin.L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        if(this.label != 0) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        }
                        r.throwOnFailure(object0);
                        OcafeTableExploreFragment.this.q().fetchTableCategories();
                        return kotlin.L.INSTANCE;
                    }
                };
                ((s)o1).updateRememberedValue(object0);
            }
            EffectsKt.LaunchedEffect(l0, ((U7.p)object0), ((s)o1), 6);
            CompositionLocalKt.CompositionLocalProvider(m.getLocalNavigator().provides(this.getNavigator()), b.rememberComposableLambda(0xA5B3F9FB, true, new i(this, a20, 0), ((s)o1), 54), ((s)o1), a1.$stable | 0x30);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new Ad.b(this, v, 18));
        }

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
        final class net.daum.android.cafe.v5.presentation.screen.ocafe.explore.OcafeTableExploreFragment.ComposeView.2.1.1 extends FunctionReferenceImpl implements a {
            public net.daum.android.cafe.v5.presentation.screen.ocafe.explore.OcafeTableExploreFragment.ComposeView.2.1.1(Object object0) {
                super(0, object0, OcafeTableExploreViewModel.class, "fetchTableCategories", "fetchTableCategories()V", 0);
            }

            @Override  // U7.a
            public Object invoke() {
                this.invoke();
                return kotlin.L.INSTANCE;
            }

            public final void invoke() {
                ((OcafeTableExploreViewModel)this.receiver).fetchTableCategories();
            }
        }


        @Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
        final class net.daum.android.cafe.v5.presentation.screen.ocafe.explore.OcafeTableExploreFragment.ComposeView.2.2.1 extends FunctionReferenceImpl implements a {
            public net.daum.android.cafe.v5.presentation.screen.ocafe.explore.OcafeTableExploreFragment.ComposeView.2.2.1(Object object0) {
                super(0, object0, OcafeTableExploreFragment.class, "scrollTop", "scrollTop()V", 0);
            }

            @Override  // U7.a
            public Object invoke() {
                this.invoke();
                return kotlin.L.INSTANCE;
            }

            public final void invoke() {
                OcafeTableExploreFragment.access$scrollTop(((OcafeTableExploreFragment)this.receiver));
            }
        }


        @Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
        final class net.daum.android.cafe.v5.presentation.screen.ocafe.explore.OcafeTableExploreFragment.ComposeView.2.3.1.1 extends FunctionReferenceImpl implements U7.l {
            public net.daum.android.cafe.v5.presentation.screen.ocafe.explore.OcafeTableExploreFragment.ComposeView.2.3.1.1(Object object0) {
                super(1, object0, OcafeTableExploreFragment.class, "onClickTable", "onClickTable(J)V", 0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((Number)object0).longValue());
                return kotlin.L.INSTANCE;
            }

            public final void invoke(long v) {
                OcafeTableExploreFragment.access$onClickTable(((OcafeTableExploreFragment)this.receiver), v);
            }
        }


        @Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
        final class net.daum.android.cafe.v5.presentation.screen.ocafe.explore.OcafeTableExploreFragment.ComposeView.2.3.2.1 extends FunctionReferenceImpl implements U7.l {
            public net.daum.android.cafe.v5.presentation.screen.ocafe.explore.OcafeTableExploreFragment.ComposeView.2.3.2.1(Object object0) {
                super(1, object0, OcafeTableExploreFragment.class, "onClickPost", "onClickPost(Lnet/daum/android/cafe/v5/presentation/model/OtableExploreNewPostItem;)V", 0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((OtableExploreNewPostItem)object0));
                return kotlin.L.INSTANCE;
            }

            public final void invoke(OtableExploreNewPostItem otableExploreNewPostItem0) {
                A.checkNotNullParameter(otableExploreNewPostItem0, "p0");
                OcafeTableExploreFragment.access$onClickPost(((OcafeTableExploreFragment)this.receiver), otableExploreNewPostItem0);
            }
        }


        @Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
        final class net.daum.android.cafe.v5.presentation.screen.ocafe.explore.OcafeTableExploreFragment.ComposeView.2.3.3.1 extends FunctionReferenceImpl implements U7.p {
            public net.daum.android.cafe.v5.presentation.screen.ocafe.explore.OcafeTableExploreFragment.ComposeView.2.3.3.1(Object object0) {
                super(2, object0, OcafeTableExploreFragment.class, "onClickFavorite", "onClickFavorite(JLnet/daum/android/cafe/favorite/FavoriteState;)V", 0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                this.invoke(((Number)object0).longValue(), ((FavoriteState)object1));
                return kotlin.L.INSTANCE;
            }

            public final void invoke(long v, FavoriteState favoriteState0) {
                A.checkNotNullParameter(favoriteState0, "p1");
                OcafeTableExploreFragment.access$onClickFavorite(((OcafeTableExploreFragment)this.receiver), v, favoriteState0);
            }
        }


        @Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
        final class net.daum.android.cafe.v5.presentation.screen.ocafe.explore.OcafeTableExploreFragment.ComposeView.2.3.4.1 extends FunctionReferenceImpl implements U7.p {
            public net.daum.android.cafe.v5.presentation.screen.ocafe.explore.OcafeTableExploreFragment.ComposeView.2.3.4.1(Object object0) {
                super(2, object0, OcafeTableExploreFragment.class, "onClickSubscribe", "onClickSubscribe(JLnet/daum/android/cafe/favorite/FavoriteState;)V", 0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                this.invoke(((Number)object0).longValue(), ((FavoriteState)object1));
                return kotlin.L.INSTANCE;
            }

            public final void invoke(long v, FavoriteState favoriteState0) {
                A.checkNotNullParameter(favoriteState0, "p1");
                OcafeTableExploreFragment.access$onClickSubscribe(((OcafeTableExploreFragment)this.receiver), v, favoriteState0);
            }
        }


        @Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
        final class net.daum.android.cafe.v5.presentation.screen.ocafe.explore.OcafeTableExploreFragment.ComposeView.2.3.5.1 extends FunctionReferenceImpl implements U7.l {
            public net.daum.android.cafe.v5.presentation.screen.ocafe.explore.OcafeTableExploreFragment.ComposeView.2.3.5.1(Object object0) {
                super(1, object0, OcafeTableExploreViewModel.class, "onScrolled", "onScrolled(Z)V", 0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((Boolean)object0).booleanValue());
                return kotlin.L.INSTANCE;
            }

            public final void invoke(boolean z) {
                ((OcafeTableExploreViewModel)this.receiver).onScrolled(z);
            }
        }


        @Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
        final class net.daum.android.cafe.v5.presentation.screen.ocafe.explore.OcafeTableExploreFragment.ComposeView.2.3.6.1 extends FunctionReferenceImpl implements a {
            public net.daum.android.cafe.v5.presentation.screen.ocafe.explore.OcafeTableExploreFragment.ComposeView.2.3.6.1(Object object0) {
                super(0, object0, OcafeTableExploreViewModel.class, "favoriteStateChangeApplied", "favoriteStateChangeApplied()V", 0);
            }

            @Override  // U7.a
            public Object invoke() {
                this.invoke();
                return kotlin.L.INSTANCE;
            }

            public final void invoke() {
                ((OcafeTableExploreViewModel)this.receiver).favoriteStateChangeApplied();
            }
        }


        @Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
        final class net.daum.android.cafe.v5.presentation.screen.ocafe.explore.OcafeTableExploreFragment.ComposeView.2.4.1.1 extends FunctionReferenceImpl implements U7.l {
            public net.daum.android.cafe.v5.presentation.screen.ocafe.explore.OcafeTableExploreFragment.ComposeView.2.4.1.1(Object object0) {
                super(1, object0, OcafeTableExploreFragment.class, "onClickTable", "onClickTable(J)V", 0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((Number)object0).longValue());
                return kotlin.L.INSTANCE;
            }

            public final void invoke(long v) {
                OcafeTableExploreFragment.access$onClickTable(((OcafeTableExploreFragment)this.receiver), v);
            }
        }


        @Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
        final class net.daum.android.cafe.v5.presentation.screen.ocafe.explore.OcafeTableExploreFragment.ComposeView.2.4.2.1 extends FunctionReferenceImpl implements U7.l {
            public net.daum.android.cafe.v5.presentation.screen.ocafe.explore.OcafeTableExploreFragment.ComposeView.2.4.2.1(Object object0) {
                super(1, object0, OcafeTableExploreFragment.class, "onClickPost", "onClickPost(Lnet/daum/android/cafe/v5/presentation/model/OtableExploreNewPostItem;)V", 0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((OtableExploreNewPostItem)object0));
                return kotlin.L.INSTANCE;
            }

            public final void invoke(OtableExploreNewPostItem otableExploreNewPostItem0) {
                A.checkNotNullParameter(otableExploreNewPostItem0, "p0");
                OcafeTableExploreFragment.access$onClickPost(((OcafeTableExploreFragment)this.receiver), otableExploreNewPostItem0);
            }
        }


        @Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
        final class net.daum.android.cafe.v5.presentation.screen.ocafe.explore.OcafeTableExploreFragment.ComposeView.2.4.3.1 extends FunctionReferenceImpl implements U7.p {
            public net.daum.android.cafe.v5.presentation.screen.ocafe.explore.OcafeTableExploreFragment.ComposeView.2.4.3.1(Object object0) {
                super(2, object0, OcafeTableExploreFragment.class, "onClickFavorite", "onClickFavorite(JLnet/daum/android/cafe/favorite/FavoriteState;)V", 0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                this.invoke(((Number)object0).longValue(), ((FavoriteState)object1));
                return kotlin.L.INSTANCE;
            }

            public final void invoke(long v, FavoriteState favoriteState0) {
                A.checkNotNullParameter(favoriteState0, "p1");
                OcafeTableExploreFragment.access$onClickFavorite(((OcafeTableExploreFragment)this.receiver), v, favoriteState0);
            }
        }


        @Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
        final class net.daum.android.cafe.v5.presentation.screen.ocafe.explore.OcafeTableExploreFragment.ComposeView.2.4.4.1 extends FunctionReferenceImpl implements U7.p {
            public net.daum.android.cafe.v5.presentation.screen.ocafe.explore.OcafeTableExploreFragment.ComposeView.2.4.4.1(Object object0) {
                super(2, object0, OcafeTableExploreFragment.class, "onClickSubscribe", "onClickSubscribe(JLnet/daum/android/cafe/favorite/FavoriteState;)V", 0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                this.invoke(((Number)object0).longValue(), ((FavoriteState)object1));
                return kotlin.L.INSTANCE;
            }

            public final void invoke(long v, FavoriteState favoriteState0) {
                A.checkNotNullParameter(favoriteState0, "p1");
                OcafeTableExploreFragment.access$onClickSubscribe(((OcafeTableExploreFragment)this.receiver), v, favoriteState0);
            }
        }


        @Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
        final class net.daum.android.cafe.v5.presentation.screen.ocafe.explore.OcafeTableExploreFragment.ComposeView.2.4.6.1 extends FunctionReferenceImpl implements U7.l {
            public net.daum.android.cafe.v5.presentation.screen.ocafe.explore.OcafeTableExploreFragment.ComposeView.2.4.6.1(Object object0) {
                super(1, object0, OcafeTableExploreViewModel.class, "onScrolled", "onScrolled(Z)V", 0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((Boolean)object0).booleanValue());
                return kotlin.L.INSTANCE;
            }

            public final void invoke(boolean z) {
                ((OcafeTableExploreViewModel)this.receiver).onScrolled(z);
            }
        }


        @Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
        final class net.daum.android.cafe.v5.presentation.screen.ocafe.explore.OcafeTableExploreFragment.ComposeView.2.4.7.1 extends FunctionReferenceImpl implements a {
            public net.daum.android.cafe.v5.presentation.screen.ocafe.explore.OcafeTableExploreFragment.ComposeView.2.4.7.1(Object object0) {
                super(0, object0, OcafeTableExploreViewModel.class, "favoriteStateChangeApplied", "favoriteStateChangeApplied()V", 0);
            }

            @Override  // U7.a
            public Object invoke() {
                this.invoke();
                return kotlin.L.INSTANCE;
            }

            public final void invoke() {
                ((OcafeTableExploreViewModel)this.receiver).favoriteStateChangeApplied();
            }
        }

    }

    public static final void access$finish(OcafeTableExploreFragment ocafeTableExploreFragment0) {
        ocafeTableExploreFragment0.f();
    }

    public static final f access$getOtableActivityResultLauncher$p(OcafeTableExploreFragment ocafeTableExploreFragment0) {
        return ocafeTableExploreFragment0.x;
    }

    public static final void access$onClickFavorite(OcafeTableExploreFragment ocafeTableExploreFragment0, long v, FavoriteState favoriteState0) {
        T.checkPublicProfile$default(ocafeTableExploreFragment0.getOcafeUserStatusController(), null, new h(favoriteState0, v, ocafeTableExploreFragment0), 1, null);
        CafeBaseFragment.clickCode$default(ocafeTableExploreFragment0, Layer.table_favorite_btn, null, null, null, 14, null);
    }

    public static final void access$onClickPost(OcafeTableExploreFragment ocafeTableExploreFragment0, OtableExploreNewPostItem otableExploreNewPostItem0) {
        ocafeTableExploreFragment0.getNavigator().navigate(new net.daum.android.cafe.v5.presentation.screen.composable.util.i(otableExploreNewPostItem0.getTableId(), otableExploreNewPostItem0.getPostId()));
        TiaraSectionKt.clickCode$default(ocafeTableExploreFragment0.w, Layer.table_post, null, null, null, 14, null);
    }

    public static final void access$onClickSubscribe(OcafeTableExploreFragment ocafeTableExploreFragment0, long v, FavoriteState favoriteState0) {
        T.checkPublicProfile$default(ocafeTableExploreFragment0.getOcafeUserStatusController(), null, new h(ocafeTableExploreFragment0, v, favoriteState0), 1, null);
        CafeBaseFragment.clickCode$default(ocafeTableExploreFragment0, Layer.table_noti_btn, null, null, null, 14, null);
    }

    public static final void access$onClickTable(OcafeTableExploreFragment ocafeTableExploreFragment0, long v) {
        ocafeTableExploreFragment0.getNavigator().navigate(new g(v));
        TiaraSectionKt.clickCode$default(ocafeTableExploreFragment0.w, Layer.table_title_2, null, null, null, 14, null);
    }

    public static final void access$scrollTop(OcafeTableExploreFragment ocafeTableExploreFragment0) {
        ocafeTableExploreFragment0.q().scrollTop();
        TiaraSectionKt.clickCode$default(ocafeTableExploreFragment0.w, Layer.top_btn_2, null, null, null, 14, null);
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
        b00.navigationBar.setTemplate(NavigationBarTemplate.OCAFE_TABLE_EXPLORE);
        k k0 = new k(this);
        b00.navigationBar.setMenuClickListener(k0);
        l l0 = this.getNavigator();
        F f0 = this.getViewLifecycleOwner();
        A.checkNotNullExpressionValue(f0, "getViewLifecycleOwner(...)");
        l.launchWithLifecycle$default(l0, f0, null, new OcafeTableExploreFragment.initObserve.1(this, null), 2, null);
        FlowKt.launchWithLifecycle$default(this.p().getFavoriteStateChangedEvent(), this, null, new OcafeTableExploreFragment.initObserve.2(this, null), 2, null);
        FlowKt.launchWithLifecycle$default(this.q().getCheckCreateTableFeatureFlow().getReadyToCreateTableEvent(), this, null, new OcafeTableExploreFragment.collectCheckCreateTableFeature.1.1(this, null), 2, null);
    }

    public final OcafeFavoriteViewModel p() {
        return (OcafeFavoriteViewModel)this.v.getValue(this, OcafeTableExploreFragment.y[1]);
    }

    public final OcafeTableExploreViewModel q() {
        return (OcafeTableExploreViewModel)this.u.getValue(this, OcafeTableExploreFragment.y[0]);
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

