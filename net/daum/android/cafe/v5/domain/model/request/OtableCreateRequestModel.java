package net.daum.android.cafe.v5.domain.model.request;

import androidx.compose.animation.j0;
import androidx.compose.ui.contentcapture.a;
import com.google.common.base.z;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.domain.base.b;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0004\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\b\u0010\u0005\u001A\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001A\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001A\u00020\b\u0012\b\u0010\t\u001A\u0004\u0018\u00010\n\u0012\b\u0010\u000B\u001A\u0004\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000EJ\t\u0010\u001A\u001A\u00020\u0003HÆ\u0003J\t\u0010\u001B\u001A\u00020\u0003HÆ\u0003J\u000B\u0010\u001C\u001A\u0004\u0018\u00010\u0003HÆ\u0003J\u000B\u0010\u001D\u001A\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001E\u001A\u00020\bHÆ\u0003J\u000B\u0010\u001F\u001A\u0004\u0018\u00010\nHÆ\u0003J\u000B\u0010 \u001A\u0004\u0018\u00010\fHÆ\u0003JW\u0010!\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00032\n\b\u0002\u0010\u0005\u001A\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001A\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001A\u00020\b2\n\b\u0002\u0010\t\u001A\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000B\u001A\u0004\u0018\u00010\fHÆ\u0001J\u0013\u0010\"\u001A\u00020\b2\b\u0010#\u001A\u0004\u0018\u00010$HÖ\u0003J\t\u0010%\u001A\u00020&HÖ\u0001J\t\u0010\'\u001A\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000F\u0010\u0010R\u0011\u0010\u0004\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0011\u0010\u0010R\u0013\u0010\u0005\u001A\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0012\u0010\u0010R\u0013\u0010\u0006\u001A\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0010R\u0011\u0010\u0007\u001A\u00020\b¢\u0006\b\n\u0000\u001A\u0004\b\u0014\u0010\u0015R\u0013\u0010\t\u001A\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001A\u0004\b\u0016\u0010\u0017R\u0013\u0010\u000B\u001A\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001A\u0004\b\u0018\u0010\u0019¨\u0006("}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/request/OtableCreateRequestModel;", "Lnet/daum/android/cafe/v5/domain/base/BaseRequestModel;", "name", "", "description", "imageUrl", "selectedProfileId", "hasJoinCondition", "", "joinCondition", "Lnet/daum/android/cafe/v5/domain/model/request/JoinConditionRequestModel;", "writeCondition", "Lnet/daum/android/cafe/v5/domain/model/request/WriteConditionRequestModel;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLnet/daum/android/cafe/v5/domain/model/request/JoinConditionRequestModel;Lnet/daum/android/cafe/v5/domain/model/request/WriteConditionRequestModel;)V", "getName", "()Ljava/lang/String;", "getDescription", "getImageUrl", "getSelectedProfileId", "getHasJoinCondition", "()Z", "getJoinCondition", "()Lnet/daum/android/cafe/v5/domain/model/request/JoinConditionRequestModel;", "getWriteCondition", "()Lnet/daum/android/cafe/v5/domain/model/request/WriteConditionRequestModel;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "", "hashCode", "", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OtableCreateRequestModel implements b {
    public static final int $stable;
    private final String description;
    private final boolean hasJoinCondition;
    private final String imageUrl;
    private final JoinConditionRequestModel joinCondition;
    private final String name;
    private final String selectedProfileId;
    private final WriteConditionRequestModel writeCondition;

    public OtableCreateRequestModel(String s, String s1, String s2, String s3, boolean z, JoinConditionRequestModel joinConditionRequestModel0, WriteConditionRequestModel writeConditionRequestModel0) {
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(s1, "description");
        super();
        this.name = s;
        this.description = s1;
        this.imageUrl = s2;
        this.selectedProfileId = s3;
        this.hasJoinCondition = z;
        this.joinCondition = joinConditionRequestModel0;
        this.writeCondition = writeConditionRequestModel0;
    }

    public final String component1() {
        return this.name;
    }

    public final String component2() {
        return this.description;
    }

    public final String component3() {
        return this.imageUrl;
    }

    public final String component4() {
        return this.selectedProfileId;
    }

    public final boolean component5() {
        return this.hasJoinCondition;
    }

    public final JoinConditionRequestModel component6() {
        return this.joinCondition;
    }

    public final WriteConditionRequestModel component7() {
        return this.writeCondition;
    }

    public final OtableCreateRequestModel copy(String s, String s1, String s2, String s3, boolean z, JoinConditionRequestModel joinConditionRequestModel0, WriteConditionRequestModel writeConditionRequestModel0) {
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(s1, "description");
        return new OtableCreateRequestModel(s, s1, s2, s3, z, joinConditionRequestModel0, writeConditionRequestModel0);
    }

    public static OtableCreateRequestModel copy$default(OtableCreateRequestModel otableCreateRequestModel0, String s, String s1, String s2, String s3, boolean z, JoinConditionRequestModel joinConditionRequestModel0, WriteConditionRequestModel writeConditionRequestModel0, int v, Object object0) {
        if((v & 1) != 0) {
            s = otableCreateRequestModel0.name;
        }
        if((v & 2) != 0) {
            s1 = otableCreateRequestModel0.description;
        }
        if((v & 4) != 0) {
            s2 = otableCreateRequestModel0.imageUrl;
        }
        if((v & 8) != 0) {
            s3 = otableCreateRequestModel0.selectedProfileId;
        }
        if((v & 16) != 0) {
            z = otableCreateRequestModel0.hasJoinCondition;
        }
        if((v & 0x20) != 0) {
            joinConditionRequestModel0 = otableCreateRequestModel0.joinCondition;
        }
        if((v & 0x40) != 0) {
            writeConditionRequestModel0 = otableCreateRequestModel0.writeCondition;
        }
        return otableCreateRequestModel0.copy(s, s1, s2, s3, z, joinConditionRequestModel0, writeConditionRequestModel0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof OtableCreateRequestModel)) {
            return false;
        }
        if(!A.areEqual(this.name, ((OtableCreateRequestModel)object0).name)) {
            return false;
        }
        if(!A.areEqual(this.description, ((OtableCreateRequestModel)object0).description)) {
            return false;
        }
        if(!A.areEqual(this.imageUrl, ((OtableCreateRequestModel)object0).imageUrl)) {
            return false;
        }
        if(!A.areEqual(this.selectedProfileId, ((OtableCreateRequestModel)object0).selectedProfileId)) {
            return false;
        }
        if(this.hasJoinCondition != ((OtableCreateRequestModel)object0).hasJoinCondition) {
            return false;
        }
        return A.areEqual(this.joinCondition, ((OtableCreateRequestModel)object0).joinCondition) ? A.areEqual(this.writeCondition, ((OtableCreateRequestModel)object0).writeCondition) : false;
    }

    public final String getDescription() {
        return this.description;
    }

    public final boolean getHasJoinCondition() {
        return this.hasJoinCondition;
    }

    public final String getImageUrl() {
        return this.imageUrl;
    }

    public final JoinConditionRequestModel getJoinCondition() {
        return this.joinCondition;
    }

    public final String getName() {
        return this.name;
    }

    public final String getSelectedProfileId() {
        return this.selectedProfileId;
    }

    public final WriteConditionRequestModel getWriteCondition() {
        return this.writeCondition;
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = j0.f(((j0.e(this.name.hashCode() * 0x1F, 0x1F, this.description) + (this.imageUrl == null ? 0 : this.imageUrl.hashCode())) * 0x1F + (this.selectedProfileId == null ? 0 : this.selectedProfileId.hashCode())) * 0x1F, 0x1F, this.hasJoinCondition);
        int v2 = this.joinCondition == null ? 0 : this.joinCondition.hashCode();
        WriteConditionRequestModel writeConditionRequestModel0 = this.writeCondition;
        if(writeConditionRequestModel0 != null) {
            v = writeConditionRequestModel0.hashCode();
        }
        return (v1 + v2) * 0x1F + v;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = a.w("OtableCreateRequestModel(name=", this.name, ", description=", this.description, ", imageUrl=");
        z.z(stringBuilder0, this.imageUrl, ", selectedProfileId=", this.selectedProfileId, ", hasJoinCondition=");
        stringBuilder0.append(this.hasJoinCondition);
        stringBuilder0.append(", joinCondition=");
        stringBuilder0.append(this.joinCondition);
        stringBuilder0.append(", writeCondition=");
        stringBuilder0.append(this.writeCondition);
        stringBuilder0.append(")");
        return stringBuilder0.toString();
    }
}

