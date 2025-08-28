package net.daum.android.cafe.v5.presentation.model.home;

import B.e;
import android.content.Context;
import android.text.format.DateFormat;
import androidx.compose.animation.j0;
import com.google.common.base.z;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.text.M;
import kotlin.text.Y;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.extension.n;
import net.daum.android.cafe.util.c0;
import net.daum.android.cafe.v5.domain.model.home.HomeTrendKeywordItemModel;
import net.daum.android.cafe.v5.domain.model.home.HomeTrendKeywordModel;
import net.daum.android.cafe.v5.presentation.base.a;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\u000B\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b\u0005\b\u0087\b\u0018\u0000 %2\u00020\u0001:\u0002%&B%\u0012\f\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001A\u00020\u0006\u0012\u0006\u0010\u0007\u001A\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u000E\u0010\u0011\u001A\u00020\u00062\u0006\u0010\u0012\u001A\u00020\u0013J(\u0010\u0014\u001A\u00020\u00062\u0006\u0010\u0012\u001A\u00020\u00132\u0006\u0010\u0015\u001A\u00020\b2\u0006\u0010\u0016\u001A\u00020\b2\u0006\u0010\u0017\u001A\u00020\u0018H\u0002J(\u0010\u0019\u001A\u00020\u00062\u0006\u0010\u0012\u001A\u00020\u00132\u0006\u0010\u0015\u001A\u00020\b2\u0006\u0010\u0016\u001A\u00020\b2\u0006\u0010\u0017\u001A\u00020\u0018H\u0002J\b\u0010\u001A\u001A\u0004\u0018\u00010\u001BJ\u000F\u0010\u001C\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u001D\u001A\u00020\u0006HÆ\u0003J\t\u0010\u001E\u001A\u00020\bHÆ\u0003J-\u0010\u001F\u001A\u00020\u00002\u000E\b\u0002\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001A\u00020\u00062\b\b\u0002\u0010\u0007\u001A\u00020\bHÆ\u0001J\u0013\u0010 \u001A\u00020\b2\b\u0010!\u001A\u0004\u0018\u00010\"HÖ\u0003J\t\u0010#\u001A\u00020\u0018HÖ\u0001J\t\u0010$\u001A\u00020\u0006HÖ\u0001R\u0017\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\fR\u0011\u0010\u0005\u001A\u00020\u0006¢\u0006\b\n\u0000\u001A\u0004\b\r\u0010\u000ER\u0011\u0010\u0007\u001A\u00020\b¢\u0006\b\n\u0000\u001A\u0004\b\u000F\u0010\u0010¨\u0006\'"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/home/HomeTrendKeywordItem;", "Lnet/daum/android/cafe/v5/presentation/model/home/HomeItem;", "searchTerms", "", "Lnet/daum/android/cafe/v5/presentation/model/home/HomeTrendKeywordItem$Keyword;", "time", "", "showBizBoard", "", "<init>", "(Ljava/util/List;Ljava/lang/String;Z)V", "getSearchTerms", "()Ljava/util/List;", "getTime", "()Ljava/lang/String;", "getShowBizBoard", "()Z", "toTimeText", "context", "Landroid/content/Context;", "toTimeTextAsKor", "isPm", "is24HourFormat", "hour", "", "toTimeTextAsEng", "getDayAndHour", "Lnet/daum/android/cafe/extension/DayHour;", "component1", "component2", "component3", "copy", "equals", "other", "", "hashCode", "toString", "Companion", "Keyword", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class HomeTrendKeywordItem implements HomeItem {
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001A\u00020\u00032\u0006\u0010\u0007\u001A\u00020\u0002H\u0016J\u0006\u0010\b\u001A\u00020\u0003¨\u0006\t"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/home/HomeTrendKeywordItem$Companion;", "Lnet/daum/android/cafe/v5/presentation/base/BaseView;", "Lnet/daum/android/cafe/v5/domain/model/home/HomeTrendKeywordItemModel;", "Lnet/daum/android/cafe/v5/presentation/model/home/HomeTrendKeywordItem;", "<init>", "()V", "from", "model", "empty", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion implements a {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        public final HomeTrendKeywordItem empty() {
            return new HomeTrendKeywordItem(h0.emptyList(), "", false);
        }

        @Override  // net.daum.android.cafe.v5.presentation.base.a
        public Object from(net.daum.android.cafe.v5.domain.base.a a0) {
            return this.from(((HomeTrendKeywordItemModel)a0));
        }

        public HomeTrendKeywordItem from(HomeTrendKeywordItemModel homeTrendKeywordItemModel0) {
            A.checkNotNullParameter(homeTrendKeywordItemModel0, "model");
            Iterable iterable0 = homeTrendKeywordItemModel0.getSearchTerms();
            net.daum.android.cafe.v5.presentation.model.home.HomeTrendKeywordItem.Keyword.Companion homeTrendKeywordItem$Keyword$Companion0 = Keyword.Companion;
            ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
            for(Object object0: iterable0) {
                arrayList0.add(homeTrendKeywordItem$Keyword$Companion0.from(((HomeTrendKeywordModel)object0)));
            }
            return new HomeTrendKeywordItem(arrayList0, homeTrendKeywordItemModel0.getTime(), homeTrendKeywordItemModel0.getShowBizBoard());
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0087\b\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B!\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001A\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000F\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001A\u00020\u0005HÆ\u0003J\t\u0010\u0011\u001A\u00020\u0007HÆ\u0003J\'\u0010\u0012\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00052\b\b\u0002\u0010\u0006\u001A\u00020\u0007HÆ\u0001J\u0013\u0010\u0013\u001A\u00020\u00052\b\u0010\u0014\u001A\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001A\u00020\u0007HÖ\u0001J\t\u0010\u0017\u001A\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\n\u0010\u000BR\u0011\u0010\u0004\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u0004\u0010\fR\u0011\u0010\u0006\u001A\u00020\u0007¢\u0006\b\n\u0000\u001A\u0004\b\r\u0010\u000E¨\u0006\u0019"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/home/HomeTrendKeywordItem$Keyword;", "Lnet/daum/android/cafe/v5/domain/base/BaseModel;", "term", "", "isNew", "", "rankChange", "", "<init>", "(Ljava/lang/String;ZI)V", "getTerm", "()Ljava/lang/String;", "()Z", "getRankChange", "()I", "component1", "component2", "component3", "copy", "equals", "other", "", "hashCode", "toString", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Keyword implements net.daum.android.cafe.v5.domain.base.a {
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001A\u00020\u00032\u0006\u0010\u0007\u001A\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/home/HomeTrendKeywordItem$Keyword$Companion;", "Lnet/daum/android/cafe/v5/presentation/base/BaseView;", "Lnet/daum/android/cafe/v5/domain/model/home/HomeTrendKeywordModel;", "Lnet/daum/android/cafe/v5/presentation/model/home/HomeTrendKeywordItem$Keyword;", "<init>", "()V", "from", "model", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
        public static final class net.daum.android.cafe.v5.presentation.model.home.HomeTrendKeywordItem.Keyword.Companion implements a {
            private net.daum.android.cafe.v5.presentation.model.home.HomeTrendKeywordItem.Keyword.Companion() {
                super();
            }

            public net.daum.android.cafe.v5.presentation.model.home.HomeTrendKeywordItem.Keyword.Companion(s s0) {
                this();
            }

            @Override  // net.daum.android.cafe.v5.presentation.base.a
            public Object from(net.daum.android.cafe.v5.domain.base.a a0) {
                return this.from(((HomeTrendKeywordModel)a0));
            }

            public Keyword from(HomeTrendKeywordModel homeTrendKeywordModel0) {
                A.checkNotNullParameter(homeTrendKeywordModel0, "model");
                return new Keyword(homeTrendKeywordModel0.getTerm(), homeTrendKeywordModel0.isNew(), homeTrendKeywordModel0.getRankChange());
            }
        }

        public static final int $stable;
        public static final net.daum.android.cafe.v5.presentation.model.home.HomeTrendKeywordItem.Keyword.Companion Companion;
        private final boolean isNew;
        private final int rankChange;
        private final String term;

        static {
            Keyword.Companion = new net.daum.android.cafe.v5.presentation.model.home.HomeTrendKeywordItem.Keyword.Companion(null);
        }

        public Keyword(String s, boolean z, int v) {
            A.checkNotNullParameter(s, "term");
            super();
            this.term = s;
            this.isNew = z;
            this.rankChange = v;
        }

        public Keyword(String s, boolean z, int v, int v1, s s1) {
            if((v1 & 4) != 0) {
                v = 0;
            }
            this(s, z, v);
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

        public final Keyword copy(String s, boolean z, int v) {
            A.checkNotNullParameter(s, "term");
            return new Keyword(s, z, v);
        }

        public static Keyword copy$default(Keyword homeTrendKeywordItem$Keyword0, String s, boolean z, int v, int v1, Object object0) {
            if((v1 & 1) != 0) {
                s = homeTrendKeywordItem$Keyword0.term;
            }
            if((v1 & 2) != 0) {
                z = homeTrendKeywordItem$Keyword0.isNew;
            }
            if((v1 & 4) != 0) {
                v = homeTrendKeywordItem$Keyword0.rankChange;
            }
            return homeTrendKeywordItem$Keyword0.copy(s, z, v);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            if(!(object0 instanceof Keyword)) {
                return false;
            }
            if(!A.areEqual(this.term, ((Keyword)object0).term)) {
                return false;
            }
            return this.isNew == ((Keyword)object0).isNew ? this.rankChange == ((Keyword)object0).rankChange : false;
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
            StringBuilder stringBuilder0 = new StringBuilder("Keyword(term=");
            stringBuilder0.append(this.term);
            stringBuilder0.append(", isNew=");
            stringBuilder0.append(this.isNew);
            stringBuilder0.append(", rankChange=");
            return e.l(this.rankChange, ")", stringBuilder0);
        }
    }

    public static final int $stable;
    public static final Companion Companion;
    private final List searchTerms;
    private final boolean showBizBoard;
    private final String time;

    static {
        HomeTrendKeywordItem.Companion = new Companion(null);
        HomeTrendKeywordItem.$stable = 8;
    }

    public HomeTrendKeywordItem(List list0, String s, boolean z) {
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

    public final HomeTrendKeywordItem copy(List list0, String s, boolean z) {
        A.checkNotNullParameter(list0, "searchTerms");
        A.checkNotNullParameter(s, "time");
        return new HomeTrendKeywordItem(list0, s, z);
    }

    public static HomeTrendKeywordItem copy$default(HomeTrendKeywordItem homeTrendKeywordItem0, List list0, String s, boolean z, int v, Object object0) {
        if((v & 1) != 0) {
            list0 = homeTrendKeywordItem0.searchTerms;
        }
        if((v & 2) != 0) {
            s = homeTrendKeywordItem0.time;
        }
        if((v & 4) != 0) {
            z = homeTrendKeywordItem0.showBizBoard;
        }
        return homeTrendKeywordItem0.copy(list0, s, z);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof HomeTrendKeywordItem)) {
            return false;
        }
        if(!A.areEqual(this.searchTerms, ((HomeTrendKeywordItem)object0).searchTerms)) {
            return false;
        }
        return A.areEqual(this.time, ((HomeTrendKeywordItem)object0).time) ? this.showBizBoard == ((HomeTrendKeywordItem)object0).showBizBoard : false;
    }

    @Override  // net.daum.android.cafe.v5.presentation.model.home.HomeItem
    public String getContentType() {
        return HomeItem.super.getContentType();
    }

    public final n getDayAndHour() {
        if(this.time.length() == 10) {
            String s = Y.takeLast(this.time, 4);
            Integer integer0 = M.toIntOrNull(Y.takeLast(s, 2));
            if(integer0 != null) {
                Integer integer1 = M.toIntOrNull(Y.take(s, 2));
                return integer1 == null ? null : new n(((int)integer1), ((int)integer0));
            }
        }
        return null;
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

    @Override  // net.daum.android.cafe.v5.presentation.model.home.HomeItem
    public boolean hasBottomSpace() {
        return HomeItem.super.hasBottomSpace();
    }

    @Override
    public int hashCode() {
        return Boolean.hashCode(this.showBizBoard) + j0.e(this.searchTerms.hashCode() * 0x1F, 0x1F, this.time);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("HomeTrendKeywordItem(searchTerms=");
        stringBuilder0.append(this.searchTerms);
        stringBuilder0.append(", time=");
        stringBuilder0.append(this.time);
        stringBuilder0.append(", showBizBoard=");
        return z.l(stringBuilder0, this.showBizBoard, ")");
    }

    public final String toTimeText(Context context0) {
        A.checkNotNullParameter(context0, "context");
        boolean z = DateFormat.is24HourFormat(context0);
        if(this.time.length() == 10) {
            Integer integer0 = M.toIntOrNull(Y.takeLast(this.time, 2));
            if(integer0 != null) {
                int v = (int)integer0;
                boolean z1 = v / 12 == 1;
                if(!z) {
                    v = !z1 || v % 12 != 0 ? v % 12 : 12;
                }
                return c0.isKo() ? this.toTimeTextAsKor(context0, z1, z, v) : this.toTimeTextAsEng(context0, z1, z, v);
            }
        }
        return "";
    }

    private final String toTimeTextAsEng(Context context0, boolean z, boolean z1, int v) {
        if(z1) {
            return "at " + v + ":00" + "";
        }
        return z ? "at " + v + ":00" + (" " + context0.getString(Z0.time_pm)) : "at " + v + ":00" + (" " + context0.getString(Z0.time_am));
    }

    private final String toTimeTextAsKor(Context context0, boolean z, boolean z1, int v) {
        if(z1) {
            return " " + v + context0.getString(Z0.standard_hour);
        }
        String s = z ? context0.getString(Z0.time_pm) : context0.getString(Z0.time_am);
        A.checkNotNull(s);
        return s + " " + v + context0.getString(Z0.standard_hour);
    }
}

