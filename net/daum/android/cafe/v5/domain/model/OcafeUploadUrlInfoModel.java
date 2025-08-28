package net.daum.android.cafe.v5.domain.model;

import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.domain.base.a;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\n\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001A\u00020\u0003HÆ\u0003J\t\u0010\u000B\u001A\u00020\u0003HÆ\u0003J\u001D\u0010\f\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001A\u00020\u000E2\b\u0010\u000F\u001A\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001A\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001A\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/OcafeUploadUrlInfoModel;", "Lnet/daum/android/cafe/v5/domain/base/BaseModel;", "method", "", "url", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getMethod", "()Ljava/lang/String;", "getUrl", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OcafeUploadUrlInfoModel implements a {
    public static final int $stable;
    private final String method;
    private final String url;

    public OcafeUploadUrlInfoModel(String s, String s1) {
        A.checkNotNullParameter(s, "method");
        A.checkNotNullParameter(s1, "url");
        super();
        this.method = s;
        this.url = s1;
    }

    public final String component1() {
        return this.method;
    }

    public final String component2() {
        return this.url;
    }

    public final OcafeUploadUrlInfoModel copy(String s, String s1) {
        A.checkNotNullParameter(s, "method");
        A.checkNotNullParameter(s1, "url");
        return new OcafeUploadUrlInfoModel(s, s1);
    }

    public static OcafeUploadUrlInfoModel copy$default(OcafeUploadUrlInfoModel ocafeUploadUrlInfoModel0, String s, String s1, int v, Object object0) {
        if((v & 1) != 0) {
            s = ocafeUploadUrlInfoModel0.method;
        }
        if((v & 2) != 0) {
            s1 = ocafeUploadUrlInfoModel0.url;
        }
        return ocafeUploadUrlInfoModel0.copy(s, s1);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof OcafeUploadUrlInfoModel)) {
            return false;
        }
        return A.areEqual(this.method, ((OcafeUploadUrlInfoModel)object0).method) ? A.areEqual(this.url, ((OcafeUploadUrlInfoModel)object0).url) : false;
    }

    public final String getMethod() {
        return this.method;
    }

    public final String getUrl() {
        return this.url;
    }

    @Override
    public int hashCode() {
        return this.url.hashCode() + this.method.hashCode() * 0x1F;
    }

    @Override
    public String toString() {
        return "OcafeUploadUrlInfoModel(method=" + this.method + ", url=" + this.url + ")";
    }
}

