package net.daum.android.cafe.v5.presentation.base;

import O7.d;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

@d(c = "net.daum.android.cafe.v5.presentation.base.CafeStateViewModel", f = "CafeStateViewModel.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1}, l = {0xD6, 0xD9}, m = "handleCommonError$suspendImpl", n = {"$this", "ocafeError", "errorHandleParam", "$this$any$iv", "element$iv", "it", "$i$f$any", "$i$a$-any-CafeStateViewModel$handleCommonError$2", "$this", "ocafeError", "errorHandleParam"}, s = {"L$0", "L$1", "L$2", "L$3", "L$5", "L$6", "I$0", "I$1", "L$0", "L$1", "L$2"})
@Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
final class CafeStateViewModel.handleCommonError.1 extends ContinuationImpl {
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    int label;
    Object result;

    public CafeStateViewModel.handleCommonError.1(CafeStateViewModel cafeStateViewModel0, kotlin.coroutines.d d0) {
        CafeStateViewModel.this = cafeStateViewModel0;
        super(d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        this.result = object0;
        this.label |= 0x80000000;
        return CafeStateViewModel.a(CafeStateViewModel.this, null, null, this);
    }
}

