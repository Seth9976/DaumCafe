package androidx.compose.ui.layout;

import U7.l;
import java.util.Map.Entry;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0010\'\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0003\u0010\u0007\u001A\u00020\u00042\u0014\u0010\u0003\u001A\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "", "Landroidx/compose/ui/layout/Y0;", "<name for destructuring parameter 0>", "", "invoke", "(Ljava/util/Map$Entry;)Ljava/lang/Boolean;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class LayoutNodeSubcompositionsState.disposeUnusedSlotsInPostLookahead.1 extends Lambda implements l {
    public LayoutNodeSubcompositionsState.disposeUnusedSlotsInPostLookahead.1(g0 g00) {
        g0.this = g00;
        super(1);
    }

    public final Boolean invoke(Map.Entry map$Entry0) {
        Object object0 = map$Entry0.getKey();
        Y0 y00 = (Y0)map$Entry0.getValue();
        int v = g0.access$getPostLookaheadComposedSlotIds$p(g0.this).indexOf(object0);
        if(v >= 0 && v < g0.access$getCurrentPostLookaheadIndex$p(g0.this)) {
            return false;
        }
        y00.dispose();
        return true;
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(((Map.Entry)object0));
    }
}

