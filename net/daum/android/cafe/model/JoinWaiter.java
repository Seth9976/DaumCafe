package net.daum.android.cafe.model;

import androidx.compose.ui.contentcapture.a;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.util.z;

public class JoinWaiter implements Serializable {
    private String address;
    private List answer;
    private String daumid;
    private String profileimg;
    private String regdt;
    private String sex;
    private String userid;
    private String username;

    public JoinWaiter() {
        super();
        this.profileimg = "";
        this.userid = "";
        this.username = "";
        this.daumid = "";
        this.regdt = "";
        this.sex = "";
        this.address = "";
        this.answer = new ArrayList();
    }

    public String getAddress() {
        return this.address;
    }

    public List getAnswer() {
        return this.answer;
    }

    public String getDaumid() {
        return this.daumid;
    }

    public String getProfileimg() {
        return this.profileimg;
    }

    public String getRegdt() {
        return this.regdt;
    }

    public String getSex() {
        return this.sex;
    }

    public int getSexValue() {
        if(z.isNotEmpty(this.sex)) {
            String s = this.sex;
            s.getClass();
            switch(s) {
                case "F": {
                    return Z0.PendingJoinItemView_female;
                }
                case "M": {
                    return Z0.PendingJoinItemView_male;
                }
                case "unknown": {
                    return Z0.PendingJoinItemView_unknown;
                }
                default: {
                    return Z0.PendingJoinItemView_unknown;
                }
            }
        }
        return Z0.PendingJoinItemView_unknown;
    }

    public String getUserid() {
        return this.userid;
    }

    public String getUsername() {
        return this.username;
    }

    public void setAddress(String s) {
        this.address = s;
    }

    public void setAnswer(List list0) {
        this.answer = list0;
    }

    public void setDaumid(String s) {
        this.daumid = s;
    }

    public void setProfileimg(String s) {
        this.profileimg = s;
    }

    public void setRegdt(String s) {
        this.regdt = s;
    }

    public void setSex(String s) {
        this.sex = s;
    }

    public void setUserid(String s) {
        this.userid = s;
    }

    public void setUsername(String s) {
        this.username = s;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("JoinWaiter{userid=\'");
        stringBuilder0.append(this.userid);
        stringBuilder0.append("\', username=\'");
        stringBuilder0.append(this.username);
        stringBuilder0.append("\', daumid=\'");
        stringBuilder0.append(this.daumid);
        stringBuilder0.append("\', regdt=\'");
        stringBuilder0.append(this.regdt);
        stringBuilder0.append("\', sex=\'");
        stringBuilder0.append(this.sex);
        stringBuilder0.append("\', answer=");
        return a.u(stringBuilder0, this.answer, '}');
    }
}

