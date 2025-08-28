package androidx.compose.ui.platform;

import O7.d;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

@d(c = "androidx.compose.ui.platform.PlatformTextInputModifierNodeKt", f = "PlatformTextInputModifierNode.kt", i = {}, l = {0xC2, 0xC4}, m = "interceptedTextInputSession", n = {}, s = {})
@Metadata(k = 3, mv = {1, 8, 0}, xi = 0x30)
final class PlatformTextInputModifierNodeKt.interceptedTextInputSession.1 extends ContinuationImpl {
    int label;
    Object result;

    public PlatformTextInputModifierNodeKt.interceptedTextInputSession.1(kotlin.coroutines.d d0) {
        super(d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        this.result = object0;
        this.label |= 0x80000000;
        return PlatformTextInputModifierNodeKt.access$interceptedTextInputSession(null, null, null, this);
    }
}

