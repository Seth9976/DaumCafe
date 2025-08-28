package net.daum.android.cafe.model;

import androidx.compose.animation.j0;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import net.daum.android.cafe.util.z;

public class Boards extends RequestResult implements Serializable {
    private List board;
    private CafeInfo cafeInfo;
    private String iconImage;
    private Member member;

    public Boards() {
        super();
        this.board = new ArrayList();
    }

    public List getBoard() {
        List list0 = this.board;
        return list0 != null ? list0 : new ArrayList();
    }

    public Board getBoard(String s) {
        return this.getBoard(s, this.board);
    }

    public Board getBoard(String s, List list0) {
        if(z.isEmpty(s)) {
            return null;
        }
        if(list0 != null && !list0.isEmpty()) {
            for(Object object0: list0) {
                Board board0 = (Board)object0;
                if(board0 != null && s.equals(board0.getFldid())) {
                    return board0;
                }
                if(false) {
                    break;
                }
            }
        }
        return null;
    }

    public CafeInfo getCafeInfo() {
        return this.cafeInfo;
    }

    public String getIconImage() {
        return this.iconImage;
    }

    public Member getMember() {
        return this.member;
    }

    public void setBoard(List list0) {
        this.board = list0;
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

    @Override  // net.daum.android.cafe.model.RequestResult
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append(super.toString());
        stringBuilder0.append(" Boards{cafeInfo=");
        stringBuilder0.append(this.cafeInfo);
        stringBuilder0.append(", member=");
        stringBuilder0.append(this.member);
        stringBuilder0.append(", board=");
        stringBuilder0.append(this.board);
        stringBuilder0.append(", iconImage=\'");
        return j0.r(stringBuilder0, this.iconImage, "\'}");
    }

    public void trimFolderNames() {
        List list0 = this.board;
        if(list0 == null) {
            return;
        }
        for(Object object0: list0) {
            ((Board)object0).trimFolderName();
        }
    }
}

