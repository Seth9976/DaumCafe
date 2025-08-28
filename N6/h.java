package n6;

import G5.c;
import G5.p;
import android.content.Context;

public abstract class h {
    public static c create(String s, String s1) {
        return c.intoSet(new a(s, s1), e.class);
    }

    public static c fromContext(String s, g g0) {
        return c.intoSetBuilder(e.class).add(p.required(Context.class)).factory(new f(g0, 0, s)).build();
    }
}

