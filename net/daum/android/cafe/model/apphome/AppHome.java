package net.daum.android.cafe.model.apphome;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;
import net.daum.android.cafe.util.z;
import r6.c;

public class AppHome implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    @c("AppHomePanels")
    private List appHomePanels;

    static {
        AppHome.CREATOR = new Parcelable.Creator() {
            {
                super();
            }

            @Override  // android.os.Parcelable$Creator
            public Object createFromParcel(Parcel parcel0) {
                return this.createFromParcel(parcel0);
            }

            public AppHome createFromParcel(Parcel parcel0) {
                return new AppHome(parcel0);
            }

            @Override  // android.os.Parcelable$Creator
            public Object[] newArray(int v) {
                return this.newArray(v);
            }

            public AppHome[] newArray(int v) {
                return new AppHome[v];
            }
        };
    }

    public AppHome() {
        super();
        this.appHomePanels = new ArrayList();
    }

    public AppHome(Parcel parcel0) {
        super();
        this.appHomePanels = new ArrayList();
        ArrayList arrayList0 = new ArrayList();
        this.appHomePanels = arrayList0;
        parcel0.readList(arrayList0, AppHomePanel.class.getClassLoader());
    }

    public static AppHome createDefaultAppHome(String s) {
        AppHome appHome0 = new AppHome();
        AppHomePanel appHomePanel0 = AppHomePanel.createAppHomePanel();
        if(z.isNotEmpty(s)) {
            appHomePanel0.setBackground(s);
        }
        appHome0.appHomePanels.add(appHomePanel0);
        return appHome0;
    }

    public void createPanel(String s) {
        AppHomePanel appHomePanel0 = AppHomePanel.createAppHomePanel();
        appHomePanel0.setBackground(s);
        this.appHomePanels.add(appHomePanel0);
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public List getAppHomePanels() {
        return this.appHomePanels;
    }

    public boolean isEmpty() {
        if(!this.appHomePanels.isEmpty() && this.appHomePanels.size() > 1) {
            return false;
        }
        AppHomePanel appHomePanel0 = (AppHomePanel)this.appHomePanels.get(0);
        return appHomePanel0.getItems().isEmpty() && z.isEmpty(appHomePanel0.getBgUrl());
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        parcel0.writeList(this.appHomePanels);
    }
}

