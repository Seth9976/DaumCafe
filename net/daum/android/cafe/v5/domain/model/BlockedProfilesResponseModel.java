package net.daum.android.cafe.v5.domain.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.domain.base.a;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001D\u0012\f\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001A\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000F\u0010\r\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u000E\u001A\u00020\u0006HÆ\u0003J#\u0010\u000F\u001A\u00020\u00002\u000E\b\u0002\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001A\u00020\u0006HÆ\u0001J\u0013\u0010\u0010\u001A\u00020\u00112\b\u0010\u0012\u001A\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001A\u00020\u0006HÖ\u0001J\t\u0010\u0015\u001A\u00020\u0016HÖ\u0001R\u0017\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001A\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001A\u00020\u0006¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\f¨\u0006\u0017"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/BlockedProfilesResponseModel;", "Lnet/daum/android/cafe/v5/domain/base/BaseModel;", "blockProfiles", "", "Lnet/daum/android/cafe/v5/domain/model/BlockedUserModel;", "blockProfileMaxCount", "", "<init>", "(Ljava/util/List;I)V", "getBlockProfiles", "()Ljava/util/List;", "getBlockProfileMaxCount", "()I", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class BlockedProfilesResponseModel implements a {
    public static final int $stable = 8;
    private final int blockProfileMaxCount;
    private final List blockProfiles;

    public BlockedProfilesResponseModel(List list0, int v) {
        A.checkNotNullParameter(list0, "blockProfiles");
        super();
        this.blockProfiles = list0;
        this.blockProfileMaxCount = v;
    }

    public final List component1() {
        return this.blockProfiles;
    }

    public final int component2() {
        return this.blockProfileMaxCount;
    }

    public final BlockedProfilesResponseModel copy(List list0, int v) {
        A.checkNotNullParameter(list0, "blockProfiles");
        return new BlockedProfilesResponseModel(list0, v);
    }

    public static BlockedProfilesResponseModel copy$default(BlockedProfilesResponseModel blockedProfilesResponseModel0, List list0, int v, int v1, Object object0) {
        if((v1 & 1) != 0) {
            list0 = blockedProfilesResponseModel0.blockProfiles;
        }
        if((v1 & 2) != 0) {
            v = blockedProfilesResponseModel0.blockProfileMaxCount;
        }
        return blockedProfilesResponseModel0.copy(list0, v);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof BlockedProfilesResponseModel)) {
            return false;
        }
        return A.areEqual(this.blockProfiles, ((BlockedProfilesResponseModel)object0).blockProfiles) ? this.blockProfileMaxCount == ((BlockedProfilesResponseModel)object0).blockProfileMaxCount : false;
    }

    public final int getBlockProfileMaxCount() {
        return this.blockProfileMaxCount;
    }

    public final List getBlockProfiles() {
        return this.blockProfiles;
    }

    @Override
    public int hashCode() {
        return this.blockProfileMaxCount + this.blockProfiles.hashCode() * 0x1F;
    }

    @Override
    public String toString() {
        return "BlockedProfilesResponseModel(blockProfiles=" + this.blockProfiles + ", blockProfileMaxCount=" + this.blockProfileMaxCount + ")";
    }
}

