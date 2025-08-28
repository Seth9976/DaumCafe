package androidx.compose.ui.text;

import U7.l;
import androidx.compose.runtime.saveable.i;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u000E\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "Landroidx/compose/ui/text/q;", "invoke", "(Ljava/lang/Object;)Landroidx/compose/ui/text/q;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class SaversKt.LinkSaver.2 extends Lambda implements l {
    public static final SaversKt.LinkSaver.2 INSTANCE;

    static {
        SaversKt.LinkSaver.2.INSTANCE = new SaversKt.LinkSaver.2();
    }

    public SaversKt.LinkSaver.2() {
        super(1);
    }

    public final q invoke(Object object0) {
        A.checkNotNull(object0, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
        Object object1 = ((List)object0).get(0);
        String s = object1 == null ? null : ((String)object1);
        A.checkNotNull(s);
        Object object2 = ((List)object0).get(1);
        i i0 = Q.getTextLinkStylesSaver();
        if(A.areEqual(object2, Boolean.FALSE) && !(i0 instanceof v)) {
            return new q(s, null, null, 4, null);
        }
        return object2 == null ? new q(s, null, null, 4, null) : new q(s, ((b0)i0.restore(object2)), null, 4, null);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(object0);
    }
}

