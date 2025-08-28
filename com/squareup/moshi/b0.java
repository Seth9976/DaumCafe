package com.squareup.moshi;

import java.lang.reflect.Type;
import java.util.Map.Entry;
import java.util.Map;

public final class b0 extends C {
    public static final B FACTORY;
    public final C a;
    public final C b;

    static {
        b0.FACTORY = new a0();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public b0(h0 h00, Type type0, Type type1) {
        super();
        this.a = h00.adapter(type0);
        this.b = h00.adapter(type1);
    }

    @Override  // com.squareup.moshi.C
    public Object fromJson(H h0) {
        return this.fromJson(h0);
    }

    public Map fromJson(H h0) {
        Map map0 = new LinkedHashTreeMap();
        h0.beginObject();
        while(h0.hasNext()) {
            h0.promoteNameToValue();
            Object object0 = this.a.fromJson(h0);
            Object object1 = this.b.fromJson(h0);
            Object object2 = ((LinkedHashTreeMap)map0).put(object0, object1);
            if(object2 != null) {
                throw new JsonDataException("Map key \'" + object0 + "\' has multiple values at path " + h0.getPath() + ": " + object2 + " and " + object1);
            }
            if(false) {
                break;
            }
        }
        h0.endObject();
        return map0;
    }

    @Override  // com.squareup.moshi.C
    public void toJson(Q q0, Object object0) {
        this.toJson(q0, ((Map)object0));
    }

    public void toJson(Q q0, Map map0) {
        q0.beginObject();
        for(Object object0: map0.entrySet()) {
            if(((Map.Entry)object0).getKey() == null) {
                throw new JsonDataException("Map key is null at " + q0.getPath());
            }
            q0.promoteValueToName();
            Object object1 = ((Map.Entry)object0).getKey();
            this.a.toJson(q0, object1);
            Object object2 = ((Map.Entry)object0).getValue();
            this.b.toJson(q0, object2);
        }
        q0.endObject();
    }

    @Override
    public String toString() {
        return "JsonAdapter(" + this.a + "=" + this.b + ")";
    }
}

