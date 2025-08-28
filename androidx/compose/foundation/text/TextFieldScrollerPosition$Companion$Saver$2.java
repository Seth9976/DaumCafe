package androidx.compose.foundation.text;

import U7.l;
import androidx.compose.foundation.gestures.Orientation;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001A\u0004\u0018\u00010\u00032\f\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "", "restored", "Landroidx/compose/foundation/text/a0;", "invoke", "(Ljava/util/List;)Landroidx/compose/foundation/text/a0;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class TextFieldScrollerPosition.Companion.Saver.2 extends Lambda implements l {
    public static final TextFieldScrollerPosition.Companion.Saver.2 INSTANCE;

    static {
        TextFieldScrollerPosition.Companion.Saver.2.INSTANCE = new TextFieldScrollerPosition.Companion.Saver.2();
    }

    public TextFieldScrollerPosition.Companion.Saver.2() {
        super(1);
    }

    public final a0 invoke(List list0) {
        Object object0 = list0.get(1);
        A.checkNotNull(object0, "null cannot be cast to non-null type kotlin.Boolean");
        Object object1 = list0.get(0);
        A.checkNotNull(object1, "null cannot be cast to non-null type kotlin.Float");
        return new a0((((Boolean)object0).booleanValue() ? Orientation.Vertical : Orientation.Horizontal), ((float)(((Float)object1))));
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(((List)object0));
    }
}

