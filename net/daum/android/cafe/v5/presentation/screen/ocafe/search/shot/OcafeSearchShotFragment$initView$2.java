package net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot;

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
import net.daum.android.cafe.v5.presentation.screen.composable.util.f;
import net.daum.android.cafe.v5.presentation.screen.composable.util.g;
import net.daum.android.cafe.v5.presentation.screen.composable.util.i;
import net.daum.android.cafe.v5.presentation.screen.composable.util.j;
import net.daum.android.cafe.v5.presentation.screen.composable.util.k;
import net.daum.android.cafe.v5.presentation.screen.otable.OtableActivity;

@d(c = "net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.OcafeSearchShotFragment$initView$2", f = "OcafeSearchShotFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "destination", "Lnet/daum/android/cafe/v5/presentation/screen/composable/util/CafeDestination;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class OcafeSearchShotFragment.initView.2 extends SuspendLambda implements p {
    Object L$0;
    int label;

    public OcafeSearchShotFragment.initView.2(OcafeSearchShotFragment ocafeSearchShotFragment0, kotlin.coroutines.d d0) {
        OcafeSearchShotFragment.this = ocafeSearchShotFragment0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new OcafeSearchShotFragment.initView.2(OcafeSearchShotFragment.this, d0);
        d1.L$0 = object0;
        return d1;
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((k)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(k k0, kotlin.coroutines.d d0) {
        return ((OcafeSearchShotFragment.initView.2)this.create(k0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        k k0 = (k)this.L$0;
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        r.throwOnFailure(object0);
        if(k0 instanceof f) {
            Context context0 = OcafeSearchShotFragment.this.requireContext();
            A.checkNotNullExpressionValue(context0, "requireContext(...)");
            String s = ((f)k0).getQuery();
            Intent intent0 = SearchActivity.Companion.newIntent(context0, s);
            OcafeSearchShotFragment.this.startActivity(intent0);
            OcafeSearchShotFragment.access$finish(OcafeSearchShotFragment.this);
            return L.INSTANCE;
        }
        if(k0 instanceof g) {
            Context context1 = OcafeSearchShotFragment.this.requireContext();
            A.checkNotNullExpressionValue(context1, "requireContext(...)");
            long v = ((g)k0).getTableId();
            Intent intent1 = OtableActivity.Companion.newIntentForHome(context1, v);
            OcafeSearchShotFragment.this.startActivity(intent1);
            return L.INSTANCE;
        }
        if(k0 instanceof i) {
            Context context2 = OcafeSearchShotFragment.this.requireContext();
            A.checkNotNullExpressionValue(context2, "requireContext(...)");
            long v1 = ((i)k0).getTableId();
            String s1 = ((i)k0).getPostId();
            Intent intent2 = net.daum.android.cafe.v5.presentation.screen.otable.p.newIntentForPost$default(OtableActivity.Companion, context2, v1, s1, null, null, 24, null);
            OcafeSearchShotFragment.this.startActivity(intent2);
            return L.INSTANCE;
        }
        if(k0 instanceof j) {
            Context context3 = OcafeSearchShotFragment.this.requireContext();
            A.checkNotNullExpressionValue(context3, "requireContext(...)");
            long v2 = ((j)k0).getTableId();
            String s2 = ((j)k0).getPostId();
            Intent intent3 = net.daum.android.cafe.v5.presentation.screen.otable.p.newIntentForComments$default(OtableActivity.Companion, context3, v2, s2, null, 8, null);
            OcafeSearchShotFragment.this.startActivity(intent3);
            return L.INSTANCE;
        }
        if(k0 instanceof net.daum.android.cafe.v5.presentation.screen.composable.util.d) {
            OcafeSearchShotFragment.access$finish(OcafeSearchShotFragment.this);
        }
        return L.INSTANCE;
    }
}

