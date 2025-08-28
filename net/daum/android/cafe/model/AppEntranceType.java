package net.daum.android.cafe.model;

import androidx.compose.animation.j0;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000E\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001A\u00020\u0005\u0082\u0001\u0003\t\n\u000B¨\u0006\f"}, d2 = {"Lnet/daum/android/cafe/model/AppEntranceType;", "Ljava/io/Serializable;", "<init>", "()V", "imageUrl", "", "EntranceImage", "Advertisement", "NewAdvertisement", "Lnet/daum/android/cafe/model/AppEntranceType$Advertisement;", "Lnet/daum/android/cafe/model/AppEntranceType$EntranceImage;", "Lnet/daum/android/cafe/model/AppEntranceType$NewAdvertisement;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public abstract class AppEntranceType implements Serializable {
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\u000B\n\u0002\b\r\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B\u001F\u0012\u0006\u0010\u0003\u001A\u00020\u0004\u0012\u0006\u0010\u0005\u001A\u00020\u0006\u0012\u0006\u0010\u0007\u001A\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000E\u001A\u00020\u0004HÆ\u0003J\t\u0010\u000F\u001A\u00020\u0006HÆ\u0003J\t\u0010\u0010\u001A\u00020\u0004HÆ\u0003J\'\u0010\u0011\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00042\b\b\u0002\u0010\u0005\u001A\u00020\u00062\b\b\u0002\u0010\u0007\u001A\u00020\u0004HÆ\u0001J\u0013\u0010\u0012\u001A\u00020\u00062\b\u0010\u0013\u001A\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001A\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001A\u00020\u0004HÖ\u0001R\u0011\u0010\u0003\u001A\u00020\u0004¢\u0006\b\n\u0000\u001A\u0004\b\n\u0010\u000BR\u0011\u0010\u0005\u001A\u00020\u0006¢\u0006\b\n\u0000\u001A\u0004\b\u0005\u0010\fR\u0011\u0010\u0007\u001A\u00020\u0004¢\u0006\b\n\u0000\u001A\u0004\b\r\u0010\u000B¨\u0006\u0018"}, d2 = {"Lnet/daum/android/cafe/model/AppEntranceType$Advertisement;", "Lnet/daum/android/cafe/model/AppEntranceType;", "Ljava/io/Serializable;", "cp", "", "isEnabled", "", "channel", "<init>", "(Ljava/lang/String;ZLjava/lang/String;)V", "getCp", "()Ljava/lang/String;", "()Z", "getChannel", "component1", "component2", "component3", "copy", "equals", "other", "", "hashCode", "", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Advertisement extends AppEntranceType implements Serializable {
        public static final int $stable;
        private final String channel;
        private final String cp;
        private final boolean isEnabled;

        public Advertisement(String s, boolean z, String s1) {
            A.checkNotNullParameter(s, "cp");
            A.checkNotNullParameter(s1, "channel");
            super(null);
            this.cp = s;
            this.isEnabled = z;
            this.channel = s1;
        }

        public final String component1() {
            return this.cp;
        }

        public final boolean component2() {
            return this.isEnabled;
        }

        public final String component3() {
            return this.channel;
        }

        public final Advertisement copy(String s, boolean z, String s1) {
            A.checkNotNullParameter(s, "cp");
            A.checkNotNullParameter(s1, "channel");
            return new Advertisement(s, z, s1);
        }

        public static Advertisement copy$default(Advertisement appEntranceType$Advertisement0, String s, boolean z, String s1, int v, Object object0) {
            if((v & 1) != 0) {
                s = appEntranceType$Advertisement0.cp;
            }
            if((v & 2) != 0) {
                z = appEntranceType$Advertisement0.isEnabled;
            }
            if((v & 4) != 0) {
                s1 = appEntranceType$Advertisement0.channel;
            }
            return appEntranceType$Advertisement0.copy(s, z, s1);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            if(!(object0 instanceof Advertisement)) {
                return false;
            }
            if(!A.areEqual(this.cp, ((Advertisement)object0).cp)) {
                return false;
            }
            return this.isEnabled == ((Advertisement)object0).isEnabled ? A.areEqual(this.channel, ((Advertisement)object0).channel) : false;
        }

        public final String getChannel() {
            return this.channel;
        }

        public final String getCp() {
            return this.cp;
        }

        @Override
        public int hashCode() {
            return this.channel.hashCode() + j0.f(this.cp.hashCode() * 0x1F, 0x1F, this.isEnabled);
        }

        public final boolean isEnabled() {
            return this.isEnabled;
        }

        @Override
        public String toString() {
            StringBuilder stringBuilder0 = new StringBuilder("Advertisement(cp=");
            stringBuilder0.append(this.cp);
            stringBuilder0.append(", isEnabled=");
            stringBuilder0.append(this.isEnabled);
            stringBuilder0.append(", channel=");
            return j0.r(stringBuilder0, this.channel, ")");
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\n\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0003\u001A\u00020\u0004\u0012\u0006\u0010\u0005\u001A\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u000B\u001A\u00020\u0004HÆ\u0003J\t\u0010\f\u001A\u00020\u0004HÆ\u0003J\u001D\u0010\r\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00042\b\b\u0002\u0010\u0005\u001A\u00020\u0004HÆ\u0001J\u0013\u0010\u000E\u001A\u00020\u000F2\b\u0010\u0010\u001A\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001A\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001A\u00020\u0004HÖ\u0001R\u0011\u0010\u0003\u001A\u00020\u0004¢\u0006\b\n\u0000\u001A\u0004\b\b\u0010\tR\u0011\u0010\u0005\u001A\u00020\u0004¢\u0006\b\n\u0000\u001A\u0004\b\n\u0010\t¨\u0006\u0015"}, d2 = {"Lnet/daum/android/cafe/model/AppEntranceType$EntranceImage;", "Lnet/daum/android/cafe/model/AppEntranceType;", "Ljava/io/Serializable;", "imageUrl", "", "linkUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getImageUrl", "()Ljava/lang/String;", "getLinkUrl", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class EntranceImage extends AppEntranceType implements Serializable {
        public static final int $stable;
        private final String imageUrl;
        private final String linkUrl;

        public EntranceImage(String s, String s1) {
            A.checkNotNullParameter(s, "imageUrl");
            A.checkNotNullParameter(s1, "linkUrl");
            super(null);
            this.imageUrl = s;
            this.linkUrl = s1;
        }

        public final String component1() {
            return this.imageUrl;
        }

        public final String component2() {
            return this.linkUrl;
        }

        public final EntranceImage copy(String s, String s1) {
            A.checkNotNullParameter(s, "imageUrl");
            A.checkNotNullParameter(s1, "linkUrl");
            return new EntranceImage(s, s1);
        }

        public static EntranceImage copy$default(EntranceImage appEntranceType$EntranceImage0, String s, String s1, int v, Object object0) {
            if((v & 1) != 0) {
                s = appEntranceType$EntranceImage0.imageUrl;
            }
            if((v & 2) != 0) {
                s1 = appEntranceType$EntranceImage0.linkUrl;
            }
            return appEntranceType$EntranceImage0.copy(s, s1);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            if(!(object0 instanceof EntranceImage)) {
                return false;
            }
            return A.areEqual(this.imageUrl, ((EntranceImage)object0).imageUrl) ? A.areEqual(this.linkUrl, ((EntranceImage)object0).linkUrl) : false;
        }

        public final String getImageUrl() {
            return this.imageUrl;
        }

        public final String getLinkUrl() {
            return this.linkUrl;
        }

        @Override
        public int hashCode() {
            return this.linkUrl.hashCode() + this.imageUrl.hashCode() * 0x1F;
        }

        @Override
        public String toString() {
            return "EntranceImage(imageUrl=" + this.imageUrl + ", linkUrl=" + this.linkUrl + ")";
        }
    }

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000E\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B\u000F\u0012\u0006\u0010\u0003\u001A\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0006\u0010\t\u001A\u00020\nJ\t\u0010\u000B\u001A\u00020\u0004HÆ\u0003J\u0013\u0010\f\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u0004HÆ\u0001J\u0013\u0010\r\u001A\u00020\u000E2\b\u0010\u000F\u001A\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001A\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001A\u00020\nHÖ\u0001R\u0011\u0010\u0003\u001A\u00020\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u0007\u0010\b¨\u0006\u0014"}, d2 = {"Lnet/daum/android/cafe/model/AppEntranceType$NewAdvertisement;", "Lnet/daum/android/cafe/model/AppEntranceType;", "Ljava/io/Serializable;", "adfitAds", "Lnet/daum/android/cafe/model/AdfitAds;", "<init>", "(Lnet/daum/android/cafe/model/AdfitAds;)V", "getAdfitAds", "()Lnet/daum/android/cafe/model/AdfitAds;", "getClientId", "", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class NewAdvertisement extends AppEntranceType implements Serializable {
        public static final int $stable;
        private final AdfitAds adfitAds;

        public NewAdvertisement(AdfitAds adfitAds0) {
            A.checkNotNullParameter(adfitAds0, "adfitAds");
            super(null);
            this.adfitAds = adfitAds0;
        }

        public final AdfitAds component1() {
            return this.adfitAds;
        }

        public final NewAdvertisement copy(AdfitAds adfitAds0) {
            A.checkNotNullParameter(adfitAds0, "adfitAds");
            return new NewAdvertisement(adfitAds0);
        }

        public static NewAdvertisement copy$default(NewAdvertisement appEntranceType$NewAdvertisement0, AdfitAds adfitAds0, int v, Object object0) {
            if((v & 1) != 0) {
                adfitAds0 = appEntranceType$NewAdvertisement0.adfitAds;
            }
            return appEntranceType$NewAdvertisement0.copy(adfitAds0);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            return object0 instanceof NewAdvertisement ? A.areEqual(this.adfitAds, ((NewAdvertisement)object0).adfitAds) : false;
        }

        public final AdfitAds getAdfitAds() {
            return this.adfitAds;
        }

        public final String getClientId() {
            return this.adfitAds.getMediaTypes().getAndroidApp().getUnitId();
        }

        @Override
        public int hashCode() {
            return this.adfitAds.hashCode();
        }

        @Override
        public String toString() {
            return "NewAdvertisement(adfitAds=" + this.adfitAds + ")";
        }
    }

    public static final int $stable;

    private AppEntranceType() {
        super();
    }

    public AppEntranceType(s s0) {
        this();
    }

    // 去混淆评级： 低(20)
    public final String imageUrl() {
        return this instanceof EntranceImage ? ((EntranceImage)this).getImageUrl() : "";
    }
}

