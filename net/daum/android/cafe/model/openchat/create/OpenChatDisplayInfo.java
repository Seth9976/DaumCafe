package net.daum.android.cafe.model.openchat.create;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;
import net.daum.android.cafe.model.Rolecode;

public class OpenChatDisplayInfo implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private List joinList;
    private int maxChatName;
    private int maxDescription;
    private int maxNickname;
    private int maxPassCode;
    private int minPassCode;
    private List roleList;

    static {
        OpenChatDisplayInfo.CREATOR = new Parcelable.Creator() {
            {
                super();
            }

            @Override  // android.os.Parcelable$Creator
            public Object createFromParcel(Parcel parcel0) {
                return this.createFromParcel(parcel0);
            }

            public OpenChatDisplayInfo createFromParcel(Parcel parcel0) {
                return new OpenChatDisplayInfo(parcel0);
            }

            @Override  // android.os.Parcelable$Creator
            public Object[] newArray(int v) {
                return this.newArray(v);
            }

            public OpenChatDisplayInfo[] newArray(int v) {
                return new OpenChatDisplayInfo[v];
            }
        };
    }

    public OpenChatDisplayInfo(Parcel parcel0) {
        super();
        this.maxDescription = parcel0.readInt();
        this.minPassCode = parcel0.readInt();
        this.maxPassCode = parcel0.readInt();
        ArrayList arrayList0 = new ArrayList();
        this.joinList = arrayList0;
        parcel0.readList(arrayList0, Integer.class.getClassLoader());
        ArrayList arrayList1 = new ArrayList();
        this.roleList = arrayList1;
        parcel0.readList(arrayList1, Rolecode.class.getClassLoader());
        this.maxNickname = parcel0.readInt();
        this.maxChatName = parcel0.readInt();
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public List getJoinList() {
        return this.joinList;
    }

    public int getMaxChatName() {
        return this.maxChatName;
    }

    public int getMaxDescription() {
        return this.maxDescription;
    }

    public int getMaxNickname() {
        return this.maxNickname;
    }

    public int getMaxPassCode() {
        return this.maxPassCode;
    }

    public int getMinPassCode() {
        return this.minPassCode;
    }

    public List getRoleList() {
        return this.roleList;
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        parcel0.writeInt(this.maxDescription);
        parcel0.writeInt(this.minPassCode);
        parcel0.writeInt(this.maxPassCode);
        parcel0.writeList(this.joinList);
        parcel0.writeList(this.roleList);
        parcel0.writeInt(this.maxNickname);
        parcel0.writeInt(this.maxChatName);
    }
}

