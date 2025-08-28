package net.daum.android.cafe.model.hotply;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import net.daum.android.cafe.util.z;

public class BoardWithHotplys implements Serializable {
    private HashMap alreadyRegBoards;
    private List board;

    public BoardWithHotplys() {
        super();
        this.board = new ArrayList();
        this.alreadyRegBoards = new HashMap();
    }

    public List getBoard() {
        List list0 = this.board;
        return list0 != null ? list0 : new ArrayList();
    }

    public BoardWithHotply getBoard(String s, List list0) {
        if(z.isEmpty(s)) {
            return null;
        }
        if(list0 != null && !list0.isEmpty()) {
            for(Object object0: list0) {
                BoardWithHotply boardWithHotply0 = (BoardWithHotply)object0;
                if(boardWithHotply0 != null && s.equals(boardWithHotply0.getFldid())) {
                    return boardWithHotply0;
                }
                if(false) {
                    break;
                }
            }
        }
        return null;
    }

    public void setBoard(List list0) {
        this.board = list0;
    }
}

