package net.daum.android.cafe.v5.domain.model.home;

import androidx.compose.animation.j0;
import com.google.common.base.z;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u000E\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\f\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001A\u00020\u0006\u0012\u0006\u0010\u0007\u001A\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u000F\u0010\u0011\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0012\u001A\u00020\u0006HÆ\u0003J\t\u0010\u0013\u001A\u00020\bHÆ\u0003J-\u0010\u0014\u001A\u00020\u00002\u000E\b\u0002\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001A\u00020\u00062\b\b\u0002\u0010\u0007\u001A\u00020\bHÆ\u0001J\u0013\u0010\u0015\u001A\u00020\b2\b\u0010\u0016\u001A\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001A\u00020\u0019HÖ\u0001J\t\u0010\u001A\u001A\u00020\u0006HÖ\u0001R\u0017\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\fR\u0011\u0010\u0005\u001A\u00020\u0006¢\u0006\b\n\u0000\u001A\u0004\b\r\u0010\u000ER\u0011\u0010\u0007\u001A\u00020\b¢\u0006\b\n\u0000\u001A\u0004\b\u000F\u0010\u0010¨\u0006\u001B"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/home/HomeTrendKeywordItemModel;", "Lnet/daum/android/cafe/v5/domain/model/home/HomeItemModel;", "searchTerms", "", "Lnet/daum/android/cafe/v5/domain/model/home/HomeTrendKeywordModel;", "time", "", "showBizBoard", "", "<init>", "(Ljava/util/List;Ljava/lang/String;Z)V", "getSearchTerms", "()Ljava/util/List;", "getTime", "()Ljava/lang/String;", "getShowBizBoard", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "", "hashCode", "", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class HomeTrendKeywordItemModel implements HomeItemModel {
    public static final int $stable = 8;
    private final List searchTerms;
    private final boolean showBizBoard;
    private final String time;

    public HomeTrendKeywordItemModel(List list0, String s, boolean z) {
        A.checkNotNullParameter(list0, "searchTerms");
        A.checkNotNullParameter(s, "time");
        super();
        this.searchTerms = list0;
        this.time = s;
        this.showBizBoard = z;
    }

    public final List component1() {
        return this.searchTerms;
    }

    public final String component2() {
        return this.time;
    }

    public final boolean component3() {
        return this.showBizBoard;
    }

    public final HomeTrendKeywordItemModel copy(List list0, String s, boolean z) {
        A.checkNotNullParameter(list0, "searchTerms");
        A.checkNotNullParameter(s, "time");
        return new HomeTrendKeywordItemModel(list0, s, z);
    }

    public static HomeTrendKeywordItemModel copy$default(HomeTrendKeywordItemModel homeTrendKeywordItemModel0, List list0, String s, boolean z, int v, Object object0) {
        if((v & 1) != 0) {
            list0 = homeTrendKeywordItemModel0.searchTerms;
        }
        if((v & 2) != 0) {
            s = homeTrendKeywordItemModel0.time;
        }
        if((v & 4) != 0) {
            z = homeTrendKeywordItemModel0.showBizBoard;
        }
        return homeTrendKeywordItemModel0.copy(list0, s, z);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof HomeTrendKeywordItemModel)) {
            return false;
        }
        if(!A.areEqual(this.searchTerms, ((HomeTrendKeywordItemModel)object0).searchTerms)) {
            return false;
        }
        return A.areEqual(this.time, ((HomeTrendKeywordItemModel)object0).time) ? this.showBizBoard == ((HomeTrendKeywordItemModel)object0).showBizBoard : false;
    }

    public final List getSearchTerms() {
        return this.searchTerms;
    }

    public final boolean getShowBizBoard() {
        return this.showBizBoard;
    }

    public final String getTime() {
        return this.time;
    }

    @Override
    public int hashCode() {
        return Boolean.hashCode(this.showBizBoard) + j0.e(this.searchTerms.hashCode() * 0x1F, 0x1F, this.time);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("HomeTrendKeywordItemModel(searchTerms=");
        stringBuilder0.append(this.searchTerms);
        stringBuilder0.append(", time=");
        stringBuilder0.append(this.time);
        stringBuilder0.append(", showBizBoard=");
        return z.l(stringBuilder0, this.showBizBoard, ")");
    }
}

