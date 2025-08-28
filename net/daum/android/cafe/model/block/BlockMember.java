package net.daum.android.cafe.model.block;

import androidx.compose.animation.j0;
import androidx.compose.ui.contentcapture.a;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0010\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\'\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\u0006\u0010\u0005\u001A\u00020\u0003\u0012\u0006\u0010\u0006\u001A\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000E\u001A\u00020\u0003HÆ\u0003J\t\u0010\u000F\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001A\u00020\u0003HÆ\u0003J1\u0010\u0012\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00032\b\b\u0002\u0010\u0005\u001A\u00020\u00032\b\b\u0002\u0010\u0006\u001A\u00020\u0003HÆ\u0001J\u0013\u0010\u0013\u001A\u00020\u00142\b\u0010\u0015\u001A\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001A\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001A\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\nR\u0011\u0010\u0005\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lnet/daum/android/cafe/model/block/BlockMember;", "", "blockId", "", "nickname", "profileImage", "registerDate", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getBlockId", "()Ljava/lang/String;", "getNickname", "getProfileImage", "getRegisterDate", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class BlockMember {
    public static final int $stable;
    private final String blockId;
    private final String nickname;
    private final String profileImage;
    private final String registerDate;

    public BlockMember(String s, String s1, String s2, String s3) {
        A.checkNotNullParameter(s, "blockId");
        A.checkNotNullParameter(s1, "nickname");
        A.checkNotNullParameter(s2, "profileImage");
        A.checkNotNullParameter(s3, "registerDate");
        super();
        this.blockId = s;
        this.nickname = s1;
        this.profileImage = s2;
        this.registerDate = s3;
    }

    public final String component1() {
        return this.blockId;
    }

    public final String component2() {
        return this.nickname;
    }

    public final String component3() {
        return this.profileImage;
    }

    public final String component4() {
        return this.registerDate;
    }

    public final BlockMember copy(String s, String s1, String s2, String s3) {
        A.checkNotNullParameter(s, "blockId");
        A.checkNotNullParameter(s1, "nickname");
        A.checkNotNullParameter(s2, "profileImage");
        A.checkNotNullParameter(s3, "registerDate");
        return new BlockMember(s, s1, s2, s3);
    }

    public static BlockMember copy$default(BlockMember blockMember0, String s, String s1, String s2, String s3, int v, Object object0) {
        if((v & 1) != 0) {
            s = blockMember0.blockId;
        }
        if((v & 2) != 0) {
            s1 = blockMember0.nickname;
        }
        if((v & 4) != 0) {
            s2 = blockMember0.profileImage;
        }
        if((v & 8) != 0) {
            s3 = blockMember0.registerDate;
        }
        return blockMember0.copy(s, s1, s2, s3);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof BlockMember)) {
            return false;
        }
        if(!A.areEqual(this.blockId, ((BlockMember)object0).blockId)) {
            return false;
        }
        if(!A.areEqual(this.nickname, ((BlockMember)object0).nickname)) {
            return false;
        }
        return A.areEqual(this.profileImage, ((BlockMember)object0).profileImage) ? A.areEqual(this.registerDate, ((BlockMember)object0).registerDate) : false;
    }

    public final String getBlockId() {
        return this.blockId;
    }

    public final String getNickname() {
        return this.nickname;
    }

    public final String getProfileImage() {
        return this.profileImage;
    }

    public final String getRegisterDate() {
        return this.registerDate;
    }

    @Override
    public int hashCode() {
        return this.registerDate.hashCode() + j0.e(j0.e(this.blockId.hashCode() * 0x1F, 0x1F, this.nickname), 0x1F, this.profileImage);
    }

    @Override
    public String toString() {
        return a.t(a.w("BlockMember(blockId=", this.blockId, ", nickname=", this.nickname, ", profileImage="), this.profileImage, ", registerDate=", this.registerDate, ")");
    }
}

