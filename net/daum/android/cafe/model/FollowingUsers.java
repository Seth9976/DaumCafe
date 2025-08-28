package net.daum.android.cafe.model;

import androidx.compose.ui.contentcapture.a;
import java.util.ArrayList;
import java.util.List;

public class FollowingUsers extends RequestResult {
    private List followingUserList;
    private boolean showBizBoard;

    public FollowingUsers() {
        super();
        this.followingUserList = new ArrayList();
    }

    public List getList() {
        return this.followingUserList;
    }

    public boolean isShowBizBoard() {
        return this.showBizBoard;
    }

    @Override  // net.daum.android.cafe.model.RequestResult
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append(super.toString());
        stringBuilder0.append(" FollowingUsers{followingUserList=");
        return a.u(stringBuilder0, this.followingUserList, '}');
    }
}

