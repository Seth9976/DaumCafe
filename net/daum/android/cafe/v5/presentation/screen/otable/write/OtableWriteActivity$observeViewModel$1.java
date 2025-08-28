package net.daum.android.cafe.v5.presentation.screen.otable.write;

import O7.d;
import U7.p;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import net.daum.android.cafe.v5.presentation.base.E;

@d(c = "net.daum.android.cafe.v5.presentation.screen.otable.write.OtableWriteActivity$observeViewModel$1", f = "OtableWriteActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lnet/daum/android/cafe/v5/presentation/base/CafeStateViewModel$AlertMessageParam;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class OtableWriteActivity.observeViewModel.1 extends SuspendLambda implements p {
    int label;

    public OtableWriteActivity.observeViewModel.1(OtableWriteActivity otableWriteActivity0, kotlin.coroutines.d d0) {
        OtableWriteActivity.this = otableWriteActivity0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        return new OtableWriteActivity.observeViewModel.1(OtableWriteActivity.this, d0);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((E)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(E e0, kotlin.coroutines.d d0) {
        return ((OtableWriteActivity.observeViewModel.1)this.create(e0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        r.throwOnFailure(object0);
        OtableWriteActivity.access$getProgressDialog(OtableWriteActivity.this).dismiss();
        return L.INSTANCE;
    }
}

