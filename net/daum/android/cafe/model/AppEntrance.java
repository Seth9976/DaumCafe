package net.daum.android.cafe.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u000E\u0010\u0002\u001A\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001A\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001A\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\u0006\u0010\u000B\u001A\u00020\fJ\u0006\u0010\r\u001A\u00020\fJ\u0006\u0010\u000E\u001A\u00020\fJ\u0006\u0010\u000F\u001A\u00020\fJ\f\u0010\u0010\u001A\b\u0012\u0004\u0012\u00020\u00110\u0003J\u0011\u0010\u0012\u001A\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÂ\u0003J\u000B\u0010\u0013\u001A\u0004\u0018\u00010\u0006HÂ\u0003J\u000B\u0010\u0014\u001A\u0004\u0018\u00010\bHÂ\u0003J3\u0010\u0015\u001A\u00020\u00002\u0010\b\u0002\u0010\u0002\u001A\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001A\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001A\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0016\u001A\u00020\f2\b\u0010\u0017\u001A\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001A\u00020\u001AHÖ\u0001J\t\u0010\u001B\u001A\u00020\u001CHÖ\u0001R\u0016\u0010\u0002\u001A\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001A\u0004\u0018\u00010\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001A\u0004\u0018\u00010\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001D"}, d2 = {"Lnet/daum/android/cafe/model/AppEntrance;", "Ljava/io/Serializable;", "entranceImages", "", "Lnet/daum/android/cafe/model/AppEntranceType$EntranceImage;", "advertisement", "Lnet/daum/android/cafe/model/AppEntranceType$Advertisement;", "advertising", "Lnet/daum/android/cafe/model/AppEntranceType$NewAdvertisement;", "<init>", "(Ljava/util/List;Lnet/daum/android/cafe/model/AppEntranceType$Advertisement;Lnet/daum/android/cafe/model/AppEntranceType$NewAdvertisement;)V", "hasBanner", "", "hasNotAd", "hasLegacyAd", "hasNewAd", "toTypeList", "Lnet/daum/android/cafe/model/AppEntranceType;", "component1", "component2", "component3", "copy", "equals", "other", "", "hashCode", "", "toString", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class AppEntrance implements Serializable {
    public static final int $stable = 8;
    private final Advertisement advertisement;
    private final NewAdvertisement advertising;
    private final List entranceImages;

    public AppEntrance(List list0, Advertisement appEntranceType$Advertisement0, NewAdvertisement appEntranceType$NewAdvertisement0) {
        super();
        this.entranceImages = list0;
        this.advertisement = appEntranceType$Advertisement0;
        this.advertising = appEntranceType$NewAdvertisement0;
    }

    private final List component1() {
        return this.entranceImages;
    }

    private final Advertisement component2() {
        return this.advertisement;
    }

    private final NewAdvertisement component3() {
        return this.advertising;
    }

    public final AppEntrance copy(List list0, Advertisement appEntranceType$Advertisement0, NewAdvertisement appEntranceType$NewAdvertisement0) {
        return new AppEntrance(list0, appEntranceType$Advertisement0, appEntranceType$NewAdvertisement0);
    }

    public static AppEntrance copy$default(AppEntrance appEntrance0, List list0, Advertisement appEntranceType$Advertisement0, NewAdvertisement appEntranceType$NewAdvertisement0, int v, Object object0) {
        if((v & 1) != 0) {
            list0 = appEntrance0.entranceImages;
        }
        if((v & 2) != 0) {
            appEntranceType$Advertisement0 = appEntrance0.advertisement;
        }
        if((v & 4) != 0) {
            appEntranceType$NewAdvertisement0 = appEntrance0.advertising;
        }
        return appEntrance0.copy(list0, appEntranceType$Advertisement0, appEntranceType$NewAdvertisement0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof AppEntrance)) {
            return false;
        }
        if(!A.areEqual(this.entranceImages, ((AppEntrance)object0).entranceImages)) {
            return false;
        }
        return A.areEqual(this.advertisement, ((AppEntrance)object0).advertisement) ? A.areEqual(this.advertising, ((AppEntrance)object0).advertising) : false;
    }

    // 去混淆评级： 低(30)
    public final boolean hasBanner() {
        return this.entranceImages != null && !this.entranceImages.isEmpty() == 1 || this.hasLegacyAd() || this.hasNewAd();
    }

    public final boolean hasLegacyAd() {
        return this.advertisement != null && this.advertisement.isEnabled();
    }

    public final boolean hasNewAd() {
        return this.advertising != null && this.advertising.getAdfitAds().isEnabled();
    }

    // 去混淆评级： 低(20)
    public final boolean hasNotAd() {
        return !this.hasLegacyAd() && !this.hasNewAd();
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = this.entranceImages == null ? 0 : this.entranceImages.hashCode();
        int v2 = this.advertisement == null ? 0 : this.advertisement.hashCode();
        NewAdvertisement appEntranceType$NewAdvertisement0 = this.advertising;
        if(appEntranceType$NewAdvertisement0 != null) {
            v = appEntranceType$NewAdvertisement0.hashCode();
        }
        return (v1 * 0x1F + v2) * 0x1F + v;
    }

    @Override
    public String toString() {
        return "AppEntrance(entranceImages=" + this.entranceImages + ", advertisement=" + this.advertisement + ", advertising=" + this.advertising + ")";
    }

    public final List toTypeList() {
        List list0 = new ArrayList();
        if(this.advertising != null && this.hasNewAd()) {
            list0.add(this.advertising);
        }
        else if(this.advertisement != null && this.advertisement.isEnabled()) {
            list0.add(this.advertisement);
        }
        if(this.entranceImages != null && !this.entranceImages.isEmpty() == 1) {
            list0.addAll(this.entranceImages);
        }
        return list0;
    }
}

