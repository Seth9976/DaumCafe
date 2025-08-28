package net.daum.android.cafe.model;

import java.util.ArrayList;
import net.daum.android.cafe.util.z;
import vd.e;

public class Keyword extends RequestResult implements e {
    String analyzedKeyword;
    String fldid;
    String fldname;
    String grpid;
    String grpname;
    String iconImage;
    int id;
    String keyword;
    String pushyn;
    String regdt;
    String userid;
    String version;

    public Keyword() {
        super();
    }

    @Override  // vd.e
    public ArrayList getFilterList() {
        ArrayList arrayList0 = new ArrayList();
        arrayList0.add(this.grpid);
        arrayList0.add(this.fldid);
        return arrayList0;
    }

    // 去混淆评级： 低(20)
    public String getFldid() {
        return !z.isNotEmpty(this.grpid) || !z.isEmpty(this.fldid) ? this.fldid : "_all";
    }

    public String getFldname() {
        if(this.isAllFld()) {
            this.fldname = "전체 게시판";
        }
        return this.fldname;
    }

    public String getGrpid() {
        return this.grpid;
    }

    public String getGrpname() {
        return this.grpname;
    }

    public String getIconImage() {
        return this.iconImage;
    }

    public int getId() {
        return this.id;
    }

    public String getKeyword() {
        return this.keyword;
    }

    public String getPushyn() {
        return this.pushyn;
    }

    public String getRegdt() {
        return this.regdt;
    }

    public String getUserid() {
        return this.userid;
    }

    public String getVersion() {
        return this.version;
    }

    public boolean isAllFld() {
        return "_all".equals(this.fldid);
    }

    public void setFldid(String s) {
        this.fldid = s;
    }

    public void setFldname(String s) {
        this.fldname = s;
    }

    public void setGrpid(String s) {
        this.grpid = s;
    }

    public void setGrpname(String s) {
        this.grpname = s;
    }

    public void setIconImage(String s) {
        this.iconImage = s;
    }

    public void setId(int v) {
        this.id = v;
    }

    public void setKeyword(String s) {
        this.keyword = s;
    }

    public void setPushyn(String s) {
        this.pushyn = s;
    }

    public void setRegdt(String s) {
        this.regdt = s;
    }

    public void setUserid(String s) {
        this.userid = s;
    }

    public void setVersion(String s) {
        this.version = s;
    }
}

