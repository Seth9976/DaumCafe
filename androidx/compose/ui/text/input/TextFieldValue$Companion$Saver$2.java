package androidx.compose.ui.text.input;

import U7.l;
import androidx.compose.ui.text.Q;
import androidx.compose.ui.text.h0;
import androidx.compose.ui.text.i;
import androidx.compose.ui.text.v;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u000E\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "Landroidx/compose/ui/text/input/Y;", "invoke", "(Ljava/lang/Object;)Landroidx/compose/ui/text/input/Y;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class TextFieldValue.Companion.Saver.2 extends Lambda implements l {
    public static final TextFieldValue.Companion.Saver.2 INSTANCE;

    static {
        TextFieldValue.Companion.Saver.2.INSTANCE = new TextFieldValue.Companion.Saver.2();
    }

    public TextFieldValue.Companion.Saver.2() {
        super(1);
    }

    public final Y invoke(Object object0) {
        i i1;
        A.checkNotNull(object0, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
        Object object1 = ((List)object0).get(0);
        androidx.compose.runtime.saveable.i i0 = Q.getAnnotatedStringSaver();
        h0 h00 = null;
        if(A.areEqual(object1, Boolean.FALSE) && !(i0 instanceof v)) {
            i1 = null;
        }
        else if(object1 != null) {
            i1 = (i)i0.restore(object1);
        }
        else {
            i1 = null;
        }
        A.checkNotNull(i1);
        Object object2 = ((List)object0).get(1);
        androidx.compose.runtime.saveable.i i2 = Q.getSaver(h0.Companion);
        if((!A.areEqual(object2, Boolean.FALSE) || i2 instanceof v) && object2 != null) {
            h00 = (h0)i2.restore(object2);
        }
        A.checkNotNull(h00);
        return new Y(i1, h00.unbox-impl(), null, 4, null);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(object0);
    }
}

