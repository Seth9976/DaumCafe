package net.daum.android.cafe.model.openchat.create;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;

public class OpenChatCreateMember implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private String name;

    static {
        OpenChatCreateMember.CREATOR = new Parcelable.Creator() {
            {
                super();
            }

            @Override  // android.os.Parcelable$Creator
            public Object createFromParcel(Parcel parcel0) {
                return this.createFromParcel(parcel0);
            }

            public OpenChatCreateMember createFromParcel(Parcel parcel0) {
                return new OpenChatCreateMember(parcel0);
            }

            @Override  // android.os.Parcelable$Creator
            public Object[] newArray(int v) {
                return this.newArray(v);
            }

            public OpenChatCreateMember[] newArray(int v) {
                return new OpenChatCreateMember[v];
            }
        };
    }

    public OpenChatCreateMember(Parcel parcel0) {
        super();
        this.name = parcel0.readString();
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getName() {
        return this.name;
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        parcel0.writeString(this.name);
    }
}

