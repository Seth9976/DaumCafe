package net.daum.android.cafe.v5.domain.model.request;

import androidx.compose.animation.j0;
import androidx.compose.ui.contentcapture.a;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.domain.base.b;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\r\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001F\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\u0006\u0010\u0005\u001A\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001A\u00020\u0003HÆ\u0003J\t\u0010\r\u001A\u00020\u0003HÆ\u0003J\t\u0010\u000E\u001A\u00020\u0003HÆ\u0003J\'\u0010\u000F\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00032\b\b\u0002\u0010\u0005\u001A\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001A\u00020\u00112\b\u0010\u0012\u001A\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001A\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001A\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\t¨\u0006\u0017"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/request/OtableModifyRequestModel;", "Lnet/daum/android/cafe/v5/domain/base/BaseRequestModel;", "name", "", "description", "imageUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getName", "()Ljava/lang/String;", "getDescription", "getImageUrl", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OtableModifyRequestModel implements b {
    public static final int $stable;
    private final String description;
    private final String imageUrl;
    private final String name;

    public OtableModifyRequestModel(String s, String s1, String s2) {
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(s1, "description");
        A.checkNotNullParameter(s2, "imageUrl");
        super();
        this.name = s;
        this.description = s1;
        this.imageUrl = s2;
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

    public final OtableModifyRequestModel copy(String s, String s1, String s2) {
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(s1, "description");
        A.checkNotNullParameter(s2, "imageUrl");
        return new OtableModifyRequestModel(s, s1, s2);
    }

    public static OtableModifyRequestModel copy$default(OtableModifyRequestModel otableModifyRequestModel0, String s, String s1, String s2, int v, Object object0) {
        if((v & 1) != 0) {
            s = otableModifyRequestModel0.name;
        }
        if((v & 2) != 0) {
            s1 = otableModifyRequestModel0.description;
        }
        if((v & 4) != 0) {
            s2 = otableModifyRequestModel0.imageUrl;
        }
        return otableModifyRequestModel0.copy(s, s1, s2);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof OtableModifyRequestModel)) {
            return false;
        }
        if(!A.areEqual(this.name, ((OtableModifyRequestModel)object0).name)) {
            return false;
        }
        return A.areEqual(this.description, ((OtableModifyRequestModel)object0).description) ? A.areEqual(this.imageUrl, ((OtableModifyRequestModel)object0).imageUrl) : false;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getImageUrl() {
        return this.imageUrl;
    }

    public final String getName() {
        return this.name;
    }

    @Override
    public int hashCode() {
        return this.imageUrl.hashCode() + j0.e(this.name.hashCode() * 0x1F, 0x1F, this.description);
    }

    @Override
    public String toString() {
        return j0.r(a.w("OtableModifyRequestModel(name=", this.name, ", description=", this.description, ", imageUrl="), this.imageUrl, ")");
    }
}

