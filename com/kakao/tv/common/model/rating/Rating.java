package com.kakao.tv.common.model.rating;

import androidx.annotation.Keep;
import com.kakao.tv.common.model.AgeType;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Keep
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\u0006\u0010\u0005\u001A\u00020\u0006\u0012\f\u0010\u0007\u001A\b\u0012\u0004\u0012\u00020\u00030\b¢\u0006\u0002\u0010\tR\u0011\u0010\u0005\u001A\u00020\u0006¢\u0006\b\n\u0000\u001A\u0004\b\n\u0010\u000BR\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000E\u0010\rR\u0017\u0010\u0007\u001A\b\u0012\u0004\u0012\u00020\u00030\b¢\u0006\b\n\u0000\u001A\u0004\b\u000F\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/kakao/tv/common/model/rating/Rating;", "", "companyName", "", "serialNumber", "ageLimit", "Lcom/kakao/tv/common/model/AgeType;", "values", "", "(Ljava/lang/String;Ljava/lang/String;Lcom/kakao/tv/common/model/AgeType;Ljava/util/List;)V", "getAgeLimit", "()Lcom/kakao/tv/common/model/AgeType;", "getCompanyName", "()Ljava/lang/String;", "getSerialNumber", "getValues", "()Ljava/util/List;", "kakaotv-common-release"}, k = 1, mv = {1, 4, 1})
public final class Rating {
    private final AgeType ageLimit;
    private final String companyName;
    private final String serialNumber;
    private final List values;

    public Rating(String s, String s1, AgeType ageType0, List list0) {
        A.checkNotNullParameter(s, "companyName");
        A.checkNotNullParameter(s1, "serialNumber");
        A.checkNotNullParameter(ageType0, "ageLimit");
        A.checkNotNullParameter(list0, "values");
        super();
        this.companyName = s;
        this.serialNumber = s1;
        this.ageLimit = ageType0;
        this.values = list0;
    }

    public final AgeType getAgeLimit() {
        return this.ageLimit;
    }

    public final String getCompanyName() {
        return this.companyName;
    }

    public final String getSerialNumber() {
        return this.serialNumber;
    }

    public final List getValues() {
        return this.values;
    }
}

