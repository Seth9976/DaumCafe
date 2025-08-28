package com.google.gson.internal.bind;

import com.google.gson.TypeAdapter;
import com.google.gson.d;
import com.google.gson.v;
import u6.a;

class NumberTypeAdapter.1 implements v {
    public final NumberTypeAdapter b;

    public NumberTypeAdapter.1(NumberTypeAdapter numberTypeAdapter0) {
        super();
        this.b = numberTypeAdapter0;
    }

    @Override  // com.google.gson.v
    public TypeAdapter create(d d0, a a0) {
        return a0.getRawType() == Number.class ? this.b : null;
    }
}

