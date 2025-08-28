package androidx.compose.ui.semantics;

import U7.p;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.s0;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\u0010\u0006\u001A\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00002\u000E\u0010\u0002\u001A\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00002\f\u0010\u0003\u001A\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "Landroidx/compose/ui/text/i;", "parentValue", "childValue", "invoke", "(Ljava/util/List;Ljava/util/List;)Ljava/util/List;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class SemanticsProperties.Text.1 extends Lambda implements p {
    public static final SemanticsProperties.Text.1 INSTANCE;

    static {
        SemanticsProperties.Text.1.INSTANCE = new SemanticsProperties.Text.1();
    }

    public SemanticsProperties.Text.1() {
        super(2);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((List)object0), ((List)object1));
    }

    public final List invoke(List list0, List list1) {
        if(list0 != null) {
            List list2 = s0.toMutableList(list0);
            if(list2 != null) {
                list2.addAll(list1);
                return list2;
            }
        }
        return list1;
    }
}

