package com.google.gson.internal;

import com.google.gson.JsonIOException;

public final class o implements F {
    public final String a;

    public o(String s) {
        super();
        this.a = s;
    }

    @Override  // com.google.gson.internal.F
    public Object construct() {
        throw new JsonIOException(this.a);
    }
}

