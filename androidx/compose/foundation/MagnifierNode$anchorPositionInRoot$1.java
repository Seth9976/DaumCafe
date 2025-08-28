package androidx.compose.foundation;

import O.i;
import U7.a;
import androidx.compose.ui.layout.N;
import androidx.compose.ui.layout.O;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LO/i;", "invoke-F1C5BW0", "()J", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class MagnifierNode.anchorPositionInRoot.1 extends Lambda implements a {
    public MagnifierNode.anchorPositionInRoot.1(MagnifierNode magnifierNode0) {
        MagnifierNode.this = magnifierNode0;
        super(0);
    }

    @Override  // U7.a
    public Object invoke() {
        return i.box-impl(this.invoke-F1C5BW0());
    }

    public final long invoke-F1C5BW0() {
        N n0 = MagnifierNode.access$getLayoutCoordinates(MagnifierNode.this);
        return n0 == null ? i.Companion.getUnspecified-F1C5BW0() : O.positionInRoot(n0);
    }
}

