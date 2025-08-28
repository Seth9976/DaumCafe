package net.daum.android.cafe.v5.domain.model;

import B.e;
import androidx.compose.animation.j0;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.domain.base.a;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0014\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\u0006\u0010\u0005\u001A\u00020\u0003\u0012\u0006\u0010\u0006\u001A\u00020\u0007\u0012\u0006\u0010\b\u001A\u00020\t\u0012\u0006\u0010\n\u001A\u00020\u0007¢\u0006\u0004\b\u000B\u0010\fJ\t\u0010\u0016\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001A\u00020\u0007HÆ\u0003J\t\u0010\u001A\u001A\u00020\tHÆ\u0003J\t\u0010\u001B\u001A\u00020\u0007HÆ\u0003JE\u0010\u001C\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00032\b\b\u0002\u0010\u0005\u001A\u00020\u00032\b\b\u0002\u0010\u0006\u001A\u00020\u00072\b\b\u0002\u0010\b\u001A\u00020\t2\b\b\u0002\u0010\n\u001A\u00020\u0007HÆ\u0001J\u0013\u0010\u001D\u001A\u00020\u001E2\b\u0010\u001F\u001A\u0004\u0018\u00010 HÖ\u0003J\t\u0010!\u001A\u00020\tHÖ\u0001J\t\u0010\"\u001A\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\r\u0010\u000ER\u0011\u0010\u0004\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000F\u0010\u000ER\u0011\u0010\u0005\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0010\u0010\u000ER\u0011\u0010\u0006\u001A\u00020\u0007¢\u0006\b\n\u0000\u001A\u0004\b\u0011\u0010\u0012R\u0011\u0010\b\u001A\u00020\t¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014R\u0011\u0010\n\u001A\u00020\u0007¢\u0006\b\n\u0000\u001A\u0004\b\u0015\u0010\u0012¨\u0006#"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/OcafeVideoUploadUrlInfoModel;", "Lnet/daum/android/cafe/v5/domain/base/BaseModel;", "vid", "", "srcUrl", "signature", "maxFileSize", "", "maxFileCount", "", "expires", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JIJ)V", "getVid", "()Ljava/lang/String;", "getSrcUrl", "getSignature", "getMaxFileSize", "()J", "getMaxFileCount", "()I", "getExpires", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "", "hashCode", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OcafeVideoUploadUrlInfoModel implements a {
    public static final int $stable;
    private final long expires;
    private final int maxFileCount;
    private final long maxFileSize;
    private final String signature;
    private final String srcUrl;
    private final String vid;

    public OcafeVideoUploadUrlInfoModel(String s, String s1, String s2, long v, int v1, long v2) {
        A.checkNotNullParameter(s, "vid");
        A.checkNotNullParameter(s1, "srcUrl");
        A.checkNotNullParameter(s2, "signature");
        super();
        this.vid = s;
        this.srcUrl = s1;
        this.signature = s2;
        this.maxFileSize = v;
        this.maxFileCount = v1;
        this.expires = v2;
    }

    public final String component1() {
        return this.vid;
    }

    public final String component2() {
        return this.srcUrl;
    }

    public final String component3() {
        return this.signature;
    }

    public final long component4() {
        return this.maxFileSize;
    }

    public final int component5() {
        return this.maxFileCount;
    }

    public final long component6() {
        return this.expires;
    }

    public final OcafeVideoUploadUrlInfoModel copy(String s, String s1, String s2, long v, int v1, long v2) {
        A.checkNotNullParameter(s, "vid");
        A.checkNotNullParameter(s1, "srcUrl");
        A.checkNotNullParameter(s2, "signature");
        return new OcafeVideoUploadUrlInfoModel(s, s1, s2, v, v1, v2);
    }

    public static OcafeVideoUploadUrlInfoModel copy$default(OcafeVideoUploadUrlInfoModel ocafeVideoUploadUrlInfoModel0, String s, String s1, String s2, long v, int v1, long v2, int v3, Object object0) {
        String s3 = (v3 & 1) == 0 ? s : ocafeVideoUploadUrlInfoModel0.vid;
        String s4 = (v3 & 2) == 0 ? s1 : ocafeVideoUploadUrlInfoModel0.srcUrl;
        String s5 = (v3 & 4) == 0 ? s2 : ocafeVideoUploadUrlInfoModel0.signature;
        long v4 = (v3 & 8) == 0 ? v : ocafeVideoUploadUrlInfoModel0.maxFileSize;
        int v5 = (v3 & 16) == 0 ? v1 : ocafeVideoUploadUrlInfoModel0.maxFileCount;
        return (v3 & 0x20) == 0 ? ocafeVideoUploadUrlInfoModel0.copy(s3, s4, s5, v4, v5, v2) : ocafeVideoUploadUrlInfoModel0.copy(s3, s4, s5, v4, v5, ocafeVideoUploadUrlInfoModel0.expires);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof OcafeVideoUploadUrlInfoModel)) {
            return false;
        }
        if(!A.areEqual(this.vid, ((OcafeVideoUploadUrlInfoModel)object0).vid)) {
            return false;
        }
        if(!A.areEqual(this.srcUrl, ((OcafeVideoUploadUrlInfoModel)object0).srcUrl)) {
            return false;
        }
        if(!A.areEqual(this.signature, ((OcafeVideoUploadUrlInfoModel)object0).signature)) {
            return false;
        }
        if(this.maxFileSize != ((OcafeVideoUploadUrlInfoModel)object0).maxFileSize) {
            return false;
        }
        return this.maxFileCount == ((OcafeVideoUploadUrlInfoModel)object0).maxFileCount ? this.expires == ((OcafeVideoUploadUrlInfoModel)object0).expires : false;
    }

    public final long getExpires() {
        return this.expires;
    }

    public final int getMaxFileCount() {
        return this.maxFileCount;
    }

    public final long getMaxFileSize() {
        return this.maxFileSize;
    }

    public final String getSignature() {
        return this.signature;
    }

    public final String getSrcUrl() {
        return this.srcUrl;
    }

    public final String getVid() {
        return this.vid;
    }

    @Override
    public int hashCode() {
        return Long.hashCode(this.expires) + j0.c(this.maxFileCount, androidx.compose.ui.contentcapture.a.c(j0.e(j0.e(this.vid.hashCode() * 0x1F, 0x1F, this.srcUrl), 0x1F, this.signature), 0x1F, this.maxFileSize), 0x1F);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = androidx.compose.ui.contentcapture.a.w("OcafeVideoUploadUrlInfoModel(vid=", this.vid, ", srcUrl=", this.srcUrl, ", signature=");
        stringBuilder0.append(this.signature);
        stringBuilder0.append(", maxFileSize=");
        stringBuilder0.append(this.maxFileSize);
        stringBuilder0.append(", maxFileCount=");
        stringBuilder0.append(this.maxFileCount);
        stringBuilder0.append(", expires=");
        return e.n(this.expires, ")", stringBuilder0);
    }
}

