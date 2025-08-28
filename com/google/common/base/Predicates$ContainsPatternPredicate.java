package com.google.common.base;

import java.io.Serializable;

class Predicates.ContainsPatternPredicate implements k0, Serializable {
    final K pattern;
    private static final long serialVersionUID;

    public Predicates.ContainsPatternPredicate(K k0) {
        super();
        this.pattern = (K)j0.checkNotNull(k0);
    }

    public boolean apply(CharSequence charSequence0) {
        return this.pattern.matcher(charSequence0).find();
    }

    @Override  // com.google.common.base.k0
    public boolean apply(Object object0) {
        return this.apply(((CharSequence)object0));
    }

    // 去混淆评级： 低(20)
    @Override  // com.google.common.base.k0
    public boolean equals(Object object0) {
        return object0 instanceof Predicates.ContainsPatternPredicate && d0.equal(this.pattern.pattern(), ((Predicates.ContainsPatternPredicate)object0).pattern.pattern()) && this.pattern.flags() == ((Predicates.ContainsPatternPredicate)object0).pattern.flags();
    }

    @Override
    public int hashCode() {
        return d0.hashCode(new Object[]{this.pattern.pattern(), this.pattern.flags()});
    }

    @Override
    public String toString() {
        return "Predicates.contains(" + c0.toStringHelper(this.pattern).add("pattern", this.pattern.pattern()).add("pattern.flags", this.pattern.flags()).toString() + ")";
    }
}

