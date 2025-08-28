package com.kakao.kemoticon;

import androidx.compose.animation.j0;
import androidx.compose.ui.contentcapture.a;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000E\n\u0002\b\f\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001D\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\u0006\u0010\u0005\u001A\u00020\u0003¢\u0006\u0002\u0010\u0006J\t\u0010\u000B\u001A\u00020\u0003HÆ\u0003J\t\u0010\f\u001A\u00020\u0003HÆ\u0003J\t\u0010\r\u001A\u00020\u0003HÆ\u0003J\'\u0010\u000E\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00032\b\b\u0002\u0010\u0005\u001A\u00020\u0003HÆ\u0001J\u0013\u0010\u000F\u001A\u00020\u00102\b\u0010\u0011\u001A\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001A\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001A\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\t\u0010\bR\u0011\u0010\u0005\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\n\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/kakao/kemoticon/Emoticon;", "", "packId", "", "id", "src", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getPackId", "getSrc", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "kemoticon_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class Emoticon {
    private final String id;
    private final String packId;
    private final String src;

    public Emoticon(String s, String s1, String s2) {
        A.checkNotNullParameter(s, "packId");
        A.checkNotNullParameter(s1, "id");
        A.checkNotNullParameter(s2, "src");
        super();
        this.packId = s;
        this.id = s1;
        this.src = s2;
    }

    public final String component1() {
        return this.packId;
    }

    public final String component2() {
        return this.id;
    }

    public final String component3() {
        return this.src;
    }

    public final Emoticon copy(String s, String s1, String s2) {
        A.checkNotNullParameter(s, "packId");
        A.checkNotNullParameter(s1, "id");
        A.checkNotNullParameter(s2, "src");
        return new Emoticon(s, s1, s2);
    }

    public static Emoticon copy$default(Emoticon emoticon0, String s, String s1, String s2, int v, Object object0) {
        if((v & 1) != 0) {
            s = emoticon0.packId;
        }
        if((v & 2) != 0) {
            s1 = emoticon0.id;
        }
        if((v & 4) != 0) {
            s2 = emoticon0.src;
        }
        return emoticon0.copy(s, s1, s2);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof Emoticon)) {
            return false;
        }
        if(!A.areEqual(this.packId, ((Emoticon)object0).packId)) {
            return false;
        }
        return A.areEqual(this.id, ((Emoticon)object0).id) ? A.areEqual(this.src, ((Emoticon)object0).src) : false;
    }

    public final String getId() {
        return this.id;
    }

    public final String getPackId() {
        return this.packId;
    }

    public final String getSrc() {
        return this.src;
    }

    @Override
    public int hashCode() {
        return this.src.hashCode() + j0.e(this.packId.hashCode() * 0x1F, 0x1F, this.id);
    }

    @Override
    public String toString() {
        return j0.r(a.w("Emoticon(packId=", this.packId, ", id=", this.id, ", src="), this.src, ")");
    }
}

