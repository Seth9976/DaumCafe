package a;

import U7.l;
import com.kakao.kandinsky.selector.SelectorEvent.SingleSelector;
import com.kakao.kandinsky.selector.SelectorEvent;
import kotlin.L;
import kotlin.jvm.internal.Lambda;

public final class v extends Lambda implements l {
    public final SelectorEvent a;

    public v(SelectorEvent selectorEvent0) {
        this.a = selectorEvent0;
        super(1);
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        ((SingleSelector)this.a).getOnSelect().invoke(((Number)object0).intValue());
        return L.INSTANCE;
    }
}

