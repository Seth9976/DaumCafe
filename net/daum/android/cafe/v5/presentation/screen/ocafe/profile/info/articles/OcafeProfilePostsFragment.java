package net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.articles;

import Ad.b;
import Qc.e;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.activity.result.f;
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
import androidx.lifecycle.y;
import j.p;
import kotlin.Metadata;
import kotlin.coroutines.EmptyCoroutineContext;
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
import net.daum.android.cafe.v5.presentation.screen.ocafe.profile.d;
import net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.OcafeProfileViewModel;
import net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.articles.composable.g;
import net.daum.android.cafe.v5.presentation.screen.otable.OtableActivity;

@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u001A\u001A\u00020\u001BH\u0017¢\u0006\u0002\u0010\u001CJ\u001A\u0010\u001D\u001A\u00020\u001B2\u0006\u0010\u001E\u001A\u00020\u001F2\b\u0010 \u001A\u0004\u0018\u00010!H\u0016J\u0010\u0010\"\u001A\u00020\u001B2\u0006\u0010#\u001A\u00020$H\u0016J\b\u0010%\u001A\u00020\u001BH\u0002J\b\u0010&\u001A\u00020\u001BH\u0002J\b\u0010\'\u001A\u00020\u001BH\u0002J\b\u0010(\u001A\u00020\u001BH\u0002J\u0010\u0010)\u001A\u00020\u001B2\u0006\u0010*\u001A\u00020+H\u0002J\u0010\u0010,\u001A\u00020\u001B2\u0006\u0010*\u001A\u00020+H\u0002R\u001B\u0010\u0004\u001A\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001A\u0004\b\u0006\u0010\u0007R\u001B\u0010\n\u001A\u00020\u000B8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000E\u0010\u000F\u001A\u0004\b\f\u0010\rR\u0014\u0010\u0010\u001A\u00020\u00118BX\u0082\u0004¢\u0006\u0006\u001A\u0004\b\u0012\u0010\u0013R\u001E\u0010\u0014\u001A\u00020\u00158\u0006@\u0006X\u0087.¢\u0006\u000E\n\u0000\u001A\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001C\u0010-\u001A\u0010\u0012\f\u0012\n 0*\u0004\u0018\u00010/0/0.X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00061²\u0006\n\u00102\u001A\u000203X\u008A\u0084\u0002"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/screen/ocafe/profile/info/articles/OcafeProfilePostsFragment;", "Lnet/daum/android/cafe/v5/presentation/base/CafeNewBaseComposeFragment;", "<init>", "()V", "viewModel", "Lnet/daum/android/cafe/v5/presentation/screen/ocafe/profile/info/articles/OcafeProfilePostsViewModel;", "getViewModel", "()Lnet/daum/android/cafe/v5/presentation/screen/ocafe/profile/info/articles/OcafeProfilePostsViewModel;", "viewModel$delegate", "Lkotlin/properties/ReadOnlyProperty;", "activityViewModel", "Lnet/daum/android/cafe/v5/presentation/screen/ocafe/profile/info/OcafeProfileViewModel;", "getActivityViewModel", "()Lnet/daum/android/cafe/v5/presentation/screen/ocafe/profile/info/OcafeProfileViewModel;", "activityViewModel$delegate", "Lkotlin/Lazy;", "profileLookup", "Lnet/daum/android/cafe/v5/domain/model/OcafeProfileLookupModel;", "getProfileLookup", "()Lnet/daum/android/cafe/v5/domain/model/OcafeProfileLookupModel;", "postUpdateEventBus", "Lnet/daum/android/cafe/v5/presentation/screen/OtablePostUpdateEventBus;", "getPostUpdateEventBus", "()Lnet/daum/android/cafe/v5/presentation/screen/OtablePostUpdateEventBus;", "setPostUpdateEventBus", "(Lnet/daum/android/cafe/v5/presentation/screen/OtablePostUpdateEventBus;)V", "ComposeView", "", "(Landroidx/compose/runtime/Composer;I)V", "onViewCreated", "view", "Landroid/view/View;", "savedInstanceState", "Landroid/os/Bundle;", "onAttach", "context", "Landroid/content/Context;", "observeViewModel", "observeEventBus", "refresh", "fetchWrittenPosts", "onClickPost", "post", "Lnet/daum/android/cafe/v5/presentation/screen/ocafe/profile/info/articles/OcafeProfilePost;", "onClickComment", "onResultForPost", "Landroidx/activity/result/ActivityResultLauncher;", "Landroid/content/Intent;", "kotlin.jvm.PlatformType", "app_prodRelease", "uiState", "Lnet/daum/android/cafe/v5/presentation/screen/ocafe/profile/info/articles/OcafeProfilePostUiState;"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OcafeProfilePostsFragment extends a {
    public static final int $stable;
    public e postUpdateEventBus;
    public final OcafeProfilePostsFragment.special..inlined.cafeViewModels.default.1 u;
    public final l v;
    public final f w;
    public static final z[] x;

    static {
        OcafeProfilePostsFragment.x = new z[]{com.google.common.base.z.t(OcafeProfilePostsFragment.class, "viewModel", "getViewModel()Lnet/daum/android/cafe/v5/presentation/screen/ocafe/profile/info/articles/OcafeProfilePostsViewModel;", 0)};
        OcafeProfilePostsFragment.$stable = 8;
    }

    public OcafeProfilePostsFragment() {
        super();
        O o0 = new O(this);
        this.u = new OcafeProfilePostsFragment.special..inlined.cafeViewModels.default.1(new Ref.ObjectRef(), this, o0, null, null, null);
        this.v = FragmentViewModelLazyKt.createViewModelLazy(this, G.getOrCreateKotlinClass(OcafeProfileViewModel.class), new U7.a() {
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
        f f0 = this.registerForActivityResult(new p(), new d(this, 2));
        A.checkNotNullExpressionValue(f0, "registerForActivityResult(...)");
        this.w = f0;
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.n
    public void ComposeView(o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(1539488406);
        if((((v & 6) == 0 ? (((s)o1).changedInstance(this) ? 4 : 2) | v : v) & 3) != 2 || !((s)o1).getSkipping()) {
            s s0 = (s)o1;
            Object object0 = s0.rememberedValue();
            n n0 = o.Companion;
            if(object0 == n0.getEmpty()) {
                object0 = B.e.f(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, s0), s0);
            }
            V v1 = ((I)object0).getCoroutineScope();
            LazyListState lazyListState0 = LazyListStateKt.rememberLazyListState(0, 0, s0, 0, 3);
            a2 a20 = L.collectAsStateWithLifecycle(this.p(), null, null, s0, 0, 3);
            U u0 = ((OcafeProfileViewModel)this.v.getValue()).getViewPagerEvent();
            boolean z = s0.changedInstance(v1);
            boolean z1 = s0.changed(lazyListState0);
            Object object1 = s0.rememberedValue();
            if((z | z1) != 0 || object1 == n0.getEmpty()) {
                object1 = new U7.p(lazyListState0, null) {
                    final LazyListState $listState;
                    final V $scope;
                    int label;

                    {
                        this.$scope = v0;
                        this.$listState = lazyListState0;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                        return new net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.articles.OcafeProfilePostsFragment.ComposeView.1.1(this.$scope, this.$listState, d0);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((ViewPagerEvent)object0), ((kotlin.coroutines.d)object1));
                    }

                    public final Object invoke(ViewPagerEvent viewPagerEvent0, kotlin.coroutines.d d0) {
                        return ((net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.articles.OcafeProfilePostsFragment.ComposeView.1.1)this.create(viewPagerEvent0, d0)).invokeSuspend(kotlin.L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        if(this.label != 0) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        }
                        r.throwOnFailure(object0);
                        net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.articles.OcafeProfilePostsFragment.ComposeView.1.1.1 ocafeProfilePostsFragment$ComposeView$1$1$10 = new U7.p(null) {
                            final LazyListState $listState;
                            int label;

                            {
                                this.$listState = lazyListState0;
                                super(2, d0);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                                return new net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.articles.OcafeProfilePostsFragment.ComposeView.1.1.1(this.$listState, d0);
                            }

                            @Override  // U7.p
                            public Object invoke(Object object0, Object object1) {
                                return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
                            }

                            public final Object invoke(V v0, kotlin.coroutines.d d0) {
                                return ((net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.articles.OcafeProfilePostsFragment.ComposeView.1.1.1)this.create(v0, d0)).invokeSuspend(kotlin.L.INSTANCE);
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
                        kotlinx.coroutines.l.launch$default(this.$scope, null, null, ocafeProfilePostsFragment$ComposeView$1$1$10, 3, null);
                        return kotlin.L.INSTANCE;
                    }
                };
                s0.updateRememberedValue(object1);
            }
            FlowKt.collectAsEventWithLifecycle(u0, null, null, ((U7.p)object1), s0, 0, 3);
            Object object2 = a20.getValue();
            boolean z2 = s0.changedInstance(this);
            Object object3 = s0.rememberedValue();
            if(z2 || object3 == n0.getEmpty()) {
                object3 = new U7.a() {
                    {
                        super(0, object0, OcafeProfilePostsFragment.class, "refresh", "refresh()V", 0);
                    }

                    @Override  // U7.a
                    public Object invoke() {
                        this.invoke();
                        return kotlin.L.INSTANCE;
                    }

                    public final void invoke() {
                        OcafeProfilePostsFragment.access$refresh(((OcafeProfilePostsFragment)this.receiver));
                    }
                };
                s0.updateRememberedValue(object3);
            }
            boolean z3 = s0.changedInstance(this);
            Object object4 = s0.rememberedValue();
            if(z3 || object4 == n0.getEmpty()) {
                object4 = new U7.a() {
                    {
                        super(0, object0, OcafeProfilePostsFragment.class, "fetchWrittenPosts", "fetchWrittenPosts()V", 0);
                    }

                    @Override  // U7.a
                    public Object invoke() {
                        this.invoke();
                        return kotlin.L.INSTANCE;
                    }

                    public final void invoke() {
                        OcafeProfilePostsFragment.access$fetchWrittenPosts(((OcafeProfilePostsFragment)this.receiver));
                    }
                };
                s0.updateRememberedValue(object4);
            }
            boolean z4 = s0.changedInstance(this);
            Object object5 = s0.rememberedValue();
            if(z4 || object5 == n0.getEmpty()) {
                object5 = new U7.l() {
                    {
                        super(1, object0, OcafeProfilePostsFragment.class, "onClickPost", "onClickPost(Lnet/daum/android/cafe/v5/presentation/screen/ocafe/profile/info/articles/OcafeProfilePost;)V", 0);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke(((net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.articles.c)object0));
                        return kotlin.L.INSTANCE;
                    }

                    public final void invoke(net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.articles.c c0) {
                        A.checkNotNullParameter(c0, "p0");
                        OcafeProfilePostsFragment.access$onClickPost(((OcafeProfilePostsFragment)this.receiver), c0);
                    }
                };
                s0.updateRememberedValue(object5);
            }
            boolean z5 = s0.changedInstance(this);
            Object object6 = s0.rememberedValue();
            if(z5 || object6 == n0.getEmpty()) {
                object6 = new U7.l() {
                    {
                        super(1, object0, OcafeProfilePostsFragment.class, "onClickComment", "onClickComment(Lnet/daum/android/cafe/v5/presentation/screen/ocafe/profile/info/articles/OcafeProfilePost;)V", 0);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke(((net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.articles.c)object0));
                        return kotlin.L.INSTANCE;
                    }

                    public final void invoke(net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.articles.c c0) {
                        A.checkNotNullParameter(c0, "p0");
                        OcafeProfilePostsFragment.access$onClickComment(((OcafeProfilePostsFragment)this.receiver), c0);
                    }
                };
                s0.updateRememberedValue(object6);
            }
            g.OcafeProfilePostListScreen(null, ((net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.articles.f)object2), lazyListState0, ((U7.a)object3), ((U7.a)object4), ((U7.l)object5), ((U7.l)object6), s0, 0, 1);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new b(this, v, 21));
        }
    }

    public static final void access$fetchWrittenPosts(OcafeProfilePostsFragment ocafeProfilePostsFragment0) {
        OcafeProfilePostsViewModel.fetchPosts$default(ocafeProfilePostsFragment0.p(), ((OcafeProfileLookupModel)((i)((OcafeProfileViewModel)ocafeProfilePostsFragment0.v.getValue()).getProfileLookup()).getValue()), false, 2, null);
    }

    public static final OcafeProfilePostsViewModel access$getViewModel(OcafeProfilePostsFragment ocafeProfilePostsFragment0) {
        return ocafeProfilePostsFragment0.p();
    }

    public static final void access$onClickComment(OcafeProfilePostsFragment ocafeProfilePostsFragment0, net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.articles.c c0) {
        ocafeProfilePostsFragment0.getClass();
        Context context0 = ocafeProfilePostsFragment0.requireContext();
        A.checkNotNullExpressionValue(context0, "requireContext(...)");
        long v = c0.getTable().getTableId();
        String s = c0.getPost().getPostId();
        ocafeProfilePostsFragment0.startActivity(net.daum.android.cafe.v5.presentation.screen.otable.p.newIntentForComments$default(OtableActivity.Companion, context0, v, s, null, 8, null));
    }

    public static final void access$onClickPost(OcafeProfilePostsFragment ocafeProfilePostsFragment0, net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.articles.c c0) {
        ocafeProfilePostsFragment0.getClass();
        Context context0 = ocafeProfilePostsFragment0.requireContext();
        A.checkNotNullExpressionValue(context0, "requireContext(...)");
        long v = c0.getTable().getTableId();
        Intent intent0 = net.daum.android.cafe.v5.presentation.screen.otable.p.newIntentForPost$default(OtableActivity.Companion, context0, v, c0.getPost().getPostId(), null, null, 24, null);
        ocafeProfilePostsFragment0.w.launch(intent0);
    }

    public static final void access$refresh(OcafeProfilePostsFragment ocafeProfilePostsFragment0) {
        ocafeProfilePostsFragment0.p().refresh(((OcafeProfileLookupModel)((i)((OcafeProfileViewModel)ocafeProfilePostsFragment0.v.getValue()).getProfileLookup()).getValue()));
    }

    public final e getPostUpdateEventBus() {
        e e0 = this.postUpdateEventBus;
        if(e0 != null) {
            return e0;
        }
        A.throwUninitializedPropertyAccessException("postUpdateEventBus");
        return null;
    }

    @Override  // net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.articles.a
    public void onAttach(Context context0) {
        A.checkNotNullParameter(context0, "context");
        super.onAttach(context0);
        net.daum.android.cafe.v5.presentation.base.r r0 = this.getPostUpdateEventBus().getEvents();
        y y0 = this.getLifecycle();
        A.checkNotNullExpressionValue(y0, "<get-lifecycle>(...)");
        FlowKt.launchWithLifecycle$default(r0, y0, null, new OcafeProfilePostsFragment.observeEventBus.1(this, null), 2, null);
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onViewCreated(View view0, Bundle bundle0) {
        A.checkNotNullParameter(view0, "view");
        super.onViewCreated(view0, bundle0);
        FlowKt.launchWithLifecycle$default(((OcafeProfileViewModel)this.v.getValue()).getProfileLookup(), this, null, new OcafeProfilePostsFragment.observeViewModel.1(this, null), 2, null);
    }

    public final OcafeProfilePostsViewModel p() {
        return (OcafeProfilePostsViewModel)this.u.getValue(this, OcafeProfilePostsFragment.x[0]);
    }

    public final void setPostUpdateEventBus(e e0) {
        A.checkNotNullParameter(e0, "<set-?>");
        this.postUpdateEventBus = e0;
    }
}

