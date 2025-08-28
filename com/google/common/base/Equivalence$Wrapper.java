package com.google.common.base;

import androidx.compose.ui.contentcapture.a;
import java.io.Serializable;

public final class Equivalence.Wrapper implements Serializable {
    private final P equivalence;
    private final Object reference;
    private static final long serialVersionUID;

    private Equivalence.Wrapper(P p0, Object object0) {
        super();
        this.equivalence = (P)j0.checkNotNull(p0);
        this.reference = object0;
    }

    public Equivalence.Wrapper(P p0, Object object0, O o0) {
        this(p0, object0);
    }

    @Override
    public boolean equals(Object object0) {
        if(object0 == this) {
            return true;
        }
        return !(object0 instanceof Equivalence.Wrapper) || !this.equivalence.equals(((Equivalence.Wrapper)object0).equivalence) ? false : this.equivalence.equivalent(this.reference, ((Equivalence.Wrapper)object0).reference);
    }

    public Object get() {
        return this.reference;
    }

    @Override
    public int hashCode() {
        return this.equivalence.hash(this.reference);
    }

    @Override
    public String toString() {
        String s = String.valueOf(this.equivalence);
        String s1 = String.valueOf(this.reference);
        return a.n(s, s1.length() + (s.length() + 7), ".wrap(", s1, ")");
    }
}

