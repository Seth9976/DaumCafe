package net.daum.android.cafe.model.admin;

import java.text.ParseException;
import java.util.Date;
import net.daum.android.cafe.util.K;

public class DailyStat {
    public static final int ARTICLE = 2;
    public static final int COMMENT = 3;
    public static final int MEMBER = 1;
    public static final int VISIT;
    private int collectDt;
    private int newArticleCnt;
    private int newCommentCnt;
    private int newMemberCnt;
    private int visitCnt;
    private int visitMemberCnt;

    public DailyStat() {
        super();
    }

    public Date getCollectDt() {
        try {
            return K.parseYYYYMMdd(String.valueOf(this.collectDt));
        }
        catch(ParseException parseException0) {
            parseException0.printStackTrace();
            return new Date();
        }
    }

    public int getData(int v) {
        if(v == 0) {
            return this.visitCnt;
        }
        switch(v) {
            case 1: {
                return this.newMemberCnt;
            }
            case 2: {
                return this.newArticleCnt;
            }
            case 3: {
                return this.newCommentCnt;
            }
            default: {
                return 0;
            }
        }
    }
}

