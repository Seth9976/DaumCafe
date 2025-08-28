package net.daum.android.cafe.model;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001A\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001A\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001A\u00020\u00032\b\u0010\u000B\u001A\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001A\u00020\u000EHÖ\u0001J\t\u0010\u000F\u001A\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lnet/daum/android/cafe/model/CafeChat;", "Ljava/io/Serializable;", "useChat", "", "<init>", "(Z)V", "getUseChat", "()Z", "component1", "copy", "equals", "other", "", "hashCode", "", "toString", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class CafeChat implements Serializable {
    public static final int $stable;
    private final boolean useChat;

    public CafeChat() {
        this(false, 1, null);
    }

    public CafeChat(boolean z) {
        super();
        this.useChat = z;
    }

    public CafeChat(boolean z, int v, s s0) {
        if((v & 1) != 0) {
            z = false;
        }
        this(z);
    }

    public final boolean component1() {
        return this.useChat;
    }

    public final CafeChat copy(boolean z) {
        return new CafeChat(z);
    }

    public static CafeChat copy$default(CafeChat cafeChat0, boolean z, int v, Object object0) {
        if((v & 1) != 0) {
            z = cafeChat0.useChat;
        }
        return cafeChat0.copy(z);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof CafeChat ? this.useChat == ((CafeChat)object0).useChat : false;
    }

    public final boolean getUseChat() {
        return this.useChat;
    }

    @Override
    public int hashCode() {
        return Boolean.hashCode(this.useChat);
    }

    @Override
    public String toString() {
        return "CafeChat(useChat=" + this.useChat + ")";
    }
}

