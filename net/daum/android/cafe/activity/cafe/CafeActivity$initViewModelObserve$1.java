package net.daum.android.cafe.activity.cafe;

import O7.d;
import U7.p;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import net.daum.android.cafe.model.CafeDataModel;
import net.daum.android.cafe.v5.domain.model.CafeAsyncState.Error;
import net.daum.android.cafe.v5.domain.model.CafeAsyncState.Loading;
import net.daum.android.cafe.v5.domain.model.CafeAsyncState.Success;
import net.daum.android.cafe.v5.domain.model.CafeAsyncState;

@d(c = "net.daum.android.cafe.activity.cafe.CafeActivity$initViewModelObserve$1", f = "CafeActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u00012\f\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lnet/daum/android/cafe/v5/domain/model/CafeAsyncState;", "Lnet/daum/android/cafe/model/CafeDataModel;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class CafeActivity.initViewModelObserve.1 extends SuspendLambda implements p {
    Object L$0;
    int label;

    public CafeActivity.initViewModelObserve.1(CafeActivity cafeActivity0, kotlin.coroutines.d d0) {
        CafeActivity.this = cafeActivity0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new CafeActivity.initViewModelObserve.1(CafeActivity.this, d0);
        d1.L$0 = object0;
        return d1;
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((CafeAsyncState)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(CafeAsyncState cafeAsyncState0, kotlin.coroutines.d d0) {
        return ((CafeActivity.initViewModelObserve.1)this.create(cafeAsyncState0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        CafeAsyncState cafeAsyncState0 = (CafeAsyncState)this.L$0;
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        r.throwOnFailure(object0);
        if(cafeAsyncState0 instanceof Loading) {
            CafeActivity.this.getProgressDialog().show();
            return L.INSTANCE;
        }
        if(cafeAsyncState0 instanceof Success) {
            CafeActivity.access$initNavigation(CafeActivity.this);
            CafeActivity.this.getViewController().updateCafeInfo(((CafeDataModel)((Success)cafeAsyncState0).getData()));
            CafeActivity.this.getProgressDialog().dismiss();
            return L.INSTANCE;
        }
        if(cafeAsyncState0 instanceof Error) {
            CafeActivity.this.getProgressDialog().dismiss();
        }
        return L.INSTANCE;
    }
}

