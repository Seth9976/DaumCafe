package net.daum.android.cafe.model;

import android.text.Html;
import android.text.Spanned;
import java.io.Serializable;
import net.daum.android.cafe.util.z;
import r6.c;

public class CafeInfo implements Serializable {
    @c("public")
    private boolean _public;
    private CafeRoleInfo cafeRoleInfo;
    private String categoryName;
    private FanCafe fancafe;
    private String grpcode;
    private String grpid;
    private String iconImage;
    private boolean isFanCafe;
    private boolean isGameCafe;
    private boolean isPopularCafe;
    private String name;
    private String node;
    private String parentCategoryName;
    private static final long serialVersionUID = -7808084143383704047L;
    private boolean useJoinApproval;

    public CafeInfo() {
        super();
    }

    public CafeRoleInfo getCafeRoleInfo() {
        return this.cafeRoleInfo;
    }

    public String getCategoryName() {
        return this.categoryName;
    }

    public Spanned getEscapedName() {
        return Html.fromHtml(z.escapeHtmlForOnlyLTGT(this.getTrimName()));
    }

    public FanCafe getFanCafeInfo() {
        return this.fancafe;
    }

    public String getGrpcode() {
        return this.grpcode;
    }

    public String getGrpid() {
        return this.grpid;
    }

    public String getIconImage() {
        return this.iconImage;
    }

    public String getName() {
        return this.name;
    }

    public String getNode() {
        return this.node;
    }

    public String getParentCategoryName() {
        return this.parentCategoryName;
    }

    public boolean getPublic() {
        return this._public;
    }

    private String getTrimName() {
        return this.name == null ? "" : this.name.replaceAll("\\s+$", "");
    }

    public boolean getUseJoinApproval() {
        return this.useJoinApproval;
    }

    public boolean isFanEmblem() {
        return this.isFanCafe;
    }

    public boolean isGameEmblem() {
        return this.isGameCafe;
    }

    public boolean isPopularEmblem() {
        return this.isPopularCafe;
    }

    public void setGrpcode(String s) {
        this.grpcode = s;
    }

    public void setGrpid(String s) {
        this.grpid = s;
    }

    public void setIconImage(String s) {
        this.iconImage = s;
    }

    public void setName(String s) {
        this.name = s;
    }

    public void setNode(String s) {
        this.node = s;
    }

    public void setPublic(boolean z) {
        this._public = z;
    }

    public boolean useCheerWidget() {
        return this.fancafe != null && this.fancafe.isUseCheerWidget();
    }
}

