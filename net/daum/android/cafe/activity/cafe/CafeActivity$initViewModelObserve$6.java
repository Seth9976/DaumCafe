package net.daum.android.cafe.activity.cafe;

import O7.d;
import U7.p;
import kotlin.L;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import net.daum.android.cafe.model.CafeDataModel;
import net.daum.android.cafe.model.FolderType;

@d(c = "net.daum.android.cafe.activity.cafe.CafeActivity$initViewModelObserve$6", f = "CafeActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u00012\u0012\u0010\u0002\u001A\u000E\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003H\n"}, d2 = {"<anonymous>", "", "<destruct>", "Lkotlin/Pair;", "Lnet/daum/android/cafe/activity/cafe/CafeAction;", "Lnet/daum/android/cafe/model/CafeDataModel;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class CafeActivity.initViewModelObserve.6 extends SuspendLambda implements p {
    Object L$0;
    int label;

    public CafeActivity.initViewModelObserve.6(CafeActivity cafeActivity0, kotlin.coroutines.d d0) {
        CafeActivity.this = cafeActivity0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new CafeActivity.initViewModelObserve.6(CafeActivity.this, d0);
        d1.L$0 = object0;
        return d1;
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((Pair)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(Pair pair0, kotlin.coroutines.d d0) {
        return ((CafeActivity.initViewModelObserve.6)this.create(pair0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        Pair pair0 = (Pair)this.L$0;
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        r.throwOnFailure(object0);
        v v0 = (v)pair0.component1();
        CafeDataModel cafeDataModel0 = (CafeDataModel)pair0.component2();
        if(v0 instanceof t) {
            CafeActivity.access$onClickFavorite(CafeActivity.this, cafeDataModel0);
            return L.INSTANCE;
        }
        if(v0 instanceof s) {
            CafeActivity.this.openDrawer();
            return L.INSTANCE;
        }
        if(!(v0 instanceof u)) {
            throw new NoWhenBranchMatchedException();
        }
        CafeActivity.this.onRequestUpdateDrawer(FolderType.RECENT);
        return L.INSTANCE;
    }
}

