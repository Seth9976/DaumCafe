package net.daum.android.cafe.v5.presentation.screen.ocafe.explore;

import O7.d;
import U7.p;
import android.content.Context;
import android.content.Intent;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.A;
import kotlin.r;
import net.daum.android.cafe.activity.search.SearchActivity;
import net.daum.android.cafe.activity.search.SearchTarget;
import net.daum.android.cafe.activity.search.result.SearchTargetInitParam.Post;
import net.daum.android.cafe.v5.data.repository.T;
import net.daum.android.cafe.v5.presentation.model.OcafeProfile;
import net.daum.android.cafe.v5.presentation.screen.composable.util.f;
import net.daum.android.cafe.v5.presentation.screen.composable.util.g;
import net.daum.android.cafe.v5.presentation.screen.composable.util.h;
import net.daum.android.cafe.v5.presentation.screen.composable.util.i;
import net.daum.android.cafe.v5.presentation.screen.composable.util.k;
import net.daum.android.cafe.v5.presentation.screen.otable.OtableActivity;

@d(c = "net.daum.android.cafe.v5.presentation.screen.ocafe.explore.OcafeTableExploreFragment$initObserve$1", f = "OcafeTableExploreFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "destination", "Lnet/daum/android/cafe/v5/presentation/screen/composable/util/CafeDestination;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class OcafeTableExploreFragment.initObserve.1 extends SuspendLambda implements p {
    Object L$0;
    int label;

    public OcafeTableExploreFragment.initObserve.1(OcafeTableExploreFragment ocafeTableExploreFragment0, kotlin.coroutines.d d0) {
        OcafeTableExploreFragment.this = ocafeTableExploreFragment0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new OcafeTableExploreFragment.initObserve.1(OcafeTableExploreFragment.this, d0);
        d1.L$0 = object0;
        return d1;
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((k)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(k k0, kotlin.coroutines.d d0) {
        return ((OcafeTableExploreFragment.initObserve.1)this.create(k0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        k k0 = (k)this.L$0;
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        r.throwOnFailure(object0);
        if(k0 instanceof f) {
            Context context0 = OcafeTableExploreFragment.this.requireContext();
            A.checkNotNullExpressionValue(context0, "requireContext(...)");
            Post searchTargetInitParam$Post0 = new Post(SearchTarget.Table, null, 2, null);
            Intent intent0 = SearchActivity.Companion.newIntentForOcafe(context0, searchTargetInitParam$Post0);
            OcafeTableExploreFragment.this.startActivity(intent0);
            return L.INSTANCE;
        }
        if(k0 instanceof h) {
            T.checkPublicProfile$default(OcafeTableExploreFragment.this.getOcafeUserStatusController(), null, new n(OcafeTableExploreFragment.this, 0), 1, null);
            return L.INSTANCE;
        }
        if(k0 instanceof g) {
            Context context1 = OcafeTableExploreFragment.this.requireContext();
            A.checkNotNullExpressionValue(context1, "requireContext(...)");
            long v = ((g)k0).getTableId();
            OcafeTableExploreFragment.access$getOtableActivityResultLauncher$p(OcafeTableExploreFragment.this).launch(OtableActivity.Companion.newIntentForHome(context1, v));
            return L.INSTANCE;
        }
        if(k0 instanceof i) {
            Context context2 = OcafeTableExploreFragment.this.requireContext();
            A.checkNotNullExpressionValue(context2, "requireContext(...)");
            long v1 = ((i)k0).getTableId();
            String s = ((i)k0).getPostId();
            OcafeTableExploreFragment.access$getOtableActivityResultLauncher$p(OcafeTableExploreFragment.this).launch(net.daum.android.cafe.v5.presentation.screen.otable.p.newIntentForPost$default(OtableActivity.Companion, context2, v1, s, null, null, 24, null));
            return L.INSTANCE;
        }
        if(k0 instanceof net.daum.android.cafe.v5.presentation.screen.composable.util.d) {
            OcafeTableExploreFragment.access$finish(OcafeTableExploreFragment.this);
        }
        return L.INSTANCE;
    }

    private static final L invokeSuspend$lambda$0(OcafeTableExploreFragment ocafeTableExploreFragment0, OcafeProfile ocafeProfile0) {
        OcafeTableExploreFragment.access$getViewModel(ocafeTableExploreFragment0).checkCreateOtableLimit();
        return L.INSTANCE;
    }
}

