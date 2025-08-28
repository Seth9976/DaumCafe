package kotlin.text;

import U7.l;
import java.util.Iterator;
import kotlin.collections.w0;

public final class X implements w0 {
    public final CharSequence a;
    public final l b;

    public X(CharSequence charSequence0, l l0) {
        this.a = charSequence0;
        this.b = l0;
        super();
    }

    public Object keyOf(char c) {
        return this.b.invoke(Character.valueOf(c));
    }

    @Override  // kotlin.collections.w0
    public Object keyOf(Object object0) {
        return this.keyOf(((Character)object0).charValue());
    }

    @Override  // kotlin.collections.w0
    public Iterator sourceIterator() {
        return T.iterator(this.a);
    }
}

