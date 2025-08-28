package net.daum.android.cafe.model.apphome;

import android.graphics.Point;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import androidx.compose.animation.j0;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import net.daum.android.cafe.model.Board;
import net.daum.android.cafe.model.Cafe;
import net.daum.android.cafe.model.FavoriteFolder;
import r6.c;

public class AppHomeItem implements Parcelable {
    public static final Parcelable.Creator CREATOR = null;
    public static final String TYPE_BOARD = "BOARD";
    public static final String TYPE_CAFE = "CAFE";
    public static final String TYPE_FOLDER = "CAFE_BUNDLE";
    private String fldType;
    private String fldid;
    private String grpcode;
    private String iconUrl;
    private String itemType;
    private ArrayList items;
    @c("location.x")
    private int locationX;
    @c("location.y")
    private int locationY;
    private String name;

    static {
        AppHomeItem.CREATOR = new Parcelable.Creator() {
            {
                super();
            }

            @Override  // android.os.Parcelable$Creator
            public Object createFromParcel(Parcel parcel0) {
                return this.createFromParcel(parcel0);
            }

            public AppHomeItem createFromParcel(Parcel parcel0) {
                return new AppHomeItem(parcel0);
            }

            @Override  // android.os.Parcelable$Creator
            public Object[] newArray(int v) {
                return this.newArray(v);
            }

            public AppHomeItem[] newArray(int v) {
                return new AppHomeItem[v];
            }
        };
    }

    public AppHomeItem(Parcel parcel0) {
        super();
        this.grpcode = "";
        this.fldid = "";
        this.fldType = "";
        this.name = "";
        this.iconUrl = "";
        this.itemType = "";
        this.items = new ArrayList();
        this.grpcode = parcel0.readString();
        this.fldid = parcel0.readString();
        this.name = parcel0.readString();
        this.iconUrl = parcel0.readString();
        this.locationX = parcel0.readInt();
        this.locationY = parcel0.readInt();
        this.itemType = parcel0.readString();
        this.items = parcel0.createTypedArrayList(AppHomeBoard.CREATOR);
    }

    private AppHomeItem(String s, String s1, String s2, String s3) {
        super();
        this.grpcode = "";
        this.fldid = "";
        this.fldType = "";
        this.name = "";
        this.iconUrl = "";
        this.itemType = "";
        this.items = new ArrayList();
        this.itemType = s;
        this.grpcode = s1;
        this.iconUrl = s2;
        this.setName(s3);
    }

    public void addItems(List list0) {
        for(Object object0: list0) {
            this.items.add(new AppHomeBoard(((Board)object0).getName(), ((Board)object0).getFldid(), ((Board)object0).getBoardType()));
        }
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
        if(object0 == null || this.getClass() != object0.getClass() || this.locationX != ((AppHomeItem)object0).locationX) {
            return false;
        }
        if(this.locationY != ((AppHomeItem)object0).locationY) {
            return false;
        }
        if(!Objects.equals(this.grpcode, ((AppHomeItem)object0).grpcode)) {
            return false;
        }
        return Objects.equals(this.fldid, ((AppHomeItem)object0).fldid) ? Objects.equals(this.itemType, ((AppHomeItem)object0).itemType) : false;
    }

    public String getBoardType() {
        return this.fldType;
    }

    public boolean getFldType() {
        return "BOARD".equals(this.itemType);
    }

    public String getFldid() {
        return this.fldid;
    }

    public String getGrpcode() {
        return this.grpcode;
    }

    public String getIconUrl() {
        return this.iconUrl;
    }

    public ArrayList getItems() {
        return this.items;
    }

    public int getLocationX() {
        return this.locationX;
    }

    public int getLocationY() {
        return this.locationY;
    }

    public String getName() {
        try {
            return URLDecoder.decode(this.name, "UTF-8");
        }
        catch(UnsupportedEncodingException unused_ex) {
            return this.name;
        }
    }

    public Point getPoint() {
        return new Point(this.getLocationX(), this.getLocationY());
    }

    public Cafe getSimpleCafeInstace() {
        Cafe cafe0 = new Cafe();
        cafe0.setGrpcode(this.getGrpcode());
        cafe0.setIconImage(this.getIconUrl());
        cafe0.setGrpname(this.getName());
        return cafe0;
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = ((((this.grpcode == null ? 0 : this.grpcode.hashCode()) * 0x1F + (this.fldid == null ? 0 : this.fldid.hashCode())) * 0x1F + this.locationX) * 0x1F + this.locationY) * 0x1F;
        String s = this.itemType;
        if(s != null) {
            v = s.hashCode();
        }
        return v1 + v;
    }

    public boolean isCafeType() {
        return "CAFE".equals(this.itemType);
    }

    public boolean isFolderType() {
        return "CAFE_BUNDLE".equals(this.itemType);
    }

    public boolean isScheduleBoard() {
        return "Q".equals(this.fldType);
    }

    public static AppHomeItem newInstance(Cafe cafe0) {
        return new AppHomeItem("CAFE", cafe0.getGrpcode(), cafe0.getIconImage(), cafe0.getGrpname());
    }

    public static AppHomeItem newInstance(Cafe cafe0, List list0) {
        AppHomeItem appHomeItem0 = new AppHomeItem("CAFE_BUNDLE", cafe0.getGrpcode(), cafe0.getIconImage(), cafe0.getGrpname());
        appHomeItem0.addItems(list0);
        return appHomeItem0;
    }

    public static AppHomeItem newInstance(FavoriteFolder favoriteFolder0) {
        AppHomeItem appHomeItem0 = new AppHomeItem("BOARD", favoriteFolder0.getGrpcode(), favoriteFolder0.getIconImage(), favoriteFolder0.getFldname());
        appHomeItem0.setFldid(favoriteFolder0.getFldid());
        appHomeItem0.setFldType(favoriteFolder0.getFldtype());
        return appHomeItem0;
    }

    public void setFldType(String s) {
        this.fldType = s;
    }

    public void setFldid(String s) {
        this.fldid = s;
    }

    public void setLocationX(int v) {
        this.locationX = v;
    }

    public void setLocationY(int v) {
        this.locationY = v;
    }

    public void setName(String s) {
        try {
            this.name = URLEncoder.encode(s, "UTF-8").replaceAll("\\+", "%20");
        }
        catch(UnsupportedEncodingException unused_ex) {
            this.name = s;
        }
    }

    @Override
    public String toString() {
        return j0.r(new StringBuilder("AppHomeItem{name=\'"), this.name, "\'}");
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        parcel0.writeString(this.grpcode);
        parcel0.writeString(this.fldid);
        parcel0.writeString(this.name);
        parcel0.writeString(this.iconUrl);
        parcel0.writeInt(this.locationX);
        parcel0.writeInt(this.locationY);
        parcel0.writeString(this.itemType);
        parcel0.writeTypedList(this.items);
    }
}

