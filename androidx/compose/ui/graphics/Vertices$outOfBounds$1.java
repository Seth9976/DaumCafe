package androidx.compose.ui.graphics;

import U7.l;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "it", "", "invoke", "(I)Ljava/lang/Boolean;"}, k = 3, mv = {1, 8, 0}, xi = 0x30)
final class Vertices.outOfBounds.1 extends Lambda implements l {
    final List $positions;

    public Vertices.outOfBounds.1(List list0) {
        this.$positions = list0;
        super(1);
    }

    public final Boolean invoke(int v) {
        return v < 0 || v >= this.$positions.size();
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(((Number)object0).intValue());
    }
}

