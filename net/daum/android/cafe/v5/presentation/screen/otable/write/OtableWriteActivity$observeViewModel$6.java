package net.daum.android.cafe.v5.presentation.screen.otable.write;

import O7.d;
import U7.p;
import kotlin.L;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import net.daum.android.cafe.v5.presentation.screen.view.z;

@d(c = "net.daum.android.cafe.v5.presentation.screen.otable.write.OtableWriteActivity$observeViewModel$6", f = "OtableWriteActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lnet/daum/android/cafe/v5/presentation/screen/otable/write/OtablePostProgressDialogStatus;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class OtableWriteActivity.observeViewModel.6 extends SuspendLambda implements p {
    Object L$0;
    int label;

    public OtableWriteActivity.observeViewModel.6(OtableWriteActivity otableWriteActivity0, kotlin.coroutines.d d0) {
        OtableWriteActivity.this = otableWriteActivity0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new OtableWriteActivity.observeViewModel.6(OtableWriteActivity.this, d0);
        d1.L$0 = object0;
        return d1;
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((f)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(f f0, kotlin.coroutines.d d0) {
        return ((OtableWriteActivity.observeViewModel.6)this.create(f0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        f f0 = (f)this.L$0;
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        r.throwOnFailure(object0);
        boolean z = false;
        if(f0 instanceof e) {
            if(!OtableWriteActivity.access$getProgressDialog(OtableWriteActivity.this).isShowing()) {
                z z1 = OtableWriteActivity.access$getProgressDialog(OtableWriteActivity.this);
                int v = ((e)f0).getTotalCount();
                if(OtableWriteActivity.access$getViewModel(OtableWriteActivity.this).getMode().isWrite() || OtableWriteActivity.access$getViewModel(OtableWriteActivity.this).getMode().isWriteWithTable()) {
                    z = true;
                }
                z1.initThenShow(v, z, true);
            }
            OtableWriteActivity.access$getProgressDialog(OtableWriteActivity.this).setUploadProgress(((e)f0).getUploadedCount(), ((e)f0).getPercentage());
            return L.INSTANCE;
        }
        if(f0 instanceof net.daum.android.cafe.v5.presentation.screen.otable.write.d) {
            if(OtableWriteActivity.access$getProgressDialog(OtableWriteActivity.this).isShowing()) {
                OtableWriteActivity.access$getProgressDialog(OtableWriteActivity.this).setCancelable(false);
            }
            else {
                OtableWriteActivity.access$getProgressDialog(OtableWriteActivity.this).initThenShow(0, true, false);
            }
            OtableWriteActivity.access$getProgressDialog(OtableWriteActivity.this).setShotProgress(((net.daum.android.cafe.v5.presentation.screen.otable.write.d)f0).getPercentage());
            return L.INSTANCE;
        }
        if(!(f0 instanceof c)) {
            throw new NoWhenBranchMatchedException();
        }
        OtableWriteActivity.access$getProgressDialog(OtableWriteActivity.this).dismiss();
        return L.INSTANCE;
    }
}

