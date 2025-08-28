package androidx.compose.foundation;

import U7.a;
import androidx.compose.ui.graphics.drawscope.f;
import androidx.compose.ui.node.Y;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref.ObjectRef;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/L;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class BackgroundNode.getOutline.1 extends Lambda implements a {
    final Ref.ObjectRef $outline;
    final f $this_getOutline;

    public BackgroundNode.getOutline.1(Ref.ObjectRef ref$ObjectRef0, i i0, f f0) {
        this.$outline = ref$ObjectRef0;
        i.this = i0;
        this.$this_getOutline = f0;
        super(0);
    }

    @Override  // U7.a
    public Object invoke() {
        this.invoke();
        return L.INSTANCE;
    }

    public final void invoke() {
        this.$outline.element = i.this.getShape().createOutline-Pq9zytI(((Y)this.$this_getOutline).getSize-NH-jbRc(), ((Y)this.$this_getOutline).getLayoutDirection(), this.$this_getOutline);
    }
}

