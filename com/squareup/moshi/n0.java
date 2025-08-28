package com.squareup.moshi;

import androidx.compose.ui.contentcapture.a;

public final class n0 extends C {
    public Character fromJson(H h0) {
        String s = h0.nextString();
        if(s.length() > 1) {
            throw new JsonDataException(a.q("Expected a char but was ", "\"" + s + '\"', " at path ", h0.getPath()));
        }
        return Character.valueOf(s.charAt(0));
    }

    @Override  // com.squareup.moshi.C
    public Object fromJson(H h0) {
        return this.fromJson(h0);
    }

    public void toJson(Q q0, Character character0) {
        q0.value(character0.toString());
    }

    @Override  // com.squareup.moshi.C
    public void toJson(Q q0, Object object0) {
        this.toJson(q0, ((Character)object0));
    }

    @Override
    public String toString() {
        return "JsonAdapter(Character)";
    }
}

