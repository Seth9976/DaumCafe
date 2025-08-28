package net.daum.android.cafe.activity.comment.menu;

import X9.c;
import X9.d;
import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.model.Article;
import net.daum.android.cafe.model.Board;
import net.daum.android.cafe.model.Comment;
import net.daum.android.cafe.model.Member;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001A\b\u0086\u0081\u0002\u0018\u0000 #2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0004 !\"#B1\b\u0002\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\u0006\u0010\u0006\u001A\u00020\u0005\u0012\u0006\u0010\u0007\u001A\u00020\b\u0012\u0006\u0010\t\u001A\u00020\n¢\u0006\u0004\b\u000B\u0010\fB)\b\u0012\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\u0006\u0010\u0006\u001A\u00020\u0005\u0012\u0006\u0010\t\u001A\u00020\n¢\u0006\u0004\b\u000B\u0010\rR\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000E\u0010\u000FR\u0011\u0010\u0004\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0007\u001A\u00020\b¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014R\u0011\u0010\t\u001A\u00020\n¢\u0006\b\n\u0000\u001A\u0004\b\u0015\u0010\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001Aj\u0002\b\u001Bj\u0002\b\u001Cj\u0002\b\u001Dj\u0002\b\u001Ej\u0002\b\u001F¨\u0006$"}, d2 = {"Lnet/daum/android/cafe/activity/comment/menu/CommentMenu;", "", "group", "Lnet/daum/android/cafe/activity/comment/menu/CommentMenu$Group;", "iconResId", "", "titleResId", "alert", "", "actionChecker", "Lnet/daum/android/cafe/activity/comment/menu/CommentMenu$ActionChecker;", "<init>", "(Ljava/lang/String;ILnet/daum/android/cafe/activity/comment/menu/CommentMenu$Group;IIZLnet/daum/android/cafe/activity/comment/menu/CommentMenu$ActionChecker;)V", "(Ljava/lang/String;ILnet/daum/android/cafe/activity/comment/menu/CommentMenu$Group;IILnet/daum/android/cafe/activity/comment/menu/CommentMenu$ActionChecker;)V", "getGroup", "()Lnet/daum/android/cafe/activity/comment/menu/CommentMenu$Group;", "getIconResId", "()I", "getTitleResId", "getAlert", "()Z", "getActionChecker", "()Lnet/daum/android/cafe/activity/comment/menu/CommentMenu$ActionChecker;", "REPLY", "COPY", "EDIT", "SPAM", "DELETE", "VIEW_PROFILE", "BLOCK", "REPORT_SPAM", "TIP_OFF", "Group", "ActionChecker", "Builder", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class CommentMenu extends Enum {
    // 部分失败：枚举糖化
    // 枚举按原样呈现，而不是糖化为Java 5枚举。
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lnet/daum/android/cafe/activity/comment/menu/CommentMenu$Group;", "", "<init>", "(Ljava/lang/String;I)V", "DEFAULT", "EXTENDED", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Group extends Enum {
        private static final a $ENTRIES;
        private static final Group[] $VALUES;
        public static final enum Group DEFAULT;
        public static final enum Group EXTENDED;

        private static final Group[] $values() [...] // Inlined contents

        static {
            Group.DEFAULT = new Group("DEFAULT", 0);
            Group.EXTENDED = new Group("EXTENDED", 1);
            Group[] arr_commentMenu$Group = {Group.DEFAULT, Group.EXTENDED};
            Group.$VALUES = arr_commentMenu$Group;
            A.checkNotNullParameter(arr_commentMenu$Group, "entries");
            Group.$ENTRIES = new EnumEntriesList(arr_commentMenu$Group);
        }

        private Group(String s, int v) {
            super(s, v);
        }

        public static a getEntries() {
            return Group.$ENTRIES;
        }

        public static Group valueOf(String s) {
            return (Group)Enum.valueOf(Group.class, s);
        }

        public static Group[] values() {
            return (Group[])Group.$VALUES.clone();
        }
    }

    private static final a $ENTRIES;
    private static final CommentMenu[] $VALUES;
    public static final enum CommentMenu BLOCK;
    public static final enum CommentMenu COPY;
    public static final c Companion;
    public static final enum CommentMenu DELETE;
    public static final enum CommentMenu EDIT;
    public static final enum CommentMenu REPLY;
    public static final enum CommentMenu REPORT_SPAM;
    public static final enum CommentMenu SPAM;
    public static final enum CommentMenu TIP_OFF;
    public static final enum CommentMenu VIEW_PROFILE;
    private final X9.a actionChecker;
    private final boolean alert;
    private final Group group;
    private final int iconResId;
    private final int titleResId;

    private static final CommentMenu[] $values() [...] // Inlined contents

    static {
        int v = S0.ico_48_reply;
        int v1 = Z0.comment_menu_reply;
        N5.a a0 = new N5.a(3);
        CommentMenu.REPLY = new CommentMenu("REPLY", 0, Group.DEFAULT, v, v1, a0);
        int v2 = S0.ico_48_copy;
        int v3 = Z0.comment_menu_copy;
        N5.a a1 = new N5.a(4);
        CommentMenu.COPY = new CommentMenu("COPY", 1, Group.DEFAULT, v2, v3, a1);
        int v4 = S0.ico_48_write;
        int v5 = Z0.comment_menu_edit;
        N5.a a2 = new N5.a(5);
        CommentMenu.EDIT = new CommentMenu("EDIT", 2, Group.DEFAULT, v4, v5, a2);
        int v6 = S0.ico_48_spam_r;
        int v7 = Z0.comment_menu_spam;
        N5.a a3 = new N5.a(6);
        CommentMenu.SPAM = new CommentMenu("SPAM", 3, Group.DEFAULT, v6, v7, true, a3);
        int v8 = S0.ico_48_trash_r;
        int v9 = Z0.delete;
        N5.a a4 = new N5.a(7);
        CommentMenu.DELETE = new CommentMenu("DELETE", 4, Group.DEFAULT, v8, v9, true, a4);
        int v10 = S0.ico_48_user;
        int v11 = Z0.comment_menu_view_profile;
        N5.a a5 = new N5.a(8);
        CommentMenu.VIEW_PROFILE = new CommentMenu("VIEW_PROFILE", 5, Group.EXTENDED, v10, v11, a5);
        int v12 = S0.ico_48_block;
        int v13 = Z0.comment_menu_block;
        N5.a a6 = new N5.a(9);
        CommentMenu.BLOCK = new CommentMenu("BLOCK", 6, Group.EXTENDED, v12, v13, a6);
        int v14 = S0.ico_48_redbell;
        int v15 = Z0.report;
        N5.a a7 = new N5.a(10);
        CommentMenu.REPORT_SPAM = new CommentMenu("REPORT_SPAM", 7, Group.EXTENDED, v14, v15, a7);
        int v16 = S0.ico_48_redbell;
        int v17 = Z0.tipoff;
        N5.a a8 = new N5.a(11);
        CommentMenu.TIP_OFF = new CommentMenu("TIP_OFF", 8, Group.EXTENDED, v16, v17, a8);
        CommentMenu[] arr_commentMenu = {CommentMenu.REPLY, CommentMenu.COPY, CommentMenu.EDIT, CommentMenu.SPAM, CommentMenu.DELETE, CommentMenu.VIEW_PROFILE, CommentMenu.BLOCK, CommentMenu.REPORT_SPAM, CommentMenu.TIP_OFF};
        CommentMenu.$VALUES = arr_commentMenu;
        A.checkNotNullParameter(arr_commentMenu, "entries");
        CommentMenu.$ENTRIES = new EnumEntriesList(arr_commentMenu);
        CommentMenu.Companion = new c(null);
    }

    private CommentMenu(String s, int v, Group commentMenu$Group0, int v1, int v2, X9.a a0) {
        this(s, v, commentMenu$Group0, v1, v2, false, a0);
    }

    private CommentMenu(String s, int v, Group commentMenu$Group0, int v1, int v2, boolean z, X9.a a0) {
        super(s, v);
        this.group = commentMenu$Group0;
        this.iconResId = v1;
        this.titleResId = v2;
        this.alert = z;
        this.actionChecker = a0;
    }

    private static final boolean _init_$lambda$0(CommentMenuOpenType commentMenuOpenType0, Comment comment0, Article article0, Board board0, Member member0) {
        A.checkNotNullParameter(commentMenuOpenType0, "openType");
        A.checkNotNullParameter(comment0, "comment");
        A.checkNotNullParameter(article0, "article");
        A.checkNotNullParameter(board0, "board");
        A.checkNotNullParameter(member0, "member");
        return d.canReply(commentMenuOpenType0, comment0, article0, board0, member0);
    }

    private static final boolean _init_$lambda$1(CommentMenuOpenType commentMenuOpenType0, Comment comment0, Article article0, Board board0, Member member0) {
        A.checkNotNullParameter(commentMenuOpenType0, "<unused var>");
        A.checkNotNullParameter(comment0, "comment");
        A.checkNotNullParameter(article0, "<unused var>");
        A.checkNotNullParameter(board0, "<unused var>");
        A.checkNotNullParameter(member0, "<unused var>");
        return d.access$canCopy(comment0);
    }

    private static final boolean _init_$lambda$2(CommentMenuOpenType commentMenuOpenType0, Comment comment0, Article article0, Board board0, Member member0) {
        A.checkNotNullParameter(commentMenuOpenType0, "openType");
        A.checkNotNullParameter(comment0, "comment");
        A.checkNotNullParameter(article0, "<unused var>");
        A.checkNotNullParameter(board0, "<unused var>");
        A.checkNotNullParameter(member0, "member");
        return d.access$canEdit(commentMenuOpenType0, comment0, member0);
    }

    private static final boolean _init_$lambda$3(CommentMenuOpenType commentMenuOpenType0, Comment comment0, Article article0, Board board0, Member member0) {
        A.checkNotNullParameter(commentMenuOpenType0, "openType");
        A.checkNotNullParameter(comment0, "comment");
        A.checkNotNullParameter(article0, "<unused var>");
        A.checkNotNullParameter(board0, "board");
        A.checkNotNullParameter(member0, "member");
        return d.access$canSpam(commentMenuOpenType0, comment0, board0, member0);
    }

    private static final boolean _init_$lambda$4(CommentMenuOpenType commentMenuOpenType0, Comment comment0, Article article0, Board board0, Member member0) {
        A.checkNotNullParameter(commentMenuOpenType0, "openType");
        A.checkNotNullParameter(comment0, "comment");
        A.checkNotNullParameter(article0, "<unused var>");
        A.checkNotNullParameter(board0, "board");
        A.checkNotNullParameter(member0, "member");
        return d.access$canDelete(commentMenuOpenType0, comment0, board0, member0);
    }

    private static final boolean _init_$lambda$5(CommentMenuOpenType commentMenuOpenType0, Comment comment0, Article article0, Board board0, Member member0) {
        A.checkNotNullParameter(commentMenuOpenType0, "openType");
        A.checkNotNullParameter(comment0, "comment");
        A.checkNotNullParameter(article0, "<unused var>");
        A.checkNotNullParameter(board0, "board");
        A.checkNotNullParameter(member0, "member");
        return d.access$canViewProfile(commentMenuOpenType0, comment0, board0, member0);
    }

    private static final boolean _init_$lambda$6(CommentMenuOpenType commentMenuOpenType0, Comment comment0, Article article0, Board board0, Member member0) {
        A.checkNotNullParameter(commentMenuOpenType0, "openType");
        A.checkNotNullParameter(comment0, "comment");
        A.checkNotNullParameter(article0, "<unused var>");
        A.checkNotNullParameter(board0, "board");
        A.checkNotNullParameter(member0, "member");
        return d.access$canBlock(commentMenuOpenType0, comment0, board0, member0);
    }

    private static final boolean _init_$lambda$7(CommentMenuOpenType commentMenuOpenType0, Comment comment0, Article article0, Board board0, Member member0) {
        A.checkNotNullParameter(commentMenuOpenType0, "openType");
        A.checkNotNullParameter(comment0, "comment");
        A.checkNotNullParameter(article0, "article");
        A.checkNotNullParameter(board0, "board");
        A.checkNotNullParameter(member0, "member");
        return d.access$canReportSpam(comment0, member0);
    }

    private static final boolean _init_$lambda$8(CommentMenuOpenType commentMenuOpenType0, Comment comment0, Article article0, Board board0, Member member0) {
        A.checkNotNullParameter(commentMenuOpenType0, "openType");
        A.checkNotNullParameter(comment0, "comment");
        A.checkNotNullParameter(article0, "article");
        A.checkNotNullParameter(board0, "board");
        A.checkNotNullParameter(member0, "member");
        return d.access$canTipOff(commentMenuOpenType0, comment0, board0, member0);
    }

    public static boolean a(CommentMenuOpenType commentMenuOpenType0, Comment comment0, Article article0, Board board0, Member member0) {
        return CommentMenu._init_$lambda$2(commentMenuOpenType0, comment0, article0, board0, member0);
    }

    public static boolean b(CommentMenuOpenType commentMenuOpenType0, Comment comment0, Article article0, Board board0, Member member0) {
        return CommentMenu._init_$lambda$8(commentMenuOpenType0, comment0, article0, board0, member0);
    }

    public static final net.daum.android.cafe.activity.comment.menu.a builder() {
        return CommentMenu.Companion.builder();
    }

    public static boolean c(CommentMenuOpenType commentMenuOpenType0, Comment comment0, Article article0, Board board0, Member member0) {
        return CommentMenu._init_$lambda$3(commentMenuOpenType0, comment0, article0, board0, member0);
    }

    public static boolean d(CommentMenuOpenType commentMenuOpenType0, Comment comment0, Article article0, Board board0, Member member0) {
        return CommentMenu._init_$lambda$5(commentMenuOpenType0, comment0, article0, board0, member0);
    }

    public static boolean e(CommentMenuOpenType commentMenuOpenType0, Comment comment0, Article article0, Board board0, Member member0) {
        return CommentMenu._init_$lambda$6(commentMenuOpenType0, comment0, article0, board0, member0);
    }

    public static boolean f(CommentMenuOpenType commentMenuOpenType0, Comment comment0, Article article0, Board board0, Member member0) {
        return CommentMenu._init_$lambda$7(commentMenuOpenType0, comment0, article0, board0, member0);
    }

    public static boolean g(CommentMenuOpenType commentMenuOpenType0, Comment comment0, Article article0, Board board0, Member member0) {
        return CommentMenu._init_$lambda$1(commentMenuOpenType0, comment0, article0, board0, member0);
    }

    public final X9.a getActionChecker() {
        return this.actionChecker;
    }

    public final boolean getAlert() {
        return this.alert;
    }

    public static a getEntries() {
        return CommentMenu.$ENTRIES;
    }

    public final Group getGroup() {
        return this.group;
    }

    public final int getIconResId() {
        return this.iconResId;
    }

    public final int getTitleResId() {
        return this.titleResId;
    }

    public static boolean h(CommentMenuOpenType commentMenuOpenType0, Comment comment0, Article article0, Board board0, Member member0) {
        return CommentMenu._init_$lambda$4(commentMenuOpenType0, comment0, article0, board0, member0);
    }

    public static boolean i(CommentMenuOpenType commentMenuOpenType0, Comment comment0, Article article0, Board board0, Member member0) {
        return CommentMenu._init_$lambda$0(commentMenuOpenType0, comment0, article0, board0, member0);
    }

    public static CommentMenu valueOf(String s) {
        return (CommentMenu)Enum.valueOf(CommentMenu.class, s);
    }

    public static CommentMenu[] values() {
        return (CommentMenu[])CommentMenu.$VALUES.clone();
    }
}

