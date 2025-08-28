package androidx.compose.ui.text.input;

import U7.p;
import androidx.compose.runtime.saveable.l;
import androidx.compose.ui.text.Q;
import kotlin.Metadata;
import kotlin.collections.h0;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\u0006\u001A\u0004\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0002\u001A\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/runtime/saveable/l;", "Landroidx/compose/ui/text/input/Y;", "it", "", "invoke", "(Landroidx/compose/runtime/saveable/l;Landroidx/compose/ui/text/input/Y;)Ljava/lang/Object;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class TextFieldValue.Companion.Saver.1 extends Lambda implements p {
    public static final TextFieldValue.Companion.Saver.1 INSTANCE;

    static {
        TextFieldValue.Companion.Saver.1.INSTANCE = new TextFieldValue.Companion.Saver.1();
    }

    public TextFieldValue.Companion.Saver.1() {
        super(2);
    }

    public final Object invoke(l l0, Y y0) {
        return h0.arrayListOf(new Object[]{Q.save(y0.getAnnotatedString(), Q.getAnnotatedStringSaver(), l0), Q.save(androidx.compose.ui.text.h0.box-impl(y0.getSelection-d9O1mEE()), Q.getSaver(androidx.compose.ui.text.h0.Companion), l0)});
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((l)object0), ((Y)object1));
    }
}

