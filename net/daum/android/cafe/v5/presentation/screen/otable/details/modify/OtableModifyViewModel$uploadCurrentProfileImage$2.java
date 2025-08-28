package net.daum.android.cafe.v5.presentation.screen.otable.details.modify;

import O7.d;
import U7.p;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import net.daum.android.cafe.v5.domain.model.Tenth2UploadResultModel;
import net.daum.android.cafe.v5.presentation.base.i;
import net.daum.android.cafe.v5.presentation.model.OtableModify;

@d(c = "net.daum.android.cafe.v5.presentation.screen.otable.details.modify.OtableModifyViewModel$uploadCurrentProfileImage$2", f = "OtableModifyViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lnet/daum/android/cafe/v5/domain/model/Tenth2UploadResultModel;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class OtableModifyViewModel.uploadCurrentProfileImage.2 extends SuspendLambda implements p {
    Object L$0;
    int label;

    public OtableModifyViewModel.uploadCurrentProfileImage.2(OtableModifyViewModel otableModifyViewModel0, kotlin.coroutines.d d0) {
        OtableModifyViewModel.this = otableModifyViewModel0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new OtableModifyViewModel.uploadCurrentProfileImage.2(OtableModifyViewModel.this, d0);
        d1.L$0 = object0;
        return d1;
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((Tenth2UploadResultModel)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(Tenth2UploadResultModel tenth2UploadResultModel0, kotlin.coroutines.d d0) {
        return ((OtableModifyViewModel.uploadCurrentProfileImage.2)this.create(tenth2UploadResultModel0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        Tenth2UploadResultModel tenth2UploadResultModel0 = (Tenth2UploadResultModel)this.L$0;
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        r.throwOnFailure(object0);
        ((OtableModify)((i)OtableModifyViewModel.this.getOtableModifyLiveData()).getValue()).setImageUrl(tenth2UploadResultModel0.getHttps().getImage());
        return L.INSTANCE;
    }
}

