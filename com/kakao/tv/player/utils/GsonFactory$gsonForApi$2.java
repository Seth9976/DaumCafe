package com.kakao.tv.player.utils;

import U7.a;
import android.graphics.drawable.Drawable;
import com.google.gson.b;
import com.google.gson.d;
import com.google.gson.e;
import com.kakao.tv.player.gson.CollectionTypeAdapter;
import com.kakao.tv.player.gson.GsonExclude;
import java.util.Collection;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0004\u001A\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lcom/google/gson/d;", "kotlin.jvm.PlatformType", "invoke", "()Lcom/google/gson/d;", "<anonymous>"}, k = 3, mv = {1, 4, 1})
final class GsonFactory.gsonForApi.2 extends Lambda implements a {
    public static final GsonFactory.gsonForApi.2 INSTANCE;

    static {
        GsonFactory.gsonForApi.2.INSTANCE = new GsonFactory.gsonForApi.2();
    }

    public GsonFactory.gsonForApi.2() {
        super(0);
    }

    public final d invoke() {
        e e0 = new e().setExclusionStrategies(new com.google.gson.a[]{new com.kakao.tv.player.utils.GsonFactory.gsonForApi.2.1()});
        CollectionTypeAdapter collectionTypeAdapter0 = new CollectionTypeAdapter();
        return e0.registerTypeAdapter(Collection.class, collectionTypeAdapter0).excludeFieldsWithModifiers(new int[]{8, 0x80, 0x40}).serializeNulls().create();

        @Metadata(d1 = {"\u0000\u001F\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001A\u00020\u00042\u0006\u0010\u0003\u001A\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001B\u0010\t\u001A\u00020\u00042\n\u0010\b\u001A\u0006\u0012\u0002\b\u00030\u0007H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000B"}, d2 = {"com/kakao/tv/player/utils/GsonFactory$gsonForApi$2$1", "Lcom/google/gson/a;", "Lcom/google/gson/b;", "f", "", "shouldSkipField", "(Lcom/google/gson/b;)Z", "Ljava/lang/Class;", "clazz", "shouldSkipClass", "(Ljava/lang/Class;)Z", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
        public final class com.kakao.tv.player.utils.GsonFactory.gsonForApi.2.1 implements com.google.gson.a {
            public com.kakao.tv.player.utils.GsonFactory.gsonForApi.2.1() {
                super();
            }

            @Override  // com.google.gson.a
            public boolean shouldSkipClass(Class class0) {
                A.checkNotNullParameter(class0, "clazz");
                return A.areEqual(Drawable.class, class0);
            }

            @Override  // com.google.gson.a
            public boolean shouldSkipField(b b0) {
                A.checkNotNullParameter(b0, "f");
                return KotlinUtils.isNotNull(b0.getAnnotation(GsonExclude.class));
            }
        }

    }

    @Override  // U7.a
    public Object invoke() {
        return this.invoke();
    }
}

