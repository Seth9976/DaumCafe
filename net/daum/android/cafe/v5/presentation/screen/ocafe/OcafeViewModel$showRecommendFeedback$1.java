package net.daum.android.cafe.v5.presentation.screen.ocafe;

import O7.d;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

@d(c = "net.daum.android.cafe.v5.presentation.screen.ocafe.OcafeViewModel", f = "OcafeViewModel.kt", i = {0, 0}, l = {206}, m = "showRecommendFeedback", n = {"feedback", "duration"}, s = {"L$0", "J$0"})
@Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
final class OcafeViewModel.showRecommendFeedback.1 extends ContinuationImpl {
    long J$0;
    Object L$0;
    int label;
    Object result;

    public OcafeViewModel.showRecommendFeedback.1(OcafeViewModel ocafeViewModel0, kotlin.coroutines.d d0) {
        OcafeViewModel.this = ocafeViewModel0;
        super(d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        this.result = object0;
        this.label |= 0x80000000;
        return OcafeViewModel.access$showRecommendFeedback(OcafeViewModel.this, null, 0L, this);
    }
}

