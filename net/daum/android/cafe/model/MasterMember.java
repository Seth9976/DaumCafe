package net.daum.android.cafe.model;

import java.io.Serializable;

public class MasterMember implements Serializable {
    private boolean admin;
    private boolean adminView;
    private boolean delete;
    private boolean modify;
    private boolean read;

    public MasterMember() {
        super();
    }

    public boolean isAdmin() {
        return this.admin;
    }

    public boolean isAdminView() {
        return this.adminView;
    }

    public boolean isDelete() {
        return this.delete;
    }

    public boolean isModify() {
        return this.modify;
    }

    public boolean isRead() {
        return this.read;
    }
}

