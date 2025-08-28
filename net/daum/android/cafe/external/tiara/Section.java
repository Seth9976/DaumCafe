package net.daum.android.cafe.external.tiara;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.model.Board;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0016\b\u0086\u0081\u0002\u0018\u0000 \u00192\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002:\u0001\u0019B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001A\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001A\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u0007\u0010\bR\u0014\u0010\u0017\u001A\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001A\u0004\b\u0018\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000Bj\u0002\b\fj\u0002\b\rj\u0002\b\u000Ej\u0002\b\u000Fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016¨\u0006\u001A"}, d2 = {"Lnet/daum/android/cafe/external/tiara/Section;", "Lnet/daum/android/cafe/external/tiara/TiaraCode;", "", "actionName", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getActionName", "()Ljava/lang/String;", "top", "cafe", "write", "general", "album", "memo", "apply", "level", "calendar", "image_viewer", "table", "table_write", "user_action", "launch", "code", "getCode", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class Section extends Enum implements j {
    private static final a $ENTRIES;
    private static final Section[] $VALUES;
    public static final h Companion;
    private final String actionName;
    public static final enum Section album;
    public static final enum Section apply;
    public static final enum Section cafe;
    public static final enum Section calendar;
    public static final enum Section general;
    public static final enum Section image_viewer;
    public static final enum Section launch;
    public static final enum Section level;
    public static final enum Section memo;
    public static final enum Section table;
    public static final enum Section table_write;
    public static final enum Section top;
    public static final enum Section user_action;
    public static final enum Section write;

    private static final Section[] $values() [...] // Inlined contents

    static {
        Section.top = new Section("top", 0, "카페탑");
        Section.cafe = new Section("cafe", 1, "개별카페");
        Section.write = new Section("write", 2, "카페글쓰기");
        Section.general = new Section("general", 3, "일반게시판");
        Section.album = new Section("album", 4, "앨범게시판");
        Section.memo = new Section("memo", 5, "한줄메모장");
        Section.apply = new Section("apply", 6, "참여게시판");
        Section.level = new Section("level", 7, "등업게시판");
        Section.calendar = new Section("calendar", 8, "스타스케줄");
        Section.image_viewer = new Section("image_viewer", 9, "이미지뷰어");
        Section.table = new Section("table", 10, "개별테이블");
        Section.table_write = new Section("table_write", 11, "테이블글쓰기");
        Section.user_action = new Section("user_action", 12, "유저액션");
        Section.launch = new Section("launch", 13, "런치");
        Section[] arr_section = {Section.top, Section.cafe, Section.write, Section.general, Section.album, Section.memo, Section.apply, Section.level, Section.calendar, Section.image_viewer, Section.table, Section.table_write, Section.user_action, Section.launch};
        Section.$VALUES = arr_section;
        A.checkNotNullParameter(arr_section, "entries");
        Section.$ENTRIES = new EnumEntriesList(arr_section);
        Section.Companion = new h(null);
    }

    private Section(String s, int v, String s1) {
        super(s, v);
        this.actionName = s1;
    }

    @Override  // net.daum.android.cafe.external.tiara.j
    public String getActionName() {
        return this.actionName;
    }

    @Override  // net.daum.android.cafe.external.tiara.j
    public String getCode() {
        return this.name();
    }

    public static a getEntries() {
        return Section.$ENTRIES;
    }

    public static final Section getSectionByBoard(Board board0) {
        return Section.Companion.getSectionByBoard(board0);
    }

    public static Section valueOf(String s) {
        return (Section)Enum.valueOf(Section.class, s);
    }

    public static Section[] values() {
        return (Section[])Section.$VALUES.clone();
    }
}

