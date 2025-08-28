package androidx.compose.foundation;

import U7.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u000E\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u0010\u0000\u001A\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "Landroidx/compose/foundation/ScrollState;", "it", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 0x30)
final class ScrollState.Companion.Saver.2 extends Lambda implements l {
    public static final ScrollState.Companion.Saver.2 INSTANCE;

    static {
        ScrollState.Companion.Saver.2.INSTANCE = new ScrollState.Companion.Saver.2();
    }

    public ScrollState.Companion.Saver.2() {
        super(1);
    }

    public final ScrollState invoke(int v) {
        return new ScrollState(v);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(((Number)object0).intValue());
    }
}

