package net.daum.android.cafe.model.apphome;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.net.URLEncoder;

public class AppHomeBoard implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private String fldType;
    private String fldid;
    private String name;

    static {
        AppHomeBoard.CREATOR = new Parcelable.Creator() {
            {
                super();
            }

            @Override  // android.os.Parcelable$Creator
            public Object createFromParcel(Parcel parcel0) {
                return this.createFromParcel(parcel0);
            }

            public AppHomeBoard createFromParcel(Parcel parcel0) {
                return new AppHomeBoard(parcel0);
            }

            @Override  // android.os.Parcelable$Creator
            public Object[] newArray(int v) {
                return this.newArray(v);
            }

            public AppHomeBoard[] newArray(int v) {
                return new AppHomeBoard[v];
            }
        };
    }

    public AppHomeBoard(Parcel parcel0) {
        super();
        this.name = parcel0.readString();
        this.fldid = parcel0.readString();
        this.fldType = parcel0.readString();
    }

    public AppHomeBoard(String s, String s1, String s2) {
        super();
        this.fldid = s1;
        this.fldType = s2;
        this.setName(s);
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getFldType() {
        return this.fldType;
    }

    public String getFldid() {
        return this.fldid;
    }

    public String getName() {
        try {
            return URLDecoder.decode(this.name, "UTF-8");
        }
        catch(UnsupportedEncodingException unused_ex) {
            return this.name;
        }
    }

    public void setName(String s) {
        try {
            this.name = URLEncoder.encode(s, "UTF-8").replaceAll("\\+", "%20");
        }
        catch(UnsupportedEncodingException unused_ex) {
            this.name = s;
        }
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        parcel0.writeString(this.name);
        parcel0.writeString(this.fldid);
        parcel0.writeString(this.fldType);
    }
}

