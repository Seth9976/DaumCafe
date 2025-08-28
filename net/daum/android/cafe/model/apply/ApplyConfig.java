package net.daum.android.cafe.model.apply;

import java.io.Serializable;
import net.daum.android.cafe.util.z;

public class ApplyConfig implements Serializable {
    private String applyType;
    private int articleId;
    private String nickName;
    private String regDate;

    public ApplyConfig() {
        super();
    }

    public String getApplyType() {
        return this.applyType;
    }

    public int getArticleId() {
        return this.articleId;
    }

    public String getNickName() {
        return this.nickName;
    }

    public String getRegDate() {
        return this.regDate;
    }

    // 去混淆评级： 低(20)
    public boolean isLevelUp() {
        return z.isNotEmpty(this.applyType) && this.applyType.equals("levelUp");
    }

    public void setArticleId(int v) {
        this.articleId = v;
    }

    public void setNickName(String s) {
        this.nickName = s;
    }

    public void setRegDate(String s) {
        this.regDate = s;
    }
}

