package net.daum.android.cafe.activity.popular.table;

import O7.d;
import U7.p;
import android.content.Context;
import android.content.Intent;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.A;
import kotlin.r;
import net.daum.android.cafe.v5.presentation.screen.composable.util.i;
import net.daum.android.cafe.v5.presentation.screen.composable.util.k;
import net.daum.android.cafe.v5.presentation.screen.otable.OtableActivity;
import net.daum.android.cafe.v5.presentation.screen.otable.post.OtablePostViewType;

@d(c = "net.daum.android.cafe.activity.popular.table.PopularTableListLayerFragment$initObserve$1", f = "PopularTableListLayerFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "destination", "Lnet/daum/android/cafe/v5/presentation/screen/composable/util/CafeDestination;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class PopularTableListLayerFragment.initObserve.1 extends SuspendLambda implements p {
    Object L$0;
    int label;

    public PopularTableListLayerFragment.initObserve.1(PopularTableListLayerFragment popularTableListLayerFragment0, kotlin.coroutines.d d0) {
        PopularTableListLayerFragment.this = popularTableListLayerFragment0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new PopularTableListLayerFragment.initObserve.1(PopularTableListLayerFragment.this, d0);
        d1.L$0 = object0;
        return d1;
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((k)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(k k0, kotlin.coroutines.d d0) {
        return ((PopularTableListLayerFragment.initObserve.1)this.create(k0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        k k0 = (k)this.L$0;
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        r.throwOnFailure(object0);
        if(k0 instanceof i) {
            Context context0 = PopularTableListLayerFragment.this.requireContext();
            A.checkNotNullExpressionValue(context0, "requireContext(...)");
            long v = ((i)k0).getTableId();
            String s = ((i)k0).getPostId();
            Intent intent0 = net.daum.android.cafe.v5.presentation.screen.otable.p.newIntentForPost$default(OtableActivity.Companion, context0, v, s, OtablePostViewType.POPULAR_TABLE_POST, null, 16, null);
            PopularTableListLayerFragment.this.startActivity(intent0);
        }
        return L.INSTANCE;
    }
}

