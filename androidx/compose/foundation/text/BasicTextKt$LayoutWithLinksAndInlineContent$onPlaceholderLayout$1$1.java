package androidx.compose.foundation.text;

import U7.l;
import androidx.compose.runtime.D0;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001A\u00020\u00032\u000E\u0010\u0002\u001A\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "LO/l;", "it", "Lkotlin/L;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class BasicTextKt.LayoutWithLinksAndInlineContent.onPlaceholderLayout.1.1 extends Lambda implements l {
    final D0 $measuredPlaceholderPositions;

    public BasicTextKt.LayoutWithLinksAndInlineContent.onPlaceholderLayout.1.1(D0 d00) {
        this.$measuredPlaceholderPositions = d00;
        super(1);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        this.invoke(((List)object0));
        return L.INSTANCE;
    }

    public final void invoke(List list0) {
        D0 d00 = this.$measuredPlaceholderPositions;
        if(d00 != null) {
            d00.setValue(list0);
        }
    }
}

