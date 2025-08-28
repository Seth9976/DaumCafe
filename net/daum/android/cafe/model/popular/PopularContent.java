package net.daum.android.cafe.model.popular;

import android.text.Html;
import androidx.compose.animation.j0;
import java.io.Serializable;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.model.history.ReadUnreadCheckable.Companion;
import net.daum.android.cafe.model.history.ReadUnreadCheckable;
import net.daum.android.cafe.util.z;
import r6.c;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0002\b\u001A\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001:\u0001[B\u00EB\u0001\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001A\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001A\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001A\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001A\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001A\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001A\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000B\u001A\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001A\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001A\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000E\u001A\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000F\u001A\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0011\u001A\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0012\u001A\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0013\u001A\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u0014\u0012\n\b\u0002\u0010\u0015\u001A\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0016\u001A\u0004\u0018\u00010\u0017\u0012\n\b\u0002\u0010\u0018\u001A\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0019\u001A\u0004\u0018\u00010\u0003\u00A2\u0006\u0004\b\u001A\u0010\u001BJ\u0006\u0010<\u001A\u00020=J\u0006\u0010@\u001A\u00020\u0003J\t\u0010A\u001A\u00020\u0003H\u00C6\u0003J\t\u0010B\u001A\u00020\u0005H\u00C6\u0003J\u000B\u0010C\u001A\u0004\u0018\u00010\u0003H\u00C6\u0003J\u000B\u0010D\u001A\u0004\u0018\u00010\u0003H\u00C6\u0003J\u000B\u0010E\u001A\u0004\u0018\u00010\u0003H\u00C6\u0003J\u000B\u0010F\u001A\u0004\u0018\u00010\u0003H\u00C6\u0003J\u000B\u0010G\u001A\u0004\u0018\u00010\u0003H\u00C6\u0003J\u000B\u0010H\u001A\u0004\u0018\u00010\u0003H\u00C6\u0003J\u000B\u0010I\u001A\u0004\u0018\u00010\u0003H\u00C6\u0003J\u000B\u0010J\u001A\u0004\u0018\u00010\u0003H\u00C6\u0003J\u000B\u0010K\u001A\u0004\u0018\u00010\u0003H\u00C6\u0003J\u000B\u0010L\u001A\u0004\u0018\u00010\u0010H\u00C6\u0003J\u000B\u0010M\u001A\u0004\u0018\u00010\u0003H\u00C6\u0003J\u000B\u0010N\u001A\u0004\u0018\u00010\u0003H\u00C6\u0003J\u0011\u0010O\u001A\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u0014H\u00C6\u0003J\u000B\u0010P\u001A\u0004\u0018\u00010\u0003H\u00C6\u0003J\u0010\u0010Q\u001A\u0004\u0018\u00010\u0017H\u00C6\u0003\u00A2\u0006\u0002\u00104J\u000B\u0010R\u001A\u0004\u0018\u00010\u0003H\u00C6\u0003J\u000B\u0010S\u001A\u0004\u0018\u00010\u0003H\u00C6\u0003J\u00F4\u0001\u0010T\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00052\n\b\u0002\u0010\u0006\u001A\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001A\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001A\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001A\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001A\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000B\u001A\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001A\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001A\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000E\u001A\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000F\u001A\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0011\u001A\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001A\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0013\u001A\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u00142\n\b\u0002\u0010\u0015\u001A\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0016\u001A\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u0018\u001A\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0019\u001A\u0004\u0018\u00010\u0003H\u00C6\u0001\u00A2\u0006\u0002\u0010UJ\u0013\u0010V\u001A\u00020=2\b\u0010W\u001A\u0004\u0018\u00010XH\u00D6\u0003J\t\u0010Y\u001A\u00020\u0005H\u00D6\u0001J\t\u0010Z\u001A\u00020\u0003H\u00D6\u0001R\u0010\u0010\u0002\u001A\u00020\u00038\u0006X\u0087\u0004\u00A2\u0006\u0002\n\u0000R\u001A\u0010\u0004\u001A\u00020\u0005X\u0086\u000E\u00A2\u0006\u000E\n\u0000\u001A\u0004\b\u001C\u0010\u001D\"\u0004\b\u001E\u0010\u001FR\u0013\u0010\u0006\u001A\u0004\u0018\u00010\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b \u0010!R\u0013\u0010\u0007\u001A\u0004\u0018\u00010\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\"\u0010!R\u0013\u0010\b\u001A\u0004\u0018\u00010\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b#\u0010!R\u0013\u0010\t\u001A\u0004\u0018\u00010\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b$\u0010!R\u0013\u0010\n\u001A\u0004\u0018\u00010\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b%\u0010!R\u0013\u0010\u000B\u001A\u0004\u0018\u00010\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b&\u0010!R\u0013\u0010\f\u001A\u0004\u0018\u00010\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\'\u0010!R\u0013\u0010\r\u001A\u0004\u0018\u00010\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b(\u0010!R\u0013\u0010\u000E\u001A\u0004\u0018\u00010\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b)\u0010!R\u0013\u0010\u000F\u001A\u0004\u0018\u00010\u0010\u00A2\u0006\b\n\u0000\u001A\u0004\b*\u0010+R\u0013\u0010\u0011\u001A\u0004\u0018\u00010\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b,\u0010!R\u0013\u0010\u0012\u001A\u0004\u0018\u00010\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b-\u0010!R\"\u0010\u0013\u001A\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u0014X\u0086\u000E\u00A2\u0006\u000E\n\u0000\u001A\u0004\b.\u0010/\"\u0004\b0\u00101R\u0013\u0010\u0015\u001A\u0004\u0018\u00010\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b2\u0010!R\u0015\u0010\u0016\u001A\u0004\u0018\u00010\u0017\u00A2\u0006\n\n\u0002\u00105\u001A\u0004\b3\u00104R\u0013\u0010\u0018\u001A\u0004\u0018\u00010\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b6\u0010!R\u0013\u0010\u0019\u001A\u0004\u0018\u00010\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b7\u0010!R\u0011\u00108\u001A\u0002098F\u00A2\u0006\u0006\u001A\u0004\b:\u0010;R\u0011\u0010>\u001A\u00020\u00038F\u00A2\u0006\u0006\u001A\u0004\b?\u0010!\u00A8\u0006\\"}, d2 = {"Lnet/daum/android/cafe/model/popular/PopularContent;", "Ljava/io/Serializable;", "title", "", "rnum", "", "grpid", "grpcode", "fldid", "dataid", "imgurl", "grpname", "thumbYN", "link", "bgcolor", "icon", "Lnet/daum/android/cafe/model/popular/PopularContent$Icon;", "contents", "id", "list", "", "type", "tableId", "", "postId", "tableName", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnet/daum/android/cafe/model/popular/PopularContent$Icon;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;)V", "getRnum", "()I", "setRnum", "(I)V", "getGrpid", "()Ljava/lang/String;", "getGrpcode", "getFldid", "getDataid", "getImgurl", "getGrpname", "getThumbYN", "getLink", "getBgcolor", "getIcon", "()Lnet/daum/android/cafe/model/popular/PopularContent$Icon;", "getContents", "getId", "getList", "()Ljava/util/List;", "setList", "(Ljava/util/List;)V", "getType", "getTableId", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getPostId", "getTableName", "readUnreadCheckable", "Lnet/daum/android/cafe/model/history/ReadUnreadCheckable;", "getReadUnreadCheckable", "()Lnet/daum/android/cafe/model/history/ReadUnreadCheckable;", "hasThumb", "", "twoDigitRnum", "getTwoDigitRnum", "getTitle", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "copy", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnet/daum/android/cafe/model/popular/PopularContent$Icon;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;)Lnet/daum/android/cafe/model/popular/PopularContent;", "equals", "other", "", "hashCode", "toString", "Icon", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class PopularContent implements Serializable {
    // 部分失败：枚举糖化
    // 枚举按原样呈现，而不是糖化为Java 5枚举。
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000E\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000B"}, d2 = {"Lnet/daum/android/cafe/model/popular/PopularContent$Icon;", "", "displayText", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getDisplayText", "()Ljava/lang/String;", "HOT", "AD", "NEW", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Icon extends Enum {
        private static final a $ENTRIES;
        private static final Icon[] $VALUES;
        @c("AD")
        public static final enum Icon AD;
        @c("HOT")
        public static final enum Icon HOT;
        @c("NEW")
        public static final enum Icon NEW;
        private final String displayText;

        private static final Icon[] $values() [...] // Inlined contents

        static {
            Icon.HOT = new Icon("HOT", 0, "HOT");
            Icon.AD = new Icon("AD", 1, "AD");
            Icon.NEW = new Icon("NEW", 2, "NEW");
            Icon[] arr_popularContent$Icon = {Icon.HOT, Icon.AD, Icon.NEW};
            Icon.$VALUES = arr_popularContent$Icon;
            A.checkNotNullParameter(arr_popularContent$Icon, "entries");
            Icon.$ENTRIES = new EnumEntriesList(arr_popularContent$Icon);
        }

        private Icon(String s, int v, String s1) {
            super(s, v);
            this.displayText = s1;
        }

        public final String getDisplayText() {
            return this.displayText;
        }

        public static a getEntries() {
            return Icon.$ENTRIES;
        }

        public static Icon valueOf(String s) {
            return (Icon)Enum.valueOf(Icon.class, s);
        }

        public static Icon[] values() {
            return (Icon[])Icon.$VALUES.clone();
        }
    }

    public static final int $stable = 8;
    private final String bgcolor;
    private final String contents;
    private final String dataid;
    private final String fldid;
    private final String grpcode;
    private final String grpid;
    private final String grpname;
    private final Icon icon;
    private final String id;
    private final String imgurl;
    private final String link;
    private List list;
    private final String postId;
    private int rnum;
    private final Long tableId;
    private final String tableName;
    private final String thumbYN;
    public final String title;
    private final String type;

    public PopularContent(String s, int v, String s1, String s2, String s3, String s4, String s5, String s6, String s7, String s8, String s9, Icon popularContent$Icon0, String s10, String s11, List list0, String s12, Long long0, String s13, String s14) {
        A.checkNotNullParameter(s, "title");
        super();
        this.title = s;
        this.rnum = v;
        this.grpid = s1;
        this.grpcode = s2;
        this.fldid = s3;
        this.dataid = s4;
        this.imgurl = s5;
        this.grpname = s6;
        this.thumbYN = s7;
        this.link = s8;
        this.bgcolor = s9;
        this.icon = popularContent$Icon0;
        this.contents = s10;
        this.id = s11;
        this.list = list0;
        this.type = s12;
        this.tableId = long0;
        this.postId = s13;
        this.tableName = s14;
    }

    public PopularContent(String s, int v, String s1, String s2, String s3, String s4, String s5, String s6, String s7, String s8, String s9, Icon popularContent$Icon0, String s10, String s11, List list0, String s12, Long long0, String s13, String s14, int v1, s s15) {
        this(s, ((v1 & 2) == 0 ? v : 1), ((v1 & 4) == 0 ? s1 : null), ((v1 & 8) == 0 ? s2 : null), ((v1 & 16) == 0 ? s3 : null), ((v1 & 0x20) == 0 ? s4 : null), ((v1 & 0x40) == 0 ? s5 : null), ((v1 & 0x80) == 0 ? s6 : null), ((v1 & 0x100) == 0 ? s7 : null), ((v1 & 0x200) == 0 ? s8 : null), ((v1 & 0x400) == 0 ? s9 : null), ((v1 & 0x800) == 0 ? popularContent$Icon0 : null), ((v1 & 0x1000) == 0 ? s10 : null), ((v1 & 0x2000) == 0 ? s11 : null), ((v1 & 0x4000) == 0 ? list0 : null), ((v1 & 0x8000) == 0 ? s12 : null), ((v1 & 0x10000) == 0 ? long0 : null), ((v1 & 0x20000) == 0 ? s13 : null), ((v1 & 0x40000) == 0 ? s14 : null));
    }

    public final String component1() {
        return this.title;
    }

    public final String component10() {
        return this.link;
    }

    public final String component11() {
        return this.bgcolor;
    }

    public final Icon component12() {
        return this.icon;
    }

    public final String component13() {
        return this.contents;
    }

    public final String component14() {
        return this.id;
    }

    public final List component15() {
        return this.list;
    }

    public final String component16() {
        return this.type;
    }

    public final Long component17() {
        return this.tableId;
    }

    public final String component18() {
        return this.postId;
    }

    public final String component19() {
        return this.tableName;
    }

    public final int component2() {
        return this.rnum;
    }

    public final String component3() {
        return this.grpid;
    }

    public final String component4() {
        return this.grpcode;
    }

    public final String component5() {
        return this.fldid;
    }

    public final String component6() {
        return this.dataid;
    }

    public final String component7() {
        return this.imgurl;
    }

    public final String component8() {
        return this.grpname;
    }

    public final String component9() {
        return this.thumbYN;
    }

    public final PopularContent copy(String s, int v, String s1, String s2, String s3, String s4, String s5, String s6, String s7, String s8, String s9, Icon popularContent$Icon0, String s10, String s11, List list0, String s12, Long long0, String s13, String s14) {
        A.checkNotNullParameter(s, "title");
        return new PopularContent(s, v, s1, s2, s3, s4, s5, s6, s7, s8, s9, popularContent$Icon0, s10, s11, list0, s12, long0, s13, s14);
    }

    public static PopularContent copy$default(PopularContent popularContent0, String s, int v, String s1, String s2, String s3, String s4, String s5, String s6, String s7, String s8, String s9, Icon popularContent$Icon0, String s10, String s11, List list0, String s12, Long long0, String s13, String s14, int v1, Object object0) {
        String s15 = (v1 & 1) == 0 ? s : popularContent0.title;
        int v2 = (v1 & 2) == 0 ? v : popularContent0.rnum;
        String s16 = (v1 & 4) == 0 ? s1 : popularContent0.grpid;
        String s17 = (v1 & 8) == 0 ? s2 : popularContent0.grpcode;
        String s18 = (v1 & 16) == 0 ? s3 : popularContent0.fldid;
        String s19 = (v1 & 0x20) == 0 ? s4 : popularContent0.dataid;
        String s20 = (v1 & 0x40) == 0 ? s5 : popularContent0.imgurl;
        String s21 = (v1 & 0x80) == 0 ? s6 : popularContent0.grpname;
        String s22 = (v1 & 0x100) == 0 ? s7 : popularContent0.thumbYN;
        String s23 = (v1 & 0x200) == 0 ? s8 : popularContent0.link;
        String s24 = (v1 & 0x400) == 0 ? s9 : popularContent0.bgcolor;
        Icon popularContent$Icon1 = (v1 & 0x800) == 0 ? popularContent$Icon0 : popularContent0.icon;
        String s25 = (v1 & 0x1000) == 0 ? s10 : popularContent0.contents;
        String s26 = (v1 & 0x2000) == 0 ? s11 : popularContent0.id;
        List list1 = (v1 & 0x4000) == 0 ? list0 : popularContent0.list;
        String s27 = (v1 & 0x8000) == 0 ? s12 : popularContent0.type;
        Long long1 = (v1 & 0x10000) == 0 ? long0 : popularContent0.tableId;
        String s28 = (v1 & 0x20000) == 0 ? s13 : popularContent0.postId;
        return (v1 & 0x40000) == 0 ? popularContent0.copy(s15, v2, s16, s17, s18, s19, s20, s21, s22, s23, s24, popularContent$Icon1, s25, s26, list1, s27, long1, s28, s14) : popularContent0.copy(s15, v2, s16, s17, s18, s19, s20, s21, s22, s23, s24, popularContent$Icon1, s25, s26, list1, s27, long1, s28, popularContent0.tableName);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof PopularContent)) {
            return false;
        }
        if(!A.areEqual(this.title, ((PopularContent)object0).title)) {
            return false;
        }
        if(this.rnum != ((PopularContent)object0).rnum) {
            return false;
        }
        if(!A.areEqual(this.grpid, ((PopularContent)object0).grpid)) {
            return false;
        }
        if(!A.areEqual(this.grpcode, ((PopularContent)object0).grpcode)) {
            return false;
        }
        if(!A.areEqual(this.fldid, ((PopularContent)object0).fldid)) {
            return false;
        }
        if(!A.areEqual(this.dataid, ((PopularContent)object0).dataid)) {
            return false;
        }
        if(!A.areEqual(this.imgurl, ((PopularContent)object0).imgurl)) {
            return false;
        }
        if(!A.areEqual(this.grpname, ((PopularContent)object0).grpname)) {
            return false;
        }
        if(!A.areEqual(this.thumbYN, ((PopularContent)object0).thumbYN)) {
            return false;
        }
        if(!A.areEqual(this.link, ((PopularContent)object0).link)) {
            return false;
        }
        if(!A.areEqual(this.bgcolor, ((PopularContent)object0).bgcolor)) {
            return false;
        }
        if(this.icon != ((PopularContent)object0).icon) {
            return false;
        }
        if(!A.areEqual(this.contents, ((PopularContent)object0).contents)) {
            return false;
        }
        if(!A.areEqual(this.id, ((PopularContent)object0).id)) {
            return false;
        }
        if(!A.areEqual(this.list, ((PopularContent)object0).list)) {
            return false;
        }
        if(!A.areEqual(this.type, ((PopularContent)object0).type)) {
            return false;
        }
        if(!A.areEqual(this.tableId, ((PopularContent)object0).tableId)) {
            return false;
        }
        return A.areEqual(this.postId, ((PopularContent)object0).postId) ? A.areEqual(this.tableName, ((PopularContent)object0).tableName) : false;
    }

    public final String getBgcolor() {
        return this.bgcolor;
    }

    public final String getContents() {
        return this.contents;
    }

    public final String getDataid() {
        return this.dataid;
    }

    public final String getFldid() {
        return this.fldid;
    }

    public final String getGrpcode() {
        return this.grpcode;
    }

    public final String getGrpid() {
        return this.grpid;
    }

    public final String getGrpname() {
        return this.grpname;
    }

    public final Icon getIcon() {
        return this.icon;
    }

    public final String getId() {
        return this.id;
    }

    public final String getImgurl() {
        return this.imgurl;
    }

    public final String getLink() {
        return this.link;
    }

    public final List getList() {
        return this.list;
    }

    public final String getPostId() {
        return this.postId;
    }

    public final ReadUnreadCheckable getReadUnreadCheckable() {
        String s = this.grpid;
        String s1 = "";
        if(s != null) {
            Companion readUnreadCheckable$Companion0 = ReadUnreadCheckable.Companion;
            String s2 = this.fldid == null ? "" : this.fldid;
            String s3 = this.dataid;
            if(s3 != null) {
                s1 = s3;
            }
            return readUnreadCheckable$Companion0.createCafeParam(s, s2, s1);
        }
        Companion readUnreadCheckable$Companion1 = ReadUnreadCheckable.Companion;
        long v = this.tableId == null ? 0L : ((long)this.tableId);
        String s4 = this.postId;
        if(s4 != null) {
            s1 = s4;
        }
        return readUnreadCheckable$Companion1.createTableParam(v, s1);
    }

    public final int getRnum() {
        return this.rnum;
    }

    public final Long getTableId() {
        return this.tableId;
    }

    public final String getTableName() {
        return this.tableName;
    }

    public final String getThumbYN() {
        return this.thumbYN;
    }

    public final String getTitle() {
        return this.title.length() <= 0 ? "" : Html.fromHtml(this.title).toString();
    }

    public final String getTwoDigitRnum() {
        String s = String.format(Locale.KOREA, "%02d", Arrays.copyOf(new Object[]{this.rnum}, 1));
        A.checkNotNullExpressionValue(s, "format(...)");
        return s;
    }

    public final String getType() {
        return this.type;
    }

    // 去混淆评级： 低(20)
    public final boolean hasThumb() {
        return A.areEqual(this.thumbYN, "Y") && z.isNotEmpty(this.imgurl);
    }

    @Override
    public int hashCode() {
        int v = j0.c(this.rnum, this.title.hashCode() * 0x1F, 0x1F);
        int v1 = 0;
        int v2 = this.grpid == null ? 0 : this.grpid.hashCode();
        int v3 = this.grpcode == null ? 0 : this.grpcode.hashCode();
        int v4 = this.fldid == null ? 0 : this.fldid.hashCode();
        int v5 = this.dataid == null ? 0 : this.dataid.hashCode();
        int v6 = this.imgurl == null ? 0 : this.imgurl.hashCode();
        int v7 = this.grpname == null ? 0 : this.grpname.hashCode();
        int v8 = this.thumbYN == null ? 0 : this.thumbYN.hashCode();
        int v9 = this.link == null ? 0 : this.link.hashCode();
        int v10 = this.bgcolor == null ? 0 : this.bgcolor.hashCode();
        int v11 = this.icon == null ? 0 : this.icon.hashCode();
        int v12 = this.contents == null ? 0 : this.contents.hashCode();
        int v13 = this.id == null ? 0 : this.id.hashCode();
        int v14 = this.list == null ? 0 : this.list.hashCode();
        int v15 = this.type == null ? 0 : this.type.hashCode();
        int v16 = this.tableId == null ? 0 : this.tableId.hashCode();
        int v17 = this.postId == null ? 0 : this.postId.hashCode();
        String s = this.tableName;
        if(s != null) {
            v1 = s.hashCode();
        }
        return ((((((((((((((((v + v2) * 0x1F + v3) * 0x1F + v4) * 0x1F + v5) * 0x1F + v6) * 0x1F + v7) * 0x1F + v8) * 0x1F + v9) * 0x1F + v10) * 0x1F + v11) * 0x1F + v12) * 0x1F + v13) * 0x1F + v14) * 0x1F + v15) * 0x1F + v16) * 0x1F + v17) * 0x1F + v1;
    }

    public final void setList(List list0) {
        this.list = list0;
    }

    public final void setRnum(int v) {
        this.rnum = v;
    }

    @Override
    public String toString() {
        List list0 = this.list;
        StringBuilder stringBuilder0 = androidx.compose.ui.contentcapture.a.v("PopularContent(title=", this.rnum, this.title, ", rnum=", ", grpid=");
        com.google.common.base.z.z(stringBuilder0, this.grpid, ", grpcode=", this.grpcode, ", fldid=");
        com.google.common.base.z.z(stringBuilder0, this.fldid, ", dataid=", this.dataid, ", imgurl=");
        com.google.common.base.z.z(stringBuilder0, this.imgurl, ", grpname=", this.grpname, ", thumbYN=");
        com.google.common.base.z.z(stringBuilder0, this.thumbYN, ", link=", this.link, ", bgcolor=");
        stringBuilder0.append(this.bgcolor);
        stringBuilder0.append(", icon=");
        stringBuilder0.append(this.icon);
        stringBuilder0.append(", contents=");
        com.google.common.base.z.z(stringBuilder0, this.contents, ", id=", this.id, ", list=");
        stringBuilder0.append(list0);
        stringBuilder0.append(", type=");
        stringBuilder0.append(this.type);
        stringBuilder0.append(", tableId=");
        stringBuilder0.append(this.tableId);
        stringBuilder0.append(", postId=");
        stringBuilder0.append(this.postId);
        stringBuilder0.append(", tableName=");
        return j0.r(stringBuilder0, this.tableName, ")");
    }
}

