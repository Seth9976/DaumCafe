package net.daum.android.cafe.model.image;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;

public class ImageItem implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private String imageUrl;

    static {
        ImageItem.CREATOR = new Parcelable.Creator() {
            {
                super();
            }

            @Override  // android.os.Parcelable$Creator
            public Object createFromParcel(Parcel parcel0) {
                return this.createFromParcel(parcel0);
            }

            public ImageItem createFromParcel(Parcel parcel0) {
                return new ImageItem(parcel0);
            }

            @Override  // android.os.Parcelable$Creator
            public Object[] newArray(int v) {
                return this.newArray(v);
            }

            public ImageItem[] newArray(int v) {
                return new ImageItem[v];
            }
        };
    }

    public ImageItem(Parcel parcel0) {
        super();
        if(parcel0 != null) {
            this.imageUrl = parcel0.readString();
        }
    }

    public ImageItem(String s) {
        super();
        this.imageUrl = s;
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getImageUrl() {
        return this.imageUrl;
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        parcel0.writeString(this.imageUrl);
    }
}

