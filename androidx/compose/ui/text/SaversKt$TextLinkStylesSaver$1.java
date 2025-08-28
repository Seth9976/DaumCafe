package androidx.compose.ui.text;

import U7.p;
import androidx.compose.runtime.saveable.l;
import kotlin.Metadata;
import kotlin.collections.h0;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\u0006\u001A\u0004\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0002\u001A\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/runtime/saveable/l;", "Landroidx/compose/ui/text/b0;", "it", "", "invoke", "(Landroidx/compose/runtime/saveable/l;Landroidx/compose/ui/text/b0;)Ljava/lang/Object;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class SaversKt.TextLinkStylesSaver.1 extends Lambda implements p {
    public static final SaversKt.TextLinkStylesSaver.1 INSTANCE;

    static {
        SaversKt.TextLinkStylesSaver.1.INSTANCE = new SaversKt.TextLinkStylesSaver.1();
    }

    public SaversKt.TextLinkStylesSaver.1() {
        super(2);
    }

    public final Object invoke(l l0, b0 b00) {
        return h0.arrayListOf(new Object[]{Q.save(b00.getStyle(), Q.getSpanStyleSaver(), l0), Q.save(b00.getFocusedStyle(), Q.getSpanStyleSaver(), l0), Q.save(b00.getHoveredStyle(), Q.getSpanStyleSaver(), l0), Q.save(b00.getPressedStyle(), Q.getSpanStyleSaver(), l0)});
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((l)object0), ((b0)object1));
    }
}

