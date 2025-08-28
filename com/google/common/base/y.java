package com.google.common.base;

import java.io.IOException;
import java.util.Iterator;
import java.util.Map.Entry;
import java.util.Map;

public final class Y {
    public final Z a;
    public final String b;

    public Y(Z z0, String s) {
        super();
        this.a = z0;
        this.b = (String)j0.checkNotNull(s);
    }

    public Appendable appendTo(Appendable appendable0, Iterable iterable0) {
        return this.appendTo(appendable0, iterable0.iterator());
    }

    public Appendable appendTo(Appendable appendable0, Iterator iterator0) {
        j0.checkNotNull(appendable0);
        if(iterator0.hasNext()) {
            Object object0 = iterator0.next();
            Object object1 = ((Map.Entry)object0).getKey();
            Z z0 = this.a;
            appendable0.append(z0.a(object1));
            String s = this.b;
            appendable0.append(s);
            appendable0.append(z0.a(((Map.Entry)object0).getValue()));
            while(iterator0.hasNext()) {
                appendable0.append(z0.a);
                Object object2 = iterator0.next();
                appendable0.append(z0.a(((Map.Entry)object2).getKey()));
                appendable0.append(s);
                appendable0.append(z0.a(((Map.Entry)object2).getValue()));
            }
        }
        return appendable0;
    }

    public Appendable appendTo(Appendable appendable0, Map map0) {
        return this.appendTo(appendable0, map0.entrySet());
    }

    public StringBuilder appendTo(StringBuilder stringBuilder0, Iterable iterable0) {
        return this.appendTo(stringBuilder0, iterable0.iterator());
    }

    public StringBuilder appendTo(StringBuilder stringBuilder0, Iterator iterator0) {
        try {
            this.appendTo(stringBuilder0, iterator0);
            return stringBuilder0;
        }
        catch(IOException iOException0) {
            throw new AssertionError(iOException0);
        }
    }

    public StringBuilder appendTo(StringBuilder stringBuilder0, Map map0) {
        return this.appendTo(stringBuilder0, map0.entrySet());
    }

    public String join(Iterable iterable0) {
        return this.join(iterable0.iterator());
    }

    public String join(Iterator iterator0) {
        return this.appendTo(new StringBuilder(), iterator0).toString();
    }

    public String join(Map map0) {
        return this.join(map0.entrySet());
    }

    public Y useForNull(String s) {
        return new Y(this.a.useForNull(s), this.b);
    }
}

