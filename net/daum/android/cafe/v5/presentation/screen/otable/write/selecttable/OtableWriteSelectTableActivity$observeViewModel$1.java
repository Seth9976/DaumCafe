package net.daum.android.cafe.v5.presentation.screen.otable.write.selecttable;

import O7.d;
import U7.p;
import kotlin.L;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import net.daum.android.cafe.external.tiara.x;
import net.daum.android.cafe.v5.presentation.model.WriteSelectTableInfo;
import net.daum.android.cafe.v5.presentation.model.WriteSelectTableListType;

@d(c = "net.daum.android.cafe.v5.presentation.screen.otable.write.selecttable.OtableWriteSelectTableActivity$observeViewModel$1", f = "OtableWriteSelectTableActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lnet/daum/android/cafe/v5/presentation/screen/otable/write/selecttable/OcafeWriteSelectTableUiEvent;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class OtableWriteSelectTableActivity.observeViewModel.1 extends SuspendLambda implements p {
    Object L$0;
    int label;

    public OtableWriteSelectTableActivity.observeViewModel.1(OtableWriteSelectTableActivity otableWriteSelectTableActivity0, kotlin.coroutines.d d0) {
        OtableWriteSelectTableActivity.this = otableWriteSelectTableActivity0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new OtableWriteSelectTableActivity.observeViewModel.1(OtableWriteSelectTableActivity.this, d0);
        d1.L$0 = object0;
        return d1;
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((e)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(e e0, kotlin.coroutines.d d0) {
        return ((OtableWriteSelectTableActivity.observeViewModel.1)this.create(e0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        e e0 = (e)this.L$0;
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        r.throwOnFailure(object0);
        if(!(e0 instanceof net.daum.android.cafe.v5.presentation.screen.otable.write.selecttable.d)) {
            throw new NoWhenBranchMatchedException();
        }
        WriteSelectTableInfo writeSelectTableInfo0 = ((net.daum.android.cafe.v5.presentation.screen.otable.write.selecttable.d)e0).getTable();
        OtableWriteSelectTableActivity.access$setSelectedTable$p(OtableWriteSelectTableActivity.this, writeSelectTableInfo0);
        WriteSelectTableListType writeSelectTableListType0 = ((net.daum.android.cafe.v5.presentation.screen.otable.write.selecttable.d)e0).getWriteSelectTableListType();
        WriteSelectTableInfo writeSelectTableInfo1 = ((net.daum.android.cafe.v5.presentation.screen.otable.write.selecttable.d)e0).getTable();
        x x0 = ((net.daum.android.cafe.v5.presentation.screen.otable.write.selecttable.d)e0).getToSomePlaceInfo();
        OtableWriteSelectTableActivity.access$sendUserAction(OtableWriteSelectTableActivity.this, writeSelectTableListType0, writeSelectTableInfo1, x0);
        WriteSelectTableListType writeSelectTableListType1 = ((net.daum.android.cafe.v5.presentation.screen.otable.write.selecttable.d)e0).getWriteSelectTableListType();
        String s = ((net.daum.android.cafe.v5.presentation.screen.otable.write.selecttable.d)e0).getSelectTableActionPositionName();
        OtableWriteSelectTableActivity.access$setSelectedTableResultAndFinish(OtableWriteSelectTableActivity.this, writeSelectTableListType1, s);
        return L.INSTANCE;
    }
}

