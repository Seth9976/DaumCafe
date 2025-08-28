package com.kakao.keditor;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\b&\u0018\u0000 \u001F2\u00020\u0001:\u0001\u001FB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000F\u0010\u0005\u001A\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J!\u0010\u000B\u001A\u00020\n2\u0012\u0010\t\u001A\u000E\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u0007¢\u0006\u0004\b\u000B\u0010\fJ!\u0010\u000E\u001A\u00020\n2\u0012\u0010\r\u001A\u000E\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u0007¢\u0006\u0004\b\u000E\u0010\fJ\u0017\u0010\u0010\u001A\u00020\n2\u0006\u0010\u000F\u001A\u00020\bH\u0004¢\u0006\u0004\b\u0010\u0010\u0011J\u001D\u0010\u0013\u001A\u00020\b2\u0006\u0010\u000F\u001A\u00020\b2\u0006\u0010\u0012\u001A\u00020\b¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0015\u001A\u000E\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u0007¢\u0006\u0004\b\u0015\u0010\u0016R\u001A\u0010\u0017\u001A\u00020\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001A\u0004\b\u0019\u0010\u001AR.\u0010\u001B\u001A\u000E\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u00078\u0014@\u0014X\u0094\u000E¢\u0006\u0012\n\u0004\b\u001B\u0010\u001C\u001A\u0004\b\u001D\u0010\u0016\"\u0004\b\u001E\u0010\f¨\u0006 "}, d2 = {"Lcom/kakao/keditor/KeditorItem;", "", "<init>", "()V", "", "isEmpty", "()Z", "", "", "map", "Lkotlin/L;", "setBypassMap", "(Ljava/util/Map;)V", "leftValuesMap", "storeUnknownProperty", "key", "removeBypass", "(Ljava/lang/String;)V", "valueFromView", "getValueOrBypass", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "getBypassMap", "()Ljava/util/Map;", "type", "Ljava/lang/String;", "getType", "()Ljava/lang/String;", "bypassStored", "Ljava/util/Map;", "getBypassStored", "setBypassStored", "Companion", "keditor_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public abstract class KeditorItem {
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0015\u0010\u0003\u001A\u00020\u0004\"\n\b\u0000\u0010\u0005\u0018\u0001*\u00020\u0006H\u0086\b¨\u0006\u0007"}, d2 = {"Lcom/kakao/keditor/KeditorItem$Companion;", "", "()V", "type", "", "T", "Lcom/kakao/keditor/KeditorItem;", "keditor_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        public final String type() {
            A.reifiedOperationMarker(4, "T");
            return KeditorItemKt.type(KeditorItem.class);
        }
    }

    public static final Companion Companion;
    private Map bypassStored;
    private final String type;

    static {
        KeditorItem.Companion = new Companion(null);
    }

    public KeditorItem() {
        super();
        this.type = KeditorItemKt.type(this.getClass());
        this.bypassStored = new LinkedHashMap();
    }

    public final Map getBypassMap() {
        return this.getBypassStored();
    }

    public Map getBypassStored() {
        return this.bypassStored;
    }

    public String getType() {
        return this.type;
    }

    public final String getValueOrBypass(String s, String s1) {
        A.checkNotNullParameter(s, "key");
        A.checkNotNullParameter(s1, "valueFromView");
        Object object0 = this.getBypassStored().get(s);
        if(object0 != null) {
            String s2 = object0.toString();
            return s2 == null ? s1 : s2;
        }
        return s1;
    }

    public boolean isEmpty() {
        return false;
    }

    public final void removeBypass(String s) {
        A.checkNotNullParameter(s, "key");
        this.getBypassStored().remove(s);
    }

    public final void setBypassMap(Map map0) {
        A.checkNotNullParameter(map0, "map");
        this.setBypassStored(map0);
    }

    public void setBypassStored(Map map0) {
        A.checkNotNullParameter(map0, "<set-?>");
        this.bypassStored = map0;
    }

    public final void storeUnknownProperty(Map map0) {
        A.checkNotNullParameter(map0, "leftValuesMap");
        this.getBypassStored().putAll(map0);
    }
}

