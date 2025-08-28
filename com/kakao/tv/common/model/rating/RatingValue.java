package com.kakao.tv.common.model.rating;

import androidx.annotation.Keep;
import kotlin.Metadata;

@Keep
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0007\u0018\u00002\u00020\u0001BK\u0012\b\u0010\u0002\u001A\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001A\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001A\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001A\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001A\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001A\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001A\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\nR\u0013\u0010\u0004\u001A\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\fR\u0013\u0010\u0007\u001A\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001A\u0004\b\r\u0010\fR\u0013\u0010\b\u001A\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000E\u0010\fR\u0013\u0010\u0005\u001A\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000F\u0010\fR\u0013\u0010\u0006\u001A\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0010\u0010\fR\u0013\u0010\u0002\u001A\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0011\u0010\fR\u0013\u0010\t\u001A\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0012\u0010\f¨\u0006\u0013"}, d2 = {"Lcom/kakao/tv/common/model/rating/RatingValue;", "", "subject", "Lcom/kakao/tv/common/model/rating/RatingGrade;", "dialogue", "imitation", "sexual", "drug", "fear", "violence", "(Lcom/kakao/tv/common/model/rating/RatingGrade;Lcom/kakao/tv/common/model/rating/RatingGrade;Lcom/kakao/tv/common/model/rating/RatingGrade;Lcom/kakao/tv/common/model/rating/RatingGrade;Lcom/kakao/tv/common/model/rating/RatingGrade;Lcom/kakao/tv/common/model/rating/RatingGrade;Lcom/kakao/tv/common/model/rating/RatingGrade;)V", "getDialogue", "()Lcom/kakao/tv/common/model/rating/RatingGrade;", "getDrug", "getFear", "getImitation", "getSexual", "getSubject", "getViolence", "kakaotv-common-release"}, k = 1, mv = {1, 4, 1})
public final class RatingValue {
    private final RatingGrade dialogue;
    private final RatingGrade drug;
    private final RatingGrade fear;
    private final RatingGrade imitation;
    private final RatingGrade sexual;
    private final RatingGrade subject;
    private final RatingGrade violence;

    public RatingValue(RatingGrade ratingGrade0, RatingGrade ratingGrade1, RatingGrade ratingGrade2, RatingGrade ratingGrade3, RatingGrade ratingGrade4, RatingGrade ratingGrade5, RatingGrade ratingGrade6) {
        super();
        this.subject = ratingGrade0;
        this.dialogue = ratingGrade1;
        this.imitation = ratingGrade2;
        this.sexual = ratingGrade3;
        this.drug = ratingGrade4;
        this.fear = ratingGrade5;
        this.violence = ratingGrade6;
    }

    public final RatingGrade getDialogue() {
        return this.dialogue;
    }

    public final RatingGrade getDrug() {
        return this.drug;
    }

    public final RatingGrade getFear() {
        return this.fear;
    }

    public final RatingGrade getImitation() {
        return this.imitation;
    }

    public final RatingGrade getSexual() {
        return this.sexual;
    }

    public final RatingGrade getSubject() {
        return this.subject;
    }

    public final RatingGrade getViolence() {
        return this.violence;
    }
}

