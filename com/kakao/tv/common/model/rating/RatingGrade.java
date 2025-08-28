package com.kakao.tv.common.model.rating;

import androidx.annotation.Keep;
import kotlin.Metadata;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Keep
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0087\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/kakao/tv/common/model/rating/RatingGrade;", "", "(Ljava/lang/String;I)V", "NONE", "LOW", "NORMAL", "LOW_HIGH", "MEDIUM_HIGH", "HIGH", "kakaotv-common-release"}, k = 1, mv = {1, 4, 1})
public final class RatingGrade extends Enum {
    private static final RatingGrade[] $VALUES;
    public static final enum RatingGrade HIGH;
    public static final enum RatingGrade LOW;
    public static final enum RatingGrade LOW_HIGH;
    public static final enum RatingGrade MEDIUM_HIGH;
    public static final enum RatingGrade NONE;
    public static final enum RatingGrade NORMAL;

    static {
        RatingGrade.NONE = new RatingGrade("NONE", 0);
        RatingGrade.LOW = new RatingGrade("LOW", 1);
        RatingGrade.NORMAL = new RatingGrade("NORMAL", 2);
        RatingGrade.LOW_HIGH = new RatingGrade("LOW_HIGH", 3);
        RatingGrade.MEDIUM_HIGH = new RatingGrade("MEDIUM_HIGH", 4);
        RatingGrade.HIGH = new RatingGrade("HIGH", 5);
        RatingGrade.$VALUES = new RatingGrade[]{RatingGrade.NONE, RatingGrade.LOW, RatingGrade.NORMAL, RatingGrade.LOW_HIGH, RatingGrade.MEDIUM_HIGH, RatingGrade.HIGH};
    }

    private RatingGrade(String s, int v) {
        super(s, v);
    }

    public static RatingGrade valueOf(String s) {
        return (RatingGrade)Enum.valueOf(RatingGrade.class, s);
    }

    public static RatingGrade[] values() {
        return (RatingGrade[])RatingGrade.$VALUES.clone();
    }
}

