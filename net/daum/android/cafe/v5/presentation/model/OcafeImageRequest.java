package net.daum.android.cafe.v5.presentation.model;

import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.image.c;
import net.daum.android.cafe.image.l;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001F\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\u0006\u0010\u0006\u001A\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u0012\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001A\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001A\u00020\u0005HÆ\u0003J\'\u0010\u0015\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00052\b\b\u0002\u0010\u0006\u001A\u00020\u0005HÆ\u0001J\u0013\u0010\u0016\u001A\u00020\u00172\b\u0010\u0018\u001A\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001A\u00020\u001AHÖ\u0001J\t\u0010\u001B\u001A\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\fR\u0011\u0010\u0006\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\r\u0010\fR\u0011\u0010\u000E\u001A\u00020\u00038F¢\u0006\u0006\u001A\u0004\b\u000F\u0010\nR\u0011\u0010\u0010\u001A\u00020\u00038F¢\u0006\u0006\u001A\u0004\b\u0011\u0010\n¨\u0006\u001C"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/OcafeImageRequest;", "", "origin", "", "requestOption", "Lnet/daum/android/cafe/image/ThumbnailOption;", "errorOption", "<init>", "(Ljava/lang/String;Lnet/daum/android/cafe/image/ThumbnailOption;Lnet/daum/android/cafe/image/ThumbnailOption;)V", "getOrigin", "()Ljava/lang/String;", "getRequestOption", "()Lnet/daum/android/cafe/image/ThumbnailOption;", "getErrorOption", "requestUrl", "getRequestUrl", "errorUrl", "getErrorUrl", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OcafeImageRequest {
    public static final int $stable = 8;
    private final l errorOption;
    private final String origin;
    private final l requestOption;

    public OcafeImageRequest(String s, l l0, l l1) {
        A.checkNotNullParameter(s, "origin");
        A.checkNotNullParameter(l0, "requestOption");
        A.checkNotNullParameter(l1, "errorOption");
        super();
        this.origin = s;
        this.requestOption = l0;
        this.errorOption = l1;
    }

    public final String component1() {
        return this.origin;
    }

    public final l component2() {
        return this.requestOption;
    }

    public final l component3() {
        return this.errorOption;
    }

    public final OcafeImageRequest copy(String s, l l0, l l1) {
        A.checkNotNullParameter(s, "origin");
        A.checkNotNullParameter(l0, "requestOption");
        A.checkNotNullParameter(l1, "errorOption");
        return new OcafeImageRequest(s, l0, l1);
    }

    public static OcafeImageRequest copy$default(OcafeImageRequest ocafeImageRequest0, String s, l l0, l l1, int v, Object object0) {
        if((v & 1) != 0) {
            s = ocafeImageRequest0.origin;
        }
        if((v & 2) != 0) {
            l0 = ocafeImageRequest0.requestOption;
        }
        if((v & 4) != 0) {
            l1 = ocafeImageRequest0.errorOption;
        }
        return ocafeImageRequest0.copy(s, l0, l1);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof OcafeImageRequest)) {
            return false;
        }
        if(!A.areEqual(this.origin, ((OcafeImageRequest)object0).origin)) {
            return false;
        }
        return A.areEqual(this.requestOption, ((OcafeImageRequest)object0).requestOption) ? A.areEqual(this.errorOption, ((OcafeImageRequest)object0).errorOption) : false;
    }

    public final l getErrorOption() {
        return this.errorOption;
    }

    public final String getErrorUrl() {
        String s = c.convertImageSize(this.origin, this.errorOption);
        return s == null ? "" : s;
    }

    public final String getOrigin() {
        return this.origin;
    }

    public final l getRequestOption() {
        return this.requestOption;
    }

    public final String getRequestUrl() {
        String s = c.convertImageSize(this.origin, this.requestOption);
        return s == null ? "" : s;
    }

    @Override
    public int hashCode() {
        return this.errorOption.hashCode() + (this.requestOption.hashCode() + this.origin.hashCode() * 0x1F) * 0x1F;
    }

    @Override
    public String toString() {
        return "OcafeImageRequest(origin=" + this.origin + ", requestOption=" + this.requestOption + ", errorOption=" + this.errorOption + ")";
    }
}

