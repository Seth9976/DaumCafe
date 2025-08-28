package net.daum.android.cafe.model.schedule;

import java.util.ArrayList;
import java.util.List;
import net.daum.android.cafe.model.Member;
import net.daum.android.cafe.model.RequestResult;

public class ScheduleInfo extends RequestResult {
    private int calendarId;
    private List categories;
    private ScheduleFolderInfo favoriteFolder;
    private Member member;

    public ScheduleInfo() {
        super();
        this.categories = new ArrayList();
    }

    public boolean emptyFavoriteFolder() {
        return this.favoriteFolder == null;
    }

    public int getCalendarId() {
        return this.calendarId;
    }

    public List getCategories() {
        return this.categories;
    }

    public String getUserid() {
        return this.member == null ? "" : this.member.getUserid();
    }

    public boolean isAdmin() {
        return this.member.isAdmin();
    }

    public boolean isGuest() {
        return this.member != null && this.member.isGuest();
    }

    public boolean isNotiYN() {
        return this.favoriteFolder != null && this.favoriteFolder.isNotiYN();
    }

    public void setNotiYN(String s, String s1, String s2) {
        ScheduleFolderInfo scheduleFolderInfo0 = this.favoriteFolder;
        if(scheduleFolderInfo0 != null) {
            scheduleFolderInfo0.setNotiyn(s2);
            return;
        }
        this.favoriteFolder = new ScheduleFolderInfo(s, s1, s2);
    }
}

