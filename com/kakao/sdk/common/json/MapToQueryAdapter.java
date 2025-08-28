package com.kakao.sdk.common.json;

import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonToken;
import com.kakao.sdk.common.util.Utility;
import java.util.Map;
import kotlin.Metadata;
import v6.b;
import v6.c;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u0014\u0012\u0010\u0012\u000E\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J/\u0010\n\u001A\u00020\t2\b\u0010\u0007\u001A\u0004\u0018\u00010\u00062\u0014\u0010\b\u001A\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000BJ\'\u0010\u000E\u001A\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\b\u0010\r\u001A\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000E\u0010\u000F¨\u0006\u0010"}, d2 = {"Lcom/kakao/sdk/common/json/MapToQueryAdapter;", "Lcom/google/gson/TypeAdapter;", "", "", "<init>", "()V", "Lv6/c;", "out", "value", "Lkotlin/L;", "write", "(Lv6/c;Ljava/util/Map;)V", "Lv6/b;", "in", "read", "(Lv6/b;)Ljava/util/Map;", "common_release"}, k = 1, mv = {1, 6, 0}, xi = 0x30)
public final class MapToQueryAdapter extends TypeAdapter {
    public MapToQueryAdapter() {
        super();
    }

    @Override  // com.google.gson.TypeAdapter
    public Object read(b b0) {
        return this.read(b0);
    }

    public Map read(b b0) {
        String s = null;
        if((b0 == null ? null : b0.peek()) == JsonToken.NULL) {
            b0.nextNull();
            return null;
        }
        if(b0 != null) {
            s = b0.nextString();
        }
        return Utility.INSTANCE.parseQuery(s);
    }

    @Override  // com.google.gson.TypeAdapter
    public void write(c c0, Object object0) {
        this.write(c0, ((Map)object0));
    }

    public void write(c c0, Map map0) {
        if(map0 == null) {
            if(c0 != null) {
                c0.nullValue();
            }
            return;
        }
        String s = Utility.INSTANCE.buildQuery(map0);
        if(c0 != null) {
            c0.value(s);
        }
    }
}

