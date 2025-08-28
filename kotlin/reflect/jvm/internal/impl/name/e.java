package kotlin.reflect.jvm.internal.impl.name;

import U7.l;

public final class e implements l {
    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(((String)object0));
    }

    public i invoke(String s) {
        return i.guessByFirstCharacter(s);
    }
}

