package com.kakao.sdk.share.model;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000F\u0012\u0006\u0010\u0003\u001A\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001A\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001A\u0010\b\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000B\u001A\u00020\nHÖ\u0001¢\u0006\u0004\b\u000B\u0010\fJ\u0010\u0010\u000E\u001A\u00020\rHÖ\u0001¢\u0006\u0004\b\u000E\u0010\u000FJ\u001A\u0010\u0013\u001A\u00020\u00122\b\u0010\u0011\u001A\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001A\u00020\rHÖ\u0001¢\u0006\u0004\b\u0015\u0010\u000FJ \u0010\u001A\u001A\u00020\u00192\u0006\u0010\u0017\u001A\u00020\u00162\u0006\u0010\u0018\u001A\u00020\rHÖ\u0001¢\u0006\u0004\b\u001A\u0010\u001BR\u0017\u0010\u0003\u001A\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001C\u001A\u0004\b\u001D\u0010\u0007¨\u0006\u001E"}, d2 = {"Lcom/kakao/sdk/share/model/ImageUploadResult;", "Landroid/os/Parcelable;", "Lcom/kakao/sdk/share/model/ImageInfos;", "infos", "<init>", "(Lcom/kakao/sdk/share/model/ImageInfos;)V", "component1", "()Lcom/kakao/sdk/share/model/ImageInfos;", "copy", "(Lcom/kakao/sdk/share/model/ImageInfos;)Lcom/kakao/sdk/share/model/ImageUploadResult;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "Lkotlin/L;", "writeToParcel", "(Landroid/os/Parcel;I)V", "Lcom/kakao/sdk/share/model/ImageInfos;", "getInfos", "share_release"}, k = 1, mv = {1, 6, 0}, xi = 0x30)
public final class ImageUploadResult implements Parcelable {
    @Metadata(k = 3, mv = {1, 6, 0}, xi = 0x30)
    public static final class Creator implements Parcelable.Creator {
        public Creator() {
            super();
        }

        public final ImageUploadResult createFromParcel(Parcel parcel0) {
            A.checkNotNullParameter(parcel0, "parcel");
            return new ImageUploadResult(((ImageInfos)ImageInfos.CREATOR.createFromParcel(parcel0)));
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
            return this.createFromParcel(parcel0);
        }

        public final ImageUploadResult[] newArray(int v) {
            return new ImageUploadResult[v];
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
            return this.newArray(v);
        }
    }

    public static final Parcelable.Creator CREATOR;
    private final ImageInfos infos;

    static {
        ImageUploadResult.CREATOR = new Creator();
    }

    public ImageUploadResult(ImageInfos imageInfos0) {
        A.checkNotNullParameter(imageInfos0, "infos");
        super();
        this.infos = imageInfos0;
    }

    public final ImageInfos component1() {
        return this.infos;
    }

    public final ImageUploadResult copy(ImageInfos imageInfos0) {
        A.checkNotNullParameter(imageInfos0, "infos");
        return new ImageUploadResult(imageInfos0);
    }

    public static ImageUploadResult copy$default(ImageUploadResult imageUploadResult0, ImageInfos imageInfos0, int v, Object object0) {
        if((v & 1) != 0) {
            imageInfos0 = imageUploadResult0.infos;
        }
        return imageUploadResult0.copy(imageInfos0);
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof ImageUploadResult ? A.areEqual(this.infos, ((ImageUploadResult)object0).infos) : false;
    }

    public final ImageInfos getInfos() {
        return this.infos;
    }

    @Override
    public int hashCode() {
        return this.infos.hashCode();
    }

    @Override
    public String toString() {
        return "ImageUploadResult(infos=" + this.infos + ')';
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        A.checkNotNullParameter(parcel0, "out");
        this.infos.writeToParcel(parcel0, v);
    }
}

