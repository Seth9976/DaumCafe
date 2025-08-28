package com.kakao.kandinsky.core.filter.gl;

import U7.l;
import com.kakao.kandinsky.utils.Logger;
import java.util.HashMap;
import java.util.Map.Entry;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001D\u0010\b\u001A\u00020\u00072\u0006\u0010\u0005\u001A\u00020\u00042\u0006\u0010\u0006\u001A\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001A\u00020\u000B2\u0006\u0010\n\u001A\u00020\u0007¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000E\u001A\u00020\u000B¢\u0006\u0004\b\u000E\u0010\u0003RH\u0010\u0013\u001A6\u0012\u0004\u0012\u00020\u0010\u0012\u0010\u0012\u000E\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00070\u00110\u000Fj\u001A\u0012\u0004\u0012\u00020\u0010\u0012\u0010\u0012\u000E\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00070\u0011`\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Lcom/kakao/kandinsky/core/filter/gl/ProgramCache;", "", "<init>", "()V", "", "vs", "fs", "Lcom/kakao/kandinsky/core/filter/gl/GLProgram;", "getProgram", "(Ljava/lang/String;Ljava/lang/String;)Lcom/kakao/kandinsky/core/filter/gl/GLProgram;", "program", "Lkotlin/L;", "evict", "(Lcom/kakao/kandinsky/core/filter/gl/GLProgram;)V", "release", "Ljava/util/HashMap;", "", "Lkotlin/Pair;", "Lkotlin/collections/HashMap;", "cache", "Ljava/util/HashMap;", "Companion", "filter_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class ProgramCache {
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000E\u0010\u0003\u001A\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/kakao/kandinsky/core/filter/gl/ProgramCache$Companion;", "", "()V", "MAX_CACHE_SIZE", "", "filter_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }
    }

    public static final Companion Companion = null;
    private static final int MAX_CACHE_SIZE = 50;
    private final HashMap cache;

    static {
        ProgramCache.Companion = new Companion(null);
    }

    public ProgramCache() {
        super();
        this.cache = new HashMap();
    }

    public final void evict(GLProgram gLProgram0) {
        A.checkNotNullParameter(gLProgram0, "program");
        int v = gLProgram0.getCacheKey();
        Pair pair0 = (Pair)this.cache.get(v);
        if(pair0 == null) {
            Logger.INSTANCE.error("cache does not contain program");
            return;
        }
        if(!A.areEqual(pair0.getSecond(), gLProgram0)) {
            Logger.INSTANCE.error("cache key is same but program instance is not same");
            return;
        }
        if(((Number)pair0.getFirst()).intValue() > 0) {
            Pair pair1 = new Pair(((int)(((Number)pair0.getFirst()).intValue() - 1)), pair0.getSecond());
            this.cache.put(v, pair1);
        }
    }

    public final GLProgram getProgram(String s, String s1) {
        A.checkNotNullParameter(s, "vs");
        A.checkNotNullParameter(s1, "fs");
        int v = GLProgram.Companion.cacheKey(s, s1);
        Pair pair0 = (Pair)this.cache.get(v);
        if(pair0 == null) {
            pair0 = new Pair(0, new GLProgram(s, s1));
        }
        GLProgram gLProgram0 = (GLProgram)pair0.component2();
        Pair pair1 = new Pair(((int)(((Number)pair0.component1()).intValue() + 1)), gLProgram0);
        this.cache.put(v, pair1);
        if(this.cache.size() > 50) {
            this.cache.entrySet().removeIf(new a(com.kakao.kandinsky.core.filter.gl.ProgramCache.getProgram.1.INSTANCE, 0));
        }
        return gLProgram0;

        @Metadata(d1 = {"\u0000\u001C\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\'\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001A\u00020\u00012\u001E\u0010\u0002\u001A\u001A\u0012\u0004\u0012\u00020\u0004\u0012\u0010\u0012\u000E\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\u00050\u0003H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"<anonymous>", "", "<name for destructuring parameter 0>", "", "", "Lkotlin/Pair;", "Lcom/kakao/kandinsky/core/filter/gl/GLProgram;", "invoke", "(Ljava/util/Map$Entry;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 9, 0}, xi = 0x30)
        final class com.kakao.kandinsky.core.filter.gl.ProgramCache.getProgram.1 extends Lambda implements l {
            public static final com.kakao.kandinsky.core.filter.gl.ProgramCache.getProgram.1 INSTANCE;

            static {
                com.kakao.kandinsky.core.filter.gl.ProgramCache.getProgram.1.INSTANCE = new com.kakao.kandinsky.core.filter.gl.ProgramCache.getProgram.1();
            }

            public com.kakao.kandinsky.core.filter.gl.ProgramCache.getProgram.1() {
                super(1);
            }

            public final Boolean invoke(Map.Entry map$Entry0) {
                A.checkNotNullParameter(map$Entry0, "<name for destructuring parameter 0>");
                Integer integer0 = (Integer)map$Entry0.getKey();
                return ((Number)((Pair)map$Entry0.getValue()).getFirst()).intValue() > 0 ? false : true;
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((Map.Entry)object0));
            }
        }

    }

    private static final boolean getProgram$lambda$0(l l0, Object object0) {
        A.checkNotNullParameter(l0, "$tmp0");
        return ((Boolean)l0.invoke(object0)).booleanValue();
    }

    public final void release() {
        for(Object object0: this.cache.entrySet()) {
            ((Number)((Map.Entry)object0).getKey()).intValue();
            Pair pair0 = (Pair)((Map.Entry)object0).getValue();
            ((Number)pair0.component1()).intValue();
            ((GLProgram)pair0.component2()).delete();
        }
        this.cache.clear();
    }
}

