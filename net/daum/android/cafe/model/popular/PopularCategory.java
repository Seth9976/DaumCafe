package net.daum.android.cafe.model.popular;

import android.content.Context;
import androidx.compose.animation.j0;
import androidx.compose.ui.contentcapture.a;
import java.io.Serializable;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.r;
import kotlin.text.T;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.util.K;
import net.daum.android.cafe.util.c0;
import net.daum.android.cafe.util.z;

@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0087\b\u0018\u0000 F2\u00020\u0001:\u0001FB;\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\u0006\u0010\u0005\u001A\u00020\u0003\u0012\b\u0010\u0006\u001A\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001A\u00020\u0003\u0012\b\u0010\b\u001A\u0004\u0018\u00010\u0003\u00A2\u0006\u0004\b\t\u0010\nB\t\b\u0016\u00A2\u0006\u0004\b\t\u0010\u000BB!\b\u0016\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\u0006\u0010\u0005\u001A\u00020\u0003\u00A2\u0006\u0004\b\t\u0010\fJ\u0010\u0010\u001D\u001A\u00020\u00152\u0006\u0010\u001E\u001A\u00020\u001FH\u0002J\u0010\u0010 \u001A\u00020\u00152\u0006\u0010\u001E\u001A\u00020\u001FH\u0002J\u000E\u0010!\u001A\u00020\u00032\u0006\u0010\"\u001A\u00020#J\u0010\u0010$\u001A\u00020\u00032\u0006\u0010%\u001A\u00020\u0015H\u0002J\b\u0010&\u001A\u00020\'H\u0002J\u0010\u0010(\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u0003H\u0002J\u0012\u0010)\u001A\u0004\u0018\u00010*2\u0006\u0010\u0004\u001A\u00020\u0003H\u0002J\u0006\u0010+\u001A\u00020\u0003J\u000E\u0010,\u001A\u00020\u00032\u0006\u0010\"\u001A\u00020#J\u0006\u0010-\u001A\u00020.J\u000E\u00105\u001A\u00020.2\u0006\u00106\u001A\u00020\u0015J\u0006\u00107\u001A\u000208J\t\u0010:\u001A\u00020\u0003H\u00C6\u0003J\t\u0010;\u001A\u00020\u0003H\u00C6\u0003J\t\u0010<\u001A\u00020\u0003H\u00C6\u0003J\u000B\u0010=\u001A\u0004\u0018\u00010\u0003H\u00C6\u0003J\t\u0010>\u001A\u00020\u0003H\u00C6\u0003J\u000B\u0010?\u001A\u0004\u0018\u00010\u0003H\u00C6\u0003JI\u0010@\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00032\b\b\u0002\u0010\u0005\u001A\u00020\u00032\n\b\u0002\u0010\u0006\u001A\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001A\u00020\u00032\n\b\u0002\u0010\b\u001A\u0004\u0018\u00010\u0003H\u00C6\u0001J\u0013\u0010A\u001A\u00020.2\b\u0010B\u001A\u0004\u0018\u00010CH\u00D6\u0003J\t\u0010D\u001A\u00020\u0015H\u00D6\u0001J\t\u0010E\u001A\u00020\u0003H\u00D6\u0001R\u0011\u0010\u0002\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\r\u0010\u000ER\u0011\u0010\u0004\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u000F\u0010\u000ER\u0011\u0010\u0005\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0010\u0010\u000ER\u0013\u0010\u0006\u001A\u0004\u0018\u00010\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0011\u0010\u000ER\u0011\u0010\u0007\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0012\u0010\u000ER\u0013\u0010\b\u001A\u0004\u0018\u00010\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u000ER\u001A\u0010\u0014\u001A\u00020\u0015X\u0086\u000E\u00A2\u0006\u000E\n\u0000\u001A\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001E\u0010\u001B\u001A\u00020\u00152\u0006\u0010\u001A\u001A\u00020\u0015@BX\u0086\u000E\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001C\u0010\u0017R\u0011\u0010/\u001A\u00020.8F\u00A2\u0006\u0006\u001A\u0004\b/\u00100R\u0011\u00101\u001A\u0002028F\u00A2\u0006\u0006\u001A\u0004\b3\u00104R\u0011\u00109\u001A\u00020.8F\u00A2\u0006\u0006\u001A\u0004\b9\u00100\u00A8\u0006G"}, d2 = {"Lnet/daum/android/cafe/model/popular/PopularCategory;", "Ljava/io/Serializable;", "type", "", "id", "title", "titlebg", "desc", "bg", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "()V", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getType", "()Ljava/lang/String;", "getId", "getTitle", "getTitlebg", "getDesc", "getBg", "page", "", "getPage", "()I", "setPage", "(I)V", "value", "requestPage", "getRequestPage", "diffDay", "target", "Ljava/util/Calendar;", "diffHour", "getCategoryTitle", "context", "Landroid/content/Context;", "ordinalNumber", "num", "convertDate", "Ljava/text/SimpleDateFormat;", "validDate", "getDate", "Ljava/util/Date;", "currentDateFormatted", "getDiffToday", "isDiffDayHour", "", "isCategoryDaily", "()Z", "categoryType", "Lnet/daum/android/cafe/model/popular/PopularCategoryType;", "getCategoryType", "()Lnet/daum/android/cafe/model/popular/PopularCategoryType;", "matchRequestPage", "responsePage", "setRequestPage", "", "isRequestingNextPage", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "", "hashCode", "toString", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class PopularCategory implements Serializable {
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000E\u0010\u0004\u001A\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lnet/daum/android/cafe/model/popular/PopularCategory$Companion;", "", "<init>", "()V", "FIRST_PAGE", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
    public static final class WhenMappings {
        public static final int[] $EnumSwitchMapping$0;

        static {
            int[] arr_v = new int[PopularCategoryType.values().length];
            try {
                arr_v[PopularCategoryType.CATEGORY_DAILY.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                arr_v[PopularCategoryType.CATEGORY_WEEKLY.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                arr_v[PopularCategoryType.CATEGORY_MONTHLY.ordinal()] = 3;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            WhenMappings.$EnumSwitchMapping$0 = arr_v;
        }
    }

    public static final int $stable = 0;
    public static final Companion Companion = null;
    public static final int FIRST_PAGE = 1;
    private final String bg;
    private final String desc;
    private final String id;
    private int page;
    private int requestPage;
    private final String title;
    private final String titlebg;
    private final String type;

    static {
        PopularCategory.Companion = new Companion(null);
        PopularCategory.$stable = 8;
    }

    public PopularCategory() {
        this("", "", "");
    }

    public PopularCategory(String s, String s1, String s2) {
        A.checkNotNullParameter(s, "type");
        A.checkNotNullParameter(s1, "id");
        A.checkNotNullParameter(s2, "title");
        this(s, s1, s2, null, "", null);
    }

    public PopularCategory(String s, String s1, String s2, String s3, String s4, String s5) {
        A.checkNotNullParameter(s, "type");
        A.checkNotNullParameter(s1, "id");
        A.checkNotNullParameter(s2, "title");
        A.checkNotNullParameter(s4, "desc");
        super();
        this.type = s;
        this.id = s1;
        this.title = s2;
        this.titlebg = s3;
        this.desc = s4;
        this.bg = s5;
        this.page = 1;
        this.requestPage = 1;
    }

    public final String component1() {
        return this.type;
    }

    public final String component2() {
        return this.id;
    }

    public final String component3() {
        return this.title;
    }

    public final String component4() {
        return this.titlebg;
    }

    public final String component5() {
        return this.desc;
    }

    public final String component6() {
        return this.bg;
    }

    // 去混淆评级： 低(20)
    private final SimpleDateFormat convertDate() {
        return this.isCategoryDaily() ? PopularCategoryKt.access$getCATEGORY_DAILY_FORMAT$p() : new SimpleDateFormat("yyyyMMdd");
    }

    public final PopularCategory copy(String s, String s1, String s2, String s3, String s4, String s5) {
        A.checkNotNullParameter(s, "type");
        A.checkNotNullParameter(s1, "id");
        A.checkNotNullParameter(s2, "title");
        A.checkNotNullParameter(s4, "desc");
        return new PopularCategory(s, s1, s2, s3, s4, s5);
    }

    public static PopularCategory copy$default(PopularCategory popularCategory0, String s, String s1, String s2, String s3, String s4, String s5, int v, Object object0) {
        if((v & 1) != 0) {
            s = popularCategory0.type;
        }
        if((v & 2) != 0) {
            s1 = popularCategory0.id;
        }
        if((v & 4) != 0) {
            s2 = popularCategory0.title;
        }
        if((v & 8) != 0) {
            s3 = popularCategory0.titlebg;
        }
        if((v & 16) != 0) {
            s4 = popularCategory0.desc;
        }
        if((v & 0x20) != 0) {
            s5 = popularCategory0.bg;
        }
        return popularCategory0.copy(s, s1, s2, s3, s4, s5);
    }

    public final String currentDateFormatted() {
        String s = PopularCategoryKt.access$getCATEGORY_DAILY_FORMAT$p().format(Calendar.getInstance().getTime());
        A.checkNotNullExpressionValue(s, "format(...)");
        return s;
    }

    private final int diffDay(Calendar calendar0) {
        Calendar calendar1 = Calendar.getInstance();
        calendar1.setTimeInMillis(System.currentTimeMillis());
        return (int)((calendar0.getTimeInMillis() - calendar1.getTimeInMillis()) / ((long)K.ONE_DAY_MILLIS));
    }

    private final int diffHour(Calendar calendar0) {
        Calendar calendar1 = Calendar.getInstance();
        calendar1.setTimeInMillis(System.currentTimeMillis());
        return calendar1.get(11) - calendar0.get(11);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof PopularCategory)) {
            return false;
        }
        if(!A.areEqual(this.type, ((PopularCategory)object0).type)) {
            return false;
        }
        if(!A.areEqual(this.id, ((PopularCategory)object0).id)) {
            return false;
        }
        if(!A.areEqual(this.title, ((PopularCategory)object0).title)) {
            return false;
        }
        if(!A.areEqual(this.titlebg, ((PopularCategory)object0).titlebg)) {
            return false;
        }
        return A.areEqual(this.desc, ((PopularCategory)object0).desc) ? A.areEqual(this.bg, ((PopularCategory)object0).bg) : false;
    }

    public final String getBg() {
        return this.bg;
    }

    public final String getCategoryTitle(Context context0) {
        Object object0;
        String s1;
        A.checkNotNullParameter(context0, "context");
        try {
            if(c0.isKo()) {
                return this.desc;
            }
            String s = this.validDate(this.id);
            Date date0 = this.convertDate().parse(s);
            switch(WhenMappings.$EnumSwitchMapping$0[this.getCategoryType().ordinal()]) {
                case 1: {
                    s1 = new SimpleDateFormat("a h").format(date0);
                    break;
                }
                case 2: {
                    int v = T.indexOf$default(this.desc, "월", 0, false, 6, null);
                    int v1 = T.indexOf$default(this.desc, "주", 0, false, 6, null);
                    if(v == -1 || v1 == -1) {
                        s1 = new SimpleDateFormat("W" + context0.getString(Z0.popular_week_of) + "MMMM").format(date0);
                    }
                    else {
                        String s2 = this.desc.substring(v + 1, v1);
                        A.checkNotNullExpressionValue(s2, "substring(...)");
                        int v2 = s2.length() - 1;
                        int v3 = 0;
                        boolean z = false;
                        while(v3 <= v2) {
                            boolean z1 = A.compare(s2.charAt((z ? v2 : v3)), 0x20) <= 0;
                            if(z) {
                                if(!z1) {
                                    break;
                                }
                                --v2;
                            }
                            else if(z1) {
                                ++v3;
                            }
                            else {
                                z = true;
                            }
                        }
                        s1 = this.ordinalNumber(Integer.parseInt(s2.subSequence(v3, v2 + 1).toString())) + new SimpleDateFormat(context0.getString(Z0.popular_week_of) + "MMMM").format(date0);
                    }
                    break;
                }
                case 3: {
                    s1 = new SimpleDateFormat("MMMM").format(date0);
                    break;
                }
                default: {
                    throw new NoWhenBranchMatchedException();
                }
            }
            object0 = s1;
        }
        catch(Throwable throwable0) {
            object0 = Result.constructor-impl(r.createFailure(throwable0));
        }
        String s3 = this.desc;
        if(Result.isFailure-impl(object0)) {
            object0 = s3;
        }
        return (String)object0;
    }

    public final PopularCategoryType getCategoryType() {
        return PopularCategoryType.Companion.byType(this.type);
    }

    private final Date getDate(String s) {
        Object object0;
        try {
            String s1 = this.validDate(s);
            object0 = Result.constructor-impl(this.convertDate().parse(s1));
        }
        catch(Throwable throwable0) {
            object0 = Result.constructor-impl(r.createFailure(throwable0));
        }
        if(Result.isFailure-impl(object0)) {
            object0 = null;
        }
        return (Date)object0;
    }

    public final String getDesc() {
        return this.desc;
    }

    public final String getDiffToday(Context context0) {
        String s;
        A.checkNotNullParameter(context0, "context");
        Date date0 = this.getDate(this.id);
        if(date0 != null && this.isCategoryDaily()) {
            Calendar calendar0 = Calendar.getInstance();
            calendar0.setTime(date0);
            A.checkNotNull(calendar0);
            int v = this.diffDay(calendar0);
            switch(v) {
                case 0: {
                    s = context0.getResources().getString(Z0.today);
                    break;
                }
                case 1: {
                    s = context0.getResources().getString(Z0.Popular_yesterday);
                    break;
                }
                default: {
                    s = z.getTemplateMessage(context0, Z0.Popular_days_ago, new String[]{String.valueOf(v)}).toString();
                }
            }
            A.checkNotNull(s);
            return j0.p(s, new SimpleDateFormat(" a h").format(date0), context0.getResources().getString(Z0.popular_hour));
        }
        return "";
    }

    public final String getId() {
        return this.id;
    }

    public final int getPage() {
        return this.page;
    }

    public final int getRequestPage() {
        return this.requestPage;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getTitlebg() {
        return this.titlebg;
    }

    public final String getType() {
        return this.type;
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = j0.e((j0.e(j0.e(this.type.hashCode() * 0x1F, 0x1F, this.id), 0x1F, this.title) + (this.titlebg == null ? 0 : this.titlebg.hashCode())) * 0x1F, 0x1F, this.desc);
        String s = this.bg;
        if(s != null) {
            v = s.hashCode();
        }
        return v1 + v;
    }

    public final boolean isCategoryDaily() {
        return PopularCategoryType.Companion.byType(this.type) == PopularCategoryType.CATEGORY_DAILY;
    }

    public final boolean isDiffDayHour() {
        Date date0 = this.getDate(this.id);
        if(date0 != null) {
            Calendar calendar0 = Calendar.getInstance();
            calendar0.setTime(date0);
            A.checkNotNull(calendar0);
            return this.diffHour(calendar0) > 0;
        }
        return false;
    }

    public final boolean isRequestingNextPage() {
        return this.requestPage > this.page;
    }

    public final boolean matchRequestPage(int v) {
        return this.requestPage == v;
    }

    private final String ordinalNumber(int v) {
        switch(v) {
            case 1: {
                return 1 + "st";
            }
            case 2: {
                return 2 + "nd";
            }
            case 3: {
                return 3 + "rd";
            }
            default: {
                return v + "th";
            }
        }
    }

    public final void setPage(int v) {
        this.page = v;
    }

    public final void setRequestPage() {
        this.requestPage = this.page + 1;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = a.w("PopularCategory(type=", this.type, ", id=", this.id, ", title=");
        com.google.common.base.z.z(stringBuilder0, this.title, ", titlebg=", this.titlebg, ", desc=");
        return a.t(stringBuilder0, this.desc, ", bg=", this.bg, ")");
    }

    // 去混淆评级： 低(20)
    private final String validDate(String s) {
        return s.length() == 6 || s.length() == 8 && this.isCategoryDaily() ? s + "01" : s;
    }
}

