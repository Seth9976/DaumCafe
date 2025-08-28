package net.daum.android.cafe.v5.domain.model.home;

import B.e;
import androidx.compose.animation.j0;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.domain.base.a;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B\u001F\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\u0006\u0010\u0006\u001A\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000F\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001A\u00020\u0005HÆ\u0003J\t\u0010\u0011\u001A\u00020\u0007HÆ\u0003J\'\u0010\u0012\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00052\b\b\u0002\u0010\u0006\u001A\u00020\u0007HÆ\u0001J\u0013\u0010\u0013\u001A\u00020\u00052\b\u0010\u0014\u001A\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001A\u00020\u0007HÖ\u0001J\t\u0010\u0017\u001A\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\n\u0010\u000BR\u0011\u0010\u0004\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u0004\u0010\fR\u0011\u0010\u0006\u001A\u00020\u0007¢\u0006\b\n\u0000\u001A\u0004\b\r\u0010\u000E¨\u0006\u0018"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/home/HomeTrendKeywordModel;", "Lnet/daum/android/cafe/v5/domain/base/BaseModel;", "term", "", "isNew", "", "rankChange", "", "<init>", "(Ljava/lang/String;ZI)V", "getTerm", "()Ljava/lang/String;", "()Z", "getRankChange", "()I", "component1", "component2", "component3", "copy", "equals", "other", "", "hashCode", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class HomeTrendKeywordModel implements a {
    public static final int $stable;
    private final boolean isNew;
    private final int rankChange;
    private final String term;

    public HomeTrendKeywordModel(String s, boolean z, int v) {
        A.checkNotNullParameter(s, "term");
        super();
        this.term = s;
        this.isNew = z;
        this.rankChange = v;
    }

    public final String component1() {
        return this.term;
    }

    public final boolean component2() {
        return this.isNew;
    }

    public final int component3() {
        return this.rankChange;
    }

    public final HomeTrendKeywordModel copy(String s, boolean z, int v) {
        A.checkNotNullParameter(s, "term");
        return new HomeTrendKeywordModel(s, z, v);
    }

    public static HomeTrendKeywordModel copy$default(HomeTrendKeywordModel homeTrendKeywordModel0, String s, boolean z, int v, int v1, Object object0) {
        if((v1 & 1) != 0) {
            s = homeTrendKeywordModel0.term;
        }
        if((v1 & 2) != 0) {
            z = homeTrendKeywordModel0.isNew;
        }
        if((v1 & 4) != 0) {
            v = homeTrendKeywordModel0.rankChange;
        }
        return homeTrendKeywordModel0.copy(s, z, v);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof HomeTrendKeywordModel)) {
            return false;
        }
        if(!A.areEqual(this.term, ((HomeTrendKeywordModel)object0).term)) {
            return false;
        }
        return this.isNew == ((HomeTrendKeywordModel)object0).isNew ? this.rankChange == ((HomeTrendKeywordModel)object0).rankChange : false;
    }

    public final int getRankChange() {
        return this.rankChange;
    }

    public final String getTerm() {
        return this.term;
    }

    @Override
    public int hashCode() {
        return this.rankChange + j0.f(this.term.hashCode() * 0x1F, 0x1F, this.isNew);
    }

    public final boolean isNew() {
        return this.isNew;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("HomeTrendKeywordModel(term=");
        stringBuilder0.append(this.term);
        stringBuilder0.append(", isNew=");
        stringBuilder0.append(this.isNew);
        stringBuilder0.append(", rankChange=");
        return e.l(this.rankChange, ")", stringBuilder0);
    }
}

