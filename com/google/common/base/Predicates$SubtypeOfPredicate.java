package com.google.common.base;

import androidx.compose.ui.contentcapture.a;
import java.io.Serializable;

class Predicates.SubtypeOfPredicate implements k0, Serializable {
    private final Class clazz;
    private static final long serialVersionUID;

    private Predicates.SubtypeOfPredicate(Class class0) {
        super();
        this.clazz = (Class)j0.checkNotNull(class0);
    }

    public Predicates.SubtypeOfPredicate(Class class0, l0 l00) {
        this(class0);
    }

    public boolean apply(Class class0) {
        return this.clazz.isAssignableFrom(class0);
    }

    @Override  // com.google.common.base.k0
    public boolean apply(Object object0) {
        return this.apply(((Class)object0));
    }

    @Override  // com.google.common.base.k0
    public boolean equals(Object object0) {
        return object0 instanceof Predicates.SubtypeOfPredicate && this.clazz == ((Predicates.SubtypeOfPredicate)object0).clazz;
    }

    @Override
    public int hashCode() {
        return this.clazz.hashCode();
    }

    @Override
    public String toString() {
        String s = this.clazz.getName();
        return a.i(s.length() + 22, "Predicates.subtypeOf(", s, ")");
    }
}

