package net.daum.android.cafe.v5.presentation.model;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.text.T;
import net.daum.android.cafe.image.c;
import net.daum.android.cafe.image.g;
import net.daum.android.cafe.image.k;
import net.daum.android.cafe.image.l;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u0000 $2\u00020\u0001:\u0001$B\u0011\u0012\b\u0010\u0002\u001A\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\f\u0010\u0010\u001A\u00020\u0003*\u00020\u0003H\u0002J\u0006\u0010\u0011\u001A\u00020\u0003J\u0010\u0010\u0012\u001A\u00020\u00032\u0006\u0010\u0013\u001A\u00020\u0014H\u0002J\u000B\u0010\u0015\u001A\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\u0016\u001A\u00020\u00002\n\b\u0002\u0010\u0002\u001A\u0004\u0018\u00010\u0003HÆ\u0001J\u0006\u0010\u0017\u001A\u00020\u0018J\u0013\u0010\u0019\u001A\u00020\u001A2\b\u0010\u001B\u001A\u0004\u0018\u00010\u001CHÖ\u0003J\t\u0010\u001D\u001A\u00020\u0018HÖ\u0001J\t\u0010\u001E\u001A\u00020\u0003HÖ\u0001J\u0016\u0010\u001F\u001A\u00020 2\u0006\u0010!\u001A\u00020\"2\u0006\u0010#\u001A\u00020\u0018R\u0013\u0010\u0002\u001A\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001A\u00020\u00038F¢\u0006\u0006\u001A\u0004\b\t\u0010\u0007R\u0011\u0010\n\u001A\u00020\u00038F¢\u0006\u0006\u001A\u0004\b\u000B\u0010\u0007R\u0011\u0010\f\u001A\u00020\u00038F¢\u0006\u0006\u001A\u0004\b\r\u0010\u0007R\u0011\u0010\u000E\u001A\u00020\u00038F¢\u0006\u0006\u001A\u0004\b\u000F\u0010\u0007¨\u0006%"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/OcafeImage;", "Landroid/os/Parcelable;", "origin", "", "<init>", "(Ljava/lang/String;)V", "getOrigin", "()Ljava/lang/String;", "largeForFeed", "getLargeForFeed", "large", "getLarge", "medium", "getMedium", "small", "getSmall", "checkThumbnailOnDebug", "originOrEmpty", "convert", "option", "Lnet/daum/android/cafe/image/ThumbnailOption;", "component1", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OcafeImage implements Parcelable {
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0012\u001A\u00020\u0013R\u0011\u0010\u0004\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\t\u0010\u0007R\u0011\u0010\n\u001A\u00020\u000B¢\u0006\b\n\u0000\u001A\u0004\b\f\u0010\rR\u0011\u0010\u000E\u001A\u00020\u000F¢\u0006\b\n\u0000\u001A\u0004\b\u0010\u0010\u0011¨\u0006\u0014"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/OcafeImage$Companion;", "", "<init>", "()V", "SMALL", "Lnet/daum/android/cafe/image/ThumbnailOption$Crop;", "getSMALL", "()Lnet/daum/android/cafe/image/ThumbnailOption$Crop;", "MEDIUM", "getMEDIUM", "LARGE_SMART_CROP", "Lnet/daum/android/cafe/image/ThumbnailOption$SmartCrop;", "getLARGE_SMART_CROP", "()Lnet/daum/android/cafe/image/ThumbnailOption$SmartCrop;", "LARGE", "Lnet/daum/android/cafe/image/ThumbnailOption;", "getLARGE", "()Lnet/daum/android/cafe/image/ThumbnailOption;", "empty", "Lnet/daum/android/cafe/v5/presentation/model/OcafeImage;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        public final OcafeImage empty() {
            return new OcafeImage(null);
        }

        public final l getLARGE() {
            return OcafeImage.LARGE;
        }

        public final k getLARGE_SMART_CROP() {
            return OcafeImage.LARGE_SMART_CROP;
        }

        public final g getMEDIUM() {
            return OcafeImage.MEDIUM;
        }

        public final g getSMALL() {
            return OcafeImage.SMALL;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
    public static final class Creator implements Parcelable.Creator {
        public Creator() {
            super();
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
            return this.createFromParcel(parcel0);
        }

        public final OcafeImage createFromParcel(Parcel parcel0) {
            A.checkNotNullParameter(parcel0, "parcel");
            return new OcafeImage(parcel0.readString());
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
            return this.newArray(v);
        }

        public final OcafeImage[] newArray(int v) {
            return new OcafeImage[v];
        }
    }

    public static final int $stable;
    public static final Parcelable.Creator CREATOR;
    public static final Companion Companion;
    private static final l LARGE;
    private static final k LARGE_SMART_CROP;
    private static final g MEDIUM;
    private static final g SMALL;
    private final String origin;

    static {
        OcafeImage.Companion = new Companion(null);
        OcafeImage.CREATOR = new Creator();
        OcafeImage.$stable = 8;
        OcafeImage.SMALL = new g(150, 150);
        OcafeImage.MEDIUM = new g(400, 400);
        OcafeImage.LARGE_SMART_CROP = new k(800, 400, null, 4, null);
        OcafeImage.LARGE = new g(0x400, 0x200).stillImage();
    }

    public OcafeImage(String s) {
        super();
        this.origin = s;
    }

    private final String checkThumbnailOnDebug(String s) {
        return s;
    }

    public final String component1() {
        return this.origin;
    }

    private final String convert(l l0) {
        String s = this.origin;
        if(s != null) {
            String s1 = T.trim(s).toString();
            if(s1 != null) {
                String s2 = c.convertImageSize(s1, l0);
                return s2 == null ? s1 : s2;
            }
        }
        return "";
    }

    public final OcafeImage copy(String s) {
        return new OcafeImage(s);
    }

    public static OcafeImage copy$default(OcafeImage ocafeImage0, String s, int v, Object object0) {
        if((v & 1) != 0) {
            s = ocafeImage0.origin;
        }
        return ocafeImage0.copy(s);
    }

    @Override  // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof OcafeImage ? A.areEqual(this.origin, ((OcafeImage)object0).origin) : false;
    }

    public final String getLarge() {
        return this.checkThumbnailOnDebug(this.convert(OcafeImage.LARGE));
    }

    public final String getLargeForFeed() {
        return this.checkThumbnailOnDebug(this.convert(OcafeImage.LARGE_SMART_CROP));
    }

    public final String getMedium() {
        return this.checkThumbnailOnDebug(this.convert(OcafeImage.MEDIUM));
    }

    public final String getOrigin() {
        return this.origin;
    }

    public final String getSmall() {
        return this.checkThumbnailOnDebug(this.convert(OcafeImage.SMALL));
    }

    @Override
    public int hashCode() {
        return this.origin == null ? 0 : this.origin.hashCode();
    }

    public final String originOrEmpty() {
        return this.origin == null ? "" : this.origin;
    }

    @Override
    public String toString() {
        return "OcafeImage(origin=" + this.origin + ")";
    }

    @Override  // android.os.Parcelable
    public final void writeToParcel(Parcel parcel0, int v) {
        A.checkNotNullParameter(parcel0, "dest");
        parcel0.writeString(this.origin);
    }
}

