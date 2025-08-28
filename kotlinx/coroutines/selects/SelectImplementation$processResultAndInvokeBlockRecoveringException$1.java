package kotlinx.coroutines.selects;

import O7.d;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

@d(c = "kotlinx.coroutines.selects.SelectImplementation", f = "Select.kt", i = {}, l = {712}, m = "processResultAndInvokeBlockRecoveringException", n = {}, s = {})
@Metadata(k = 3, mv = {1, 9, 0}, xi = 0x30)
final class SelectImplementation.processResultAndInvokeBlockRecoveringException.1 extends ContinuationImpl {
    int label;
    Object result;

    public SelectImplementation.processResultAndInvokeBlockRecoveringException.1(m m0, kotlin.coroutines.d d0) {
        m.this = m0;
        super(d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        this.result = object0;
        this.label |= 0x80000000;
        return m.access$processResultAndInvokeBlockRecoveringException(m.this, null, null, this);
    }
}

