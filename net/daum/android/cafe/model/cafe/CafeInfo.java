package net.daum.android.cafe.model.cafe;

import android.text.Html;
import java.io.Serializable;
import net.daum.android.cafe.model.CafeRoleInfo;
import r6.c;

public class CafeInfo implements Serializable {
    @c("public")
    private Boolean _public;
    private Boolean blind;
    private CafeRoleInfo cafeRoleInfo;
    private String categoryName;
    private String grpcode;
    private String grpid;
    private String grpname;
    private String node;
    private String parentCategoryName;
    private String roleicontype;
    private static final long serialVersionUID = -7808084143383704047L;
    private Integer svcCode;
    private Boolean useJoinApproval;
    private Boolean useRecentCmtArticle;

    public CafeInfo() {
        super();
    }

    public CafeRoleInfo getCafeRoleInfo() {
        return this.cafeRoleInfo;
    }

    public String getGrpcode() {
        return this.grpcode;
    }

    public String getGrpid() {
        return this.grpid;
    }

    public String getName() {
        return String.valueOf(Html.fromHtml(this.grpname));
    }

    public String getNode() {
        return this.node;
    }

    public Boolean getPublic() {
        return this._public;
    }

    public void setGrpcode(String s) {
        this.grpcode = s;
    }

    public void setGrpid(String s) {
        this.grpid = s;
    }

    public void setName(String s) {
        this.grpname = String.valueOf(Html.fromHtml(s));
    }

    public void setNode(String s) {
        this.node = s;
    }

    public void setPublic(Boolean boolean0) {
        this._public = boolean0;
    }
}

