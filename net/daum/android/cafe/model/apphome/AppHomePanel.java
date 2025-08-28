package net.daum.android.cafe.model.apphome;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;
import net.daum.android.cafe.util.z;
import r6.c;

public class AppHomePanel implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    @c("bg_url")
    private String bgUrl;
    private List items;

    static {
        AppHomePanel.CREATOR = new Parcelable.Creator() {
            {
                super();
            }

            @Override  // android.os.Parcelable$Creator
            public Object createFromParcel(Parcel parcel0) {
                return this.createFromParcel(parcel0);
            }

            public AppHomePanel createFromParcel(Parcel parcel0) {
                return new AppHomePanel(parcel0);
            }

            @Override  // android.os.Parcelable$Creator
            public Object[] newArray(int v) {
                return this.newArray(v);
            }

            public AppHomePanel[] newArray(int v) {
                return new AppHomePanel[v];
            }
        };
    }

    public AppHomePanel() {
        super();
        this.items = new ArrayList();
    }

    public AppHomePanel(Parcel parcel0) {
        super();
        this.items = new ArrayList();
        this.items = parcel0.createTypedArrayList(AppHomeItem.CREATOR);
        this.bgUrl = parcel0.readString();
    }

    public static AppHomePanel createAppHomePanel() {
        return new AppHomePanel();
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getBgUrl() {
        return this.bgUrl;
    }

    public List getItems() {
        return this.items;
    }

    // 去混淆评级： 低(20)
    public boolean isDefaultBakcgroundImage() {
        return z.isNotEmpty(this.bgUrl) && this.bgUrl.contains("defaultImage");
    }

    public void setBackground(String s) {
        this.bgUrl = s;
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        parcel0.writeTypedList(this.items);
        parcel0.writeString(this.bgUrl);
    }
}

