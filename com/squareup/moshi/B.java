package com.squareup.moshi;

public final class b extends f {
    @Override  // com.squareup.moshi.f
    public void toJson(h0 h00, Q q0, Object object0) {
        Object[] arr_object = new Object[this.f.length + 2];
        arr_object[0] = q0;
        arr_object[1] = object0;
        System.arraycopy(this.f, 0, arr_object, 2, this.f.length);
        try {
            this.d.invoke(this.c, arr_object);
        }
        catch(IllegalAccessException unused_ex) {
            throw new AssertionError();
        }
    }
}

