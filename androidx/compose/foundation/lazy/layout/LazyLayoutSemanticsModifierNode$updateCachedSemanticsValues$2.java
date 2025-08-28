package androidx.compose.foundation.lazy.layout;

import U7.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\u0010\u0000\u001A\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Float;"}, k = 3, mv = {1, 8, 0}, xi = 0x30)
final class LazyLayoutSemanticsModifierNode.updateCachedSemanticsValues.2 extends Lambda implements a {
    public LazyLayoutSemanticsModifierNode.updateCachedSemanticsValues.2(LazyLayoutSemanticsModifierNode lazyLayoutSemanticsModifierNode0) {
        LazyLayoutSemanticsModifierNode.this = lazyLayoutSemanticsModifierNode0;
        super(0);
    }

    public final Float invoke() {
        return LazyLayoutSemanticsModifierNode.access$getState$p(LazyLayoutSemanticsModifierNode.this).getMaxScrollOffset();
    }

    @Override  // U7.a
    public Object invoke() {
        return this.invoke();
    }
}

