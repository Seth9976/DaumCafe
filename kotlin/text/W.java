package kotlin.text;

import java.util.List;
import kotlin.jvm.internal.A;

public final class w {
    public final x a;

    public w(x x0) {
        A.checkNotNullParameter(x0, "match");
        super();
        this.a = x0;
    }

    public final x getMatch() {
        return this.a;
    }

    public final List toList() {
        return ((kotlin.text.A)this.a).getGroupValues().subList(1, ((kotlin.text.A)this.a).getGroupValues().size());
    }
}

