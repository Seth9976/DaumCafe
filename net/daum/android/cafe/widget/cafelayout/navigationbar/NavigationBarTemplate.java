package net.daum.android.cafe.widget.cafelayout.navigationbar;

import android.content.Context;
import com.google.common.base.z;
import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.Q0;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.util.setting.l;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\bZ\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0081\u0002\u0018\u0000 c2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001cB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010[\u001A\u00020\\2\u0006\u0010]\u001A\u00020^2\b\u0010_\u001A\u0004\u0018\u00010`2\b\u0010a\u001A\u0004\u0018\u00010bH&j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000Bj\u0002\b\fj\u0002\b\rj\u0002\b\u000Ej\u0002\b\u000Fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001Aj\u0002\b\u001Bj\u0002\b\u001Cj\u0002\b\u001Dj\u0002\b\u001Ej\u0002\b\u001Fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b\'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,j\u0002\b-j\u0002\b.j\u0002\b/j\u0002\b0j\u0002\b1j\u0002\b2j\u0002\b3j\u0002\b4j\u0002\b5j\u0002\b6j\u0002\b7j\u0002\b8j\u0002\b9j\u0002\b:j\u0002\b;j\u0002\b<j\u0002\b=j\u0002\b>j\u0002\b?j\u0002\b@j\u0002\bAj\u0002\bBj\u0002\bCj\u0002\bDj\u0002\bEj\u0002\bFj\u0002\bGj\u0002\bHj\u0002\bIj\u0002\bJj\u0002\bKj\u0002\bLj\u0002\bMj\u0002\bNj\u0002\bOj\u0002\bPj\u0002\bQj\u0002\bRj\u0002\bSj\u0002\bTj\u0002\bUj\u0002\bVj\u0002\bWj\u0002\bXj\u0002\bYj\u0002\bZ¨\u0006d"}, d2 = {"Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate;", "", "<init>", "(Ljava/lang/String;I)V", "NONE", "EDIT_HOME", "HOME_ADD_ICON_FOLDER", "HOME_EDIT_ICON_FOLDER", "BEST_ARTICLE", "MY_BOOKMARK_TAG_EDIT", "CREATE", "NO_TITLE_WITH_LEFT_BACK", "OPEN_CHAT_LIST", "OPEN_CHAT_CREATE", "JOIN", "EDIT_MY_CAFE", "EDIT_MY_BOARD", "CAFE_INACCESSIBLE", "RANKING", "CAFE_HOME", "EDIT_CAFE_HOME", "POPULAR_ARTICLE_VIEW", "POPULAR_TABLE_LIST_VIEW", "CAFE_SEARCH_CONTENTS", "CAFE_COMPANY_INFO", "PENDING_JOIN", "BOARD", "IMAGE_VIEWER", "ARTICLE", "OPEN_SEARCH_ARTICLE", "MANAGE_ARTICLE", "ADD_FILE", "COMMENT", "MANAGEMENT", "OCAFE_TABLE_EXPLORE", "OTABLE_HOME", "OTABLE_RESTRICTED_HOME", "OTABLE_POST", "OTABLE_DETAILS", "OTABLE_SUSPEND_PROFILE_LIST", "OTABLE_MODIFY", "SETTING", "NOTIFICATION_SETTING", "KEYWORD_SETTING", "INTEREST_ARTICLE_SETTING", "WRITE_SETTING", "READ_SETTING", "CHAT_BLOCK_SETTING", "PRIVATE_SETTING", "MANAGE_DATA", "HOTPLY_SETTING", "BOARD_SETTING", "MY_CAFE_DEFAULT_TAB_SETTING", "START_PAGE_SETTING", "CAFE_NIGHT_MODE_SETTING", "LAB_SETTING", "LAB_HISTORY", "SERVICE_INFO", "ARTICLE_WRITE", "TEMP_ARTICLE_WRITE_LIST", "EDIT_WRITE_ATTACH", "WRITE_ARTICLE_SETTING", "EDIT_PHOTO", "CROP_PHOTO", "PROFILE", "PROFILE_SETTING", "PROFILE_SETTING_RENAME", "PROFILE_SETTING_RESET", "CHAT_ROOM", "SCHEDULE_DETAIL", "SCHEDULE_EDIT", "SCHEDULE_EDIT_SELECT_LOCATION", "SCHEDULE_EDIT_SELECT_CATEGORY", "CHAT_PROFILE", "APPLY_LIST", "APPLY_WRITE", "APPLY_DETAIL", "FANDOM_RANK", "OCAFE_CREATE_OTABLE_STEP_1", "OCAFE_CREATE_OTABLE_STEP_2", "OCAFE_CREATE_OTABLE_EDIT", "OCAFE_PROFILE_SELECT", "OCAFE_PROFILE_CREATE", "OCAFE_PROFILE_INFO_MY", "OCAFE_PROFILE_INFO_OTHERS", "OCAFE_PROFILE_LIST", "OCAFE_PROFILE_MY_CERTIFIED_INFO", "OTABLE_COMMENTS", "OTABLE_SHOT_ADD", "OTABLE_SHOT_SEARCH", "OCAFE_LATEST_POST", "create", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar;", "context", "Landroid/content/Context;", "menuListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$MenuClickListener;", "titleListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$TitleClickListener;", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public abstract class NavigationBarTemplate extends Enum {
    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J$\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u00052\b\u0010\u0006\u001A\u0004\u0018\u00010\u00072\b\u0010\b\u001A\u0004\u0018\u00010\tH\u0016¨\u0006\n"}, d2 = {"net/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate.ADD_FILE", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate;", "create", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar;", "context", "Landroid/content/Context;", "menuListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$MenuClickListener;", "titleListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$TitleClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class ADD_FILE extends NavigationBarTemplate {
        public ADD_FILE(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationBarTemplate
        public i create(Context context0, e e0, g g0) {
            d d0 = d.addLeftButton$default(z.u(context0, "context", context0, e0, g0).setBackground(Q0.btn_white), NavigationButtonType.BACK, NavigationButtonIcon.CLOSE, null, null, null, 28, null);
            String s = context0.getResources().getString(Z0.NavigationBar_string_title_add_file);
            A.checkNotNullExpressionValue(s, "getString(...)");
            return d.addTitle$default(d0, s, null, false, null, 14, null).build();
        }
    }

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J$\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u00052\b\u0010\u0006\u001A\u0004\u0018\u00010\u00072\b\u0010\b\u001A\u0004\u0018\u00010\tH\u0016¨\u0006\n"}, d2 = {"net/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate.APPLY_DETAIL", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate;", "create", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar;", "context", "Landroid/content/Context;", "menuListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$MenuClickListener;", "titleListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$TitleClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class APPLY_DETAIL extends NavigationBarTemplate {
        public APPLY_DETAIL(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationBarTemplate
        public i create(Context context0, e e0, g g0) {
            return d.addRightButton$default(d.addLeftButton$default(d.addTitleIgnoreTheme$default(z.u(context0, "context", context0, e0, g0), "", false, 2, null).setFixedBackground(Q0.btn_white).setBorder(true), NavigationButtonType.BACK, NavigationButtonIcon.BACK, null, null, null, 28, null), NavigationButtonType.MENU, NavigationButtonIcon.MENU, null, null, null, 28, null).build();
        }
    }

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J$\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u00052\b\u0010\u0006\u001A\u0004\u0018\u00010\u00072\b\u0010\b\u001A\u0004\u0018\u00010\tH\u0016¨\u0006\n"}, d2 = {"net/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate.APPLY_LIST", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate;", "create", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar;", "context", "Landroid/content/Context;", "menuListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$MenuClickListener;", "titleListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$TitleClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class APPLY_LIST extends NavigationBarTemplate {
        public APPLY_LIST(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationBarTemplate
        public i create(Context context0, e e0, g g0) {
            return d.addRightButton$default(d.addLeftButton$default(d.addTitleIgnoreTheme$default(z.u(context0, "context", context0, e0, g0), "", false, 2, null).setFixedBackground(Q0.btn_white).setBorder(false), NavigationButtonType.BACK, NavigationButtonIcon.BACK, null, null, null, 28, null), NavigationButtonType.MENU, NavigationButtonIcon.MENU, null, null, null, 28, null).build();
        }
    }

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J$\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u00052\b\u0010\u0006\u001A\u0004\u0018\u00010\u00072\b\u0010\b\u001A\u0004\u0018\u00010\tH\u0016¨\u0006\n"}, d2 = {"net/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate.APPLY_WRITE", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate;", "create", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar;", "context", "Landroid/content/Context;", "menuListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$MenuClickListener;", "titleListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$TitleClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class APPLY_WRITE extends NavigationBarTemplate {
        public APPLY_WRITE(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationBarTemplate
        public i create(Context context0, e e0, g g0) {
            return d.addLeftButton$default(d.addTitleIgnoreTheme$default(z.u(context0, "context", context0, e0, g0), "", false, 2, null).setFixedBackground(Q0.btn_white).setBorder(true), NavigationButtonType.BACK, NavigationButtonIcon.CLOSE, null, null, null, 28, null).build();
        }
    }

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J$\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u00052\b\u0010\u0006\u001A\u0004\u0018\u00010\u00072\b\u0010\b\u001A\u0004\u0018\u00010\tH\u0016¨\u0006\n"}, d2 = {"net/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate.ARTICLE", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate;", "create", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar;", "context", "Landroid/content/Context;", "menuListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$MenuClickListener;", "titleListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$TitleClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class ARTICLE extends NavigationBarTemplate {
        public ARTICLE(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationBarTemplate
        public i create(Context context0, e e0, g g0) {
            return d.addTitle$default(d.addRightButton$default(d.addRightButton$default(d.addLeftButton$default(z.u(context0, "context", context0, e0, g0).setBackground(Q0.btn_white), NavigationButtonType.BACK, NavigationButtonIcon.BACK, null, null, null, 28, null), NavigationButtonType.MENU, NavigationButtonIcon.MENU, null, null, null, 28, null), NavigationButtonType.BOOKMARK, NavigationButtonIcon.BOOKMARK, null, null, null, 28, null), "", null, false, null, 14, null).build();
        }
    }

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J$\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u00052\b\u0010\u0006\u001A\u0004\u0018\u00010\u00072\b\u0010\b\u001A\u0004\u0018\u00010\tH\u0016¨\u0006\n"}, d2 = {"net/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate.ARTICLE_WRITE", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate;", "create", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar;", "context", "Landroid/content/Context;", "menuListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$MenuClickListener;", "titleListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$TitleClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class ARTICLE_WRITE extends NavigationBarTemplate {
        public ARTICLE_WRITE(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationBarTemplate
        public i create(Context context0, e e0, g g0) {
            d d0 = z.u(context0, "context", context0, e0, g0);
            String s = context0.getResources().getString(Z0.write);
            A.checkNotNullExpressionValue(s, "getString(...)");
            return d.addRightButton$default(d.addRightButton$default(d.addLeftButton$default(d.addTitle$default(d0, s, null, false, null, 14, null).setBackground(Q0.btn_white), NavigationButtonType.BACK, NavigationButtonIcon.CANCEL, null, null, null, 28, null), NavigationButtonType.OK, NavigationButtonIcon.SUBMIT, null, null, null, 28, null), NavigationButtonType.DRAFT, NavigationButtonIcon.DRAFT, null, null, null, 28, null).build();
        }
    }

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J$\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u00052\b\u0010\u0006\u001A\u0004\u0018\u00010\u00072\b\u0010\b\u001A\u0004\u0018\u00010\tH\u0016¨\u0006\n"}, d2 = {"net/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate.BEST_ARTICLE", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate;", "create", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar;", "context", "Landroid/content/Context;", "menuListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$MenuClickListener;", "titleListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$TitleClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class BEST_ARTICLE extends NavigationBarTemplate {
        public BEST_ARTICLE(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationBarTemplate
        public i create(Context context0, e e0, g g0) {
            d d0 = z.u(context0, "context", context0, e0, g0);
            String s = context0.getResources().getString(Z0.popular_posts);
            A.checkNotNullExpressionValue(s, "getString(...)");
            return d.addLeftButton$default(d.addTitle$default(d0, s, null, false, null, 14, null).setBackground(Q0.btn_white), NavigationButtonType.BACK, NavigationButtonIcon.BACK, null, null, null, 28, null).build();
        }
    }

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J$\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u00052\b\u0010\u0006\u001A\u0004\u0018\u00010\u00072\b\u0010\b\u001A\u0004\u0018\u00010\tH\u0016¨\u0006\n"}, d2 = {"net/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate.BOARD", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate;", "create", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar;", "context", "Landroid/content/Context;", "menuListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$MenuClickListener;", "titleListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$TitleClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class BOARD extends NavigationBarTemplate {
        public BOARD(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationBarTemplate
        public i create(Context context0, e e0, g g0) {
            A.checkNotNullParameter(context0, "context");
            return d.addTitle$default(d.addRightButton$default(d.addRightButton$default(d.addLeftButton$default(new d(context0, e0, g0).setTitleAsNotButtonForAccessibility().setBackground(Q0.btn_white), NavigationButtonType.BACK, NavigationButtonIcon.BACK, null, null, null, 28, null), NavigationButtonType.MENU, NavigationButtonIcon.MENU, null, null, null, 28, null), NavigationButtonType.NOTICE, NavigationButtonIcon.NOTICE, null, null, null, 28, null), "", null, false, null, 14, null).build();
        }
    }

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J$\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u00052\b\u0010\u0006\u001A\u0004\u0018\u00010\u00072\b\u0010\b\u001A\u0004\u0018\u00010\tH\u0016¨\u0006\n"}, d2 = {"net/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate.BOARD_SETTING", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate;", "create", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar;", "context", "Landroid/content/Context;", "menuListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$MenuClickListener;", "titleListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$TitleClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class BOARD_SETTING extends NavigationBarTemplate {
        public BOARD_SETTING(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationBarTemplate
        public i create(Context context0, e e0, g g0) {
            d d0 = z.u(context0, "context", context0, e0, g0);
            String s = context0.getResources().getString(Z0.NavigationBar_string_title_board_setting);
            A.checkNotNullExpressionValue(s, "getString(...)");
            return d.addLeftButton$default(d.addTitle$default(d0, s, null, false, null, 14, null).setBackground(Q0.btn_white), NavigationButtonType.BACK, NavigationButtonIcon.BACK, null, null, null, 28, null).build();
        }
    }

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J$\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u00052\b\u0010\u0006\u001A\u0004\u0018\u00010\u00072\b\u0010\b\u001A\u0004\u0018\u00010\tH\u0016¨\u0006\n"}, d2 = {"net/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate.CAFE_COMPANY_INFO", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate;", "create", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar;", "context", "Landroid/content/Context;", "menuListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$MenuClickListener;", "titleListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$TitleClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class CAFE_COMPANY_INFO extends NavigationBarTemplate {
        public CAFE_COMPANY_INFO(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationBarTemplate
        public i create(Context context0, e e0, g g0) {
            d d0 = z.u(context0, "context", context0, e0, g0);
            String s = context0.getResources().getString(Z0.NavigationBar_string_title_biz_info);
            A.checkNotNullExpressionValue(s, "getString(...)");
            return d.addLeftButton$default(d.addTitle$default(d0, s, null, false, null, 14, null).setBorder(true).setBackground(Q0.btn_white), NavigationButtonType.BACK, NavigationButtonIcon.BACK, null, null, null, 28, null).build();
        }
    }

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J$\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u00052\b\u0010\u0006\u001A\u0004\u0018\u00010\u00072\b\u0010\b\u001A\u0004\u0018\u00010\tH\u0016¨\u0006\n"}, d2 = {"net/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate.CAFE_HOME", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate;", "create", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar;", "context", "Landroid/content/Context;", "menuListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$MenuClickListener;", "titleListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$TitleClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class CAFE_HOME extends NavigationBarTemplate {
        public CAFE_HOME(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationBarTemplate
        public i create(Context context0, e e0, g g0) {
            return d.addRightButton$default(d.addRightButton$default(d.addRightButton$default(d.addRightButton$default(d.addLeftButton$default(z.u(context0, "context", context0, e0, g0).setBackground(0x106000D).setBorder(false).addTitleWithRightDrawable("", Q0.ic_only_white, S0.ic_nav_18_full_down_w, true), NavigationButtonType.BACK, NavigationButtonIcon.BACK_TRANSPARENT, null, null, null, 28, null), NavigationButtonType.MENU, NavigationButtonIcon.MENU_TRANSPARENT, null, null, null, 28, null), NavigationButtonType.INFO, NavigationButtonIcon.INFO_WHITE_ONLY, null, null, null, 28, null), NavigationButtonType.NOTICE, NavigationButtonIcon.NOTICE_WHITE_ONLY, null, null, null, 28, null), NavigationButtonType.FAVORITE, NavigationButtonIcon.FAVORITE_WHITE_ONLY, null, null, null, 28, null).setTitleTextSurroundIconCount(NavigationBar.TitleSurroundIconCount.ONE).build();
        }
    }

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J$\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u00052\b\u0010\u0006\u001A\u0004\u0018\u00010\u00072\b\u0010\b\u001A\u0004\u0018\u00010\tH\u0016¨\u0006\n"}, d2 = {"net/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate.CAFE_INACCESSIBLE", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate;", "create", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar;", "context", "Landroid/content/Context;", "menuListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$MenuClickListener;", "titleListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$TitleClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class CAFE_INACCESSIBLE extends NavigationBarTemplate {
        public CAFE_INACCESSIBLE(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationBarTemplate
        public i create(Context context0, e e0, g g0) {
            return d.addRightButton$default(d.addLeftButton$default(d.addTitle$default(z.u(context0, "context", context0, e0, g0), "", null, false, null, 14, null).setBackground(Q0.btn_white).setBorder(true), NavigationButtonType.BACK, NavigationButtonIcon.BACK, null, null, null, 28, null), NavigationButtonType.MENU, NavigationButtonIcon.MENU, null, null, null, 28, null).build();
        }
    }

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J$\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u00052\b\u0010\u0006\u001A\u0004\u0018\u00010\u00072\b\u0010\b\u001A\u0004\u0018\u00010\tH\u0016¨\u0006\n"}, d2 = {"net/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate.CAFE_NIGHT_MODE_SETTING", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate;", "create", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar;", "context", "Landroid/content/Context;", "menuListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$MenuClickListener;", "titleListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$TitleClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class CAFE_NIGHT_MODE_SETTING extends NavigationBarTemplate {
        public CAFE_NIGHT_MODE_SETTING(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationBarTemplate
        public i create(Context context0, e e0, g g0) {
            d d0 = z.u(context0, "context", context0, e0, g0);
            String s = context0.getResources().getString(Z0.mode_setting);
            A.checkNotNullExpressionValue(s, "getString(...)");
            return d.addLeftButton$default(d.addTitle$default(d0, s, null, false, null, 14, null).setBackground(Q0.btn_white), NavigationButtonType.BACK, NavigationButtonIcon.BACK, null, null, null, 28, null).build();
        }
    }

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J$\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u00052\b\u0010\u0006\u001A\u0004\u0018\u00010\u00072\b\u0010\b\u001A\u0004\u0018\u00010\tH\u0016¨\u0006\n"}, d2 = {"net/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate.CAFE_SEARCH_CONTENTS", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate;", "create", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar;", "context", "Landroid/content/Context;", "menuListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$MenuClickListener;", "titleListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$TitleClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class CAFE_SEARCH_CONTENTS extends NavigationBarTemplate {
        public CAFE_SEARCH_CONTENTS(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationBarTemplate
        public i create(Context context0, e e0, g g0) {
            A.checkNotNullParameter(context0, "context");
            d d0 = new d(context0, e0, g0).setTitleAsNotButtonForAccessibility();
            String s = context0.getResources().getString(Z0.search);
            A.checkNotNullExpressionValue(s, "getString(...)");
            return d.addRightButton$default(d.addLeftButton$default(d.addTitle$default(d0, s, null, false, null, 14, null).setBackground(Q0.btn_white), NavigationButtonType.BACK, NavigationButtonIcon.BACK, null, null, null, 28, null), NavigationButtonType.SEARCH, NavigationButtonIcon.OPEN_SEARCH, 8, null, null, 24, null).setBorder(false).build();
        }
    }

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J$\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u00052\b\u0010\u0006\u001A\u0004\u0018\u00010\u00072\b\u0010\b\u001A\u0004\u0018\u00010\tH\u0016¨\u0006\n"}, d2 = {"net/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate.CHAT_BLOCK_SETTING", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate;", "create", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar;", "context", "Landroid/content/Context;", "menuListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$MenuClickListener;", "titleListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$TitleClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class CHAT_BLOCK_SETTING extends NavigationBarTemplate {
        public CHAT_BLOCK_SETTING(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationBarTemplate
        public i create(Context context0, e e0, g g0) {
            d d0 = z.u(context0, "context", context0, e0, g0);
            String s = context0.getResources().getString(Z0.NavigationBar_string_title_chat_block_setting);
            A.checkNotNullExpressionValue(s, "getString(...)");
            return d.addLeftButton$default(d.addTitle$default(d0, s, null, false, null, 14, null).setBackground(Q0.btn_white), NavigationButtonType.BACK, NavigationButtonIcon.BACK, null, null, null, 28, null).build();
        }
    }

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J$\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u00052\b\u0010\u0006\u001A\u0004\u0018\u00010\u00072\b\u0010\b\u001A\u0004\u0018\u00010\tH\u0016¨\u0006\n"}, d2 = {"net/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate.CHAT_PROFILE", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate;", "create", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar;", "context", "Landroid/content/Context;", "menuListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$MenuClickListener;", "titleListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$TitleClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class CHAT_PROFILE extends NavigationBarTemplate {
        public CHAT_PROFILE(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationBarTemplate
        public i create(Context context0, e e0, g g0) {
            d d0 = z.u(context0, "context", context0, e0, g0);
            String s = context0.getResources().getString(Z0.NavigationBar_string_title_chat_profile);
            A.checkNotNullExpressionValue(s, "getString(...)");
            return d.addLeftButton$default(d.addTitle$default(d0, s, null, false, null, 14, null).setBackground(Q0.btn_white).setBorder(true), NavigationButtonType.BACK, NavigationButtonIcon.CLOSE, null, null, null, 28, null).build();
        }
    }

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J$\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u00052\b\u0010\u0006\u001A\u0004\u0018\u00010\u00072\b\u0010\b\u001A\u0004\u0018\u00010\tH\u0016¨\u0006\n"}, d2 = {"net/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate.CHAT_ROOM", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate;", "create", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar;", "context", "Landroid/content/Context;", "menuListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$MenuClickListener;", "titleListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$TitleClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class CHAT_ROOM extends NavigationBarTemplate {
        public CHAT_ROOM(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationBarTemplate
        public i create(Context context0, e e0, g g0) {
            return d.addRightButton$default(d.addLeftButton$default(d.addSubTitle$default(d.addTitle$default(z.u(context0, "context", context0, e0, g0).setFixedBackground(Q0.btn_white).setBorder(true), "", null, false, null, 14, null), "", null, false, 6, null), NavigationButtonType.BACK, NavigationButtonIcon.BACK, null, null, null, 28, null), NavigationButtonType.MORE, NavigationButtonIcon.MORE, null, null, null, 28, null).build();
        }
    }

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J$\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u00052\b\u0010\u0006\u001A\u0004\u0018\u00010\u00072\b\u0010\b\u001A\u0004\u0018\u00010\tH\u0016¨\u0006\n"}, d2 = {"net/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate.COMMENT", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate;", "create", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar;", "context", "Landroid/content/Context;", "menuListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$MenuClickListener;", "titleListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$TitleClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class COMMENT extends NavigationBarTemplate {
        public COMMENT(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationBarTemplate
        public i create(Context context0, e e0, g g0) {
            d d0 = z.u(context0, "context", context0, e0, g0).setBackground(Q0.btn_white).setBorder(true);
            String s = context0.getResources().getString(Z0.comment);
            A.checkNotNullExpressionValue(s, "getString(...)");
            return d.addRightButton$default(d.addLeftButton$default(d.addTitleWithLeftDrawable$default(d0, s, null, S0.selector_ic_nav_24_comment_alarm, false, 10, null), NavigationButtonType.BACK, NavigationButtonIcon.BACK, null, null, null, 28, null), NavigationButtonType.SEARCH, NavigationButtonIcon.COMMENT_SEARCH, null, null, null, 28, null).build();
        }
    }

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J$\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u00052\b\u0010\u0006\u001A\u0004\u0018\u00010\u00072\b\u0010\b\u001A\u0004\u0018\u00010\tH\u0016¨\u0006\n"}, d2 = {"net/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate.CREATE", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate;", "create", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar;", "context", "Landroid/content/Context;", "menuListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$MenuClickListener;", "titleListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$TitleClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class CREATE extends NavigationBarTemplate {
        public CREATE(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationBarTemplate
        public i create(Context context0, e e0, g g0) {
            A.checkNotNullParameter(context0, "context");
            d d0 = new d(context0, e0, g0).setTitleAsNotButtonForAccessibility();
            String s = context0.getResources().getString(Z0.NavigationBar_string_title_create);
            A.checkNotNullExpressionValue(s, "getString(...)");
            return d.addLeftButton$default(d.addTitle$default(d0, s, null, false, null, 14, null).setBackground(Q0.btn_white).setBorder(true), NavigationButtonType.BACK, NavigationButtonIcon.BACK, null, null, null, 28, null).build();
        }
    }

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J$\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u00052\b\u0010\u0006\u001A\u0004\u0018\u00010\u00072\b\u0010\b\u001A\u0004\u0018\u00010\tH\u0016¨\u0006\n"}, d2 = {"net/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate.CROP_PHOTO", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate;", "create", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar;", "context", "Landroid/content/Context;", "menuListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$MenuClickListener;", "titleListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$TitleClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class CROP_PHOTO extends NavigationBarTemplate {
        public CROP_PHOTO(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationBarTemplate
        public i create(Context context0, e e0, g g0) {
            d d0 = z.u(context0, "context", context0, e0, g0);
            String s = context0.getResources().getString(Z0.NavigationBar_string_title_image_crop);
            A.checkNotNullExpressionValue(s, "getString(...)");
            return d.addRightButton$default(d.addLeftButton$default(d.addTitleIgnoreTheme$default(d0, s, false, 2, null).setFixedBackground(Q0.btn_white).setBorder(false), NavigationButtonType.BACK, NavigationButtonIcon.CANCEL, null, null, null, 28, null), NavigationButtonType.OK, NavigationButtonIcon.CONFIRM, null, null, null, 28, null).build();
        }
    }

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J$\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u00052\b\u0010\u0006\u001A\u0004\u0018\u00010\u00072\b\u0010\b\u001A\u0004\u0018\u00010\tH\u0016¨\u0006\n"}, d2 = {"net/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate.EDIT_CAFE_HOME", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate;", "create", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar;", "context", "Landroid/content/Context;", "menuListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$MenuClickListener;", "titleListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$TitleClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class EDIT_CAFE_HOME extends NavigationBarTemplate {
        public EDIT_CAFE_HOME(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationBarTemplate
        public i create(Context context0, e e0, g g0) {
            return d.addRightButton$default(d.addLeftButton$default(z.u(context0, "context", context0, e0, g0).setBackground(0x106000D).setBorder(false), NavigationButtonType.BACK, NavigationButtonIcon.CANCEL_TRANSPARENT, null, null, null, 28, null), NavigationButtonType.OK, NavigationButtonIcon.FINISH_IMG_TRANSPARENT, null, null, null, 28, null).build();
        }
    }

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J$\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u00052\b\u0010\u0006\u001A\u0004\u0018\u00010\u00072\b\u0010\b\u001A\u0004\u0018\u00010\tH\u0016¨\u0006\n"}, d2 = {"net/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate.EDIT_HOME", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate;", "create", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar;", "context", "Landroid/content/Context;", "menuListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$MenuClickListener;", "titleListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$TitleClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class EDIT_HOME extends NavigationBarTemplate {
        public EDIT_HOME(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationBarTemplate
        public i create(Context context0, e e0, g g0) {
            d d0 = z.u(context0, "context", context0, e0, g0);
            String s = context0.getResources().getString(Z0.NavigationBar_string_title_edit_home);
            A.checkNotNullExpressionValue(s, "getString(...)");
            return d.addRightButton$default(d.addLeftButton$default(d.addTitleIgnoreTheme$default(d0, s, false, 2, null).setFixedBackground(Q0.btn_white).setBorder(true), NavigationButtonType.BACK, NavigationButtonIcon.CANCEL, null, null, null, 28, null), NavigationButtonType.OK, NavigationButtonIcon.CONFIRM, null, null, null, 28, null).build();
        }
    }

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J$\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u00052\b\u0010\u0006\u001A\u0004\u0018\u00010\u00072\b\u0010\b\u001A\u0004\u0018\u00010\tH\u0016¨\u0006\n"}, d2 = {"net/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate.EDIT_MY_BOARD", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate;", "create", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar;", "context", "Landroid/content/Context;", "menuListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$MenuClickListener;", "titleListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$TitleClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class EDIT_MY_BOARD extends NavigationBarTemplate {
        public EDIT_MY_BOARD(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationBarTemplate
        public i create(Context context0, e e0, g g0) {
            d d0 = z.u(context0, "context", context0, e0, g0);
            String s = context0.getResources().getString(Z0.NavigationBar_string_title_edit_my_board);
            A.checkNotNullExpressionValue(s, "getString(...)");
            return d.addRightButton$default(d.addLeftButton$default(d.addTitle$default(d0, s, null, false, null, 14, null).setBackground(Q0.btn_white).setBorder(true), NavigationButtonType.BACK, NavigationButtonIcon.CANCEL, null, null, null, 28, null), NavigationButtonType.OK, NavigationButtonIcon.CONFIRM, null, null, null, 28, null).build();
        }
    }

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J$\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u00052\b\u0010\u0006\u001A\u0004\u0018\u00010\u00072\b\u0010\b\u001A\u0004\u0018\u00010\tH\u0016¨\u0006\n"}, d2 = {"net/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate.EDIT_MY_CAFE", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate;", "create", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar;", "context", "Landroid/content/Context;", "menuListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$MenuClickListener;", "titleListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$TitleClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class EDIT_MY_CAFE extends NavigationBarTemplate {
        public EDIT_MY_CAFE(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationBarTemplate
        public i create(Context context0, e e0, g g0) {
            d d0 = z.u(context0, "context", context0, e0, g0);
            String s = context0.getResources().getString(Z0.NavigationBar_string_title_edit_my_cafe);
            A.checkNotNullExpressionValue(s, "getString(...)");
            return d.addRightButton$default(d.addLeftButton$default(d.addTitle$default(d0, s, null, false, null, 14, null).setBackground(Q0.btn_white).setBorder(true), NavigationButtonType.BACK, NavigationButtonIcon.CANCEL, null, null, null, 28, null), NavigationButtonType.OK, NavigationButtonIcon.CONFIRM, null, null, null, 28, null).build();
        }
    }

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J$\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u00052\b\u0010\u0006\u001A\u0004\u0018\u00010\u00072\b\u0010\b\u001A\u0004\u0018\u00010\tH\u0016¨\u0006\n"}, d2 = {"net/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate.EDIT_PHOTO", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate;", "create", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar;", "context", "Landroid/content/Context;", "menuListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$MenuClickListener;", "titleListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$TitleClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class EDIT_PHOTO extends NavigationBarTemplate {
        public EDIT_PHOTO(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationBarTemplate
        public i create(Context context0, e e0, g g0) {
            return d.addRightButton$default(d.addLeftButton$default(d.addTitle$default(z.u(context0, "context", context0, e0, g0), "", Q0.type_1, false, null, 12, null).setFixedBackground(Q0.btn_white).setBorder(false), NavigationButtonType.BACK, NavigationButtonIcon.CANCEL, null, null, null, 28, null), NavigationButtonType.OK, NavigationButtonIcon.CONFIRM, null, null, null, 28, null).build();
        }
    }

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J$\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u00052\b\u0010\u0006\u001A\u0004\u0018\u00010\u00072\b\u0010\b\u001A\u0004\u0018\u00010\tH\u0016¨\u0006\n"}, d2 = {"net/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate.EDIT_WRITE_ATTACH", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate;", "create", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar;", "context", "Landroid/content/Context;", "menuListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$MenuClickListener;", "titleListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$TitleClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class EDIT_WRITE_ATTACH extends NavigationBarTemplate {
        public EDIT_WRITE_ATTACH(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationBarTemplate
        public i create(Context context0, e e0, g g0) {
            d d0 = z.u(context0, "context", context0, e0, g0);
            String s = context0.getResources().getString(Z0.NavigationBar_string_title_edit_write_attach);
            A.checkNotNullExpressionValue(s, "getString(...)");
            return d.addRightButton$default(d.addLeftButton$default(d.addTitle$default(d0, s, null, false, null, 14, null).setBackground(Q0.btn_white).setBorder(true), NavigationButtonType.BACK, NavigationButtonIcon.CANCEL, null, null, null, 28, null), NavigationButtonType.OK, NavigationButtonIcon.FINISH, null, null, null, 28, null).build();
        }
    }

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J$\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u00052\b\u0010\u0006\u001A\u0004\u0018\u00010\u00072\b\u0010\b\u001A\u0004\u0018\u00010\tH\u0016¨\u0006\n"}, d2 = {"net/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate.FANDOM_RANK", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate;", "create", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar;", "context", "Landroid/content/Context;", "menuListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$MenuClickListener;", "titleListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$TitleClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class FANDOM_RANK extends NavigationBarTemplate {
        public FANDOM_RANK(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationBarTemplate
        public i create(Context context0, e e0, g g0) {
            d d0 = z.u(context0, "context", context0, e0, g0);
            String s = context0.getResources().getString(Z0.FandomRankActivity_navigationbar_title);
            A.checkNotNullExpressionValue(s, "getString(...)");
            return d.addRightButton$default(d.addLeftButton$default(d.addTitle$default(d0, s, null, false, null, 14, null).setFixedBackground(Q0.btn_white).setBorder(true), NavigationButtonType.BACK, NavigationButtonIcon.BACK, null, null, null, 28, null), NavigationButtonType.REFRESH, NavigationButtonIcon.REFRESH, null, null, null, 28, null).build();
        }
    }

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J$\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u00052\b\u0010\u0006\u001A\u0004\u0018\u00010\u00072\b\u0010\b\u001A\u0004\u0018\u00010\tH\u0016¨\u0006\n"}, d2 = {"net/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate.HOME_ADD_ICON_FOLDER", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate;", "create", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar;", "context", "Landroid/content/Context;", "menuListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$MenuClickListener;", "titleListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$TitleClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class HOME_ADD_ICON_FOLDER extends NavigationBarTemplate {
        public HOME_ADD_ICON_FOLDER(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationBarTemplate
        public i create(Context context0, e e0, g g0) {
            d d0 = z.u(context0, "context", context0, e0, g0);
            String s = context0.getResources().getString(Z0.NavigationBar_string_title_add_folder);
            A.checkNotNullExpressionValue(s, "getString(...)");
            return d.addRightButton$default(d.addLeftButton$default(d.addTitleIgnoreTheme$default(d0, s, false, 2, null).setFixedBackground(Q0.btn_white).setBorder(true), NavigationButtonType.BACK, NavigationButtonIcon.BACK, null, null, null, 28, null), NavigationButtonType.OK, NavigationButtonIcon.CONFIRM, null, null, null, 28, null).build();
        }
    }

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J$\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u00052\b\u0010\u0006\u001A\u0004\u0018\u00010\u00072\b\u0010\b\u001A\u0004\u0018\u00010\tH\u0016¨\u0006\n"}, d2 = {"net/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate.HOME_EDIT_ICON_FOLDER", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate;", "create", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar;", "context", "Landroid/content/Context;", "menuListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$MenuClickListener;", "titleListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$TitleClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class HOME_EDIT_ICON_FOLDER extends NavigationBarTemplate {
        public HOME_EDIT_ICON_FOLDER(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationBarTemplate
        public i create(Context context0, e e0, g g0) {
            d d0 = z.u(context0, "context", context0, e0, g0);
            String s = context0.getResources().getString(Z0.NavigationBar_string_title_edit_folder);
            A.checkNotNullExpressionValue(s, "getString(...)");
            return d.addRightButton$default(d.addLeftButton$default(d.addTitleIgnoreTheme$default(d0, s, false, 2, null).setFixedBackground(Q0.btn_white).setBorder(true), NavigationButtonType.BACK, NavigationButtonIcon.CANCEL, null, null, null, 28, null), NavigationButtonType.OK, NavigationButtonIcon.CONFIRM, null, null, null, 28, null).build();
        }
    }

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J$\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u00052\b\u0010\u0006\u001A\u0004\u0018\u00010\u00072\b\u0010\b\u001A\u0004\u0018\u00010\tH\u0016¨\u0006\n"}, d2 = {"net/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate.HOTPLY_SETTING", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate;", "create", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar;", "context", "Landroid/content/Context;", "menuListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$MenuClickListener;", "titleListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$TitleClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class HOTPLY_SETTING extends NavigationBarTemplate {
        public HOTPLY_SETTING(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationBarTemplate
        public i create(Context context0, e e0, g g0) {
            d d0 = z.u(context0, "context", context0, e0, g0);
            String s = context0.getResources().getString(Z0.NavigationBar_string_title_hotply_notification_setting);
            A.checkNotNullExpressionValue(s, "getString(...)");
            return d.addLeftButton$default(d.addRightButton$default(d.addTitle$default(d0, s, null, false, null, 14, null).setBackground(Q0.btn_white), NavigationButtonType.CREATE, NavigationButtonIcon.ADD, null, null, null, 28, null), NavigationButtonType.BACK, NavigationButtonIcon.BACK, null, null, null, 28, null).build();
        }
    }

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J$\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u00052\b\u0010\u0006\u001A\u0004\u0018\u00010\u00072\b\u0010\b\u001A\u0004\u0018\u00010\tH\u0016¨\u0006\n"}, d2 = {"net/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate.IMAGE_VIEWER", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate;", "create", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar;", "context", "Landroid/content/Context;", "menuListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$MenuClickListener;", "titleListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$TitleClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class IMAGE_VIEWER extends NavigationBarTemplate {
        public IMAGE_VIEWER(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationBarTemplate
        public i create(Context context0, e e0, g g0) {
            return d.addTitle$default(d.addRightButton$default(d.addLeftButton$default(z.u(context0, "context", context0, e0, g0).setFixedBackground(Q0.dim_80), NavigationButtonType.BACK, NavigationButtonIcon.CLOSE_WHITE_ONLY, null, null, null, 28, null), NavigationButtonType.DOWNLOAD, NavigationButtonIcon.SAVE_WHITE_ONLY, null, null, null, 28, null), "", Q0.type_only_white, false, null, 12, null).setBorder(false).build();
        }
    }

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J$\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u00052\b\u0010\u0006\u001A\u0004\u0018\u00010\u00072\b\u0010\b\u001A\u0004\u0018\u00010\tH\u0016¨\u0006\n"}, d2 = {"net/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate.INTEREST_ARTICLE_SETTING", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate;", "create", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar;", "context", "Landroid/content/Context;", "menuListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$MenuClickListener;", "titleListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$TitleClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class INTEREST_ARTICLE_SETTING extends NavigationBarTemplate {
        public INTEREST_ARTICLE_SETTING(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationBarTemplate
        public i create(Context context0, e e0, g g0) {
            d d0 = z.u(context0, "context", context0, e0, g0);
            String s = context0.getResources().getString(Z0.NavigationBar_string_title_interest_article_setting);
            A.checkNotNullExpressionValue(s, "getString(...)");
            return d.addLeftButton$default(d.addTitle$default(d0, s, null, false, null, 14, null).setBackground(Q0.btn_white), NavigationButtonType.BACK, NavigationButtonIcon.BACK, null, null, null, 28, null).build();
        }
    }

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J$\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u00052\b\u0010\u0006\u001A\u0004\u0018\u00010\u00072\b\u0010\b\u001A\u0004\u0018\u00010\tH\u0016¨\u0006\n"}, d2 = {"net/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate.JOIN", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate;", "create", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar;", "context", "Landroid/content/Context;", "menuListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$MenuClickListener;", "titleListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$TitleClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class JOIN extends NavigationBarTemplate {
        public JOIN(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationBarTemplate
        public i create(Context context0, e e0, g g0) {
            d d0 = z.u(context0, "context", context0, e0, g0);
            String s = context0.getResources().getString(Z0.join);
            A.checkNotNullExpressionValue(s, "getString(...)");
            return d.addLeftButton$default(d.addTitle$default(d0, s, null, false, null, 14, null).setBackground(Q0.btn_white).setBorder(true), NavigationButtonType.BACK, NavigationButtonIcon.CANCEL, null, null, null, 28, null).build();
        }
    }

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J$\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u00052\b\u0010\u0006\u001A\u0004\u0018\u00010\u00072\b\u0010\b\u001A\u0004\u0018\u00010\tH\u0016¨\u0006\n"}, d2 = {"net/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate.KEYWORD_SETTING", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate;", "create", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar;", "context", "Landroid/content/Context;", "menuListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$MenuClickListener;", "titleListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$TitleClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class KEYWORD_SETTING extends NavigationBarTemplate {
        public KEYWORD_SETTING(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationBarTemplate
        public i create(Context context0, e e0, g g0) {
            d d0 = z.u(context0, "context", context0, e0, g0);
            String s = context0.getResources().getString(Z0.NavigationBar_string_title_noti_keyword_setting);
            A.checkNotNullExpressionValue(s, "getString(...)");
            return d.addLeftButton$default(d.addTitle$default(d0, s, null, false, null, 14, null).setBackground(Q0.btn_white), NavigationButtonType.BACK, NavigationButtonIcon.CLOSE, null, null, null, 28, null).build();
        }
    }

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J$\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u00052\b\u0010\u0006\u001A\u0004\u0018\u00010\u00072\b\u0010\b\u001A\u0004\u0018\u00010\tH\u0016¨\u0006\n"}, d2 = {"net/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate.LAB_HISTORY", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate;", "create", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar;", "context", "Landroid/content/Context;", "menuListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$MenuClickListener;", "titleListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$TitleClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class LAB_HISTORY extends NavigationBarTemplate {
        public LAB_HISTORY(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationBarTemplate
        public i create(Context context0, e e0, g g0) {
            d d0 = z.u(context0, "context", context0, e0, g0);
            String s = context0.getString(Z0.NavigationBar_string_title_lab_history);
            A.checkNotNullExpressionValue(s, "getString(...)");
            return d.addLeftButton$default(d.addTitle$default(d0, s, null, false, null, 14, null).setBackground(Q0.btn_white).setBorder(true), NavigationButtonType.BACK, NavigationButtonIcon.CLOSE, null, null, null, 28, null).build();
        }
    }

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J$\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u00052\b\u0010\u0006\u001A\u0004\u0018\u00010\u00072\b\u0010\b\u001A\u0004\u0018\u00010\tH\u0016¨\u0006\n"}, d2 = {"net/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate.LAB_SETTING", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate;", "create", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar;", "context", "Landroid/content/Context;", "menuListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$MenuClickListener;", "titleListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$TitleClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class LAB_SETTING extends NavigationBarTemplate {
        public LAB_SETTING(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationBarTemplate
        public i create(Context context0, e e0, g g0) {
            d d0 = z.u(context0, "context", context0, e0, g0);
            String s = context0.getResources().getString(Z0.NavigationBar_string_title_lab_setting);
            A.checkNotNullExpressionValue(s, "getString(...)");
            return d.addLeftButton$default(d.addTitle$default(d0, s, null, false, null, 14, null).setBackground(Q0.btn_white), NavigationButtonType.BACK, NavigationButtonIcon.BACK, null, null, null, 28, null).build();
        }
    }

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J$\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u00052\b\u0010\u0006\u001A\u0004\u0018\u00010\u00072\b\u0010\b\u001A\u0004\u0018\u00010\tH\u0016¨\u0006\n"}, d2 = {"net/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate.MANAGEMENT", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate;", "create", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar;", "context", "Landroid/content/Context;", "menuListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$MenuClickListener;", "titleListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$TitleClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class MANAGEMENT extends NavigationBarTemplate {
        public MANAGEMENT(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationBarTemplate
        public i create(Context context0, e e0, g g0) {
            d d0 = z.u(context0, "context", context0, e0, g0);
            String s = context0.getResources().getString(Z0.NavigationBar_string_title_management);
            A.checkNotNullExpressionValue(s, "getString(...)");
            return d.addRightButton$default(d.addLeftButton$default(d.addTitle$default(d0, s, null, false, null, 14, null), NavigationButtonType.BACK, NavigationButtonIcon.CLOSE, null, null, null, 28, null), NavigationButtonType.REFRESH, NavigationButtonIcon.REFRESH, null, null, null, 28, null).setBackground(Q0.btn_white).build();
        }
    }

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J$\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u00052\b\u0010\u0006\u001A\u0004\u0018\u00010\u00072\b\u0010\b\u001A\u0004\u0018\u00010\tH\u0016¨\u0006\n"}, d2 = {"net/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate.MANAGE_ARTICLE", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate;", "create", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar;", "context", "Landroid/content/Context;", "menuListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$MenuClickListener;", "titleListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$TitleClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class MANAGE_ARTICLE extends NavigationBarTemplate {
        public MANAGE_ARTICLE(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationBarTemplate
        public i create(Context context0, e e0, g g0) {
            d d0 = d.addLeftButton$default(z.u(context0, "context", context0, e0, g0).setBackground(Q0.btn_white), NavigationButtonType.BACK, NavigationButtonIcon.BACK, null, null, null, 28, null);
            String s = context0.getResources().getString(Z0.NavigationBar_string_title_manage_article);
            A.checkNotNullExpressionValue(s, "getString(...)");
            return d.addTitle$default(d0, s, null, false, null, 14, null).build();
        }
    }

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J$\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u00052\b\u0010\u0006\u001A\u0004\u0018\u00010\u00072\b\u0010\b\u001A\u0004\u0018\u00010\tH\u0016¨\u0006\n"}, d2 = {"net/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate.MANAGE_DATA", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate;", "create", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar;", "context", "Landroid/content/Context;", "menuListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$MenuClickListener;", "titleListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$TitleClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class MANAGE_DATA extends NavigationBarTemplate {
        public MANAGE_DATA(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationBarTemplate
        public i create(Context context0, e e0, g g0) {
            d d0 = z.u(context0, "context", context0, e0, g0);
            String s = context0.getResources().getString(Z0.NavigationBar_string_title_manage_data);
            A.checkNotNullExpressionValue(s, "getString(...)");
            return d.addLeftButton$default(d.addTitle$default(d0, s, null, false, null, 14, null).setBackground(Q0.btn_white), NavigationButtonType.BACK, NavigationButtonIcon.BACK, null, null, null, 28, null).build();
        }
    }

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J$\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u00052\b\u0010\u0006\u001A\u0004\u0018\u00010\u00072\b\u0010\b\u001A\u0004\u0018\u00010\tH\u0016¨\u0006\n"}, d2 = {"net/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate.MY_BOOKMARK_TAG_EDIT", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate;", "create", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar;", "context", "Landroid/content/Context;", "menuListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$MenuClickListener;", "titleListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$TitleClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class MY_BOOKMARK_TAG_EDIT extends NavigationBarTemplate {
        public MY_BOOKMARK_TAG_EDIT(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationBarTemplate
        public i create(Context context0, e e0, g g0) {
            d d0 = z.u(context0, "context", context0, e0, g0);
            String s = context0.getResources().getString(Z0.NavigationBar_string_title_bookmark_tag_edit);
            A.checkNotNullExpressionValue(s, "getString(...)");
            return d.addRightButton$default(d.addLeftButton$default(d.addTitle$default(d0, s, null, false, null, 14, null).setBackground(Q0.btn_white), NavigationButtonType.BACK, NavigationButtonIcon.CANCEL, null, null, null, 28, null), NavigationButtonType.OK, NavigationButtonIcon.FINISH_IMG, null, null, null, 28, null).build();
        }
    }

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J$\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u00052\b\u0010\u0006\u001A\u0004\u0018\u00010\u00072\b\u0010\b\u001A\u0004\u0018\u00010\tH\u0016¨\u0006\n"}, d2 = {"net/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate.MY_CAFE_DEFAULT_TAB_SETTING", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate;", "create", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar;", "context", "Landroid/content/Context;", "menuListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$MenuClickListener;", "titleListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$TitleClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class MY_CAFE_DEFAULT_TAB_SETTING extends NavigationBarTemplate {
        public MY_CAFE_DEFAULT_TAB_SETTING(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationBarTemplate
        public i create(Context context0, e e0, g g0) {
            d d0 = z.u(context0, "context", context0, e0, g0);
            String s = context0.getResources().getString(Z0.SettingFragment_my_cafe_default_tab_setting);
            A.checkNotNullExpressionValue(s, "getString(...)");
            return d.addLeftButton$default(d.addTitle$default(d0, s, null, false, null, 14, null).setBackground(Q0.btn_white), NavigationButtonType.BACK, NavigationButtonIcon.BACK, null, null, null, 28, null).build();
        }
    }

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J$\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u00052\b\u0010\u0006\u001A\u0004\u0018\u00010\u00072\b\u0010\b\u001A\u0004\u0018\u00010\tH\u0016¨\u0006\n"}, d2 = {"net/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate.NONE", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate;", "create", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar;", "context", "Landroid/content/Context;", "menuListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$MenuClickListener;", "titleListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$TitleClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class NONE extends NavigationBarTemplate {
        public NONE(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationBarTemplate
        public i create(Context context0, e e0, g g0) {
            A.checkNotNullParameter(context0, "context");
            return new d(context0, e0, g0).build();
        }
    }

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J$\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u00052\b\u0010\u0006\u001A\u0004\u0018\u00010\u00072\b\u0010\b\u001A\u0004\u0018\u00010\tH\u0016¨\u0006\n"}, d2 = {"net/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate.NOTIFICATION_SETTING", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate;", "create", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar;", "context", "Landroid/content/Context;", "menuListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$MenuClickListener;", "titleListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$TitleClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class NOTIFICATION_SETTING extends NavigationBarTemplate {
        public NOTIFICATION_SETTING(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationBarTemplate
        public i create(Context context0, e e0, g g0) {
            d d0 = z.u(context0, "context", context0, e0, g0);
            String s = context0.getResources().getString(Z0.NavigationBar_string_title_notification_setting);
            A.checkNotNullExpressionValue(s, "getString(...)");
            return d.addLeftButton$default(d.addTitle$default(d0, s, null, false, null, 14, null).setBackground(Q0.btn_white), NavigationButtonType.BACK, NavigationButtonIcon.BACK, null, null, null, 28, null).build();
        }
    }

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J$\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u00052\b\u0010\u0006\u001A\u0004\u0018\u00010\u00072\b\u0010\b\u001A\u0004\u0018\u00010\tH\u0016¨\u0006\n"}, d2 = {"net/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate.NO_TITLE_WITH_LEFT_BACK", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate;", "create", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar;", "context", "Landroid/content/Context;", "menuListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$MenuClickListener;", "titleListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$TitleClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class NO_TITLE_WITH_LEFT_BACK extends NavigationBarTemplate {
        public NO_TITLE_WITH_LEFT_BACK(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationBarTemplate
        public i create(Context context0, e e0, g g0) {
            return d.addTitle$default(d.addLeftButton$default(z.u(context0, "context", context0, e0, g0).setBackground(Q0.btn_white), NavigationButtonType.BACK, NavigationButtonIcon.BACK, null, null, null, 28, null).setBorder(false), "", null, false, null, 14, null).build();
        }
    }

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J$\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u00052\b\u0010\u0006\u001A\u0004\u0018\u00010\u00072\b\u0010\b\u001A\u0004\u0018\u00010\tH\u0016¨\u0006\n"}, d2 = {"net/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate.OCAFE_CREATE_OTABLE_EDIT", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate;", "create", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar;", "context", "Landroid/content/Context;", "menuListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$MenuClickListener;", "titleListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$TitleClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class OCAFE_CREATE_OTABLE_EDIT extends NavigationBarTemplate {
        public OCAFE_CREATE_OTABLE_EDIT(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationBarTemplate
        public i create(Context context0, e e0, g g0) {
            return d.addRightButton$default(d.addLeftButton$default(d.addTitleIgnoreTheme$default(z.u(context0, "context", context0, e0, g0), "", false, 2, null).setBackground(0x106000D).setBorder(false), NavigationButtonType.BACK, NavigationButtonIcon.BACK, null, null, null, 28, null), NavigationButtonType.OK, NavigationButtonIcon.CONFIRM_OCAFE, null, null, null, 28, null).build();
        }
    }

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J$\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u00052\b\u0010\u0006\u001A\u0004\u0018\u00010\u00072\b\u0010\b\u001A\u0004\u0018\u00010\tH\u0016¨\u0006\n"}, d2 = {"net/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate.OCAFE_CREATE_OTABLE_STEP_1", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate;", "create", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar;", "context", "Landroid/content/Context;", "menuListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$MenuClickListener;", "titleListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$TitleClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class OCAFE_CREATE_OTABLE_STEP_1 extends NavigationBarTemplate {
        public OCAFE_CREATE_OTABLE_STEP_1(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationBarTemplate
        public i create(Context context0, e e0, g g0) {
            return d.addLeftButton$default(z.u(context0, "context", context0, e0, g0).setBackground(0x106000D), NavigationButtonType.BACK, NavigationButtonIcon.CANCEL, null, null, null, 28, null).setBorder(false).build();
        }
    }

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J$\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u00052\b\u0010\u0006\u001A\u0004\u0018\u00010\u00072\b\u0010\b\u001A\u0004\u0018\u00010\tH\u0016¨\u0006\n"}, d2 = {"net/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate.OCAFE_CREATE_OTABLE_STEP_2", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate;", "create", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar;", "context", "Landroid/content/Context;", "menuListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$MenuClickListener;", "titleListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$TitleClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class OCAFE_CREATE_OTABLE_STEP_2 extends NavigationBarTemplate {
        public OCAFE_CREATE_OTABLE_STEP_2(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationBarTemplate
        public i create(Context context0, e e0, g g0) {
            return d.addRightButton$default(d.addLeftButton$default(z.u(context0, "context", context0, e0, g0).setBackground(0x106000D).setBorder(false), NavigationButtonType.BACK, NavigationButtonIcon.CLOSE, null, null, null, 28, null), NavigationButtonType.OK, NavigationButtonIcon.CONFIRM_OCAFE, null, null, null, 28, null).build();
        }
    }

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J$\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u00052\b\u0010\u0006\u001A\u0004\u0018\u00010\u00072\b\u0010\b\u001A\u0004\u0018\u00010\tH\u0016¨\u0006\n"}, d2 = {"net/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate.OCAFE_LATEST_POST", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate;", "create", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar;", "context", "Landroid/content/Context;", "menuListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$MenuClickListener;", "titleListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$TitleClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class OCAFE_LATEST_POST extends NavigationBarTemplate {
        public OCAFE_LATEST_POST(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationBarTemplate
        public i create(Context context0, e e0, g g0) {
            d d0 = z.u(context0, "context", context0, e0, g0);
            String s = context0.getString(Z0.NavigationBar_string_title_recent_article);
            A.checkNotNullExpressionValue(s, "getString(...)");
            return d.addRightButton$default(d.addLeftButton$default(d.addTitle$default(d0, s, null, false, null, 14, null).setBackground(Q0.bg_feed).setBorder(false).addStatusBarPadding(true), NavigationButtonType.BACK, NavigationButtonIcon.BACK, null, null, null, 28, null), NavigationButtonType.WRITE, NavigationButtonIcon.WRITE, null, null, null, 28, null).build();
        }
    }

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J$\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u00052\b\u0010\u0006\u001A\u0004\u0018\u00010\u00072\b\u0010\b\u001A\u0004\u0018\u00010\tH\u0016¨\u0006\n"}, d2 = {"net/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate.OCAFE_PROFILE_CREATE", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate;", "create", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar;", "context", "Landroid/content/Context;", "menuListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$MenuClickListener;", "titleListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$TitleClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class OCAFE_PROFILE_CREATE extends NavigationBarTemplate {
        public OCAFE_PROFILE_CREATE(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationBarTemplate
        public i create(Context context0, e e0, g g0) {
            return d.addRightButton$default(d.addLeftButton$default(d.addTitle$default(z.u(context0, "context", context0, e0, g0), "", null, false, null, 14, null).setBackground(Q0.btn_white).setBorder(false), NavigationButtonType.BACK, NavigationButtonIcon.CLOSE, null, null, null, 28, null), NavigationButtonType.OK, NavigationButtonIcon.CONFIRM_OCAFE, null, null, null, 28, null).build();
        }
    }

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J$\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u00052\b\u0010\u0006\u001A\u0004\u0018\u00010\u00072\b\u0010\b\u001A\u0004\u0018\u00010\tH\u0016¨\u0006\n"}, d2 = {"net/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate.OCAFE_PROFILE_INFO_MY", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate;", "create", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar;", "context", "Landroid/content/Context;", "menuListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$MenuClickListener;", "titleListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$TitleClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class OCAFE_PROFILE_INFO_MY extends NavigationBarTemplate {
        public OCAFE_PROFILE_INFO_MY(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationBarTemplate
        public i create(Context context0, e e0, g g0) {
            d d0 = d.addRightButton$default(d.addLeftButton$default(d.addTitle$default(z.u(context0, "context", context0, e0, g0), "", null, false, null, 14, null).setBackground(Q0.transparent).setBorder(false), NavigationButtonType.BACK, NavigationButtonIcon.CLOSE, null, null, null, 28, null), NavigationButtonType.SHOW_ALL, NavigationButtonIcon.ALL, 8, null, null, 24, null);
            if(l.isDev()) {
                d.addLeftButton$default(d0, NavigationButtonType.MENU, NavigationButtonIcon.MENU, null, null, null, 28, null);
            }
            return d0.build();
        }
    }

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J$\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u00052\b\u0010\u0006\u001A\u0004\u0018\u00010\u00072\b\u0010\b\u001A\u0004\u0018\u00010\tH\u0016¨\u0006\n"}, d2 = {"net/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate.OCAFE_PROFILE_INFO_OTHERS", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate;", "create", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar;", "context", "Landroid/content/Context;", "menuListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$MenuClickListener;", "titleListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$TitleClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class OCAFE_PROFILE_INFO_OTHERS extends NavigationBarTemplate {
        public OCAFE_PROFILE_INFO_OTHERS(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationBarTemplate
        public i create(Context context0, e e0, g g0) {
            d d0 = d.addRightButton$default(d.addLeftButton$default(d.addTitle$default(z.u(context0, "context", context0, e0, g0), "", null, false, null, 14, null).setBackground(Q0.btn_white).setBorder(false), NavigationButtonType.BACK, NavigationButtonIcon.CLOSE, null, null, null, 28, null), NavigationButtonType.REPORT, NavigationButtonIcon.REPORT, null, null, null, 28, null);
            if(l.isDev()) {
                d.addLeftButton$default(d0, NavigationButtonType.MENU, NavigationButtonIcon.MENU, null, null, null, 28, null);
            }
            return d0.build();
        }
    }

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J$\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u00052\b\u0010\u0006\u001A\u0004\u0018\u00010\u00072\b\u0010\b\u001A\u0004\u0018\u00010\tH\u0016¨\u0006\n"}, d2 = {"net/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate.OCAFE_PROFILE_LIST", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate;", "create", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar;", "context", "Landroid/content/Context;", "menuListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$MenuClickListener;", "titleListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$TitleClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class OCAFE_PROFILE_LIST extends NavigationBarTemplate {
        public OCAFE_PROFILE_LIST(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationBarTemplate
        public i create(Context context0, e e0, g g0) {
            d d0 = z.u(context0, "context", context0, e0, g0);
            String s = context0.getString(Z0.NavigationBar_string_title_ocafe_profile_list);
            A.checkNotNullExpressionValue(s, "getString(...)");
            return d.addLeftButton$default(d.addTitle$default(d0, s, null, false, null, 14, null).setBackground(Q0.btn_white).setBorder(false), NavigationButtonType.BACK, NavigationButtonIcon.BACK, null, null, null, 28, null).build();
        }
    }

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J$\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u00052\b\u0010\u0006\u001A\u0004\u0018\u00010\u00072\b\u0010\b\u001A\u0004\u0018\u00010\tH\u0016¨\u0006\n"}, d2 = {"net/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate.OCAFE_PROFILE_MY_CERTIFIED_INFO", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate;", "create", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar;", "context", "Landroid/content/Context;", "menuListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$MenuClickListener;", "titleListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$TitleClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class OCAFE_PROFILE_MY_CERTIFIED_INFO extends NavigationBarTemplate {
        public OCAFE_PROFILE_MY_CERTIFIED_INFO(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationBarTemplate
        public i create(Context context0, e e0, g g0) {
            d d0 = z.u(context0, "context", context0, e0, g0);
            String s = context0.getResources().getString(Z0.NavigationBar_string_title_ocafe_my_certifications);
            A.checkNotNullExpressionValue(s, "getString(...)");
            return d.addLeftButton$default(d.addTitle$default(d0, s, null, false, null, 14, null).setBackground(Q0.btn_white).setBorder(false), NavigationButtonType.BACK, NavigationButtonIcon.CLOSE, null, null, null, 28, null).build();
        }
    }

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J$\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u00052\b\u0010\u0006\u001A\u0004\u0018\u00010\u00072\b\u0010\b\u001A\u0004\u0018\u00010\tH\u0016¨\u0006\n"}, d2 = {"net/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate.OCAFE_PROFILE_SELECT", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate;", "create", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar;", "context", "Landroid/content/Context;", "menuListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$MenuClickListener;", "titleListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$TitleClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class OCAFE_PROFILE_SELECT extends NavigationBarTemplate {
        public OCAFE_PROFILE_SELECT(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationBarTemplate
        public i create(Context context0, e e0, g g0) {
            d d0 = z.u(context0, "context", context0, e0, g0);
            String s = context0.getString(Z0.NavigationBar_string_title_ocafe_profile_select);
            A.checkNotNullExpressionValue(s, "getString(...)");
            return d.addRightButton$default(d.addLeftButton$default(d.addTitle$default(d0, s, null, false, null, 14, null).setBackground(Q0.btn_white).setBorder(false), NavigationButtonType.BACK, NavigationButtonIcon.BACK, null, null, null, 28, null), NavigationButtonType.OK, NavigationButtonIcon.CONFIRM_OCAFE, null, null, null, 28, null).build();
        }
    }

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J$\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u00052\b\u0010\u0006\u001A\u0004\u0018\u00010\u00072\b\u0010\b\u001A\u0004\u0018\u00010\tH\u0016¨\u0006\n"}, d2 = {"net/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate.OCAFE_TABLE_EXPLORE", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate;", "create", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar;", "context", "Landroid/content/Context;", "menuListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$MenuClickListener;", "titleListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$TitleClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class OCAFE_TABLE_EXPLORE extends NavigationBarTemplate {
        public OCAFE_TABLE_EXPLORE(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationBarTemplate
        public i create(Context context0, e e0, g g0) {
            d d0 = z.u(context0, "context", context0, e0, g0);
            String s = context0.getString(Z0.NavigationBar_string_title_ocafe_table_explore);
            A.checkNotNullExpressionValue(s, "getString(...)");
            return d.addLeftButton$default(d.addRightButton$default(d.addTitle$default(d0, s, null, false, null, 14, null).setBackground(Q0.bg_feed).setBorder(false).addStatusBarPadding(true), NavigationButtonType.SEARCH, NavigationButtonIcon.OPEN_SEARCH, null, null, null, 28, null), NavigationButtonType.BACK, NavigationButtonIcon.BACK, null, null, null, 28, null).build();
        }
    }

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J$\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u00052\b\u0010\u0006\u001A\u0004\u0018\u00010\u00072\b\u0010\b\u001A\u0004\u0018\u00010\tH\u0016¨\u0006\n"}, d2 = {"net/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate.OPEN_CHAT_CREATE", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate;", "create", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar;", "context", "Landroid/content/Context;", "menuListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$MenuClickListener;", "titleListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$TitleClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class OPEN_CHAT_CREATE extends NavigationBarTemplate {
        public OPEN_CHAT_CREATE(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationBarTemplate
        public i create(Context context0, e e0, g g0) {
            d d0 = d.addLeftButton$default(z.u(context0, "context", context0, e0, g0).setBackground(Q0.btn_white), NavigationButtonType.BACK, NavigationButtonIcon.BACK, null, null, null, 28, null);
            String s = context0.getResources().getString(Z0.open_chat_create_title);
            A.checkNotNullExpressionValue(s, "getString(...)");
            return d.addTitle$default(d0, s, null, false, null, 14, null).build();
        }
    }

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J$\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u00052\b\u0010\u0006\u001A\u0004\u0018\u00010\u00072\b\u0010\b\u001A\u0004\u0018\u00010\tH\u0016¨\u0006\n"}, d2 = {"net/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate.OPEN_CHAT_LIST", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate;", "create", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar;", "context", "Landroid/content/Context;", "menuListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$MenuClickListener;", "titleListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$TitleClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class OPEN_CHAT_LIST extends NavigationBarTemplate {
        public OPEN_CHAT_LIST(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationBarTemplate
        public i create(Context context0, e e0, g g0) {
            d d0 = d.addLeftButton$default(z.u(context0, "context", context0, e0, g0).setBackground(Q0.btn_white), NavigationButtonType.BACK, NavigationButtonIcon.CLOSE, null, null, null, 28, null);
            String s = context0.getResources().getString(Z0.open_chat_list_title);
            A.checkNotNullExpressionValue(s, "getString(...)");
            return d.addTitle$default(d0, s, null, false, null, 14, null).build();
        }
    }

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J$\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u00052\b\u0010\u0006\u001A\u0004\u0018\u00010\u00072\b\u0010\b\u001A\u0004\u0018\u00010\tH\u0016¨\u0006\n"}, d2 = {"net/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate.OPEN_SEARCH_ARTICLE", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate;", "create", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar;", "context", "Landroid/content/Context;", "menuListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$MenuClickListener;", "titleListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$TitleClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class OPEN_SEARCH_ARTICLE extends NavigationBarTemplate {
        public OPEN_SEARCH_ARTICLE(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationBarTemplate
        public i create(Context context0, e e0, g g0) {
            return d.addTitle$default(d.addRightButton$default(d.addLeftButton$default(z.u(context0, "context", context0, e0, g0).setBackground(Q0.btn_white), NavigationButtonType.BACK, NavigationButtonIcon.BACK, null, null, null, 28, null), NavigationButtonType.BOOKMARK, NavigationButtonIcon.BOOKMARK, null, null, null, 28, null), "", null, false, null, 14, null).build();
        }
    }

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J$\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u00052\b\u0010\u0006\u001A\u0004\u0018\u00010\u00072\b\u0010\b\u001A\u0004\u0018\u00010\tH\u0016¨\u0006\n"}, d2 = {"net/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate.OTABLE_COMMENTS", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate;", "create", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar;", "context", "Landroid/content/Context;", "menuListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$MenuClickListener;", "titleListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$TitleClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class OTABLE_COMMENTS extends NavigationBarTemplate {
        public OTABLE_COMMENTS(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationBarTemplate
        public i create(Context context0, e e0, g g0) {
            d d0 = z.u(context0, "context", context0, e0, g0);
            String s = context0.getResources().getString(Z0.comments);
            A.checkNotNullExpressionValue(s, "getString(...)");
            return d.addLeftButton$default(d.addTitle$default(d0, s, null, false, null, 14, null).setBackground(Q0.btn_white), NavigationButtonType.BACK, NavigationButtonIcon.BACK, null, null, null, 28, null).build();
        }
    }

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J$\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u00052\b\u0010\u0006\u001A\u0004\u0018\u00010\u00072\b\u0010\b\u001A\u0004\u0018\u00010\tH\u0016¨\u0006\n"}, d2 = {"net/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate.OTABLE_DETAILS", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate;", "create", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar;", "context", "Landroid/content/Context;", "menuListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$MenuClickListener;", "titleListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$TitleClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class OTABLE_DETAILS extends NavigationBarTemplate {
        public OTABLE_DETAILS(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationBarTemplate
        public i create(Context context0, e e0, g g0) {
            return d.addRightButton$default(d.addLeftButton$default(d.addTitle$default(z.u(context0, "context", context0, e0, g0).setBackground(Q0.btn_white).setBorder(false), "", null, false, null, 14, null), NavigationButtonType.BACK, NavigationButtonIcon.BACK, null, null, null, 28, null), NavigationButtonType.FAVORITE, NavigationButtonIcon.FAVORITE, null, null, null, 28, null).build();
        }
    }

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J$\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u00052\b\u0010\u0006\u001A\u0004\u0018\u00010\u00072\b\u0010\b\u001A\u0004\u0018\u00010\tH\u0016¨\u0006\n"}, d2 = {"net/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate.OTABLE_HOME", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate;", "create", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar;", "context", "Landroid/content/Context;", "menuListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$MenuClickListener;", "titleListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$TitleClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class OTABLE_HOME extends NavigationBarTemplate {
        public OTABLE_HOME(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationBarTemplate
        public i create(Context context0, e e0, g g0) {
            d d0 = d.addRightButton$default(d.addRightButton$default(d.addRightButton$default(d.addLeftButton$default(d.addTitle$default(z.u(context0, "context", context0, e0, g0).setFixedBackground(Q0.btn_white).setBorder(false), "", Q0.type_1, false, NavigationBar.TitleArrangement.CENTER_BLANK, 4, null), NavigationButtonType.BACK, NavigationButtonIcon.BACK, null, null, null, 28, null), NavigationButtonType.PROFILE, NavigationButtonIcon.OCAFE_PROFILE, null, null, null, 28, null), NavigationButtonType.NOTICE, NavigationButtonIcon.NOTICE_SELECTOR, null, null, null, 28, null), NavigationButtonType.FAVORITE, NavigationButtonIcon.FAVORITE, null, null, null, 28, null);
            if(l.isDev()) {
                d.addLeftButton$default(d0, NavigationButtonType.MENU, NavigationButtonIcon.MENU, null, null, null, 28, null);
            }
            return d0.build();
        }
    }

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J$\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u00052\b\u0010\u0006\u001A\u0004\u0018\u00010\u00072\b\u0010\b\u001A\u0004\u0018\u00010\tH\u0016¨\u0006\n"}, d2 = {"net/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate.OTABLE_MODIFY", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate;", "create", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar;", "context", "Landroid/content/Context;", "menuListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$MenuClickListener;", "titleListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$TitleClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class OTABLE_MODIFY extends NavigationBarTemplate {
        public OTABLE_MODIFY(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationBarTemplate
        public i create(Context context0, e e0, g g0) {
            d d0 = z.u(context0, "context", context0, e0, g0);
            String s = context0.getString(Z0.NavigationBar_string_title_otable_modify);
            A.checkNotNullExpressionValue(s, "getString(...)");
            return d.addRightButton$default(d.addLeftButton$default(d.addTitle$default(d0, s, null, false, null, 14, null).setBackground(Q0.btn_white).setBorder(false), NavigationButtonType.BACK, NavigationButtonIcon.BACK, null, null, null, 28, null), NavigationButtonType.OK, NavigationButtonIcon.CONFIRM_OCAFE, null, null, null, 28, null).build();
        }
    }

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J$\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u00052\b\u0010\u0006\u001A\u0004\u0018\u00010\u00072\b\u0010\b\u001A\u0004\u0018\u00010\tH\u0016¨\u0006\n"}, d2 = {"net/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate.OTABLE_POST", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate;", "create", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar;", "context", "Landroid/content/Context;", "menuListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$MenuClickListener;", "titleListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$TitleClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class OTABLE_POST extends NavigationBarTemplate {
        public OTABLE_POST(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationBarTemplate
        public i create(Context context0, e e0, g g0) {
            return d.addTitleWithLeftDrawable$default(d.addLeftButton$default(z.u(context0, "context", context0, e0, g0).setBackground(Q0.btn_white), NavigationButtonType.BACK, NavigationButtonIcon.BACK, null, null, null, 28, null), "", null, S0.ic_24_table, false, 10, null).build();
        }
    }

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J$\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u00052\b\u0010\u0006\u001A\u0004\u0018\u00010\u00072\b\u0010\b\u001A\u0004\u0018\u00010\tH\u0016¨\u0006\n"}, d2 = {"net/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate.OTABLE_RESTRICTED_HOME", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate;", "create", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar;", "context", "Landroid/content/Context;", "menuListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$MenuClickListener;", "titleListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$TitleClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class OTABLE_RESTRICTED_HOME extends NavigationBarTemplate {
        public OTABLE_RESTRICTED_HOME(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationBarTemplate
        public i create(Context context0, e e0, g g0) {
            return d.addRightButton$default(d.addLeftButton$default(z.u(context0, "context", context0, e0, g0).setBackground(Q0.btn_white).setBorder(false), NavigationButtonType.BACK, NavigationButtonIcon.BACK, null, null, null, 28, null), NavigationButtonType.PROFILE, NavigationButtonIcon.OCAFE_PROFILE, null, null, null, 28, null).build();
        }
    }

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J$\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u00052\b\u0010\u0006\u001A\u0004\u0018\u00010\u00072\b\u0010\b\u001A\u0004\u0018\u00010\tH\u0016¨\u0006\n"}, d2 = {"net/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate.OTABLE_SHOT_ADD", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate;", "create", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar;", "context", "Landroid/content/Context;", "menuListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$MenuClickListener;", "titleListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$TitleClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class OTABLE_SHOT_ADD extends NavigationBarTemplate {
        public OTABLE_SHOT_ADD(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationBarTemplate
        public i create(Context context0, e e0, g g0) {
            d d0 = z.u(context0, "context", context0, e0, g0);
            String s = context0.getString(Z0.NavigationBar_string_title_otable_shot_add);
            A.checkNotNullExpressionValue(s, "getString(...)");
            return d.addRightButton$default(d.addLeftButton$default(d.addTitle$default(d0, s, null, false, null, 14, null).setBorder(false).setBackground(Q0.btn_white), NavigationButtonType.BACK, NavigationButtonIcon.BACK, null, null, null, 28, null), NavigationButtonType.OK, NavigationButtonIcon.CONFIRM_OCAFE, null, null, null, 28, null).build();
        }
    }

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J$\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u00052\b\u0010\u0006\u001A\u0004\u0018\u00010\u00072\b\u0010\b\u001A\u0004\u0018\u00010\tH\u0016¨\u0006\n"}, d2 = {"net/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate.OTABLE_SHOT_SEARCH", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate;", "create", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar;", "context", "Landroid/content/Context;", "menuListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$MenuClickListener;", "titleListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$TitleClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class OTABLE_SHOT_SEARCH extends NavigationBarTemplate {
        public OTABLE_SHOT_SEARCH(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationBarTemplate
        public i create(Context context0, e e0, g g0) {
            d d0 = z.u(context0, "context", context0, e0, g0);
            String s = context0.getString(Z0.NavigationBar_string_title_otable_shot_search);
            A.checkNotNullExpressionValue(s, "getString(...)");
            return d.addLeftButton$default(d.addTitle$default(d0, s, null, false, null, 14, null).setBorder(false).setBackground(Q0.btn_white), NavigationButtonType.BACK, NavigationButtonIcon.BACK, null, null, null, 28, null).build();
        }
    }

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J$\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u00052\b\u0010\u0006\u001A\u0004\u0018\u00010\u00072\b\u0010\b\u001A\u0004\u0018\u00010\tH\u0016¨\u0006\n"}, d2 = {"net/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate.OTABLE_SUSPEND_PROFILE_LIST", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate;", "create", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar;", "context", "Landroid/content/Context;", "menuListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$MenuClickListener;", "titleListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$TitleClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class OTABLE_SUSPEND_PROFILE_LIST extends NavigationBarTemplate {
        public OTABLE_SUSPEND_PROFILE_LIST(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationBarTemplate
        public i create(Context context0, e e0, g g0) {
            d d0 = z.u(context0, "context", context0, e0, g0).setBackground(Q0.btn_white).setBorder(false);
            String s = context0.getString(Z0.NavigationBar_string_title_otable_suspend_profile_list);
            A.checkNotNullExpressionValue(s, "getString(...)");
            return d.addLeftButton$default(d.addTitle$default(d0, s, null, false, null, 14, null), NavigationButtonType.BACK, NavigationButtonIcon.CLOSE, null, null, null, 28, null).build();
        }
    }

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J$\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u00052\b\u0010\u0006\u001A\u0004\u0018\u00010\u00072\b\u0010\b\u001A\u0004\u0018\u00010\tH\u0016¨\u0006\n"}, d2 = {"net/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate.PENDING_JOIN", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate;", "create", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar;", "context", "Landroid/content/Context;", "menuListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$MenuClickListener;", "titleListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$TitleClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class PENDING_JOIN extends NavigationBarTemplate {
        public PENDING_JOIN(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationBarTemplate
        public i create(Context context0, e e0, g g0) {
            d d0 = z.u(context0, "context", context0, e0, g0);
            String s = context0.getResources().getString(Z0.NavigationBar_string_title_pending_join);
            A.checkNotNullExpressionValue(s, "getString(...)");
            return d.addLeftButton$default(d.addTitle$default(d0, s, null, false, null, 14, null).setBackground(Q0.btn_white), NavigationButtonType.BACK, NavigationButtonIcon.BACK, null, null, null, 28, null).build();
        }
    }

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J$\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u00052\b\u0010\u0006\u001A\u0004\u0018\u00010\u00072\b\u0010\b\u001A\u0004\u0018\u00010\tH\u0016¨\u0006\n"}, d2 = {"net/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate.POPULAR_ARTICLE_VIEW", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate;", "create", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar;", "context", "Landroid/content/Context;", "menuListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$MenuClickListener;", "titleListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$TitleClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class POPULAR_ARTICLE_VIEW extends NavigationBarTemplate {
        public POPULAR_ARTICLE_VIEW(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationBarTemplate
        public i create(Context context0, e e0, g g0) {
            return d.addRightButton$default(d.addLeftButton$default(d.addTitle$default(z.u(context0, "context", context0, e0, g0), "", null, false, null, 14, null).setBackground(Q0.btn_white), NavigationButtonType.CLOSE, NavigationButtonIcon.CLOSE, null, null, null, 28, null), NavigationButtonType.BOOKMARK, NavigationButtonIcon.BOOKMARK, null, null, null, 28, null).build();
        }
    }

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J$\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u00052\b\u0010\u0006\u001A\u0004\u0018\u00010\u00072\b\u0010\b\u001A\u0004\u0018\u00010\tH\u0016¨\u0006\n"}, d2 = {"net/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate.POPULAR_TABLE_LIST_VIEW", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate;", "create", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar;", "context", "Landroid/content/Context;", "menuListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$MenuClickListener;", "titleListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$TitleClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class POPULAR_TABLE_LIST_VIEW extends NavigationBarTemplate {
        public POPULAR_TABLE_LIST_VIEW(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationBarTemplate
        public i create(Context context0, e e0, g g0) {
            d d0 = z.u(context0, "context", context0, e0, g0);
            String s = context0.getResources().getString(Z0.popular_table_list_title);
            A.checkNotNullExpressionValue(s, "getString(...)");
            return d.addLeftButton$default(d.addTitle$default(d0, s, null, false, null, 14, null).setBackground(Q0.bg_feed).setBorder(false), NavigationButtonType.BACK, NavigationButtonIcon.BACK, null, null, null, 28, null).build();
        }
    }

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J$\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u00052\b\u0010\u0006\u001A\u0004\u0018\u00010\u00072\b\u0010\b\u001A\u0004\u0018\u00010\tH\u0016¨\u0006\n"}, d2 = {"net/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate.PRIVATE_SETTING", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate;", "create", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar;", "context", "Landroid/content/Context;", "menuListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$MenuClickListener;", "titleListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$TitleClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class PRIVATE_SETTING extends NavigationBarTemplate {
        public PRIVATE_SETTING(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationBarTemplate
        public i create(Context context0, e e0, g g0) {
            d d0 = z.u(context0, "context", context0, e0, g0);
            String s = context0.getResources().getString(Z0.NavigationBar_string_title_private_setting);
            A.checkNotNullExpressionValue(s, "getString(...)");
            return d.addLeftButton$default(d.addTitle$default(d0, s, null, false, null, 14, null).setBackground(Q0.btn_white), NavigationButtonType.BACK, NavigationButtonIcon.BACK, null, null, null, 28, null).build();
        }
    }

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J$\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u00052\b\u0010\u0006\u001A\u0004\u0018\u00010\u00072\b\u0010\b\u001A\u0004\u0018\u00010\tH\u0016¨\u0006\n"}, d2 = {"net/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate.PROFILE", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate;", "create", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar;", "context", "Landroid/content/Context;", "menuListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$MenuClickListener;", "titleListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$TitleClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class PROFILE extends NavigationBarTemplate {
        public PROFILE(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationBarTemplate
        public i create(Context context0, e e0, g g0) {
            return d.addRightButton$default(d.addLeftButton$default(d.addTitle$default(z.u(context0, "context", context0, e0, g0), "", null, false, null, 14, null).setBackground(Q0.btn_white).setBorder(true), NavigationButtonType.BACK, NavigationButtonIcon.BACK, null, null, null, 28, null), NavigationButtonType.REFRESH, NavigationButtonIcon.REFRESH, null, null, null, 28, null).build();
        }
    }

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J$\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u00052\b\u0010\u0006\u001A\u0004\u0018\u00010\u00072\b\u0010\b\u001A\u0004\u0018\u00010\tH\u0016¨\u0006\n"}, d2 = {"net/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate.PROFILE_SETTING", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate;", "create", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar;", "context", "Landroid/content/Context;", "menuListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$MenuClickListener;", "titleListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$TitleClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class PROFILE_SETTING extends NavigationBarTemplate {
        public PROFILE_SETTING(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationBarTemplate
        public i create(Context context0, e e0, g g0) {
            d d0 = z.u(context0, "context", context0, e0, g0);
            String s = context0.getResources().getString(Z0.NavigationBar_string_title_profile_setting);
            A.checkNotNullExpressionValue(s, "getString(...)");
            return d.addLeftButton$default(d.addTitle$default(d0, s, null, false, null, 14, null).setBackground(Q0.btn_white).setBorder(true), NavigationButtonType.BACK, NavigationButtonIcon.CLOSE, null, null, null, 28, null).build();
        }
    }

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J$\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u00052\b\u0010\u0006\u001A\u0004\u0018\u00010\u00072\b\u0010\b\u001A\u0004\u0018\u00010\tH\u0016¨\u0006\n"}, d2 = {"net/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate.PROFILE_SETTING_RENAME", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate;", "create", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar;", "context", "Landroid/content/Context;", "menuListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$MenuClickListener;", "titleListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$TitleClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class PROFILE_SETTING_RENAME extends NavigationBarTemplate {
        public PROFILE_SETTING_RENAME(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationBarTemplate
        public i create(Context context0, e e0, g g0) {
            d d0 = z.u(context0, "context", context0, e0, g0);
            String s = context0.getResources().getString(Z0.NavigationBar_string_title_profile_setting_rename);
            A.checkNotNullExpressionValue(s, "getString(...)");
            return d.addRightButton$default(d.addLeftButton$default(d.addTitle$default(d0, s, null, false, null, 14, null).setBackground(Q0.btn_white).setBorder(true), NavigationButtonType.BACK, NavigationButtonIcon.CLOSE, null, null, null, 28, null), NavigationButtonType.OK, NavigationButtonIcon.FINISH, null, null, null, 28, null).build();
        }
    }

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J$\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u00052\b\u0010\u0006\u001A\u0004\u0018\u00010\u00072\b\u0010\b\u001A\u0004\u0018\u00010\tH\u0016¨\u0006\n"}, d2 = {"net/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate.PROFILE_SETTING_RESET", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate;", "create", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar;", "context", "Landroid/content/Context;", "menuListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$MenuClickListener;", "titleListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$TitleClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class PROFILE_SETTING_RESET extends NavigationBarTemplate {
        public PROFILE_SETTING_RESET(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationBarTemplate
        public i create(Context context0, e e0, g g0) {
            d d0 = z.u(context0, "context", context0, e0, g0);
            String s = context0.getResources().getString(Z0.NavigationBar_string_title_profile_setting_reset);
            A.checkNotNullExpressionValue(s, "getString(...)");
            return d.addRightButton$default(d.addLeftButton$default(d.addTitle$default(d0, s, null, false, null, 14, null).setBackground(Q0.btn_white).setBorder(true), NavigationButtonType.BACK, NavigationButtonIcon.CLOSE, null, null, null, 28, null), NavigationButtonType.OK, NavigationButtonIcon.FINISH, null, null, null, 28, null).build();
        }
    }

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J$\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u00052\b\u0010\u0006\u001A\u0004\u0018\u00010\u00072\b\u0010\b\u001A\u0004\u0018\u00010\tH\u0016¨\u0006\n"}, d2 = {"net/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate.RANKING", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate;", "create", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar;", "context", "Landroid/content/Context;", "menuListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$MenuClickListener;", "titleListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$TitleClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class RANKING extends NavigationBarTemplate {
        public RANKING(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationBarTemplate
        public i create(Context context0, e e0, g g0) {
            d d0 = z.u(context0, "context", context0, e0, g0);
            String s = context0.getResources().getString(Z0.NavigationBar_string_title_ranking);
            A.checkNotNullExpressionValue(s, "getString(...)");
            return d.addLeftButton$default(d.addTitle$default(d0, s, null, false, null, 14, null).setBackground(Q0.btn_white), NavigationButtonType.BACK, NavigationButtonIcon.BACK, null, null, null, 28, null).build();
        }
    }

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J$\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u00052\b\u0010\u0006\u001A\u0004\u0018\u00010\u00072\b\u0010\b\u001A\u0004\u0018\u00010\tH\u0016¨\u0006\n"}, d2 = {"net/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate.READ_SETTING", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate;", "create", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar;", "context", "Landroid/content/Context;", "menuListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$MenuClickListener;", "titleListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$TitleClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class READ_SETTING extends NavigationBarTemplate {
        public READ_SETTING(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationBarTemplate
        public i create(Context context0, e e0, g g0) {
            d d0 = z.u(context0, "context", context0, e0, g0);
            String s = context0.getResources().getString(Z0.NavigationBar_string_title_read_setting);
            A.checkNotNullExpressionValue(s, "getString(...)");
            return d.addLeftButton$default(d.addTitle$default(d0, s, null, false, null, 14, null).setBackground(Q0.btn_white), NavigationButtonType.BACK, NavigationButtonIcon.BACK, null, null, null, 28, null).build();
        }
    }

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J$\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u00052\b\u0010\u0006\u001A\u0004\u0018\u00010\u00072\b\u0010\b\u001A\u0004\u0018\u00010\tH\u0016¨\u0006\n"}, d2 = {"net/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate.SCHEDULE_DETAIL", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate;", "create", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar;", "context", "Landroid/content/Context;", "menuListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$MenuClickListener;", "titleListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$TitleClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class SCHEDULE_DETAIL extends NavigationBarTemplate {
        public SCHEDULE_DETAIL(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationBarTemplate
        public i create(Context context0, e e0, g g0) {
            return d.addLeftButton$default(d.addTitleIgnoreTheme$default(z.u(context0, "context", context0, e0, g0).setBorder(true), "", false, 2, null).setFixedBackground(Q0.btn_white), NavigationButtonType.BACK, NavigationButtonIcon.BACK, null, null, null, 28, null).build();
        }
    }

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J$\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u00052\b\u0010\u0006\u001A\u0004\u0018\u00010\u00072\b\u0010\b\u001A\u0004\u0018\u00010\tH\u0016¨\u0006\n"}, d2 = {"net/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate.SCHEDULE_EDIT", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate;", "create", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar;", "context", "Landroid/content/Context;", "menuListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$MenuClickListener;", "titleListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$TitleClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class SCHEDULE_EDIT extends NavigationBarTemplate {
        public SCHEDULE_EDIT(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationBarTemplate
        public i create(Context context0, e e0, g g0) {
            return d.addRightButton$default(d.addLeftButton$default(d.addTitleIgnoreTheme$default(z.u(context0, "context", context0, e0, g0).setBorder(false), "", false, 2, null).setFixedBackground(Q0.btn_white), NavigationButtonType.BACK, NavigationButtonIcon.CLOSE, null, null, null, 28, null), NavigationButtonType.OK, NavigationButtonIcon.CONFIRM, null, null, null, 28, null).build();
        }
    }

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J$\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u00052\b\u0010\u0006\u001A\u0004\u0018\u00010\u00072\b\u0010\b\u001A\u0004\u0018\u00010\tH\u0016¨\u0006\n"}, d2 = {"net/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate.SCHEDULE_EDIT_SELECT_CATEGORY", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate;", "create", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar;", "context", "Landroid/content/Context;", "menuListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$MenuClickListener;", "titleListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$TitleClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class SCHEDULE_EDIT_SELECT_CATEGORY extends NavigationBarTemplate {
        public SCHEDULE_EDIT_SELECT_CATEGORY(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationBarTemplate
        public i create(Context context0, e e0, g g0) {
            d d0 = z.u(context0, "context", context0, e0, g0).setBorder(true);
            String s = context0.getResources().getString(Z0.ScheduleEditView_category_select);
            A.checkNotNullExpressionValue(s, "getString(...)");
            return d.addLeftButton$default(d.addTitleIgnoreTheme$default(d0, s, false, 2, null).setFixedBackground(Q0.btn_white), NavigationButtonType.BACK, NavigationButtonIcon.BACK, null, null, null, 28, null).build();
        }
    }

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J$\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u00052\b\u0010\u0006\u001A\u0004\u0018\u00010\u00072\b\u0010\b\u001A\u0004\u0018\u00010\tH\u0016¨\u0006\n"}, d2 = {"net/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate.SCHEDULE_EDIT_SELECT_LOCATION", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate;", "create", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar;", "context", "Landroid/content/Context;", "menuListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$MenuClickListener;", "titleListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$TitleClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class SCHEDULE_EDIT_SELECT_LOCATION extends NavigationBarTemplate {
        public SCHEDULE_EDIT_SELECT_LOCATION(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationBarTemplate
        public i create(Context context0, e e0, g g0) {
            d d0 = z.u(context0, "context", context0, e0, g0).setBorder(true);
            String s = context0.getString(Z0.ScheduleEditView_SelectTimeZoneTitle);
            A.checkNotNullExpressionValue(s, "getString(...)");
            return d.addLeftButton$default(d.addTitleIgnoreTheme$default(d0, s, false, 2, null).setFixedBackground(Q0.btn_white), NavigationButtonType.BACK, NavigationButtonIcon.BACK, null, null, null, 28, null).build();
        }
    }

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J$\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u00052\b\u0010\u0006\u001A\u0004\u0018\u00010\u00072\b\u0010\b\u001A\u0004\u0018\u00010\tH\u0016¨\u0006\n"}, d2 = {"net/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate.SERVICE_INFO", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate;", "create", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar;", "context", "Landroid/content/Context;", "menuListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$MenuClickListener;", "titleListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$TitleClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class SERVICE_INFO extends NavigationBarTemplate {
        public SERVICE_INFO(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationBarTemplate
        public i create(Context context0, e e0, g g0) {
            d d0 = z.u(context0, "context", context0, e0, g0);
            String s = context0.getResources().getString(Z0.SettingFragment_app_info);
            A.checkNotNullExpressionValue(s, "getString(...)");
            return d.addLeftButton$default(d.addTitle$default(d0, s, null, false, null, 14, null).setBackground(Q0.btn_white), NavigationButtonType.BACK, NavigationButtonIcon.BACK, null, null, null, 28, null).build();
        }
    }

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J$\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u00052\b\u0010\u0006\u001A\u0004\u0018\u00010\u00072\b\u0010\b\u001A\u0004\u0018\u00010\tH\u0016¨\u0006\n"}, d2 = {"net/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate.SETTING", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate;", "create", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar;", "context", "Landroid/content/Context;", "menuListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$MenuClickListener;", "titleListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$TitleClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class SETTING extends NavigationBarTemplate {
        public SETTING(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationBarTemplate
        public i create(Context context0, e e0, g g0) {
            d d0 = z.u(context0, "context", context0, e0, g0);
            String s = context0.getResources().getString(Z0.settings);
            A.checkNotNullExpressionValue(s, "getString(...)");
            return d.addLeftButton$default(d.addTitle$default(d0, s, null, false, null, 14, null).setBackground(Q0.btn_white), NavigationButtonType.BACK, NavigationButtonIcon.BACK, null, null, null, 28, null).build();
        }
    }

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J$\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u00052\b\u0010\u0006\u001A\u0004\u0018\u00010\u00072\b\u0010\b\u001A\u0004\u0018\u00010\tH\u0016¨\u0006\n"}, d2 = {"net/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate.START_PAGE_SETTING", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate;", "create", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar;", "context", "Landroid/content/Context;", "menuListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$MenuClickListener;", "titleListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$TitleClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class START_PAGE_SETTING extends NavigationBarTemplate {
        public START_PAGE_SETTING(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationBarTemplate
        public i create(Context context0, e e0, g g0) {
            d d0 = z.u(context0, "context", context0, e0, g0);
            String s = context0.getResources().getString(Z0.SettingFragment_start_page_setting);
            A.checkNotNullExpressionValue(s, "getString(...)");
            return d.addLeftButton$default(d.addTitle$default(d0, s, null, false, null, 14, null).setBackground(Q0.btn_white), NavigationButtonType.BACK, NavigationButtonIcon.BACK, null, null, null, 28, null).build();
        }
    }

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J$\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u00052\b\u0010\u0006\u001A\u0004\u0018\u00010\u00072\b\u0010\b\u001A\u0004\u0018\u00010\tH\u0016¨\u0006\n"}, d2 = {"net/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate.TEMP_ARTICLE_WRITE_LIST", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate;", "create", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar;", "context", "Landroid/content/Context;", "menuListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$MenuClickListener;", "titleListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$TitleClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class TEMP_ARTICLE_WRITE_LIST extends NavigationBarTemplate {
        public TEMP_ARTICLE_WRITE_LIST(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationBarTemplate
        public i create(Context context0, e e0, g g0) {
            d d0 = z.u(context0, "context", context0, e0, g0);
            String s = context0.getResources().getString(Z0.NavigationBar_string_title_temp_write_list);
            A.checkNotNullExpressionValue(s, "getString(...)");
            return d.addRightButton$default(d.addLeftButton$default(d.addTitle$default(d0, s, null, false, null, 14, null).setBackground(Q0.btn_white), NavigationButtonType.BACK, NavigationButtonIcon.BACK, null, null, null, 28, null), NavigationButtonType.EDIT, NavigationButtonIcon.EDIT, null, null, null, 28, null).build();
        }
    }

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J$\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u00052\b\u0010\u0006\u001A\u0004\u0018\u00010\u00072\b\u0010\b\u001A\u0004\u0018\u00010\tH\u0016¨\u0006\n"}, d2 = {"net/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate.WRITE_ARTICLE_SETTING", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate;", "create", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar;", "context", "Landroid/content/Context;", "menuListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$MenuClickListener;", "titleListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$TitleClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class WRITE_ARTICLE_SETTING extends NavigationBarTemplate {
        public WRITE_ARTICLE_SETTING(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationBarTemplate
        public i create(Context context0, e e0, g g0) {
            d d0 = z.u(context0, "context", context0, e0, g0);
            String s = context0.getResources().getString(Z0.settings);
            A.checkNotNullExpressionValue(s, "getString(...)");
            return d.addLeftButton$default(d.addTitle$default(d0, s, null, false, null, 14, null).setBackground(Q0.btn_white), NavigationButtonType.BACK, NavigationButtonIcon.BACK, null, null, null, 28, null).build();
        }
    }

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J$\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u00052\b\u0010\u0006\u001A\u0004\u0018\u00010\u00072\b\u0010\b\u001A\u0004\u0018\u00010\tH\u0016¨\u0006\n"}, d2 = {"net/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate.WRITE_SETTING", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate;", "create", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar;", "context", "Landroid/content/Context;", "menuListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$MenuClickListener;", "titleListener", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBar$TitleClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class WRITE_SETTING extends NavigationBarTemplate {
        public WRITE_SETTING(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationBarTemplate
        public i create(Context context0, e e0, g g0) {
            d d0 = z.u(context0, "context", context0, e0, g0);
            String s = context0.getResources().getString(Z0.NavigationBar_string_title_write_setting);
            A.checkNotNullExpressionValue(s, "getString(...)");
            return d.addLeftButton$default(d.addTitle$default(d0, s, null, false, null, 14, null).setBackground(Q0.btn_white), NavigationButtonType.BACK, NavigationButtonIcon.BACK, null, null, null, 28, null).build();
        }
    }

    private static final a $ENTRIES;
    private static final NavigationBarTemplate[] $VALUES;
    public static final enum NavigationBarTemplate ADD_FILE;
    public static final enum NavigationBarTemplate APPLY_DETAIL;
    public static final enum NavigationBarTemplate APPLY_LIST;
    public static final enum NavigationBarTemplate APPLY_WRITE;
    public static final enum NavigationBarTemplate ARTICLE;
    public static final enum NavigationBarTemplate ARTICLE_WRITE;
    public static final enum NavigationBarTemplate BEST_ARTICLE;
    public static final enum NavigationBarTemplate BOARD;
    public static final enum NavigationBarTemplate BOARD_SETTING;
    public static final enum NavigationBarTemplate CAFE_COMPANY_INFO;
    public static final enum NavigationBarTemplate CAFE_HOME;
    public static final enum NavigationBarTemplate CAFE_INACCESSIBLE;
    public static final enum NavigationBarTemplate CAFE_NIGHT_MODE_SETTING;
    public static final enum NavigationBarTemplate CAFE_SEARCH_CONTENTS;
    public static final enum NavigationBarTemplate CHAT_BLOCK_SETTING;
    public static final enum NavigationBarTemplate CHAT_PROFILE;
    public static final enum NavigationBarTemplate CHAT_ROOM;
    public static final enum NavigationBarTemplate COMMENT;
    public static final enum NavigationBarTemplate CREATE;
    public static final enum NavigationBarTemplate CROP_PHOTO;
    public static final k Companion;
    public static final enum NavigationBarTemplate EDIT_CAFE_HOME;
    public static final enum NavigationBarTemplate EDIT_HOME;
    public static final enum NavigationBarTemplate EDIT_MY_BOARD;
    public static final enum NavigationBarTemplate EDIT_MY_CAFE;
    public static final enum NavigationBarTemplate EDIT_PHOTO;
    public static final enum NavigationBarTemplate EDIT_WRITE_ATTACH;
    public static final enum NavigationBarTemplate FANDOM_RANK;
    public static final enum NavigationBarTemplate HOME_ADD_ICON_FOLDER;
    public static final enum NavigationBarTemplate HOME_EDIT_ICON_FOLDER;
    public static final enum NavigationBarTemplate HOTPLY_SETTING;
    public static final enum NavigationBarTemplate IMAGE_VIEWER;
    public static final enum NavigationBarTemplate INTEREST_ARTICLE_SETTING;
    public static final enum NavigationBarTemplate JOIN;
    public static final enum NavigationBarTemplate KEYWORD_SETTING;
    public static final enum NavigationBarTemplate LAB_HISTORY;
    public static final enum NavigationBarTemplate LAB_SETTING;
    public static final enum NavigationBarTemplate MANAGEMENT;
    public static final enum NavigationBarTemplate MANAGE_ARTICLE;
    public static final enum NavigationBarTemplate MANAGE_DATA;
    public static final enum NavigationBarTemplate MY_BOOKMARK_TAG_EDIT;
    public static final enum NavigationBarTemplate MY_CAFE_DEFAULT_TAB_SETTING;
    public static final enum NavigationBarTemplate NONE;
    public static final enum NavigationBarTemplate NOTIFICATION_SETTING;
    public static final enum NavigationBarTemplate NO_TITLE_WITH_LEFT_BACK;
    public static final enum NavigationBarTemplate OCAFE_CREATE_OTABLE_EDIT;
    public static final enum NavigationBarTemplate OCAFE_CREATE_OTABLE_STEP_1;
    public static final enum NavigationBarTemplate OCAFE_CREATE_OTABLE_STEP_2;
    public static final enum NavigationBarTemplate OCAFE_LATEST_POST;
    public static final enum NavigationBarTemplate OCAFE_PROFILE_CREATE;
    public static final enum NavigationBarTemplate OCAFE_PROFILE_INFO_MY;
    public static final enum NavigationBarTemplate OCAFE_PROFILE_INFO_OTHERS;
    public static final enum NavigationBarTemplate OCAFE_PROFILE_LIST;
    public static final enum NavigationBarTemplate OCAFE_PROFILE_MY_CERTIFIED_INFO;
    public static final enum NavigationBarTemplate OCAFE_PROFILE_SELECT;
    public static final enum NavigationBarTemplate OCAFE_TABLE_EXPLORE;
    public static final enum NavigationBarTemplate OPEN_CHAT_CREATE;
    public static final enum NavigationBarTemplate OPEN_CHAT_LIST;
    public static final enum NavigationBarTemplate OPEN_SEARCH_ARTICLE;
    public static final enum NavigationBarTemplate OTABLE_COMMENTS;
    public static final enum NavigationBarTemplate OTABLE_DETAILS;
    public static final enum NavigationBarTemplate OTABLE_HOME;
    public static final enum NavigationBarTemplate OTABLE_MODIFY;
    public static final enum NavigationBarTemplate OTABLE_POST;
    public static final enum NavigationBarTemplate OTABLE_RESTRICTED_HOME;
    public static final enum NavigationBarTemplate OTABLE_SHOT_ADD;
    public static final enum NavigationBarTemplate OTABLE_SHOT_SEARCH;
    public static final enum NavigationBarTemplate OTABLE_SUSPEND_PROFILE_LIST;
    public static final enum NavigationBarTemplate PENDING_JOIN;
    public static final enum NavigationBarTemplate POPULAR_ARTICLE_VIEW;
    public static final enum NavigationBarTemplate POPULAR_TABLE_LIST_VIEW;
    public static final enum NavigationBarTemplate PRIVATE_SETTING;
    public static final enum NavigationBarTemplate PROFILE;
    public static final enum NavigationBarTemplate PROFILE_SETTING;
    public static final enum NavigationBarTemplate PROFILE_SETTING_RENAME;
    public static final enum NavigationBarTemplate PROFILE_SETTING_RESET;
    public static final enum NavigationBarTemplate RANKING;
    public static final enum NavigationBarTemplate READ_SETTING;
    public static final enum NavigationBarTemplate SCHEDULE_DETAIL;
    public static final enum NavigationBarTemplate SCHEDULE_EDIT;
    public static final enum NavigationBarTemplate SCHEDULE_EDIT_SELECT_CATEGORY;
    public static final enum NavigationBarTemplate SCHEDULE_EDIT_SELECT_LOCATION;
    public static final enum NavigationBarTemplate SERVICE_INFO;
    public static final enum NavigationBarTemplate SETTING;
    public static final enum NavigationBarTemplate START_PAGE_SETTING;
    public static final enum NavigationBarTemplate TEMP_ARTICLE_WRITE_LIST;
    public static final enum NavigationBarTemplate WRITE_ARTICLE_SETTING;
    public static final enum NavigationBarTemplate WRITE_SETTING;

    private static final NavigationBarTemplate[] $values() [...] // Inlined contents

    static {
        NavigationBarTemplate.NONE = new NONE("NONE", 0);
        NavigationBarTemplate.EDIT_HOME = new EDIT_HOME("EDIT_HOME", 1);
        NavigationBarTemplate.HOME_ADD_ICON_FOLDER = new HOME_ADD_ICON_FOLDER("HOME_ADD_ICON_FOLDER", 2);
        NavigationBarTemplate.HOME_EDIT_ICON_FOLDER = new HOME_EDIT_ICON_FOLDER("HOME_EDIT_ICON_FOLDER", 3);
        NavigationBarTemplate.BEST_ARTICLE = new BEST_ARTICLE("BEST_ARTICLE", 4);
        NavigationBarTemplate.MY_BOOKMARK_TAG_EDIT = new MY_BOOKMARK_TAG_EDIT("MY_BOOKMARK_TAG_EDIT", 5);
        NavigationBarTemplate.CREATE = new CREATE("CREATE", 6);
        NavigationBarTemplate.NO_TITLE_WITH_LEFT_BACK = new NO_TITLE_WITH_LEFT_BACK("NO_TITLE_WITH_LEFT_BACK", 7);
        NavigationBarTemplate.OPEN_CHAT_LIST = new OPEN_CHAT_LIST("OPEN_CHAT_LIST", 8);
        NavigationBarTemplate.OPEN_CHAT_CREATE = new OPEN_CHAT_CREATE("OPEN_CHAT_CREATE", 9);
        NavigationBarTemplate.JOIN = new JOIN("JOIN", 10);
        NavigationBarTemplate.EDIT_MY_CAFE = new EDIT_MY_CAFE("EDIT_MY_CAFE", 11);
        NavigationBarTemplate.EDIT_MY_BOARD = new EDIT_MY_BOARD("EDIT_MY_BOARD", 12);
        NavigationBarTemplate.CAFE_INACCESSIBLE = new CAFE_INACCESSIBLE("CAFE_INACCESSIBLE", 13);
        NavigationBarTemplate.RANKING = new RANKING("RANKING", 14);
        NavigationBarTemplate.CAFE_HOME = new CAFE_HOME("CAFE_HOME", 15);
        NavigationBarTemplate.EDIT_CAFE_HOME = new EDIT_CAFE_HOME("EDIT_CAFE_HOME", 16);
        NavigationBarTemplate.POPULAR_ARTICLE_VIEW = new POPULAR_ARTICLE_VIEW("POPULAR_ARTICLE_VIEW", 17);
        NavigationBarTemplate.POPULAR_TABLE_LIST_VIEW = new POPULAR_TABLE_LIST_VIEW("POPULAR_TABLE_LIST_VIEW", 18);
        NavigationBarTemplate.CAFE_SEARCH_CONTENTS = new CAFE_SEARCH_CONTENTS("CAFE_SEARCH_CONTENTS", 19);
        NavigationBarTemplate.CAFE_COMPANY_INFO = new CAFE_COMPANY_INFO("CAFE_COMPANY_INFO", 20);
        NavigationBarTemplate.PENDING_JOIN = new PENDING_JOIN("PENDING_JOIN", 21);
        NavigationBarTemplate.BOARD = new BOARD("BOARD", 22);
        NavigationBarTemplate.IMAGE_VIEWER = new IMAGE_VIEWER("IMAGE_VIEWER", 23);
        NavigationBarTemplate.ARTICLE = new ARTICLE("ARTICLE", 24);
        NavigationBarTemplate.OPEN_SEARCH_ARTICLE = new OPEN_SEARCH_ARTICLE("OPEN_SEARCH_ARTICLE", 25);
        NavigationBarTemplate.MANAGE_ARTICLE = new MANAGE_ARTICLE("MANAGE_ARTICLE", 26);
        NavigationBarTemplate.ADD_FILE = new ADD_FILE("ADD_FILE", 27);
        NavigationBarTemplate.COMMENT = new COMMENT("COMMENT", 28);
        NavigationBarTemplate.MANAGEMENT = new MANAGEMENT("MANAGEMENT", 29);
        NavigationBarTemplate.OCAFE_TABLE_EXPLORE = new OCAFE_TABLE_EXPLORE("OCAFE_TABLE_EXPLORE", 30);
        NavigationBarTemplate.OTABLE_HOME = new OTABLE_HOME("OTABLE_HOME", 0x1F);
        NavigationBarTemplate.OTABLE_RESTRICTED_HOME = new OTABLE_RESTRICTED_HOME("OTABLE_RESTRICTED_HOME", 0x20);
        NavigationBarTemplate.OTABLE_POST = new OTABLE_POST("OTABLE_POST", 33);
        NavigationBarTemplate.OTABLE_DETAILS = new OTABLE_DETAILS("OTABLE_DETAILS", 34);
        NavigationBarTemplate.OTABLE_SUSPEND_PROFILE_LIST = new OTABLE_SUSPEND_PROFILE_LIST("OTABLE_SUSPEND_PROFILE_LIST", 35);
        NavigationBarTemplate.OTABLE_MODIFY = new OTABLE_MODIFY("OTABLE_MODIFY", 36);
        NavigationBarTemplate.SETTING = new SETTING("SETTING", 37);
        NavigationBarTemplate.NOTIFICATION_SETTING = new NOTIFICATION_SETTING("NOTIFICATION_SETTING", 38);
        NavigationBarTemplate.KEYWORD_SETTING = new KEYWORD_SETTING("KEYWORD_SETTING", 39);
        NavigationBarTemplate.INTEREST_ARTICLE_SETTING = new INTEREST_ARTICLE_SETTING("INTEREST_ARTICLE_SETTING", 40);
        NavigationBarTemplate.WRITE_SETTING = new WRITE_SETTING("WRITE_SETTING", 41);
        NavigationBarTemplate.READ_SETTING = new READ_SETTING("READ_SETTING", 42);
        NavigationBarTemplate.CHAT_BLOCK_SETTING = new CHAT_BLOCK_SETTING("CHAT_BLOCK_SETTING", 43);
        NavigationBarTemplate.PRIVATE_SETTING = new PRIVATE_SETTING("PRIVATE_SETTING", 44);
        NavigationBarTemplate.MANAGE_DATA = new MANAGE_DATA("MANAGE_DATA", 45);
        NavigationBarTemplate.HOTPLY_SETTING = new HOTPLY_SETTING("HOTPLY_SETTING", 46);
        NavigationBarTemplate.BOARD_SETTING = new BOARD_SETTING("BOARD_SETTING", 0x2F);
        NavigationBarTemplate.MY_CAFE_DEFAULT_TAB_SETTING = new MY_CAFE_DEFAULT_TAB_SETTING("MY_CAFE_DEFAULT_TAB_SETTING", 0x30);
        NavigationBarTemplate.START_PAGE_SETTING = new START_PAGE_SETTING("START_PAGE_SETTING", 49);
        NavigationBarTemplate.CAFE_NIGHT_MODE_SETTING = new CAFE_NIGHT_MODE_SETTING("CAFE_NIGHT_MODE_SETTING", 50);
        NavigationBarTemplate.LAB_SETTING = new LAB_SETTING("LAB_SETTING", 51);
        NavigationBarTemplate.LAB_HISTORY = new LAB_HISTORY("LAB_HISTORY", 52);
        NavigationBarTemplate.SERVICE_INFO = new SERVICE_INFO("SERVICE_INFO", 53);
        NavigationBarTemplate.ARTICLE_WRITE = new ARTICLE_WRITE("ARTICLE_WRITE", 54);
        NavigationBarTemplate.TEMP_ARTICLE_WRITE_LIST = new TEMP_ARTICLE_WRITE_LIST("TEMP_ARTICLE_WRITE_LIST", 55);
        NavigationBarTemplate.EDIT_WRITE_ATTACH = new EDIT_WRITE_ATTACH("EDIT_WRITE_ATTACH", 56);
        NavigationBarTemplate.WRITE_ARTICLE_SETTING = new WRITE_ARTICLE_SETTING("WRITE_ARTICLE_SETTING", 57);
        NavigationBarTemplate.EDIT_PHOTO = new EDIT_PHOTO("EDIT_PHOTO", 58);
        NavigationBarTemplate.CROP_PHOTO = new CROP_PHOTO("CROP_PHOTO", 59);
        NavigationBarTemplate.PROFILE = new PROFILE("PROFILE", 60);
        NavigationBarTemplate.PROFILE_SETTING = new PROFILE_SETTING("PROFILE_SETTING", 61);
        NavigationBarTemplate.PROFILE_SETTING_RENAME = new PROFILE_SETTING_RENAME("PROFILE_SETTING_RENAME", 62);
        NavigationBarTemplate.PROFILE_SETTING_RESET = new PROFILE_SETTING_RESET("PROFILE_SETTING_RESET", 0x3F);
        NavigationBarTemplate.CHAT_ROOM = new CHAT_ROOM("CHAT_ROOM", 0x40);
        NavigationBarTemplate.SCHEDULE_DETAIL = new SCHEDULE_DETAIL("SCHEDULE_DETAIL", 65);
        NavigationBarTemplate.SCHEDULE_EDIT = new SCHEDULE_EDIT("SCHEDULE_EDIT", 66);
        NavigationBarTemplate.SCHEDULE_EDIT_SELECT_LOCATION = new SCHEDULE_EDIT_SELECT_LOCATION("SCHEDULE_EDIT_SELECT_LOCATION", 67);
        NavigationBarTemplate.SCHEDULE_EDIT_SELECT_CATEGORY = new SCHEDULE_EDIT_SELECT_CATEGORY("SCHEDULE_EDIT_SELECT_CATEGORY", 68);
        NavigationBarTemplate.CHAT_PROFILE = new CHAT_PROFILE("CHAT_PROFILE", 69);
        NavigationBarTemplate.APPLY_LIST = new APPLY_LIST("APPLY_LIST", 70);
        NavigationBarTemplate.APPLY_WRITE = new APPLY_WRITE("APPLY_WRITE", 71);
        NavigationBarTemplate.APPLY_DETAIL = new APPLY_DETAIL("APPLY_DETAIL", 72);
        NavigationBarTemplate.FANDOM_RANK = new FANDOM_RANK("FANDOM_RANK", 73);
        NavigationBarTemplate.OCAFE_CREATE_OTABLE_STEP_1 = new OCAFE_CREATE_OTABLE_STEP_1("OCAFE_CREATE_OTABLE_STEP_1", 74);
        NavigationBarTemplate.OCAFE_CREATE_OTABLE_STEP_2 = new OCAFE_CREATE_OTABLE_STEP_2("OCAFE_CREATE_OTABLE_STEP_2", 75);
        NavigationBarTemplate.OCAFE_CREATE_OTABLE_EDIT = new OCAFE_CREATE_OTABLE_EDIT("OCAFE_CREATE_OTABLE_EDIT", 76);
        NavigationBarTemplate.OCAFE_PROFILE_SELECT = new OCAFE_PROFILE_SELECT("OCAFE_PROFILE_SELECT", 77);
        NavigationBarTemplate.OCAFE_PROFILE_CREATE = new OCAFE_PROFILE_CREATE("OCAFE_PROFILE_CREATE", 78);
        NavigationBarTemplate.OCAFE_PROFILE_INFO_MY = new OCAFE_PROFILE_INFO_MY("OCAFE_PROFILE_INFO_MY", 0x4F);
        NavigationBarTemplate.OCAFE_PROFILE_INFO_OTHERS = new OCAFE_PROFILE_INFO_OTHERS("OCAFE_PROFILE_INFO_OTHERS", 80);
        NavigationBarTemplate.OCAFE_PROFILE_LIST = new OCAFE_PROFILE_LIST("OCAFE_PROFILE_LIST", 81);
        NavigationBarTemplate.OCAFE_PROFILE_MY_CERTIFIED_INFO = new OCAFE_PROFILE_MY_CERTIFIED_INFO("OCAFE_PROFILE_MY_CERTIFIED_INFO", 82);
        NavigationBarTemplate.OTABLE_COMMENTS = new OTABLE_COMMENTS("OTABLE_COMMENTS", 83);
        NavigationBarTemplate.OTABLE_SHOT_ADD = new OTABLE_SHOT_ADD("OTABLE_SHOT_ADD", 84);
        NavigationBarTemplate.OTABLE_SHOT_SEARCH = new OTABLE_SHOT_SEARCH("OTABLE_SHOT_SEARCH", 85);
        NavigationBarTemplate.OCAFE_LATEST_POST = new OCAFE_LATEST_POST("OCAFE_LATEST_POST", 86);
        NavigationBarTemplate[] arr_navigationBarTemplate = {NavigationBarTemplate.NONE, NavigationBarTemplate.EDIT_HOME, NavigationBarTemplate.HOME_ADD_ICON_FOLDER, NavigationBarTemplate.HOME_EDIT_ICON_FOLDER, NavigationBarTemplate.BEST_ARTICLE, NavigationBarTemplate.MY_BOOKMARK_TAG_EDIT, NavigationBarTemplate.CREATE, NavigationBarTemplate.NO_TITLE_WITH_LEFT_BACK, NavigationBarTemplate.OPEN_CHAT_LIST, NavigationBarTemplate.OPEN_CHAT_CREATE, NavigationBarTemplate.JOIN, NavigationBarTemplate.EDIT_MY_CAFE, NavigationBarTemplate.EDIT_MY_BOARD, NavigationBarTemplate.CAFE_INACCESSIBLE, NavigationBarTemplate.RANKING, NavigationBarTemplate.CAFE_HOME, NavigationBarTemplate.EDIT_CAFE_HOME, NavigationBarTemplate.POPULAR_ARTICLE_VIEW, NavigationBarTemplate.POPULAR_TABLE_LIST_VIEW, NavigationBarTemplate.CAFE_SEARCH_CONTENTS, NavigationBarTemplate.CAFE_COMPANY_INFO, NavigationBarTemplate.PENDING_JOIN, NavigationBarTemplate.BOARD, NavigationBarTemplate.IMAGE_VIEWER, NavigationBarTemplate.ARTICLE, NavigationBarTemplate.OPEN_SEARCH_ARTICLE, NavigationBarTemplate.MANAGE_ARTICLE, NavigationBarTemplate.ADD_FILE, NavigationBarTemplate.COMMENT, NavigationBarTemplate.MANAGEMENT, NavigationBarTemplate.OCAFE_TABLE_EXPLORE, NavigationBarTemplate.OTABLE_HOME, NavigationBarTemplate.OTABLE_RESTRICTED_HOME, NavigationBarTemplate.OTABLE_POST, NavigationBarTemplate.OTABLE_DETAILS, NavigationBarTemplate.OTABLE_SUSPEND_PROFILE_LIST, NavigationBarTemplate.OTABLE_MODIFY, NavigationBarTemplate.SETTING, NavigationBarTemplate.NOTIFICATION_SETTING, NavigationBarTemplate.KEYWORD_SETTING, NavigationBarTemplate.INTEREST_ARTICLE_SETTING, NavigationBarTemplate.WRITE_SETTING, NavigationBarTemplate.READ_SETTING, NavigationBarTemplate.CHAT_BLOCK_SETTING, NavigationBarTemplate.PRIVATE_SETTING, NavigationBarTemplate.MANAGE_DATA, NavigationBarTemplate.HOTPLY_SETTING, NavigationBarTemplate.BOARD_SETTING, NavigationBarTemplate.MY_CAFE_DEFAULT_TAB_SETTING, NavigationBarTemplate.START_PAGE_SETTING, NavigationBarTemplate.CAFE_NIGHT_MODE_SETTING, NavigationBarTemplate.LAB_SETTING, NavigationBarTemplate.LAB_HISTORY, NavigationBarTemplate.SERVICE_INFO, NavigationBarTemplate.ARTICLE_WRITE, NavigationBarTemplate.TEMP_ARTICLE_WRITE_LIST, NavigationBarTemplate.EDIT_WRITE_ATTACH, NavigationBarTemplate.WRITE_ARTICLE_SETTING, NavigationBarTemplate.EDIT_PHOTO, NavigationBarTemplate.CROP_PHOTO, NavigationBarTemplate.PROFILE, NavigationBarTemplate.PROFILE_SETTING, NavigationBarTemplate.PROFILE_SETTING_RENAME, NavigationBarTemplate.PROFILE_SETTING_RESET, NavigationBarTemplate.CHAT_ROOM, NavigationBarTemplate.SCHEDULE_DETAIL, NavigationBarTemplate.SCHEDULE_EDIT, NavigationBarTemplate.SCHEDULE_EDIT_SELECT_LOCATION, NavigationBarTemplate.SCHEDULE_EDIT_SELECT_CATEGORY, NavigationBarTemplate.CHAT_PROFILE, NavigationBarTemplate.APPLY_LIST, NavigationBarTemplate.APPLY_WRITE, NavigationBarTemplate.APPLY_DETAIL, NavigationBarTemplate.FANDOM_RANK, NavigationBarTemplate.OCAFE_CREATE_OTABLE_STEP_1, NavigationBarTemplate.OCAFE_CREATE_OTABLE_STEP_2, NavigationBarTemplate.OCAFE_CREATE_OTABLE_EDIT, NavigationBarTemplate.OCAFE_PROFILE_SELECT, NavigationBarTemplate.OCAFE_PROFILE_CREATE, NavigationBarTemplate.OCAFE_PROFILE_INFO_MY, NavigationBarTemplate.OCAFE_PROFILE_INFO_OTHERS, NavigationBarTemplate.OCAFE_PROFILE_LIST, NavigationBarTemplate.OCAFE_PROFILE_MY_CERTIFIED_INFO, NavigationBarTemplate.OTABLE_COMMENTS, NavigationBarTemplate.OTABLE_SHOT_ADD, NavigationBarTemplate.OTABLE_SHOT_SEARCH, NavigationBarTemplate.OCAFE_LATEST_POST};
        NavigationBarTemplate.$VALUES = arr_navigationBarTemplate;
        A.checkNotNullParameter(arr_navigationBarTemplate, "entries");
        NavigationBarTemplate.$ENTRIES = new EnumEntriesList(arr_navigationBarTemplate);
        NavigationBarTemplate.Companion = new k(null);
    }

    private NavigationBarTemplate(String s, int v) {
        super(s, v);
    }

    public NavigationBarTemplate(String s, int v, s s1) {
        this(s, v);
    }

    public abstract i create(Context arg1, e arg2, g arg3);

    public static a getEntries() {
        return NavigationBarTemplate.$ENTRIES;
    }

    public static NavigationBarTemplate valueOf(String s) {
        return (NavigationBarTemplate)Enum.valueOf(NavigationBarTemplate.class, s);
    }

    public static NavigationBarTemplate[] values() {
        return (NavigationBarTemplate[])NavigationBarTemplate.$VALUES.clone();
    }
}

