package net.daum.android.cafe.v5.domain.model.request;

import androidx.compose.animation.j0;
import androidx.compose.ui.contentcapture.a;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.domain.base.b;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\r\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001F\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\u0006\u0010\u0005\u001A\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001A\u00020\u0003HÆ\u0003J\t\u0010\r\u001A\u00020\u0003HÆ\u0003J\t\u0010\u000E\u001A\u00020\u0003HÆ\u0003J\'\u0010\u000F\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00032\b\b\u0002\u0010\u0005\u001A\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001A\u00020\u00112\b\u0010\u0012\u001A\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001A\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001A\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\t¨\u0006\u0017"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/request/OcafeProfileCreateRequestModel;", "Lnet/daum/android/cafe/v5/domain/base/BaseRequestModel;", "nickname", "", "introduction", "imageUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getNickname", "()Ljava/lang/String;", "getIntroduction", "getImageUrl", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OcafeProfileCreateRequestModel implements b {
    public static final int $stable;
    private final String imageUrl;
    private final String introduction;
    private final String nickname;

    public OcafeProfileCreateRequestModel(String s, String s1, String s2) {
        A.checkNotNullParameter(s, "nickname");
        A.checkNotNullParameter(s1, "introduction");
        A.checkNotNullParameter(s2, "imageUrl");
        super();
        this.nickname = s;
        this.introduction = s1;
        this.imageUrl = s2;
    }

    public final String component1() {
        return this.nickname;
    }

    public final String component2() {
        return this.introduction;
    }

    public final String component3() {
        return this.imageUrl;
    }

    public final OcafeProfileCreateRequestModel copy(String s, String s1, String s2) {
        A.checkNotNullParameter(s, "nickname");
        A.checkNotNullParameter(s1, "introduction");
        A.checkNotNullParameter(s2, "imageUrl");
        return new OcafeProfileCreateRequestModel(s, s1, s2);
    }

    public static OcafeProfileCreateRequestModel copy$default(OcafeProfileCreateRequestModel ocafeProfileCreateRequestModel0, String s, String s1, String s2, int v, Object object0) {
        if((v & 1) != 0) {
            s = ocafeProfileCreateRequestModel0.nickname;
        }
        if((v & 2) != 0) {
            s1 = ocafeProfileCreateRequestModel0.introduction;
        }
        if((v & 4) != 0) {
            s2 = ocafeProfileCreateRequestModel0.imageUrl;
        }
        return ocafeProfileCreateRequestModel0.copy(s, s1, s2);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof OcafeProfileCreateRequestModel)) {
            return false;
        }
        if(!A.areEqual(this.nickname, ((OcafeProfileCreateRequestModel)object0).nickname)) {
            return false;
        }
        return A.areEqual(this.introduction, ((OcafeProfileCreateRequestModel)object0).introduction) ? A.areEqual(this.imageUrl, ((OcafeProfileCreateRequestModel)object0).imageUrl) : false;
    }

    public final String getImageUrl() {
        return this.imageUrl;
    }

    public final String getIntroduction() {
        return this.introduction;
    }

    public final String getNickname() {
        return this.nickname;
    }

    @Override
    public int hashCode() {
        return this.imageUrl.hashCode() + j0.e(this.nickname.hashCode() * 0x1F, 0x1F, this.introduction);
    }

    @Override
    public String toString() {
        return j0.r(a.w("OcafeProfileCreateRequestModel(nickname=", this.nickname, ", introduction=", this.introduction, ", imageUrl="), this.imageUrl, ")");
    }
}

