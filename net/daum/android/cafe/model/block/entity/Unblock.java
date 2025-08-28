package net.daum.android.cafe.model.block.entity;

import androidx.compose.animation.j0;
import androidx.compose.ui.contentcapture.a;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000E\n\u0002\b\r\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001F\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\u0006\u0010\u0005\u001A\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001A\u00020\u0003HÆ\u0003J\t\u0010\r\u001A\u00020\u0003HÆ\u0003J\t\u0010\u000E\u001A\u00020\u0003HÆ\u0003J\'\u0010\u000F\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00032\b\b\u0002\u0010\u0005\u001A\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001A\u00020\u00112\b\u0010\u0012\u001A\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001A\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001A\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\t¨\u0006\u0016"}, d2 = {"Lnet/daum/android/cafe/model/block/entity/Unblock;", "", "grpId", "", "userId", "blockId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getGrpId", "()Ljava/lang/String;", "getUserId", "getBlockId", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class Unblock {
    public static final int $stable;
    private final String blockId;
    private final String grpId;
    private final String userId;

    public Unblock(String s, String s1, String s2) {
        A.checkNotNullParameter(s, "grpId");
        A.checkNotNullParameter(s1, "userId");
        A.checkNotNullParameter(s2, "blockId");
        super();
        this.grpId = s;
        this.userId = s1;
        this.blockId = s2;
    }

    public final String component1() {
        return this.grpId;
    }

    public final String component2() {
        return this.userId;
    }

    public final String component3() {
        return this.blockId;
    }

    public final Unblock copy(String s, String s1, String s2) {
        A.checkNotNullParameter(s, "grpId");
        A.checkNotNullParameter(s1, "userId");
        A.checkNotNullParameter(s2, "blockId");
        return new Unblock(s, s1, s2);
    }

    public static Unblock copy$default(Unblock unblock0, String s, String s1, String s2, int v, Object object0) {
        if((v & 1) != 0) {
            s = unblock0.grpId;
        }
        if((v & 2) != 0) {
            s1 = unblock0.userId;
        }
        if((v & 4) != 0) {
            s2 = unblock0.blockId;
        }
        return unblock0.copy(s, s1, s2);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof Unblock)) {
            return false;
        }
        if(!A.areEqual(this.grpId, ((Unblock)object0).grpId)) {
            return false;
        }
        return A.areEqual(this.userId, ((Unblock)object0).userId) ? A.areEqual(this.blockId, ((Unblock)object0).blockId) : false;
    }

    public final String getBlockId() {
        return this.blockId;
    }

    public final String getGrpId() {
        return this.grpId;
    }

    public final String getUserId() {
        return this.userId;
    }

    @Override
    public int hashCode() {
        return this.blockId.hashCode() + j0.e(this.grpId.hashCode() * 0x1F, 0x1F, this.userId);
    }

    @Override
    public String toString() {
        return j0.r(a.w("Unblock(grpId=", this.grpId, ", userId=", this.userId, ", blockId="), this.blockId, ")");
    }
}

