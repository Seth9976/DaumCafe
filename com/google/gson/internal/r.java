package com.google.gson.internal;

import com.google.gson.JsonIOException;

public final class r implements F {
    public final String a;

    public r(String s) {
        super();
        this.a = s;
    }

    @Override  // com.google.gson.internal.F
    public Object construct() {
        throw new JsonIOException(this.a);
    }
}

