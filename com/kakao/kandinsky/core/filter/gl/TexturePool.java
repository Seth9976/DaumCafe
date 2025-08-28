package com.kakao.kandinsky.core.filter.gl;

import U7.p;
import com.kakao.kandinsky.core.filter.core.Texture;
import com.kakao.kandinsky.utils.Logger;
import java.util.LinkedHashMap;
import java.util.Map.Entry;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.v;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000B\n\u0002\b\b\n\u0002\u0010%\n\u0002\b\u0005\b\u0000\u0018\u0000 #*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003:\u0001#B!\u0012\u0018\u0010\u0006\u001A\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\f\u001A\u000E\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000B0\n2\u0006\u0010\t\u001A\u00020\u0005H\u0002¢\u0006\u0004\b\f\u0010\rJ\u001D\u0010\u0010\u001A\u00028\u00002\u0006\u0010\u000E\u001A\u00020\u00052\u0006\u0010\u000F\u001A\u00020\u0005¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0014\u001A\u00020\u00132\u0006\u0010\u0012\u001A\u00028\u0000¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0017\u001A\u00020\u00162\u0006\u0010\u0012\u001A\u00028\u0000¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001A\u00020\u0013¢\u0006\u0004\b\u0019\u0010\u001AJ\r\u0010\u001B\u001A\u00020\u0013¢\u0006\u0004\b\u001B\u0010\u001AR)\u0010\u0006\u001A\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00028\u00000\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001C\u001A\u0004\b\u001D\u0010\u001ER,\u0010 \u001A\u001A\u0012\u0004\u0012\u00020\u0005\u0012\u0010\u0012\u000E\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000B0\n0\u001F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R&\u0010\"\u001A\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000B0\u001F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010!¨\u0006$"}, d2 = {"Lcom/kakao/kandinsky/core/filter/gl/TexturePool;", "Lcom/kakao/kandinsky/core/filter/core/Texture;", "T", "", "Lkotlin/Function2;", "", "createTexture", "<init>", "(LU7/p;)V", "key", "Lkotlin/collections/v;", "Lcom/kakao/kandinsky/core/filter/gl/RetainedTexture;", "getAvailable", "(I)Lkotlin/collections/v;", "width", "height", "get", "(II)Lcom/kakao/kandinsky/core/filter/core/Texture;", "texture", "Lkotlin/L;", "retain", "(Lcom/kakao/kandinsky/core/filter/core/Texture;)V", "", "release", "(Lcom/kakao/kandinsky/core/filter/core/Texture;)Z", "clear", "()V", "log", "LU7/p;", "getCreateTexture", "()LU7/p;", "", "availableList", "Ljava/util/Map;", "inUses", "Companion", "filter_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class TexturePool {
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0005\u001A\u00020\u00042\u0006\u0010\u0006\u001A\u00020\u00042\u0006\u0010\u0007\u001A\u00020\u0004R\u000E\u0010\u0003\u001A\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/kakao/kandinsky/core/filter/gl/TexturePool$Companion;", "", "()V", "INITIAL_CAPACITY", "", "pairing", "k1", "k2", "filter_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        public final int pairing(int v, int v1) [...] // Inlined contents
    }

    public static final Companion Companion = null;
    public static final int INITIAL_CAPACITY = 30;
    private final Map availableList;
    private final p createTexture;
    private final Map inUses;

    static {
        TexturePool.Companion = new Companion(null);
    }

    public TexturePool(p p0) {
        A.checkNotNullParameter(p0, "createTexture");
        super();
        this.createTexture = p0;
        this.availableList = new LinkedHashMap();
        this.inUses = new LinkedHashMap();
    }

    public final void clear() {
        for(Object object0: this.availableList.entrySet()) {
            for(Object object1: ((v)((Map.Entry)object0).getValue())) {
                ((RetainedTexture)object1).getTexture().delete();
            }
        }
        for(Object object2: this.inUses.entrySet()) {
            ((RetainedTexture)((Map.Entry)object2).getValue()).getTexture().delete();
        }
        this.availableList.clear();
        this.inUses.clear();
    }

    public final Texture get(int v, int v1) {
        RetainedTexture retainedTexture0 = (RetainedTexture)this.getAvailable((v + v1 + 1) * (v + v1) / 2 + v1).removeFirstOrNull();
        if(retainedTexture0 == null) {
            retainedTexture0 = new RetainedTexture(((Texture)this.createTexture.invoke(v, v1)), 0, 2, null);
        }
        retainedTexture0.init();
        Texture texture0 = retainedTexture0.getTexture();
        Integer integer0 = texture0.getId();
        this.inUses.put(integer0, retainedTexture0);
        return texture0;
    }

    private final v getAvailable(int v) {
        Map map0 = this.availableList;
        Integer integer0 = v;
        Object object0 = map0.get(integer0);
        if(object0 == null) {
            object0 = new v(30);
            map0.put(integer0, object0);
        }
        return (v)object0;
    }

    public final p getCreateTexture() {
        return this.createTexture;
    }

    public final void log() {
        Logger.INSTANCE.log("availableList size = " + this.availableList.size());
        for(Object object0: this.availableList.entrySet()) {
            int v = ((Number)((Map.Entry)object0).getKey()).intValue();
            v v1 = (v)((Map.Entry)object0).getValue();
            Logger.INSTANCE.log("availableList key = " + v + ", list size = " + v1.size());
            for(Object object1: v1) {
                int v2 = ((RetainedTexture)object1).getTexture().getId();
                int v3 = ((RetainedTexture)object1).getTexture().getWidth();
                Logger.INSTANCE.log("available " + ((RetainedTexture)object1) + " id=" + v2 + ", width=" + v3);
            }
        }
        Logger.INSTANCE.log("inUses size = " + this.inUses.size());
        for(Object object2: this.inUses.entrySet()) {
            int v4 = ((Number)((Map.Entry)object2).getKey()).intValue();
            RetainedTexture retainedTexture0 = (RetainedTexture)((Map.Entry)object2).getValue();
            int v5 = retainedTexture0.getTexture().getId();
            int v6 = retainedTexture0.getTexture().getWidth();
            Logger.INSTANCE.log("inUse " + v4 + ", retaine=" + retainedTexture0 + ", id=" + v5 + ", width=" + v6);
        }
    }

    public final boolean release(Texture texture0) {
        A.checkNotNullParameter(texture0, "texture");
        Integer integer0 = texture0.getId();
        RetainedTexture retainedTexture0 = (RetainedTexture)this.inUses.get(integer0);
        if(retainedTexture0 != null) {
            if(retainedTexture0.dec() <= 0) {
                Integer integer1 = texture0.getId();
                this.inUses.remove(integer1);
                int v = texture0.getWidth();
                int v1 = texture0.getHeight();
                this.getAvailable((v + v1 + 1) * (v + v1) / 2 + v1).addFirst(retainedTexture0);
            }
            return true;
        }
        int v2 = texture0.getId();
        Logger.INSTANCE.error("RetainableTexturePool::release - Invalid Texture " + v2);
        return false;
    }

    public final void retain(Texture texture0) {
        A.checkNotNullParameter(texture0, "texture");
        Integer integer0 = texture0.getId();
        RetainedTexture retainedTexture0 = (RetainedTexture)this.inUses.get(integer0);
        if(retainedTexture0 != null) {
            retainedTexture0.inc();
            return;
        }
        Logger.INSTANCE.error("RetainableTexturePool::retain - Invalid Texture " + texture0);
    }
}

