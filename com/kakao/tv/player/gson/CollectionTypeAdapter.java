package com.kakao.tv.player.gson;

import com.google.gson.d;
import com.google.gson.g;
import com.google.gson.h;
import com.google.gson.i;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u001E\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J+\u0010\n\u001A\b\u0012\u0004\u0012\u00028\u00000\t\"\u0004\b\u0000\u0010\u00052\u0006\u0010\u0007\u001A\u00020\u00062\u0006\u0010\b\u001A\u00028\u0000H\u0002¢\u0006\u0004\b\n\u0010\u000BJ+\u0010\u0010\u001A\u0006\u0012\u0002\b\u00030\u00022\u0006\u0010\u0007\u001A\u00020\u00062\u0006\u0010\r\u001A\u00020\f2\u0006\u0010\u000F\u001A\u00020\u000EH\u0016¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/kakao/tv/player/gson/CollectionTypeAdapter;", "Lcom/google/gson/h;", "", "<init>", "()V", "T", "Lcom/google/gson/i;", "json", "type", "", "parseAsArrayList", "(Lcom/google/gson/i;Ljava/lang/Object;)Ljava/util/List;", "Ljava/lang/reflect/Type;", "typeOfT", "Lcom/google/gson/g;", "context", "deserialize", "(Lcom/google/gson/i;Ljava/lang/reflect/Type;Lcom/google/gson/g;)Ljava/util/Collection;", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public final class CollectionTypeAdapter implements h {
    public CollectionTypeAdapter() {
        super();
    }

    @Override  // com.google.gson.h
    public Object deserialize(i i0, Type type0, g g0) {
        return this.deserialize(i0, type0, g0);
    }

    public Collection deserialize(i i0, Type type0, g g0) {
        A.checkNotNullParameter(i0, "json");
        A.checkNotNullParameter(type0, "typeOfT");
        A.checkNotNullParameter(g0, "context");
        return this.parseAsArrayList(i0, ((ParameterizedType)type0).getActualTypeArguments()[0]);
    }

    private final List parseAsArrayList(i i0, Object object0) {
        List list0 = new ArrayList();
        d d0 = new d();
        for(Object object1: i0.getAsJsonArray()) {
            if(object0 == null) {
                throw new NullPointerException("null cannot be cast to non-null type java.lang.Class<*>");
            }
            ((ArrayList)list0).add(d0.fromJson(((i)object1), ((Class)object0)));
        }
        return list0;
    }
}

