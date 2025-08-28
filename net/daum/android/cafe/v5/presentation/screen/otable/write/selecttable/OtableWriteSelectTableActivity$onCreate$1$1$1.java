package net.daum.android.cafe.v5.presentation.screen.otable.write.selecttable;

import O7.d;
import U7.p;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import kotlinx.coroutines.V;

@d(c = "net.daum.android.cafe.v5.presentation.screen.otable.write.selecttable.OtableWriteSelectTableActivity$onCreate$1$1$1", f = "OtableWriteSelectTableActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class OtableWriteSelectTableActivity.onCreate.1.1.1 extends SuspendLambda implements p {
    int label;

    public OtableWriteSelectTableActivity.onCreate.1.1.1(OtableWriteSelectTableActivity otableWriteSelectTableActivity0, kotlin.coroutines.d d0) {
        OtableWriteSelectTableActivity.this = otableWriteSelectTableActivity0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        return new OtableWriteSelectTableActivity.onCreate.1.1.1(OtableWriteSelectTableActivity.this, d0);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(V v0, kotlin.coroutines.d d0) {
        return ((OtableWriteSelectTableActivity.onCreate.1.1.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        r.throwOnFailure(object0);
        OtableWriteSelectTableActivity.access$getViewModel(OtableWriteSelectTableActivity.this).fetchTableList();
        return L.INSTANCE;
    }
}

