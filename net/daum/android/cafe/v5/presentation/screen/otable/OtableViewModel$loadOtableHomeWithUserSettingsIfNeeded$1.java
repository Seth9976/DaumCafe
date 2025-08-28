package net.daum.android.cafe.v5.presentation.screen.otable;

import O7.d;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

@d(c = "net.daum.android.cafe.v5.presentation.screen.otable.OtableViewModel", f = "OtableViewModel.kt", i = {0, 0}, l = {373}, m = "loadOtableHomeWithUserSettingsIfNeeded", n = {"$this$firstState$iv", "$i$f$firstState"}, s = {"L$0", "I$0"})
@Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
final class OtableViewModel.loadOtableHomeWithUserSettingsIfNeeded.1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    int label;
    Object result;

    public OtableViewModel.loadOtableHomeWithUserSettingsIfNeeded.1(OtableViewModel otableViewModel0, kotlin.coroutines.d d0) {
        OtableViewModel.this = otableViewModel0;
        super(d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        this.result = object0;
        this.label |= 0x80000000;
        return OtableViewModel.access$loadOtableHomeWithUserSettingsIfNeeded(OtableViewModel.this, this);
    }
}

