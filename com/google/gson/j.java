package com.google.gson;

public final class j extends i {
    public static final j INSTANCE;

    static {
        j.INSTANCE = new j();
    }

    @Deprecated
    public j() {
        super();
    }

    @Override  // com.google.gson.i
    public i deepCopy() {
        return this.deepCopy();
    }

    public j deepCopy() {
        return j.INSTANCE;
    }

    @Override
    public boolean equals(Object object0) {
        return object0 instanceof j;
    }

    @Override
    public int hashCode() {
        return j.class.hashCode();
    }
}

