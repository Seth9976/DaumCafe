package net.daum.android.cafe.model.join;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import net.daum.android.cafe.model.CafeInfo;
import net.daum.android.cafe.model.Member;
import net.daum.android.cafe.model.RequestResult;
import net.daum.android.cafe.util.z;

public class Join extends RequestResult implements Serializable {
    private CafeInfo cafeInfo;
    private String iconImage;
    private List joinQuestion;
    private String joinQuiz;
    private Member member;
    private String userStipulation;

    public Join() {
        super();
    }

    public CafeInfo getCafeInfo() {
        return this.cafeInfo;
    }

    public String getIconImage() {
        return this.iconImage;
    }

    public List getJoinQuestion() {
        if(this.joinQuestion == null) {
            this.joinQuestion = new ArrayList();
        }
        return this.joinQuestion;
    }

    public String getJoinQuiz() {
        return this.joinQuiz;
    }

    public Member getMember() {
        return this.member;
    }

    public String getUserStipulation() {
        return this.userStipulation;
    }

    public boolean hasJoinQuiz() {
        return z.isNotEmpty(this.joinQuiz);
    }

    public void setCafeInfo(CafeInfo cafeInfo0) {
        this.cafeInfo = cafeInfo0;
    }

    public void setIconImage(String s) {
        this.iconImage = s;
    }

    public void setMember(Member member0) {
        this.member = member0;
    }
}

