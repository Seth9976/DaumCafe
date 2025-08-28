package com.kakao.sdk.common.json;

import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonToken;
import java.util.Date;
import kotlin.Metadata;
import v6.b;
import v6.c;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J#\u0010\t\u001A\u00020\b2\b\u0010\u0006\u001A\u0004\u0018\u00010\u00052\b\u0010\u0007\u001A\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001B\u0010\r\u001A\u0004\u0018\u00010\u00022\b\u0010\f\u001A\u0004\u0018\u00010\u000BH\u0016¢\u0006\u0004\b\r\u0010\u000E¨\u0006\u000F"}, d2 = {"Lcom/kakao/sdk/common/json/KakaoIntDateTypeAdapter;", "Lcom/google/gson/TypeAdapter;", "Ljava/util/Date;", "<init>", "()V", "Lv6/c;", "out", "value", "Lkotlin/L;", "write", "(Lv6/c;Ljava/util/Date;)V", "Lv6/b;", "in", "read", "(Lv6/b;)Ljava/util/Date;", "common_release"}, k = 1, mv = {1, 6, 0}, xi = 0x30)
public final class KakaoIntDateTypeAdapter extends TypeAdapter {
    public KakaoIntDateTypeAdapter() {
        super();
    }

    @Override  // com.google.gson.TypeAdapter
    public Object read(b b0) {
        return this.read(b0);
    }

    public Date read(b b0) {
        if((b0 == null ? null : b0.peek()) == JsonToken.NULL) {
            b0.nextNull();
            return null;
        }
        return (b0 == null ? null : b0.peek()) == JsonToken.NUMBER ? new Date(b0.nextLong() * 1000L) : null;
    }

    @Override  // com.google.gson.TypeAdapter
    public void write(c c0, Object object0) {
        this.write(c0, ((Date)object0));
    }

    public void write(c c0, Date date0) {
        if(date0 == null) {
            if(c0 != null) {
                c0.nullValue();
            }
            return;
        }
        if(c0 != null) {
            c0.value(date0.getTime() / 1000L);
        }
    }
}

