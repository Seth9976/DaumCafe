package net.daum.android.cafe.v5.presentation.screen.otable.details.modify;

import O7.d;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

@d(c = "net.daum.android.cafe.v5.presentation.screen.otable.details.modify.OtableModifyViewModel", f = "OtableModifyViewModel.kt", i = {0, 0}, l = {0x75}, m = "uploadCurrentProfileImage", n = {"$this$firstState$iv", "$i$f$firstState"}, s = {"L$0", "I$0"})
@Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
final class OtableModifyViewModel.uploadCurrentProfileImage.1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    int label;
    Object result;

    public OtableModifyViewModel.uploadCurrentProfileImage.1(OtableModifyViewModel otableModifyViewModel0, kotlin.coroutines.d d0) {
        OtableModifyViewModel.this = otableModifyViewModel0;
        super(d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        this.result = object0;
        this.label |= 0x80000000;
        return OtableModifyViewModel.access$uploadCurrentProfileImage(OtableModifyViewModel.this, this);
    }
}

