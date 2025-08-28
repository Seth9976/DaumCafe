package com.google.gson.internal;

import com.google.gson.JsonIOException;

public final class n implements F {
    public final String a;

    public n(String s) {
        super();
        this.a = s;
    }

    @Override  // com.google.gson.internal.F
    public Object construct() {
        throw new JsonIOException(this.a);
    }
}

