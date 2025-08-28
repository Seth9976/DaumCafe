package net.daum.android.cafe.v5.presentation.screen.ocafe.profile;

import O7.d;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

@d(c = "net.daum.android.cafe.v5.presentation.screen.ocafe.profile.OcafeProfileCreateOrEditViewModel", f = "OcafeProfileCreateOrEditViewModel.kt", i = {0, 0, 0}, l = {285}, m = "uploadCurrentProfileImage", n = {"imagePath", "$this$firstState$iv", "$i$f$firstState"}, s = {"L$0", "L$1", "I$0"})
@Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
final class OcafeProfileCreateOrEditViewModel.uploadCurrentProfileImage.1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    int label;
    Object result;

    public OcafeProfileCreateOrEditViewModel.uploadCurrentProfileImage.1(OcafeProfileCreateOrEditViewModel ocafeProfileCreateOrEditViewModel0, kotlin.coroutines.d d0) {
        OcafeProfileCreateOrEditViewModel.this = ocafeProfileCreateOrEditViewModel0;
        super(d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        this.result = object0;
        this.label |= 0x80000000;
        return OcafeProfileCreateOrEditViewModel.access$uploadCurrentProfileImage(OcafeProfileCreateOrEditViewModel.this, this);
    }
}

