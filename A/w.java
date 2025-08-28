package a;

import U7.l;
import com.kakao.kandinsky.selector.SelectorEvent.MultipleSelector;
import com.kakao.kandinsky.selector.SelectorEvent;
import java.util.List;
import kotlin.L;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

public final class w extends Lambda implements l {
    public final SelectorEvent a;

    public w(SelectorEvent selectorEvent0) {
        this.a = selectorEvent0;
        super(1);
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        A.checkNotNullParameter(((List)object0), "it");
        ((MultipleSelector)this.a).getOnSelect().invoke(((List)object0));
        return L.INSTANCE;
    }
}

