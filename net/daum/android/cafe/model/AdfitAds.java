package net.daum.android.cafe.model;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u000B\u001A\u00020\u0003HÆ\u0003J\t\u0010\f\u001A\u00020\u0005HÆ\u0003J\u001D\u0010\r\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u0005HÆ\u0001J\u0013\u0010\u000E\u001A\u00020\u00032\b\u0010\u000F\u001A\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001A\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001A\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0002\u0010\bR\u0011\u0010\u0004\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\t\u0010\n¨\u0006\u0015"}, d2 = {"Lnet/daum/android/cafe/model/AdfitAds;", "Ljava/io/Serializable;", "isEnabled", "", "mediaTypes", "Lnet/daum/android/cafe/model/MediaTypes;", "<init>", "(ZLnet/daum/android/cafe/model/MediaTypes;)V", "()Z", "getMediaTypes", "()Lnet/daum/android/cafe/model/MediaTypes;", "component1", "component2", "copy", "equals", "other", "", "hashCode", "", "toString", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class AdfitAds implements Serializable {
    public static final int $stable;
    private final boolean isEnabled;
    private final MediaTypes mediaTypes;

    public AdfitAds(boolean z, MediaTypes mediaTypes0) {
        A.checkNotNullParameter(mediaTypes0, "mediaTypes");
        super();
        this.isEnabled = z;
        this.mediaTypes = mediaTypes0;
    }

    public final boolean component1() {
        return this.isEnabled;
    }

    public final MediaTypes component2() {
        return this.mediaTypes;
    }

    public final AdfitAds copy(boolean z, MediaTypes mediaTypes0) {
        A.checkNotNullParameter(mediaTypes0, "mediaTypes");
        return new AdfitAds(z, mediaTypes0);
    }

    public static AdfitAds copy$default(AdfitAds adfitAds0, boolean z, MediaTypes mediaTypes0, int v, Object object0) {
        if((v & 1) != 0) {
            z = adfitAds0.isEnabled;
        }
        if((v & 2) != 0) {
            mediaTypes0 = adfitAds0.mediaTypes;
        }
        return adfitAds0.copy(z, mediaTypes0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof AdfitAds)) {
            return false;
        }
        return this.isEnabled == ((AdfitAds)object0).isEnabled ? A.areEqual(this.mediaTypes, ((AdfitAds)object0).mediaTypes) : false;
    }

    public final MediaTypes getMediaTypes() {
        return this.mediaTypes;
    }

    @Override
    public int hashCode() {
        return this.mediaTypes.hashCode() + Boolean.hashCode(this.isEnabled) * 0x1F;
    }

    public final boolean isEnabled() {
        return this.isEnabled;
    }

    @Override
    public String toString() {
        return "AdfitAds(isEnabled=" + this.isEnabled + ", mediaTypes=" + this.mediaTypes + ")";
    }
}

