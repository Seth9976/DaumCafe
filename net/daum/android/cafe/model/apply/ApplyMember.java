package net.daum.android.cafe.model.apply;

import java.io.Serializable;

public class ApplyMember implements Serializable {
    private String userId;
    private String userName;
    private String userProfile;

    public ApplyMember() {
        super();
    }

    public String getUserId() {
        return this.userId;
    }

    public String getUserName() {
        return this.userName;
    }

    public String getUserProfile() {
        return this.userProfile;
    }

    public void setUserId(String s) {
        this.userId = s;
    }

    public void setUserName(String s) {
        this.userName = s;
    }

    public void setUserProfile(String s) {
        this.userProfile = s;
    }
}

