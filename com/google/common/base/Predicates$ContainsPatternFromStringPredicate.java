package com.google.common.base;

class Predicates.ContainsPatternFromStringPredicate extends Predicates.ContainsPatternPredicate {
    private static final long serialVersionUID;

    public Predicates.ContainsPatternFromStringPredicate(String s) {
        j0.checkNotNull(s);
        super(i0.a.compile(s));
    }

    @Override  // com.google.common.base.Predicates$ContainsPatternPredicate
    public String toString() {
        return "Predicates.containsPattern(" + this.pattern.pattern() + ")";
    }
}

