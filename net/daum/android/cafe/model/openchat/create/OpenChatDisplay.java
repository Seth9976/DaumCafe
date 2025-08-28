package net.daum.android.cafe.model.openchat.create;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import net.daum.android.cafe.model.RequestResult;
import net.daum.android.cafe.util.z;

public class OpenChatDisplay extends RequestResult implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private OpenChatCreateMember member;
    private OpenChatDisplayInfo openChat;

    static {
        OpenChatDisplay.CREATOR = new Parcelable.Creator() {
            {
                super();
            }

            @Override  // android.os.Parcelable$Creator
            public Object createFromParcel(Parcel parcel0) {
                return this.createFromParcel(parcel0);
            }

            public OpenChatDisplay createFromParcel(Parcel parcel0) {
                return new OpenChatDisplay(parcel0);
            }

            @Override  // android.os.Parcelable$Creator
            public Object[] newArray(int v) {
                return this.newArray(v);
            }

            public OpenChatDisplay[] newArray(int v) {
                return new OpenChatDisplay[v];
            }
        };
    }

    public OpenChatDisplay(Parcel parcel0) {
        super();
        this.openChat = (OpenChatDisplayInfo)parcel0.readParcelable(OpenChatDisplayInfo.class.getClassLoader());
        this.member = (OpenChatCreateMember)parcel0.readParcelable(OpenChatCreateMember.class.getClassLoader());
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getMemberName() {
        return this.member == null || !z.isNotEmpty(this.member.getName()) ? "" : this.member.getName();
    }

    public OpenChatDisplayInfo getOpenChat() {
        return this.openChat;
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        parcel0.writeParcelable(this.openChat, v);
        parcel0.writeParcelable(this.member, v);
    }
}

