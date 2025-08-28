package net.daum.android.cafe.v5.presentation.screen.ocafe.create.viewmodel;

import O7.d;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

@d(c = "net.daum.android.cafe.v5.presentation.screen.ocafe.create.viewmodel.OcafeCreateOtableViewModel", f = "OcafeCreateOtableViewModel.kt", i = {0, 0, 0, 0}, l = {306}, m = "uploadCurrentProfileImage", n = {"uiState", "imagePath", "$this$firstState$iv", "$i$f$firstState"}, s = {"L$0", "L$1", "L$2", "I$0"})
@Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
final class OcafeCreateOtableViewModel.uploadCurrentProfileImage.1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    Object result;

    public OcafeCreateOtableViewModel.uploadCurrentProfileImage.1(OcafeCreateOtableViewModel ocafeCreateOtableViewModel0, kotlin.coroutines.d d0) {
        OcafeCreateOtableViewModel.this = ocafeCreateOtableViewModel0;
        super(d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        this.result = object0;
        this.label |= 0x80000000;
        return OcafeCreateOtableViewModel.access$uploadCurrentProfileImage(OcafeCreateOtableViewModel.this, null, this);
    }
}

