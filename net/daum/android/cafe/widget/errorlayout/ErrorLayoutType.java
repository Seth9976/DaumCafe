package net.daum.android.cafe.widget.errorlayout;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.view.View.OnClickListener;
import android.view.View;
import com.google.common.base.z;
import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.Q0;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.Z0;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b]\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0081\u0002\u0018\u0000 h2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001hB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001C\u0010^\u001A\u0004\u0018\u00010_2\u0006\u0010`\u001A\u00020a2\b\u0010b\u001A\u0004\u0018\u00010cH&J\u0012\u0010d\u001A\u00020e2\b\u0010f\u001A\u0004\u0018\u00010gH&j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000Bj\u0002\b\fj\u0002\b\rj\u0002\b\u000Ej\u0002\b\u000Fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001Aj\u0002\b\u001Bj\u0002\b\u001Cj\u0002\b\u001Dj\u0002\b\u001Ej\u0002\b\u001Fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b\'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,j\u0002\b-j\u0002\b.j\u0002\b/j\u0002\b0j\u0002\b1j\u0002\b2j\u0002\b3j\u0002\b4j\u0002\b5j\u0002\b6j\u0002\b7j\u0002\b8j\u0002\b9j\u0002\b:j\u0002\b;j\u0002\b<j\u0002\b=j\u0002\b>j\u0002\b?j\u0002\b@j\u0002\bAj\u0002\bBj\u0002\bCj\u0002\bDj\u0002\bEj\u0002\bFj\u0002\bGj\u0002\bHj\u0002\bIj\u0002\bJj\u0002\bKj\u0002\bLj\u0002\bMj\u0002\bNj\u0002\bOj\u0002\bPj\u0002\bQj\u0002\bRj\u0002\bSj\u0002\bTj\u0002\bUj\u0002\bVj\u0002\bWj\u0002\bXj\u0002\bYj\u0002\bZj\u0002\b[j\u0002\b\\j\u0002\b]¨\u0006i"}, d2 = {"Lnet/daum/android/cafe/widget/errorlayout/ErrorLayoutType;", "", "<init>", "(Ljava/lang/String;I)V", "NONE", "EMPTY_MY_CAFE", "EMPTY_MY_CAFE_APPHOME", "EMPTY_MY_FAV_BOARD_APPHOME", "EMPTY_NOTICE_CAFE_ACTION", "EMPTY_NOTICE_OCAFE_ACTION", "EMPTY_NOTICE_NEW_ARTICLE", "EMPTY_NOTICE_CHAT", "EMPTY_CHAT_BLOCK_USER", "EMPTY_CHAT_BLOCK_CAFE", "EMPTY_ARTICLE", "EMPTY_BOARD", "EMPTY_FANMAGAZINE_BOARD", "EMPTY_COMMENT", "EMPTY_COMMENTED_ARTICLE", "EMPTY_All_ARTICLE", "EMPTY_FOLLOWING", "EMPTY_FOLLOWER", "EMPTY_BLOCK", "EMPTY_DRAFT_ARTICLE", "EMPTY_SHOT_SEARCH", "EMPTY_SHOT_RECENT_QUERY", "DRAFT_LIST_LOAD_ERROR", "EMPTY_MANAGE_ARTICLE", "NO_RESULT_FILTERED", "CAFE_NOT_EXIST", "MCAFE_NOT_AUTHORIZED", "MCAFE_CAFE_RESTRICT", "MCAFE_CAFE_RESTRICT_NOT_SELECTABLE", "CAFE_NON_PUBLIC", "CAFE_INSPECT", "CAFE_STOP", "CAFE_STOP_NOT_SELECTABLE", "CAFE_BAN", "FAVCAFE_NOT_EXIST", "FAVBOARD_NOT_EXIST", "SELECTABLE_BOARD_NOT_EXIST", "BOARD_NOT_VALID", "BOARD_BLOCKED", "ARTICLE_NOT_EXIST", "ARTICLE_NO_PERMISSION", "POPULAR_ARTICLE_NO_PERMISSION", "ARTICLE_BLOCKED", "COMMENT_NOT_EXIST", "MEMBER_NOT_JOIN_MEMBER", "MEMBER_NOT_EXIST", "NO_PERMISSION", "NO_PERMISSION_FOR_GUEST", "UNKNOWN", "INTERNAL", "BAD_NETWORK", "SEARCH_CONTENT_BAD_NETWORK", "INTERNAL_ERROR", "INTERNAL_ERROR_02", "ARTICLE_ADMIN_DEL_IM", "API_RESULT_EXCEPTION", "API_RESULT_CONTENT_TYPE_EXCEPTION", "API_RESULT_JSON_PARSE_EXCEPTION", "API_RESULT_EXCEPTION_NOT_LOGINED", "KEYWORD_NOT_EXIST", "HOTPLY_NOT_EXIST", "HOTPLY_NOT_JOINED_ANY_CAFE", "ALARM_KEYWORD_NOT_EXIST", "KEYWORD_LOAD_ERROR", "INTEREST_FEED_LIST_NOT_EXIST", "INTEREST_FEED_LIST_LOAD_ERROR", "BOOKMARK_LOAD_ERROR", "BOOKMARK_TAG_FILTER_LOAD_ERROR", "APPLY_DUPLICATED", "APPLY_BOARD_DELETED", "APPLY_ARTICLE_DELETED", "APPLY_BOARD_NEED_PERMISSION", "APPLY_WRITE_OVER_WRITE_PERIOD", "OPENCAHT_EMPTY_LIST", "OPENCAHT_LOAD_ERROR", "SUBSCRIBE_NOT_EXIST", "OCAFE_NO_LATEST_POST", "OCAFE_NO_POPULAR_ARTICLE", "OCAFE_PROFILE_NO_POST", "OCAFE_PROFILE_NO_COMMENT", "OCAFE_PROFILE_NO_BLOCKED_USER", "OCAFE_PROFILE_NO_CREATED_TABLE", "OCAFE_PROFILE_NO_JOINED_TABLE", "OTABLE_RESTRICTED_TABLE_BY_TEMP", "OTABLE_RESTRICTED_TABLE_BY_ADMIN", "OTABLE_RESTRICTED_POST_BY_TEMP", "OTABLE_RESTRICTED_POST_BY_ADMIN", "OTABLE_POST_NOT_FOUND", "OTABLE_SUSPEND_PROFILE_LIST_EMPTY", "OTABLE_WRITE_SELECT", "createContent", "Landroid/view/View;", "context", "Landroid/content/Context;", "listener", "Landroid/view/View$OnClickListener;", "setDesc", "", "desc", "Landroid/text/Spanned;", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public abstract class ErrorLayoutType extends Enum {
    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u001A\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u00052\b\u0010\u0006\u001A\u0004\u0018\u00010\u0007H\u0016J\u0012\u0010\b\u001A\u00020\t2\b\u0010\n\u001A\u0004\u0018\u00010\u000BH\u0016¨\u0006\f"}, d2 = {"net/daum/android/cafe/widget/errorlayout/ErrorLayoutType.ALARM_KEYWORD_NOT_EXIST", "Lnet/daum/android/cafe/widget/errorlayout/ErrorLayoutType;", "createContent", "Landroid/view/View;", "context", "Landroid/content/Context;", "listener", "Landroid/view/View$OnClickListener;", "setDesc", "", "desc", "Landroid/text/Spanned;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class ALARM_KEYWORD_NOT_EXIST extends ErrorLayoutType {
        public ALARM_KEYWORD_NOT_EXIST(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public View createContent(Context context0, View.OnClickListener view$OnClickListener0) {
            return z.v(context0, "context", context0).addIcon(S0.ico_56_alarm).addDescription(Z0.ALARM_KEYWORD_NOT_EXIST).build();
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public void setDesc(Spanned spanned0) {
        }
    }

    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001A\u00020\u00032\b\u0010\u0004\u001A\u0004\u0018\u00010\u0005H\u0016J\u001A\u0010\u0006\u001A\u00020\u00072\u0006\u0010\b\u001A\u00020\t2\b\u0010\n\u001A\u0004\u0018\u00010\u000BH\u0016¨\u0006\f"}, d2 = {"net/daum/android/cafe/widget/errorlayout/ErrorLayoutType.API_RESULT_CONTENT_TYPE_EXCEPTION", "Lnet/daum/android/cafe/widget/errorlayout/ErrorLayoutType;", "setDesc", "", "desc", "Landroid/text/Spanned;", "createContent", "Landroid/view/View;", "context", "Landroid/content/Context;", "listener", "Landroid/view/View$OnClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class API_RESULT_CONTENT_TYPE_EXCEPTION extends ErrorLayoutType {
        public API_RESULT_CONTENT_TYPE_EXCEPTION(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public View createContent(Context context0, View.OnClickListener view$OnClickListener0) {
            return z.v(context0, "context", context0).addIcon(S0.ico_56_exception).addDescription(Z0.ErrorLayout_description_bad_network).addRetryButton(view$OnClickListener0).build();
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public void setDesc(Spanned spanned0) {
        }
    }

    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0012\u0010\u0004\u001A\u00020\u00052\b\u0010\u0002\u001A\u0004\u0018\u00010\u0003H\u0016J\u001A\u0010\u0006\u001A\u00020\u00072\u0006\u0010\b\u001A\u00020\t2\b\u0010\n\u001A\u0004\u0018\u00010\u000BH\u0016R\u0010\u0010\u0002\u001A\u0004\u0018\u00010\u0003X\u0082\u000E¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"net/daum/android/cafe/widget/errorlayout/ErrorLayoutType.API_RESULT_EXCEPTION", "Lnet/daum/android/cafe/widget/errorlayout/ErrorLayoutType;", "desc", "Landroid/text/Spanned;", "setDesc", "", "createContent", "Landroid/view/View;", "context", "Landroid/content/Context;", "listener", "Landroid/view/View$OnClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class API_RESULT_EXCEPTION extends ErrorLayoutType {
        private Spanned desc;

        public API_RESULT_EXCEPTION(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public View createContent(Context context0, View.OnClickListener view$OnClickListener0) {
            c c0 = z.v(context0, "context", context0).addIcon(S0.ico_56_exception);
            Spanned spanned0 = this.desc;
            if(spanned0 == null) {
                spanned0 = "";
            }
            return c0.addDescriptionWithText(spanned0).addBackButton(view$OnClickListener0).build();
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public void setDesc(Spanned spanned0) {
            this.desc = spanned0;
        }
    }

    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001A\u00020\u00032\b\u0010\u0004\u001A\u0004\u0018\u00010\u0005H\u0016J\u001A\u0010\u0006\u001A\u00020\u00072\u0006\u0010\b\u001A\u00020\t2\b\u0010\n\u001A\u0004\u0018\u00010\u000BH\u0016¨\u0006\f"}, d2 = {"net/daum/android/cafe/widget/errorlayout/ErrorLayoutType.API_RESULT_EXCEPTION_NOT_LOGINED", "Lnet/daum/android/cafe/widget/errorlayout/ErrorLayoutType;", "setDesc", "", "desc", "Landroid/text/Spanned;", "createContent", "Landroid/view/View;", "context", "Landroid/content/Context;", "listener", "Landroid/view/View$OnClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class API_RESULT_EXCEPTION_NOT_LOGINED extends ErrorLayoutType {
        public API_RESULT_EXCEPTION_NOT_LOGINED(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public View createContent(Context context0, View.OnClickListener view$OnClickListener0) {
            return z.v(context0, "context", context0).addIcon(S0.ico_56_exception).addDescription(Z0.ErrorLayout_description_login).addLoginButton(view$OnClickListener0).build();
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public void setDesc(Spanned spanned0) {
        }
    }

    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001A\u00020\u00032\b\u0010\u0004\u001A\u0004\u0018\u00010\u0005H\u0016J\u001A\u0010\u0006\u001A\u00020\u00072\u0006\u0010\b\u001A\u00020\t2\b\u0010\n\u001A\u0004\u0018\u00010\u000BH\u0016¨\u0006\f"}, d2 = {"net/daum/android/cafe/widget/errorlayout/ErrorLayoutType.API_RESULT_JSON_PARSE_EXCEPTION", "Lnet/daum/android/cafe/widget/errorlayout/ErrorLayoutType;", "setDesc", "", "desc", "Landroid/text/Spanned;", "createContent", "Landroid/view/View;", "context", "Landroid/content/Context;", "listener", "Landroid/view/View$OnClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class API_RESULT_JSON_PARSE_EXCEPTION extends ErrorLayoutType {
        public API_RESULT_JSON_PARSE_EXCEPTION(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public View createContent(Context context0, View.OnClickListener view$OnClickListener0) {
            return z.v(context0, "context", context0).addIcon(S0.ico_56_exception).addDescription(Z0.ErrorLayout_description_bad_network).addRetryButton(view$OnClickListener0).build();
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public void setDesc(Spanned spanned0) {
        }
    }

    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001A\u00020\u00032\b\u0010\u0004\u001A\u0004\u0018\u00010\u0005H\u0016J\u001A\u0010\u0006\u001A\u00020\u00072\u0006\u0010\b\u001A\u00020\t2\b\u0010\n\u001A\u0004\u0018\u00010\u000BH\u0016¨\u0006\f"}, d2 = {"net/daum/android/cafe/widget/errorlayout/ErrorLayoutType.APPLY_ARTICLE_DELETED", "Lnet/daum/android/cafe/widget/errorlayout/ErrorLayoutType;", "setDesc", "", "desc", "Landroid/text/Spanned;", "createContent", "Landroid/view/View;", "context", "Landroid/content/Context;", "listener", "Landroid/view/View$OnClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class APPLY_ARTICLE_DELETED extends ErrorLayoutType {
        public APPLY_ARTICLE_DELETED(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public View createContent(Context context0, View.OnClickListener view$OnClickListener0) {
            return d.a(z.v(context0, "context", context0).addIcon(S0.ico_56_exception), Z0.ApplyBoard_error_article_deleted, view$OnClickListener0);
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public void setDesc(Spanned spanned0) {
        }
    }

    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001A\u00020\u00032\b\u0010\u0004\u001A\u0004\u0018\u00010\u0005H\u0016J\u001A\u0010\u0006\u001A\u00020\u00072\u0006\u0010\b\u001A\u00020\t2\b\u0010\n\u001A\u0004\u0018\u00010\u000BH\u0016¨\u0006\f"}, d2 = {"net/daum/android/cafe/widget/errorlayout/ErrorLayoutType.APPLY_BOARD_DELETED", "Lnet/daum/android/cafe/widget/errorlayout/ErrorLayoutType;", "setDesc", "", "desc", "Landroid/text/Spanned;", "createContent", "Landroid/view/View;", "context", "Landroid/content/Context;", "listener", "Landroid/view/View$OnClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class APPLY_BOARD_DELETED extends ErrorLayoutType {
        public APPLY_BOARD_DELETED(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public View createContent(Context context0, View.OnClickListener view$OnClickListener0) {
            return d.a(z.v(context0, "context", context0).addIcon(S0.ico_56_exception), Z0.ApplyBoard_error_board_deleted, view$OnClickListener0);
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public void setDesc(Spanned spanned0) {
        }
    }

    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001A\u00020\u00032\b\u0010\u0004\u001A\u0004\u0018\u00010\u0005H\u0016J\u001A\u0010\u0006\u001A\u00020\u00072\u0006\u0010\b\u001A\u00020\t2\b\u0010\n\u001A\u0004\u0018\u00010\u000BH\u0016¨\u0006\f"}, d2 = {"net/daum/android/cafe/widget/errorlayout/ErrorLayoutType.APPLY_BOARD_NEED_PERMISSION", "Lnet/daum/android/cafe/widget/errorlayout/ErrorLayoutType;", "setDesc", "", "desc", "Landroid/text/Spanned;", "createContent", "Landroid/view/View;", "context", "Landroid/content/Context;", "listener", "Landroid/view/View$OnClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class APPLY_BOARD_NEED_PERMISSION extends ErrorLayoutType {
        public APPLY_BOARD_NEED_PERMISSION(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public View createContent(Context context0, View.OnClickListener view$OnClickListener0) {
            return d.a(z.v(context0, "context", context0).addIcon(S0.ico_56_exception), Z0.ApplyBoard_error_have_not_permission, view$OnClickListener0);
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public void setDesc(Spanned spanned0) {
        }
    }

    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001A\u00020\u00032\b\u0010\u0004\u001A\u0004\u0018\u00010\u0005H\u0016J\u001A\u0010\u0006\u001A\u00020\u00072\u0006\u0010\b\u001A\u00020\t2\b\u0010\n\u001A\u0004\u0018\u00010\u000BH\u0016¨\u0006\f"}, d2 = {"net/daum/android/cafe/widget/errorlayout/ErrorLayoutType.APPLY_DUPLICATED", "Lnet/daum/android/cafe/widget/errorlayout/ErrorLayoutType;", "setDesc", "", "desc", "Landroid/text/Spanned;", "createContent", "Landroid/view/View;", "context", "Landroid/content/Context;", "listener", "Landroid/view/View$OnClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class APPLY_DUPLICATED extends ErrorLayoutType {
        public APPLY_DUPLICATED(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public View createContent(Context context0, View.OnClickListener view$OnClickListener0) {
            return d.a(z.v(context0, "context", context0).addIcon(S0.ico_56_exception), Z0.ApplyBoard_error_terminate_duplicated, view$OnClickListener0);
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public void setDesc(Spanned spanned0) {
        }
    }

    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001A\u00020\u00032\b\u0010\u0004\u001A\u0004\u0018\u00010\u0005H\u0016J\u001A\u0010\u0006\u001A\u00020\u00072\u0006\u0010\b\u001A\u00020\t2\b\u0010\n\u001A\u0004\u0018\u00010\u000BH\u0016¨\u0006\f"}, d2 = {"net/daum/android/cafe/widget/errorlayout/ErrorLayoutType.APPLY_WRITE_OVER_WRITE_PERIOD", "Lnet/daum/android/cafe/widget/errorlayout/ErrorLayoutType;", "setDesc", "", "desc", "Landroid/text/Spanned;", "createContent", "Landroid/view/View;", "context", "Landroid/content/Context;", "listener", "Landroid/view/View$OnClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class APPLY_WRITE_OVER_WRITE_PERIOD extends ErrorLayoutType {
        public APPLY_WRITE_OVER_WRITE_PERIOD(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public View createContent(Context context0, View.OnClickListener view$OnClickListener0) {
            return d.a(z.v(context0, "context", context0).addIcon(S0.ico_56_exception), Z0.ApplyBoard_error_end_of_limitation, view$OnClickListener0);
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public void setDesc(Spanned spanned0) {
        }
    }

    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001A\u00020\u00032\b\u0010\u0004\u001A\u0004\u0018\u00010\u0005H\u0016J\u001A\u0010\u0006\u001A\u00020\u00072\u0006\u0010\b\u001A\u00020\t2\b\u0010\n\u001A\u0004\u0018\u00010\u000BH\u0016¨\u0006\f"}, d2 = {"net/daum/android/cafe/widget/errorlayout/ErrorLayoutType.ARTICLE_ADMIN_DEL_IM", "Lnet/daum/android/cafe/widget/errorlayout/ErrorLayoutType;", "setDesc", "", "desc", "Landroid/text/Spanned;", "createContent", "Landroid/view/View;", "context", "Landroid/content/Context;", "listener", "Landroid/view/View$OnClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class ARTICLE_ADMIN_DEL_IM extends ErrorLayoutType {
        public ARTICLE_ADMIN_DEL_IM(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public View createContent(Context context0, View.OnClickListener view$OnClickListener0) {
            return z.v(context0, "context", context0).addIcon(S0.ico_56_exception).addDescription(Z0.MCAFE_ARTICLE_ADMIN_DEL_IM_TITLE).addRetryButton(view$OnClickListener0).build();
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public void setDesc(Spanned spanned0) {
        }
    }

    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001A\u00020\u00032\b\u0010\u0004\u001A\u0004\u0018\u00010\u0005H\u0016J\u001A\u0010\u0006\u001A\u00020\u00072\u0006\u0010\b\u001A\u00020\t2\b\u0010\n\u001A\u0004\u0018\u00010\u000BH\u0016¨\u0006\f"}, d2 = {"net/daum/android/cafe/widget/errorlayout/ErrorLayoutType.ARTICLE_BLOCKED", "Lnet/daum/android/cafe/widget/errorlayout/ErrorLayoutType;", "setDesc", "", "desc", "Landroid/text/Spanned;", "createContent", "Landroid/view/View;", "context", "Landroid/content/Context;", "listener", "Landroid/view/View$OnClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class ARTICLE_BLOCKED extends ErrorLayoutType {
        public ARTICLE_BLOCKED(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public View createContent(Context context0, View.OnClickListener view$OnClickListener0) {
            return d.a(z.v(context0, "context", context0).addIcon(S0.ico_56_exception), Z0.ErrorLayout_description_article_blocked, view$OnClickListener0);
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public void setDesc(Spanned spanned0) {
        }
    }

    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001A\u00020\u00032\b\u0010\u0004\u001A\u0004\u0018\u00010\u0005H\u0016J\u001A\u0010\u0006\u001A\u00020\u00072\u0006\u0010\b\u001A\u00020\t2\b\u0010\n\u001A\u0004\u0018\u00010\u000BH\u0016¨\u0006\f"}, d2 = {"net/daum/android/cafe/widget/errorlayout/ErrorLayoutType.ARTICLE_NOT_EXIST", "Lnet/daum/android/cafe/widget/errorlayout/ErrorLayoutType;", "setDesc", "", "desc", "Landroid/text/Spanned;", "createContent", "Landroid/view/View;", "context", "Landroid/content/Context;", "listener", "Landroid/view/View$OnClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class ARTICLE_NOT_EXIST extends ErrorLayoutType {
        public ARTICLE_NOT_EXIST(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public View createContent(Context context0, View.OnClickListener view$OnClickListener0) {
            return d.a(z.v(context0, "context", context0).addIcon(S0.ico_56_exception), Z0.ErrorLayout_description_article_not_exist, view$OnClickListener0);
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public void setDesc(Spanned spanned0) {
        }
    }

    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001A\u00020\u00032\b\u0010\u0004\u001A\u0004\u0018\u00010\u0005H\u0016J\u001A\u0010\u0006\u001A\u00020\u00072\u0006\u0010\b\u001A\u00020\t2\b\u0010\n\u001A\u0004\u0018\u00010\u000BH\u0016¨\u0006\f"}, d2 = {"net/daum/android/cafe/widget/errorlayout/ErrorLayoutType.ARTICLE_NO_PERMISSION", "Lnet/daum/android/cafe/widget/errorlayout/ErrorLayoutType;", "setDesc", "", "desc", "Landroid/text/Spanned;", "createContent", "Landroid/view/View;", "context", "Landroid/content/Context;", "listener", "Landroid/view/View$OnClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class ARTICLE_NO_PERMISSION extends ErrorLayoutType {
        public ARTICLE_NO_PERMISSION(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public View createContent(Context context0, View.OnClickListener view$OnClickListener0) {
            return d.a(z.v(context0, "context", context0).addIcon(S0.ico_56_exception), Z0.ErrorLayout_description_article_no_permission, view$OnClickListener0);
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public void setDesc(Spanned spanned0) {
        }
    }

    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001A\u00020\u00032\b\u0010\u0004\u001A\u0004\u0018\u00010\u0005H\u0016J\u001A\u0010\u0006\u001A\u00020\u00072\u0006\u0010\b\u001A\u00020\t2\b\u0010\n\u001A\u0004\u0018\u00010\u000BH\u0016¨\u0006\f"}, d2 = {"net/daum/android/cafe/widget/errorlayout/ErrorLayoutType.BAD_NETWORK", "Lnet/daum/android/cafe/widget/errorlayout/ErrorLayoutType;", "setDesc", "", "desc", "Landroid/text/Spanned;", "createContent", "Landroid/view/View;", "context", "Landroid/content/Context;", "listener", "Landroid/view/View$OnClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class BAD_NETWORK extends ErrorLayoutType {
        public BAD_NETWORK(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public View createContent(Context context0, View.OnClickListener view$OnClickListener0) {
            return z.v(context0, "context", context0).addIcon(S0.ico_56_exception).addDescription(Z0.ErrorLayout_description_bad_network).addRetryButton(view$OnClickListener0).build();
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public void setDesc(Spanned spanned0) {
        }
    }

    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001A\u00020\u00032\b\u0010\u0004\u001A\u0004\u0018\u00010\u0005H\u0016J\u001A\u0010\u0006\u001A\u00020\u00072\u0006\u0010\b\u001A\u00020\t2\b\u0010\n\u001A\u0004\u0018\u00010\u000BH\u0016¨\u0006\f"}, d2 = {"net/daum/android/cafe/widget/errorlayout/ErrorLayoutType.BOARD_BLOCKED", "Lnet/daum/android/cafe/widget/errorlayout/ErrorLayoutType;", "setDesc", "", "desc", "Landroid/text/Spanned;", "createContent", "Landroid/view/View;", "context", "Landroid/content/Context;", "listener", "Landroid/view/View$OnClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class BOARD_BLOCKED extends ErrorLayoutType {
        public BOARD_BLOCKED(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public View createContent(Context context0, View.OnClickListener view$OnClickListener0) {
            return d.a(z.v(context0, "context", context0).addIcon(S0.ico_56_exception), Z0.ErrorLayout_description_board_blocked, view$OnClickListener0);
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public void setDesc(Spanned spanned0) {
        }
    }

    @Metadata(d1 = {"\u0000-\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0012\u0010\b\u001A\u00020\t2\b\u0010\n\u001A\u0004\u0018\u00010\u0003H\u0016J\u001A\u0010\u000B\u001A\u00020\f2\u0006\u0010\r\u001A\u00020\u000E2\b\u0010\u000F\u001A\u0004\u0018\u00010\u0010H\u0016R\u001C\u0010\u0002\u001A\u0004\u0018\u00010\u0003X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u0004\u0010\u0005\"\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"net/daum/android/cafe/widget/errorlayout/ErrorLayoutType.BOARD_NOT_VALID", "Lnet/daum/android/cafe/widget/errorlayout/ErrorLayoutType;", "_desc", "Landroid/text/Spanned;", "get_desc", "()Landroid/text/Spanned;", "set_desc", "(Landroid/text/Spanned;)V", "setDesc", "", "desc", "createContent", "Landroid/view/View;", "context", "Landroid/content/Context;", "listener", "Landroid/view/View$OnClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class BOARD_NOT_VALID extends ErrorLayoutType {
        private Spanned _desc;

        public BOARD_NOT_VALID(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public View createContent(Context context0, View.OnClickListener view$OnClickListener0) {
            c c0 = z.v(context0, "context", context0).addIcon(S0.ico_56_exception);
            if(net.daum.android.cafe.util.z.isNotEmpty(this._desc)) {
                Spanned spanned0 = this._desc;
                A.checkNotNull(spanned0);
                c0.addDescriptionWithText(spanned0);
                return c0.addBackButton(view$OnClickListener0).build();
            }
            c0.addDescription(Z0.ErrorLayout_description_board_not_valid);
            return c0.addBackButton(view$OnClickListener0).build();
        }

        public final Spanned get_desc() {
            return this._desc;
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public void setDesc(Spanned spanned0) {
            this._desc = spanned0;
        }

        public final void set_desc(Spanned spanned0) {
            this._desc = spanned0;
        }
    }

    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001A\u00020\u00032\b\u0010\u0004\u001A\u0004\u0018\u00010\u0005H\u0016J\u001A\u0010\u0006\u001A\u00020\u00072\u0006\u0010\b\u001A\u00020\t2\b\u0010\n\u001A\u0004\u0018\u00010\u000BH\u0016¨\u0006\f"}, d2 = {"net/daum/android/cafe/widget/errorlayout/ErrorLayoutType.BOOKMARK_LOAD_ERROR", "Lnet/daum/android/cafe/widget/errorlayout/ErrorLayoutType;", "setDesc", "", "desc", "Landroid/text/Spanned;", "createContent", "Landroid/view/View;", "context", "Landroid/content/Context;", "listener", "Landroid/view/View$OnClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class BOOKMARK_LOAD_ERROR extends ErrorLayoutType {
        public BOOKMARK_LOAD_ERROR(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public View createContent(Context context0, View.OnClickListener view$OnClickListener0) {
            return z.v(context0, "context", context0).addIcon(S0.ico_56_exception).addDescription(Z0.bookmark_error_cannot_load_bookmark_list).addRetryButton(view$OnClickListener0).build();
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public void setDesc(Spanned spanned0) {
        }
    }

    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001A\u00020\u00032\b\u0010\u0004\u001A\u0004\u0018\u00010\u0005H\u0016J\u001A\u0010\u0006\u001A\u00020\u00072\u0006\u0010\b\u001A\u00020\t2\b\u0010\n\u001A\u0004\u0018\u00010\u000BH\u0016¨\u0006\f"}, d2 = {"net/daum/android/cafe/widget/errorlayout/ErrorLayoutType.BOOKMARK_TAG_FILTER_LOAD_ERROR", "Lnet/daum/android/cafe/widget/errorlayout/ErrorLayoutType;", "setDesc", "", "desc", "Landroid/text/Spanned;", "createContent", "Landroid/view/View;", "context", "Landroid/content/Context;", "listener", "Landroid/view/View$OnClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class BOOKMARK_TAG_FILTER_LOAD_ERROR extends ErrorLayoutType {
        public BOOKMARK_TAG_FILTER_LOAD_ERROR(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public View createContent(Context context0, View.OnClickListener view$OnClickListener0) {
            return z.v(context0, "context", context0).addIcon(S0.comm_ico_tag_default).addDescription(Z0.bookmark_error_empty_tagged_bookmark_list).build();
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public void setDesc(Spanned spanned0) {
        }
    }

    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001A\u00020\u00032\b\u0010\u0004\u001A\u0004\u0018\u00010\u0005H\u0016J\u001A\u0010\u0006\u001A\u00020\u00072\u0006\u0010\b\u001A\u00020\t2\b\u0010\n\u001A\u0004\u0018\u00010\u000BH\u0016¨\u0006\f"}, d2 = {"net/daum/android/cafe/widget/errorlayout/ErrorLayoutType.CAFE_BAN", "Lnet/daum/android/cafe/widget/errorlayout/ErrorLayoutType;", "setDesc", "", "desc", "Landroid/text/Spanned;", "createContent", "Landroid/view/View;", "context", "Landroid/content/Context;", "listener", "Landroid/view/View$OnClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class CAFE_BAN extends ErrorLayoutType {
        public CAFE_BAN(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public View createContent(Context context0, View.OnClickListener view$OnClickListener0) {
            return d.a(z.v(context0, "context", context0).addIcon(S0.ico_56_exception), Z0.ErrorLayout_description_cafe_ban, view$OnClickListener0);
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public void setDesc(Spanned spanned0) {
        }
    }

    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0012\u0010\u0004\u001A\u00020\u00052\b\u0010\u0002\u001A\u0004\u0018\u00010\u0003H\u0016J\u001A\u0010\u0006\u001A\u00020\u00072\u0006\u0010\b\u001A\u00020\t2\b\u0010\n\u001A\u0004\u0018\u00010\u000BH\u0016R\u0010\u0010\u0002\u001A\u0004\u0018\u00010\u0003X\u0082\u000E¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"net/daum/android/cafe/widget/errorlayout/ErrorLayoutType.CAFE_INSPECT", "Lnet/daum/android/cafe/widget/errorlayout/ErrorLayoutType;", "desc", "Landroid/text/Spanned;", "setDesc", "", "createContent", "Landroid/view/View;", "context", "Landroid/content/Context;", "listener", "Landroid/view/View$OnClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class CAFE_INSPECT extends ErrorLayoutType {
        private Spanned desc;

        public CAFE_INSPECT(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public View createContent(Context context0, View.OnClickListener view$OnClickListener0) {
            c c0 = z.v(context0, "context", context0).addIcon(S0.ico_56_exception);
            if(net.daum.android.cafe.util.z.isNotEmpty(this.desc)) {
                Spanned spanned0 = this.desc;
                A.checkNotNull(spanned0);
                c0.addDescriptionWithText(spanned0);
                return c0.addBackButton(view$OnClickListener0).build();
            }
            c0.addDescription(Z0.ErrorLayout_description_cafe_inspect);
            return c0.addBackButton(view$OnClickListener0).build();
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public void setDesc(Spanned spanned0) {
            this.desc = spanned0;
        }
    }

    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001A\u00020\u00032\b\u0010\u0004\u001A\u0004\u0018\u00010\u0005H\u0016J\u001A\u0010\u0006\u001A\u00020\u00072\u0006\u0010\b\u001A\u00020\t2\b\u0010\n\u001A\u0004\u0018\u00010\u000BH\u0016¨\u0006\f"}, d2 = {"net/daum/android/cafe/widget/errorlayout/ErrorLayoutType.CAFE_NON_PUBLIC", "Lnet/daum/android/cafe/widget/errorlayout/ErrorLayoutType;", "setDesc", "", "desc", "Landroid/text/Spanned;", "createContent", "Landroid/view/View;", "context", "Landroid/content/Context;", "listener", "Landroid/view/View$OnClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class CAFE_NON_PUBLIC extends ErrorLayoutType {
        public CAFE_NON_PUBLIC(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public View createContent(Context context0, View.OnClickListener view$OnClickListener0) {
            return d.a(z.v(context0, "context", context0).addIcon(S0.ico_56_exception), Z0.ErrorLayout_description_cafe_non_public, view$OnClickListener0);
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public void setDesc(Spanned spanned0) {
        }
    }

    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001A\u00020\u00032\b\u0010\u0004\u001A\u0004\u0018\u00010\u0005H\u0016J\u001A\u0010\u0006\u001A\u00020\u00072\u0006\u0010\b\u001A\u00020\t2\b\u0010\n\u001A\u0004\u0018\u00010\u000BH\u0016¨\u0006\f"}, d2 = {"net/daum/android/cafe/widget/errorlayout/ErrorLayoutType.CAFE_NOT_EXIST", "Lnet/daum/android/cafe/widget/errorlayout/ErrorLayoutType;", "setDesc", "", "desc", "Landroid/text/Spanned;", "createContent", "Landroid/view/View;", "context", "Landroid/content/Context;", "listener", "Landroid/view/View$OnClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class CAFE_NOT_EXIST extends ErrorLayoutType {
        public CAFE_NOT_EXIST(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public View createContent(Context context0, View.OnClickListener view$OnClickListener0) {
            return d.a(z.v(context0, "context", context0).addIcon(S0.ico_56_exception), Z0.ErrorLayout_description_cafe_not_exist, view$OnClickListener0);
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public void setDesc(Spanned spanned0) {
        }
    }

    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001A\u00020\u00032\b\u0010\u0004\u001A\u0004\u0018\u00010\u0005H\u0016J\u001A\u0010\u0006\u001A\u00020\u00072\u0006\u0010\b\u001A\u00020\t2\b\u0010\n\u001A\u0004\u0018\u00010\u000BH\u0016¨\u0006\f"}, d2 = {"net/daum/android/cafe/widget/errorlayout/ErrorLayoutType.CAFE_STOP", "Lnet/daum/android/cafe/widget/errorlayout/ErrorLayoutType;", "setDesc", "", "desc", "Landroid/text/Spanned;", "createContent", "Landroid/view/View;", "context", "Landroid/content/Context;", "listener", "Landroid/view/View$OnClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class CAFE_STOP extends ErrorLayoutType {
        public CAFE_STOP(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public View createContent(Context context0, View.OnClickListener view$OnClickListener0) {
            return d.a(z.v(context0, "context", context0).addIcon(S0.ico_56_exception), Z0.ErrorLayout_description_cafe_stop, view$OnClickListener0);
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public void setDesc(Spanned spanned0) {
        }
    }

    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001A\u00020\u00032\b\u0010\u0004\u001A\u0004\u0018\u00010\u0005H\u0016J\u001A\u0010\u0006\u001A\u00020\u00072\u0006\u0010\b\u001A\u00020\t2\b\u0010\n\u001A\u0004\u0018\u00010\u000BH\u0016¨\u0006\f"}, d2 = {"net/daum/android/cafe/widget/errorlayout/ErrorLayoutType.CAFE_STOP_NOT_SELECTABLE", "Lnet/daum/android/cafe/widget/errorlayout/ErrorLayoutType;", "setDesc", "", "desc", "Landroid/text/Spanned;", "createContent", "Landroid/view/View;", "context", "Landroid/content/Context;", "listener", "Landroid/view/View$OnClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class CAFE_STOP_NOT_SELECTABLE extends ErrorLayoutType {
        public CAFE_STOP_NOT_SELECTABLE(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public View createContent(Context context0, View.OnClickListener view$OnClickListener0) {
            return d.a(z.v(context0, "context", context0).addIcon(S0.ico_56_exception), Z0.ErrorLayout_description_cafe_stop_not_selectable, view$OnClickListener0);
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public void setDesc(Spanned spanned0) {
        }
    }

    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001A\u00020\u00032\b\u0010\u0004\u001A\u0004\u0018\u00010\u0005H\u0016J\u001A\u0010\u0006\u001A\u00020\u00072\u0006\u0010\b\u001A\u00020\t2\b\u0010\n\u001A\u0004\u0018\u00010\u000BH\u0016¨\u0006\f"}, d2 = {"net/daum/android/cafe/widget/errorlayout/ErrorLayoutType.COMMENT_NOT_EXIST", "Lnet/daum/android/cafe/widget/errorlayout/ErrorLayoutType;", "setDesc", "", "desc", "Landroid/text/Spanned;", "createContent", "Landroid/view/View;", "context", "Landroid/content/Context;", "listener", "Landroid/view/View$OnClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class COMMENT_NOT_EXIST extends ErrorLayoutType {
        public COMMENT_NOT_EXIST(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public View createContent(Context context0, View.OnClickListener view$OnClickListener0) {
            return z.v(context0, "context", context0).addIcon(S0.ico_56_exception).addDescription(Z0.ErrorLayout_description_comment_not_exist).addReLoadButton(view$OnClickListener0).build();
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public void setDesc(Spanned spanned0) {
        }
    }

    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001A\u00020\u00032\b\u0010\u0004\u001A\u0004\u0018\u00010\u0005H\u0016J\u001A\u0010\u0006\u001A\u00020\u00072\u0006\u0010\b\u001A\u00020\t2\b\u0010\n\u001A\u0004\u0018\u00010\u000BH\u0016¨\u0006\f"}, d2 = {"net/daum/android/cafe/widget/errorlayout/ErrorLayoutType.DRAFT_LIST_LOAD_ERROR", "Lnet/daum/android/cafe/widget/errorlayout/ErrorLayoutType;", "setDesc", "", "desc", "Landroid/text/Spanned;", "createContent", "Landroid/view/View;", "context", "Landroid/content/Context;", "listener", "Landroid/view/View$OnClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class DRAFT_LIST_LOAD_ERROR extends ErrorLayoutType {
        public DRAFT_LIST_LOAD_ERROR(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public View createContent(Context context0, View.OnClickListener view$OnClickListener0) {
            return z.v(context0, "context", context0).addIcon(S0.ico_56_write).addButton(T0.error_layout_button_retry, Z0.ErrorLayout_button_retry, view$OnClickListener0).addDescription(Z0.DraftListActivity_error_load_list).build();
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public void setDesc(Spanned spanned0) {
        }
    }

    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001A\u00020\u00032\b\u0010\u0004\u001A\u0004\u0018\u00010\u0005H\u0016J\u001A\u0010\u0006\u001A\u00020\u00072\u0006\u0010\b\u001A\u00020\t2\b\u0010\n\u001A\u0004\u0018\u00010\u000BH\u0016¨\u0006\f"}, d2 = {"net/daum/android/cafe/widget/errorlayout/ErrorLayoutType.EMPTY_ARTICLE", "Lnet/daum/android/cafe/widget/errorlayout/ErrorLayoutType;", "setDesc", "", "desc", "Landroid/text/Spanned;", "createContent", "Landroid/view/View;", "context", "Landroid/content/Context;", "listener", "Landroid/view/View$OnClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class EMPTY_ARTICLE extends ErrorLayoutType {
        public EMPTY_ARTICLE(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public View createContent(Context context0, View.OnClickListener view$OnClickListener0) {
            return z.v(context0, "context", context0).addIcon(S0.ico_56_write).addDescription(Z0.ErrorLayout_description_empty_article).addButton(T0.error_layout_button_write, Z0.write, view$OnClickListener0).build();
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public void setDesc(Spanned spanned0) {
        }
    }

    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001A\u00020\u00032\b\u0010\u0004\u001A\u0004\u0018\u00010\u0005H\u0016J\u001A\u0010\u0006\u001A\u00020\u00072\u0006\u0010\b\u001A\u00020\t2\b\u0010\n\u001A\u0004\u0018\u00010\u000BH\u0016¨\u0006\f"}, d2 = {"net/daum/android/cafe/widget/errorlayout/ErrorLayoutType.EMPTY_All_ARTICLE", "Lnet/daum/android/cafe/widget/errorlayout/ErrorLayoutType;", "setDesc", "", "desc", "Landroid/text/Spanned;", "createContent", "Landroid/view/View;", "context", "Landroid/content/Context;", "listener", "Landroid/view/View$OnClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class EMPTY_All_ARTICLE extends ErrorLayoutType {
        public EMPTY_All_ARTICLE(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public View createContent(Context context0, View.OnClickListener view$OnClickListener0) {
            return z.v(context0, "context", context0).addIcon(S0.ico_56_write).addDescription(Z0.ErrorLayout_description_empty_all_article).build();
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public void setDesc(Spanned spanned0) {
        }
    }

    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001A\u00020\u00032\b\u0010\u0004\u001A\u0004\u0018\u00010\u0005H\u0016J\u001A\u0010\u0006\u001A\u00020\u00072\u0006\u0010\b\u001A\u00020\t2\b\u0010\n\u001A\u0004\u0018\u00010\u000BH\u0016¨\u0006\f"}, d2 = {"net/daum/android/cafe/widget/errorlayout/ErrorLayoutType.EMPTY_BLOCK", "Lnet/daum/android/cafe/widget/errorlayout/ErrorLayoutType;", "setDesc", "", "desc", "Landroid/text/Spanned;", "createContent", "Landroid/view/View;", "context", "Landroid/content/Context;", "listener", "Landroid/view/View$OnClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class EMPTY_BLOCK extends ErrorLayoutType {
        public EMPTY_BLOCK(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public View createContent(Context context0, View.OnClickListener view$OnClickListener0) {
            return z.v(context0, "context", context0).addIcon(S0.ico_56_friend).addDescription(Z0.ErrorLayout_description_empty_block).build();
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public void setDesc(Spanned spanned0) {
        }
    }

    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001A\u00020\u00032\b\u0010\u0004\u001A\u0004\u0018\u00010\u0005H\u0016J\u001A\u0010\u0006\u001A\u00020\u00072\u0006\u0010\b\u001A\u00020\t2\b\u0010\n\u001A\u0004\u0018\u00010\u000BH\u0016¨\u0006\f"}, d2 = {"net/daum/android/cafe/widget/errorlayout/ErrorLayoutType.EMPTY_BOARD", "Lnet/daum/android/cafe/widget/errorlayout/ErrorLayoutType;", "setDesc", "", "desc", "Landroid/text/Spanned;", "createContent", "Landroid/view/View;", "context", "Landroid/content/Context;", "listener", "Landroid/view/View$OnClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class EMPTY_BOARD extends ErrorLayoutType {
        public EMPTY_BOARD(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public View createContent(Context context0, View.OnClickListener view$OnClickListener0) {
            return z.v(context0, "context", context0).addIcon(S0.ico_56_write).addDescription(Z0.ErrorLayout_description_empty_board).addButton(T0.error_layout_button_write, Z0.write, view$OnClickListener0).build();
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public void setDesc(Spanned spanned0) {
        }
    }

    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001A\u00020\u00032\b\u0010\u0004\u001A\u0004\u0018\u00010\u0005H\u0016J\u001A\u0010\u0006\u001A\u00020\u00072\u0006\u0010\b\u001A\u00020\t2\b\u0010\n\u001A\u0004\u0018\u00010\u000BH\u0016¨\u0006\f"}, d2 = {"net/daum/android/cafe/widget/errorlayout/ErrorLayoutType.EMPTY_CHAT_BLOCK_CAFE", "Lnet/daum/android/cafe/widget/errorlayout/ErrorLayoutType;", "setDesc", "", "desc", "Landroid/text/Spanned;", "createContent", "Landroid/view/View;", "context", "Landroid/content/Context;", "listener", "Landroid/view/View$OnClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class EMPTY_CHAT_BLOCK_CAFE extends ErrorLayoutType {
        public EMPTY_CHAT_BLOCK_CAFE(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public View createContent(Context context0, View.OnClickListener view$OnClickListener0) {
            A.checkNotNullParameter(context0, "context");
            SpannableStringBuilder spannableStringBuilder0 = new SpannableStringBuilder();
            String s = context0.getString(Z0.ErrorLayout_description_chat_block_cafe_not_exist);
            A.checkNotNullExpressionValue(s, "getString(...)");
            spannableStringBuilder0.append(s);
            return new c(context0).addIcon(S0.ico_56_exception).addDescriptionWithText(spannableStringBuilder0).build();
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public void setDesc(Spanned spanned0) {
        }
    }

    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001A\u00020\u00032\b\u0010\u0004\u001A\u0004\u0018\u00010\u0005H\u0016J\u001A\u0010\u0006\u001A\u00020\u00072\u0006\u0010\b\u001A\u00020\t2\b\u0010\n\u001A\u0004\u0018\u00010\u000BH\u0016¨\u0006\f"}, d2 = {"net/daum/android/cafe/widget/errorlayout/ErrorLayoutType.EMPTY_CHAT_BLOCK_USER", "Lnet/daum/android/cafe/widget/errorlayout/ErrorLayoutType;", "setDesc", "", "desc", "Landroid/text/Spanned;", "createContent", "Landroid/view/View;", "context", "Landroid/content/Context;", "listener", "Landroid/view/View$OnClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class EMPTY_CHAT_BLOCK_USER extends ErrorLayoutType {
        public EMPTY_CHAT_BLOCK_USER(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public View createContent(Context context0, View.OnClickListener view$OnClickListener0) {
            A.checkNotNullParameter(context0, "context");
            SpannableStringBuilder spannableStringBuilder0 = new SpannableStringBuilder();
            String s = context0.getString(Z0.ErrorLayout_description_chat_block_user_not_exist);
            A.checkNotNullExpressionValue(s, "getString(...)");
            spannableStringBuilder0.append(s);
            return new c(context0).addIcon(S0.ico_56_exception).addDescriptionWithText(spannableStringBuilder0).build();
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public void setDesc(Spanned spanned0) {
        }
    }

    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001A\u00020\u00032\b\u0010\u0004\u001A\u0004\u0018\u00010\u0005H\u0016J\u001A\u0010\u0006\u001A\u00020\u00072\u0006\u0010\b\u001A\u00020\t2\b\u0010\n\u001A\u0004\u0018\u00010\u000BH\u0016¨\u0006\f"}, d2 = {"net/daum/android/cafe/widget/errorlayout/ErrorLayoutType.EMPTY_COMMENT", "Lnet/daum/android/cafe/widget/errorlayout/ErrorLayoutType;", "setDesc", "", "desc", "Landroid/text/Spanned;", "createContent", "Landroid/view/View;", "context", "Landroid/content/Context;", "listener", "Landroid/view/View$OnClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class EMPTY_COMMENT extends ErrorLayoutType {
        public EMPTY_COMMENT(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public View createContent(Context context0, View.OnClickListener view$OnClickListener0) {
            return z.v(context0, "context", context0).addIcon(S0.ico_56_write).addDescription(Z0.ErrorLayout_description_empty_comment).addReLoadButton(view$OnClickListener0).build();
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public void setDesc(Spanned spanned0) {
        }
    }

    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001A\u00020\u00032\b\u0010\u0004\u001A\u0004\u0018\u00010\u0005H\u0016J\u001A\u0010\u0006\u001A\u00020\u00072\u0006\u0010\b\u001A\u00020\t2\b\u0010\n\u001A\u0004\u0018\u00010\u000BH\u0016¨\u0006\f"}, d2 = {"net/daum/android/cafe/widget/errorlayout/ErrorLayoutType.EMPTY_COMMENTED_ARTICLE", "Lnet/daum/android/cafe/widget/errorlayout/ErrorLayoutType;", "setDesc", "", "desc", "Landroid/text/Spanned;", "createContent", "Landroid/view/View;", "context", "Landroid/content/Context;", "listener", "Landroid/view/View$OnClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class EMPTY_COMMENTED_ARTICLE extends ErrorLayoutType {
        public EMPTY_COMMENTED_ARTICLE(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public View createContent(Context context0, View.OnClickListener view$OnClickListener0) {
            return z.v(context0, "context", context0).addIcon(S0.ico_56_write).addDescription(Z0.ErrorLayout_description_empty_comment).build();
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public void setDesc(Spanned spanned0) {
        }
    }

    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001A\u00020\u00032\b\u0010\u0004\u001A\u0004\u0018\u00010\u0005H\u0016J\u001A\u0010\u0006\u001A\u00020\u00072\u0006\u0010\b\u001A\u00020\t2\b\u0010\n\u001A\u0004\u0018\u00010\u000BH\u0016¨\u0006\f"}, d2 = {"net/daum/android/cafe/widget/errorlayout/ErrorLayoutType.EMPTY_DRAFT_ARTICLE", "Lnet/daum/android/cafe/widget/errorlayout/ErrorLayoutType;", "setDesc", "", "desc", "Landroid/text/Spanned;", "createContent", "Landroid/view/View;", "context", "Landroid/content/Context;", "listener", "Landroid/view/View$OnClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class EMPTY_DRAFT_ARTICLE extends ErrorLayoutType {
        public EMPTY_DRAFT_ARTICLE(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public View createContent(Context context0, View.OnClickListener view$OnClickListener0) {
            return z.v(context0, "context", context0).addIcon(S0.ico_56_write).addButton(T0.error_layout_button_retry, Z0.ErrorLayout_button_retry, view$OnClickListener0).addDescription(Z0.DraftListActivity_empty_list).build();
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public void setDesc(Spanned spanned0) {
        }
    }

    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001A\u00020\u00032\b\u0010\u0004\u001A\u0004\u0018\u00010\u0005H\u0016J\u001A\u0010\u0006\u001A\u00020\u00072\u0006\u0010\b\u001A\u00020\t2\b\u0010\n\u001A\u0004\u0018\u00010\u000BH\u0016¨\u0006\f"}, d2 = {"net/daum/android/cafe/widget/errorlayout/ErrorLayoutType.EMPTY_FANMAGAZINE_BOARD", "Lnet/daum/android/cafe/widget/errorlayout/ErrorLayoutType;", "setDesc", "", "desc", "Landroid/text/Spanned;", "createContent", "Landroid/view/View;", "context", "Landroid/content/Context;", "listener", "Landroid/view/View$OnClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class EMPTY_FANMAGAZINE_BOARD extends ErrorLayoutType {
        public EMPTY_FANMAGAZINE_BOARD(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public View createContent(Context context0, View.OnClickListener view$OnClickListener0) {
            return z.v(context0, "context", context0).addIcon(S0.ico_56_write).addDescription(Z0.ErrorLayout_description_empty_fanmagazine_board).build();
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public void setDesc(Spanned spanned0) {
        }
    }

    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001A\u00020\u00032\b\u0010\u0004\u001A\u0004\u0018\u00010\u0005H\u0016J\u001A\u0010\u0006\u001A\u00020\u00072\u0006\u0010\b\u001A\u00020\t2\b\u0010\n\u001A\u0004\u0018\u00010\u000BH\u0016¨\u0006\f"}, d2 = {"net/daum/android/cafe/widget/errorlayout/ErrorLayoutType.EMPTY_FOLLOWER", "Lnet/daum/android/cafe/widget/errorlayout/ErrorLayoutType;", "setDesc", "", "desc", "Landroid/text/Spanned;", "createContent", "Landroid/view/View;", "context", "Landroid/content/Context;", "listener", "Landroid/view/View$OnClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class EMPTY_FOLLOWER extends ErrorLayoutType {
        public EMPTY_FOLLOWER(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public View createContent(Context context0, View.OnClickListener view$OnClickListener0) {
            return z.v(context0, "context", context0).addIcon(S0.ico_56_friend).addDescription(Z0.ErrorLayout_description_empty_follower).build();
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public void setDesc(Spanned spanned0) {
        }
    }

    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001A\u00020\u00032\b\u0010\u0004\u001A\u0004\u0018\u00010\u0005H\u0016J\u001A\u0010\u0006\u001A\u00020\u00072\u0006\u0010\b\u001A\u00020\t2\b\u0010\n\u001A\u0004\u0018\u00010\u000BH\u0016¨\u0006\f"}, d2 = {"net/daum/android/cafe/widget/errorlayout/ErrorLayoutType.EMPTY_FOLLOWING", "Lnet/daum/android/cafe/widget/errorlayout/ErrorLayoutType;", "setDesc", "", "desc", "Landroid/text/Spanned;", "createContent", "Landroid/view/View;", "context", "Landroid/content/Context;", "listener", "Landroid/view/View$OnClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class EMPTY_FOLLOWING extends ErrorLayoutType {
        public EMPTY_FOLLOWING(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public View createContent(Context context0, View.OnClickListener view$OnClickListener0) {
            return z.v(context0, "context", context0).addIcon(S0.ico_56_friend).addDescription(Z0.ErrorLayout_description_empty_following).build();
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public void setDesc(Spanned spanned0) {
        }
    }

    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001A\u00020\u00032\b\u0010\u0004\u001A\u0004\u0018\u00010\u0005H\u0016J\u001A\u0010\u0006\u001A\u00020\u00072\u0006\u0010\b\u001A\u00020\t2\b\u0010\n\u001A\u0004\u0018\u00010\u000BH\u0016¨\u0006\f"}, d2 = {"net/daum/android/cafe/widget/errorlayout/ErrorLayoutType.EMPTY_MANAGE_ARTICLE", "Lnet/daum/android/cafe/widget/errorlayout/ErrorLayoutType;", "setDesc", "", "desc", "Landroid/text/Spanned;", "createContent", "Landroid/view/View;", "context", "Landroid/content/Context;", "listener", "Landroid/view/View$OnClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class EMPTY_MANAGE_ARTICLE extends ErrorLayoutType {
        public EMPTY_MANAGE_ARTICLE(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public View createContent(Context context0, View.OnClickListener view$OnClickListener0) {
            return z.v(context0, "context", context0).addIcon(S0.ico_56_write).addDescription(Z0.ErrorLayout_description_empty_manage_article).build();
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public void setDesc(Spanned spanned0) {
        }
    }

    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001A\u00020\u00032\b\u0010\u0004\u001A\u0004\u0018\u00010\u0005H\u0016J\u001A\u0010\u0006\u001A\u00020\u00072\u0006\u0010\b\u001A\u00020\t2\b\u0010\n\u001A\u0004\u0018\u00010\u000BH\u0016¨\u0006\f"}, d2 = {"net/daum/android/cafe/widget/errorlayout/ErrorLayoutType.EMPTY_MY_CAFE", "Lnet/daum/android/cafe/widget/errorlayout/ErrorLayoutType;", "setDesc", "", "desc", "Landroid/text/Spanned;", "createContent", "Landroid/view/View;", "context", "Landroid/content/Context;", "listener", "Landroid/view/View$OnClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class EMPTY_MY_CAFE extends ErrorLayoutType {
        public EMPTY_MY_CAFE(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public View createContent(Context context0, View.OnClickListener view$OnClickListener0) {
            return z.v(context0, "context", context0).addIcon(S0.ico_56_cafe).addDescription(Z0.ErrorLayout_description_empty_my_cafe).addSearchButton(view$OnClickListener0).build();
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public void setDesc(Spanned spanned0) {
        }
    }

    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001A\u00020\u00032\b\u0010\u0004\u001A\u0004\u0018\u00010\u0005H\u0016J\u001A\u0010\u0006\u001A\u00020\u00072\u0006\u0010\b\u001A\u00020\t2\b\u0010\n\u001A\u0004\u0018\u00010\u000BH\u0016¨\u0006\f"}, d2 = {"net/daum/android/cafe/widget/errorlayout/ErrorLayoutType.EMPTY_MY_CAFE_APPHOME", "Lnet/daum/android/cafe/widget/errorlayout/ErrorLayoutType;", "setDesc", "", "desc", "Landroid/text/Spanned;", "createContent", "Landroid/view/View;", "context", "Landroid/content/Context;", "listener", "Landroid/view/View$OnClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class EMPTY_MY_CAFE_APPHOME extends ErrorLayoutType {
        public EMPTY_MY_CAFE_APPHOME(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public View createContent(Context context0, View.OnClickListener view$OnClickListener0) {
            return z.v(context0, "context", context0).addIcon(S0.ico_56_cafe).addDescription(Z0.ErrorLayout_description_empty_join_cafe_apphome).addSearchButton(view$OnClickListener0).build();
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public void setDesc(Spanned spanned0) {
        }
    }

    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001A\u00020\u00032\b\u0010\u0004\u001A\u0004\u0018\u00010\u0005H\u0016J\u001A\u0010\u0006\u001A\u00020\u00072\u0006\u0010\b\u001A\u00020\t2\b\u0010\n\u001A\u0004\u0018\u00010\u000BH\u0016¨\u0006\f"}, d2 = {"net/daum/android/cafe/widget/errorlayout/ErrorLayoutType.EMPTY_MY_FAV_BOARD_APPHOME", "Lnet/daum/android/cafe/widget/errorlayout/ErrorLayoutType;", "setDesc", "", "desc", "Landroid/text/Spanned;", "createContent", "Landroid/view/View;", "context", "Landroid/content/Context;", "listener", "Landroid/view/View$OnClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class EMPTY_MY_FAV_BOARD_APPHOME extends ErrorLayoutType {
        public EMPTY_MY_FAV_BOARD_APPHOME(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public View createContent(Context context0, View.OnClickListener view$OnClickListener0) {
            return c.addDescriptionWithOption$default(z.v(context0, "context", context0).addIcon(S0.img_howto_board), Z0.ErrorLayout_description_empty_fav_board_apphome, Q0.type_1, 15.0f, 0, 8, null).addDescriptionWithOption(Z0.ErrorLayout_description_empty_fav_board_apphome_desc, Q0.type_3, 13.0f, 4).build();
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public void setDesc(Spanned spanned0) {
        }
    }

    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001A\u00020\u00032\b\u0010\u0004\u001A\u0004\u0018\u00010\u0005H\u0016J\u001A\u0010\u0006\u001A\u00020\u00072\u0006\u0010\b\u001A\u00020\t2\b\u0010\n\u001A\u0004\u0018\u00010\u000BH\u0016¨\u0006\f"}, d2 = {"net/daum/android/cafe/widget/errorlayout/ErrorLayoutType.EMPTY_NOTICE_CAFE_ACTION", "Lnet/daum/android/cafe/widget/errorlayout/ErrorLayoutType;", "setDesc", "", "desc", "Landroid/text/Spanned;", "createContent", "Landroid/view/View;", "context", "Landroid/content/Context;", "listener", "Landroid/view/View$OnClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class EMPTY_NOTICE_CAFE_ACTION extends ErrorLayoutType {
        public EMPTY_NOTICE_CAFE_ACTION(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public View createContent(Context context0, View.OnClickListener view$OnClickListener0) {
            return z.v(context0, "context", context0).addIcon(S0.ico_56_alarm).addDescription(Z0.ErrorLayout_description_empty_notice_cafe_action).addReLoadButton(view$OnClickListener0).build();
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public void setDesc(Spanned spanned0) {
        }
    }

    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001A\u00020\u00032\b\u0010\u0004\u001A\u0004\u0018\u00010\u0005H\u0016J\u001A\u0010\u0006\u001A\u00020\u00072\u0006\u0010\b\u001A\u00020\t2\b\u0010\n\u001A\u0004\u0018\u00010\u000BH\u0016¨\u0006\f"}, d2 = {"net/daum/android/cafe/widget/errorlayout/ErrorLayoutType.EMPTY_NOTICE_CHAT", "Lnet/daum/android/cafe/widget/errorlayout/ErrorLayoutType;", "setDesc", "", "desc", "Landroid/text/Spanned;", "createContent", "Landroid/view/View;", "context", "Landroid/content/Context;", "listener", "Landroid/view/View$OnClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class EMPTY_NOTICE_CHAT extends ErrorLayoutType {
        public EMPTY_NOTICE_CHAT(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public View createContent(Context context0, View.OnClickListener view$OnClickListener0) {
            c c0 = z.v(context0, "context", context0).addIcon(S0.ico_56_message);
            String s = context0.getString(Z0.ErrorLayout_description_empty_notice_chat);
            A.checkNotNullExpressionValue(s, "getString(...)");
            return c0.addDescriptionWithText(s).build();
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public void setDesc(Spanned spanned0) {
        }
    }

    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001A\u00020\u00032\b\u0010\u0004\u001A\u0004\u0018\u00010\u0005H\u0016J\u001A\u0010\u0006\u001A\u00020\u00072\u0006\u0010\b\u001A\u00020\t2\b\u0010\n\u001A\u0004\u0018\u00010\u000BH\u0016¨\u0006\f"}, d2 = {"net/daum/android/cafe/widget/errorlayout/ErrorLayoutType.EMPTY_NOTICE_NEW_ARTICLE", "Lnet/daum/android/cafe/widget/errorlayout/ErrorLayoutType;", "setDesc", "", "desc", "Landroid/text/Spanned;", "createContent", "Landroid/view/View;", "context", "Landroid/content/Context;", "listener", "Landroid/view/View$OnClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class EMPTY_NOTICE_NEW_ARTICLE extends ErrorLayoutType {
        public EMPTY_NOTICE_NEW_ARTICLE(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public View createContent(Context context0, View.OnClickListener view$OnClickListener0) {
            return z.v(context0, "context", context0).addIcon(S0.ico_56_alarm).addDescription(Z0.ErrorLayout_description_empty_notice_new_comment).addReLoadButton(view$OnClickListener0).build();
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public void setDesc(Spanned spanned0) {
        }
    }

    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001A\u00020\u00032\b\u0010\u0004\u001A\u0004\u0018\u00010\u0005H\u0016J\u001A\u0010\u0006\u001A\u00020\u00072\u0006\u0010\b\u001A\u00020\t2\b\u0010\n\u001A\u0004\u0018\u00010\u000BH\u0016¨\u0006\f"}, d2 = {"net/daum/android/cafe/widget/errorlayout/ErrorLayoutType.EMPTY_NOTICE_OCAFE_ACTION", "Lnet/daum/android/cafe/widget/errorlayout/ErrorLayoutType;", "setDesc", "", "desc", "Landroid/text/Spanned;", "createContent", "Landroid/view/View;", "context", "Landroid/content/Context;", "listener", "Landroid/view/View$OnClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class EMPTY_NOTICE_OCAFE_ACTION extends ErrorLayoutType {
        public EMPTY_NOTICE_OCAFE_ACTION(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public View createContent(Context context0, View.OnClickListener view$OnClickListener0) {
            return z.v(context0, "context", context0).addIcon(S0.ico_56_alarm).addDescription(Z0.ErrorLayout_description_empty_notice_ocafe_action).addReLoadButton(view$OnClickListener0).build();
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public void setDesc(Spanned spanned0) {
        }
    }

    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001A\u00020\u00032\b\u0010\u0004\u001A\u0004\u0018\u00010\u0005H\u0016J\u001A\u0010\u0006\u001A\u00020\u00072\u0006\u0010\b\u001A\u00020\t2\b\u0010\n\u001A\u0004\u0018\u00010\u000BH\u0016¨\u0006\f"}, d2 = {"net/daum/android/cafe/widget/errorlayout/ErrorLayoutType.EMPTY_SHOT_RECENT_QUERY", "Lnet/daum/android/cafe/widget/errorlayout/ErrorLayoutType;", "setDesc", "", "desc", "Landroid/text/Spanned;", "createContent", "Landroid/view/View;", "context", "Landroid/content/Context;", "listener", "Landroid/view/View$OnClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class EMPTY_SHOT_RECENT_QUERY extends ErrorLayoutType {
        public EMPTY_SHOT_RECENT_QUERY(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public View createContent(Context context0, View.OnClickListener view$OnClickListener0) {
            return z.v(context0, "context", context0).addIcon(S0.ico_56_recent).addDescription(Z0.ErrorLayout_description_not_exist_shot_recent_query).build();
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public void setDesc(Spanned spanned0) {
        }
    }

    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001A\u00020\u00032\b\u0010\u0004\u001A\u0004\u0018\u00010\u0005H\u0016J\u001A\u0010\u0006\u001A\u00020\u00072\u0006\u0010\b\u001A\u00020\t2\b\u0010\n\u001A\u0004\u0018\u00010\u000BH\u0016¨\u0006\f"}, d2 = {"net/daum/android/cafe/widget/errorlayout/ErrorLayoutType.EMPTY_SHOT_SEARCH", "Lnet/daum/android/cafe/widget/errorlayout/ErrorLayoutType;", "setDesc", "", "desc", "Landroid/text/Spanned;", "createContent", "Landroid/view/View;", "context", "Landroid/content/Context;", "listener", "Landroid/view/View$OnClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class EMPTY_SHOT_SEARCH extends ErrorLayoutType {
        public EMPTY_SHOT_SEARCH(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public View createContent(Context context0, View.OnClickListener view$OnClickListener0) {
            return z.v(context0, "context", context0).addIcon(S0.ico_56_recent).addDescription(Z0.ErrorLayout_description_no_search_result_shot).addButton(T0.error_layout_button_search, Z0.ErrorLayout_button_go_search, view$OnClickListener0).build();
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public void setDesc(Spanned spanned0) {
        }
    }

    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001A\u00020\u00032\b\u0010\u0004\u001A\u0004\u0018\u00010\u0005H\u0016J\u001A\u0010\u0006\u001A\u00020\u00072\u0006\u0010\b\u001A\u00020\t2\b\u0010\n\u001A\u0004\u0018\u00010\u000BH\u0016¨\u0006\f"}, d2 = {"net/daum/android/cafe/widget/errorlayout/ErrorLayoutType.FAVBOARD_NOT_EXIST", "Lnet/daum/android/cafe/widget/errorlayout/ErrorLayoutType;", "setDesc", "", "desc", "Landroid/text/Spanned;", "createContent", "Landroid/view/View;", "context", "Landroid/content/Context;", "listener", "Landroid/view/View$OnClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class FAVBOARD_NOT_EXIST extends ErrorLayoutType {
        public FAVBOARD_NOT_EXIST(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public View createContent(Context context0, View.OnClickListener view$OnClickListener0) {
            return d.a(z.v(context0, "context", context0).addIcon(S0.ico_56_search), Z0.favorite_board_empty_title, view$OnClickListener0);
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public void setDesc(Spanned spanned0) {
        }
    }

    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001A\u00020\u00032\b\u0010\u0004\u001A\u0004\u0018\u00010\u0005H\u0016J\u001A\u0010\u0006\u001A\u00020\u00072\u0006\u0010\b\u001A\u00020\t2\b\u0010\n\u001A\u0004\u0018\u00010\u000BH\u0016¨\u0006\f"}, d2 = {"net/daum/android/cafe/widget/errorlayout/ErrorLayoutType.FAVCAFE_NOT_EXIST", "Lnet/daum/android/cafe/widget/errorlayout/ErrorLayoutType;", "setDesc", "", "desc", "Landroid/text/Spanned;", "createContent", "Landroid/view/View;", "context", "Landroid/content/Context;", "listener", "Landroid/view/View$OnClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class FAVCAFE_NOT_EXIST extends ErrorLayoutType {
        public FAVCAFE_NOT_EXIST(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public View createContent(Context context0, View.OnClickListener view$OnClickListener0) {
            return d.a(z.v(context0, "context", context0).addIcon(S0.ico_56_search), Z0.favorite_cafe_empty_title, view$OnClickListener0);
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public void setDesc(Spanned spanned0) {
        }
    }

    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u001A\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u00052\b\u0010\u0006\u001A\u0004\u0018\u00010\u0007H\u0016J\u0012\u0010\b\u001A\u00020\t2\b\u0010\n\u001A\u0004\u0018\u00010\u000BH\u0016¨\u0006\f"}, d2 = {"net/daum/android/cafe/widget/errorlayout/ErrorLayoutType.HOTPLY_NOT_EXIST", "Lnet/daum/android/cafe/widget/errorlayout/ErrorLayoutType;", "createContent", "Landroid/view/View;", "context", "Landroid/content/Context;", "listener", "Landroid/view/View$OnClickListener;", "setDesc", "", "desc", "Landroid/text/Spanned;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class HOTPLY_NOT_EXIST extends ErrorLayoutType {
        public HOTPLY_NOT_EXIST(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public View createContent(Context context0, View.OnClickListener view$OnClickListener0) {
            return c.addDescriptionWithOption$default(z.v(context0, "context", context0).addIcon(S0.img_howto_feed), Z0.ErrorLayout_description_hotply_not_exist, Q0.type_1, 15.0f, 0, 8, null).addDescriptionWithOption(Z0.ErrorLayout_description_hotply_not_exist_desc, Q0.type_3, 13.0f, 4).build();
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public void setDesc(Spanned spanned0) {
        }
    }

    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u001A\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u00052\b\u0010\u0006\u001A\u0004\u0018\u00010\u0007H\u0016J\u0012\u0010\b\u001A\u00020\t2\b\u0010\n\u001A\u0004\u0018\u00010\u000BH\u0016¨\u0006\f"}, d2 = {"net/daum/android/cafe/widget/errorlayout/ErrorLayoutType.HOTPLY_NOT_JOINED_ANY_CAFE", "Lnet/daum/android/cafe/widget/errorlayout/ErrorLayoutType;", "createContent", "Landroid/view/View;", "context", "Landroid/content/Context;", "listener", "Landroid/view/View$OnClickListener;", "setDesc", "", "desc", "Landroid/text/Spanned;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class HOTPLY_NOT_JOINED_ANY_CAFE extends ErrorLayoutType {
        public HOTPLY_NOT_JOINED_ANY_CAFE(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public View createContent(Context context0, View.OnClickListener view$OnClickListener0) {
            return z.v(context0, "context", context0).addIcon(S0.ico_56_cafe).addDescription(Z0.ErrorLayout_description_hotply_not_joined_any_cafe).addSearchButton(view$OnClickListener0).build();
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public void setDesc(Spanned spanned0) {
        }
    }

    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u001A\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u00052\b\u0010\u0006\u001A\u0004\u0018\u00010\u0007H\u0016J\u0012\u0010\b\u001A\u00020\t2\b\u0010\n\u001A\u0004\u0018\u00010\u000BH\u0016¨\u0006\f"}, d2 = {"net/daum/android/cafe/widget/errorlayout/ErrorLayoutType.INTEREST_FEED_LIST_LOAD_ERROR", "Lnet/daum/android/cafe/widget/errorlayout/ErrorLayoutType;", "createContent", "Landroid/view/View;", "context", "Landroid/content/Context;", "listener", "Landroid/view/View$OnClickListener;", "setDesc", "", "desc", "Landroid/text/Spanned;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class INTEREST_FEED_LIST_LOAD_ERROR extends ErrorLayoutType {
        public INTEREST_FEED_LIST_LOAD_ERROR(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public View createContent(Context context0, View.OnClickListener view$OnClickListener0) {
            return z.v(context0, "context", context0).addDescription(Z0.InterestArticleSettingFragment_interest_feed_list_load_error).addRetryButton(view$OnClickListener0).build();
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public void setDesc(Spanned spanned0) {
        }
    }

    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u001A\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u00052\b\u0010\u0006\u001A\u0004\u0018\u00010\u0007H\u0016J\u0012\u0010\b\u001A\u00020\t2\b\u0010\n\u001A\u0004\u0018\u00010\u000BH\u0016¨\u0006\f"}, d2 = {"net/daum/android/cafe/widget/errorlayout/ErrorLayoutType.INTEREST_FEED_LIST_NOT_EXIST", "Lnet/daum/android/cafe/widget/errorlayout/ErrorLayoutType;", "createContent", "Landroid/view/View;", "context", "Landroid/content/Context;", "listener", "Landroid/view/View$OnClickListener;", "setDesc", "", "desc", "Landroid/text/Spanned;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class INTEREST_FEED_LIST_NOT_EXIST extends ErrorLayoutType {
        public INTEREST_FEED_LIST_NOT_EXIST(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public View createContent(Context context0, View.OnClickListener view$OnClickListener0) {
            return z.v(context0, "context", context0).addIcon(S0.ico_56_alarm).addDescription(Z0.InterestArticleSettingFragment_interest_feed_list_not_exist).build();
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public void setDesc(Spanned spanned0) {
        }
    }

    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0012\u0010\u0004\u001A\u00020\u00052\b\u0010\u0002\u001A\u0004\u0018\u00010\u0003H\u0016J\u001A\u0010\u0006\u001A\u00020\u00072\u0006\u0010\b\u001A\u00020\t2\b\u0010\n\u001A\u0004\u0018\u00010\u000BH\u0016R\u0010\u0010\u0002\u001A\u0004\u0018\u00010\u0003X\u0082\u000E¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"net/daum/android/cafe/widget/errorlayout/ErrorLayoutType.INTERNAL", "Lnet/daum/android/cafe/widget/errorlayout/ErrorLayoutType;", "desc", "Landroid/text/Spanned;", "setDesc", "", "createContent", "Landroid/view/View;", "context", "Landroid/content/Context;", "listener", "Landroid/view/View$OnClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class INTERNAL extends ErrorLayoutType {
        private Spanned desc;

        public INTERNAL(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public View createContent(Context context0, View.OnClickListener view$OnClickListener0) {
            String s;
            c c0 = z.v(context0, "context", context0).addIcon(S0.ico_56_exception);
            int v = Z0.ErrorLayout_description_internal_server;
            Spanned spanned0 = this.desc;
            if(spanned0 == null) {
                s = "-1";
            }
            else {
                s = spanned0.toString();
                if(s == null) {
                    s = "-1";
                }
            }
            String s1 = context0.getString(v, new Object[]{s});
            A.checkNotNullExpressionValue(s1, "getString(...)");
            return c0.addDescriptionWithText(s1).addRetryButton(view$OnClickListener0).build();
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public void setDesc(Spanned spanned0) {
            this.desc = spanned0;
        }
    }

    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001A\u00020\u00032\b\u0010\u0004\u001A\u0004\u0018\u00010\u0005H\u0016J\u001A\u0010\u0006\u001A\u00020\u00072\u0006\u0010\b\u001A\u00020\t2\b\u0010\n\u001A\u0004\u0018\u00010\u000BH\u0016¨\u0006\f"}, d2 = {"net/daum/android/cafe/widget/errorlayout/ErrorLayoutType.INTERNAL_ERROR", "Lnet/daum/android/cafe/widget/errorlayout/ErrorLayoutType;", "setDesc", "", "desc", "Landroid/text/Spanned;", "createContent", "Landroid/view/View;", "context", "Landroid/content/Context;", "listener", "Landroid/view/View$OnClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class INTERNAL_ERROR extends ErrorLayoutType {
        public INTERNAL_ERROR(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public View createContent(Context context0, View.OnClickListener view$OnClickListener0) {
            return z.v(context0, "context", context0).addIcon(S0.ico_56_exception).addDescription(Z0.ErrorLayout_description_common_exception_dao).addRetryButton(view$OnClickListener0).build();
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public void setDesc(Spanned spanned0) {
        }
    }

    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001A\u00020\u00032\b\u0010\u0004\u001A\u0004\u0018\u00010\u0005H\u0016J\u001A\u0010\u0006\u001A\u00020\u00072\u0006\u0010\b\u001A\u00020\t2\b\u0010\n\u001A\u0004\u0018\u00010\u000BH\u0016¨\u0006\f"}, d2 = {"net/daum/android/cafe/widget/errorlayout/ErrorLayoutType.INTERNAL_ERROR_02", "Lnet/daum/android/cafe/widget/errorlayout/ErrorLayoutType;", "setDesc", "", "desc", "Landroid/text/Spanned;", "createContent", "Landroid/view/View;", "context", "Landroid/content/Context;", "listener", "Landroid/view/View$OnClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class INTERNAL_ERROR_02 extends ErrorLayoutType {
        public INTERNAL_ERROR_02(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public View createContent(Context context0, View.OnClickListener view$OnClickListener0) {
            return z.v(context0, "context", context0).addIcon(S0.ico_56_exception).addDescription(Z0.ErrorLayout_description_common_exception_dao).addRetryButton(view$OnClickListener0).build();
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public void setDesc(Spanned spanned0) {
        }
    }

    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u001A\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u00052\b\u0010\u0006\u001A\u0004\u0018\u00010\u0007H\u0016J\u0012\u0010\b\u001A\u00020\t2\b\u0010\n\u001A\u0004\u0018\u00010\u000BH\u0016¨\u0006\f"}, d2 = {"net/daum/android/cafe/widget/errorlayout/ErrorLayoutType.KEYWORD_LOAD_ERROR", "Lnet/daum/android/cafe/widget/errorlayout/ErrorLayoutType;", "createContent", "Landroid/view/View;", "context", "Landroid/content/Context;", "listener", "Landroid/view/View$OnClickListener;", "setDesc", "", "desc", "Landroid/text/Spanned;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class KEYWORD_LOAD_ERROR extends ErrorLayoutType {
        public KEYWORD_LOAD_ERROR(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public View createContent(Context context0, View.OnClickListener view$OnClickListener0) {
            return z.v(context0, "context", context0).addDescription(Z0.KEYWORD_LOAD_ERROR).addRetryButton(view$OnClickListener0).build();
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public void setDesc(Spanned spanned0) {
        }
    }

    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u001A\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u00052\b\u0010\u0006\u001A\u0004\u0018\u00010\u0007H\u0016J\u0012\u0010\b\u001A\u00020\t2\b\u0010\n\u001A\u0004\u0018\u00010\u000BH\u0016¨\u0006\f"}, d2 = {"net/daum/android/cafe/widget/errorlayout/ErrorLayoutType.KEYWORD_NOT_EXIST", "Lnet/daum/android/cafe/widget/errorlayout/ErrorLayoutType;", "createContent", "Landroid/view/View;", "context", "Landroid/content/Context;", "listener", "Landroid/view/View$OnClickListener;", "setDesc", "", "desc", "Landroid/text/Spanned;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class KEYWORD_NOT_EXIST extends ErrorLayoutType {
        public KEYWORD_NOT_EXIST(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public View createContent(Context context0, View.OnClickListener view$OnClickListener0) {
            return z.v(context0, "context", context0).addIcon(S0.ico_56_alarm).addDescription(Z0.KEYWORD_NOT_EXIST).build();
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public void setDesc(Spanned spanned0) {
        }
    }

    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001A\u00020\u00032\b\u0010\u0004\u001A\u0004\u0018\u00010\u0005H\u0016J\u001A\u0010\u0006\u001A\u00020\u00072\u0006\u0010\b\u001A\u00020\t2\b\u0010\n\u001A\u0004\u0018\u00010\u000BH\u0016¨\u0006\f"}, d2 = {"net/daum/android/cafe/widget/errorlayout/ErrorLayoutType.MCAFE_CAFE_RESTRICT", "Lnet/daum/android/cafe/widget/errorlayout/ErrorLayoutType;", "setDesc", "", "desc", "Landroid/text/Spanned;", "createContent", "Landroid/view/View;", "context", "Landroid/content/Context;", "listener", "Landroid/view/View$OnClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class MCAFE_CAFE_RESTRICT extends ErrorLayoutType {
        public MCAFE_CAFE_RESTRICT(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public View createContent(Context context0, View.OnClickListener view$OnClickListener0) {
            return d.a(z.v(context0, "context", context0).addIcon(S0.ico_56_exception), Z0.MCAFE_CAFE_RESTRICT, view$OnClickListener0);
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public void setDesc(Spanned spanned0) {
        }
    }

    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001A\u00020\u00032\b\u0010\u0004\u001A\u0004\u0018\u00010\u0005H\u0016J\u001A\u0010\u0006\u001A\u00020\u00072\u0006\u0010\b\u001A\u00020\t2\b\u0010\n\u001A\u0004\u0018\u00010\u000BH\u0016¨\u0006\f"}, d2 = {"net/daum/android/cafe/widget/errorlayout/ErrorLayoutType.MCAFE_CAFE_RESTRICT_NOT_SELECTABLE", "Lnet/daum/android/cafe/widget/errorlayout/ErrorLayoutType;", "setDesc", "", "desc", "Landroid/text/Spanned;", "createContent", "Landroid/view/View;", "context", "Landroid/content/Context;", "listener", "Landroid/view/View$OnClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class MCAFE_CAFE_RESTRICT_NOT_SELECTABLE extends ErrorLayoutType {
        public MCAFE_CAFE_RESTRICT_NOT_SELECTABLE(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public View createContent(Context context0, View.OnClickListener view$OnClickListener0) {
            return d.a(z.v(context0, "context", context0).addIcon(S0.ico_56_exception), Z0.MCAFE_CAFE_RESTRICT_NOT_SELECTABLE, view$OnClickListener0);
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public void setDesc(Spanned spanned0) {
        }
    }

    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001A\u00020\u00032\b\u0010\u0004\u001A\u0004\u0018\u00010\u0005H\u0016J\u001A\u0010\u0006\u001A\u00020\u00072\u0006\u0010\b\u001A\u00020\t2\b\u0010\n\u001A\u0004\u0018\u00010\u000BH\u0016¨\u0006\f"}, d2 = {"net/daum/android/cafe/widget/errorlayout/ErrorLayoutType.MCAFE_NOT_AUTHORIZED", "Lnet/daum/android/cafe/widget/errorlayout/ErrorLayoutType;", "setDesc", "", "desc", "Landroid/text/Spanned;", "createContent", "Landroid/view/View;", "context", "Landroid/content/Context;", "listener", "Landroid/view/View$OnClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class MCAFE_NOT_AUTHORIZED extends ErrorLayoutType {
        public MCAFE_NOT_AUTHORIZED(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public View createContent(Context context0, View.OnClickListener view$OnClickListener0) {
            return d.a(z.v(context0, "context", context0).addIcon(S0.ico_56_exception), Z0.MCAFE_NOT_AUTHORIZED, view$OnClickListener0);
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public void setDesc(Spanned spanned0) {
        }
    }

    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001A\u00020\u00032\b\u0010\u0004\u001A\u0004\u0018\u00010\u0005H\u0016J\u001A\u0010\u0006\u001A\u00020\u00072\u0006\u0010\b\u001A\u00020\t2\b\u0010\n\u001A\u0004\u0018\u00010\u000BH\u0016¨\u0006\f"}, d2 = {"net/daum/android/cafe/widget/errorlayout/ErrorLayoutType.MEMBER_NOT_EXIST", "Lnet/daum/android/cafe/widget/errorlayout/ErrorLayoutType;", "setDesc", "", "desc", "Landroid/text/Spanned;", "createContent", "Landroid/view/View;", "context", "Landroid/content/Context;", "listener", "Landroid/view/View$OnClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class MEMBER_NOT_EXIST extends ErrorLayoutType {
        public MEMBER_NOT_EXIST(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public View createContent(Context context0, View.OnClickListener view$OnClickListener0) {
            return d.a(z.v(context0, "context", context0).addIcon(S0.ico_56_exception), Z0.ErrorLayout_description_member_not_exist, view$OnClickListener0);
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public void setDesc(Spanned spanned0) {
        }
    }

    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001A\u00020\u00032\b\u0010\u0004\u001A\u0004\u0018\u00010\u0005H\u0016J\u001A\u0010\u0006\u001A\u00020\u00072\u0006\u0010\b\u001A\u00020\t2\b\u0010\n\u001A\u0004\u0018\u00010\u000BH\u0016¨\u0006\f"}, d2 = {"net/daum/android/cafe/widget/errorlayout/ErrorLayoutType.MEMBER_NOT_JOIN_MEMBER", "Lnet/daum/android/cafe/widget/errorlayout/ErrorLayoutType;", "setDesc", "", "desc", "Landroid/text/Spanned;", "createContent", "Landroid/view/View;", "context", "Landroid/content/Context;", "listener", "Landroid/view/View$OnClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class MEMBER_NOT_JOIN_MEMBER extends ErrorLayoutType {
        public MEMBER_NOT_JOIN_MEMBER(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public View createContent(Context context0, View.OnClickListener view$OnClickListener0) {
            return z.v(context0, "context", context0).addIcon(S0.ico_56_exception).addDescription(Z0.ErrorLayout_description_member_not_join_member).addJoinButton(view$OnClickListener0).build();
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public void setDesc(Spanned spanned0) {
        }
    }

    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001A\u00020\u00032\b\u0010\u0004\u001A\u0004\u0018\u00010\u0005H\u0016J\u001C\u0010\u0006\u001A\u0004\u0018\u00010\u00072\u0006\u0010\b\u001A\u00020\t2\b\u0010\n\u001A\u0004\u0018\u00010\u000BH\u0016¨\u0006\f"}, d2 = {"net/daum/android/cafe/widget/errorlayout/ErrorLayoutType.NONE", "Lnet/daum/android/cafe/widget/errorlayout/ErrorLayoutType;", "setDesc", "", "desc", "Landroid/text/Spanned;", "createContent", "Landroid/view/View;", "context", "Landroid/content/Context;", "listener", "Landroid/view/View$OnClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class NONE extends ErrorLayoutType {
        public NONE(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public View createContent(Context context0, View.OnClickListener view$OnClickListener0) {
            A.checkNotNullParameter(context0, "context");
            return null;
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public void setDesc(Spanned spanned0) {
        }
    }

    @Metadata(d1 = {"\u0000+\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0012\u0010\u0004\u001A\u00020\u00052\b\u0010\u0006\u001A\u0004\u0018\u00010\u0003H\u0016J\u001A\u0010\u0007\u001A\u00020\b2\u0006\u0010\t\u001A\u00020\n2\b\u0010\u000B\u001A\u0004\u0018\u00010\fH\u0016R\u0010\u0010\u0002\u001A\u0004\u0018\u00010\u0003X\u0082\u000E¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"net/daum/android/cafe/widget/errorlayout/ErrorLayoutType.NO_PERMISSION", "Lnet/daum/android/cafe/widget/errorlayout/ErrorLayoutType;", "_desc", "Landroid/text/Spanned;", "setDesc", "", "desc", "createContent", "Landroid/view/View;", "context", "Landroid/content/Context;", "listener", "Landroid/view/View$OnClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class NO_PERMISSION extends ErrorLayoutType {
        private Spanned _desc;

        public NO_PERMISSION(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public View createContent(Context context0, View.OnClickListener view$OnClickListener0) {
            c c0 = z.v(context0, "context", context0).addIcon(S0.ico_56_exception);
            if(net.daum.android.cafe.util.z.isNotEmpty(this._desc)) {
                Spanned spanned0 = this._desc;
                A.checkNotNull(spanned0);
                c0.addDescriptionWithText(spanned0);
                return c0.addBackButton(view$OnClickListener0).build();
            }
            c0.addDescription(Z0.ErrorLayout_description_no_permission);
            return c0.addBackButton(view$OnClickListener0).build();
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public void setDesc(Spanned spanned0) {
            this._desc = spanned0;
        }
    }

    @Metadata(d1 = {"\u0000+\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0012\u0010\u0004\u001A\u00020\u00052\b\u0010\u0006\u001A\u0004\u0018\u00010\u0003H\u0016J\u001A\u0010\u0007\u001A\u00020\b2\u0006\u0010\t\u001A\u00020\n2\b\u0010\u000B\u001A\u0004\u0018\u00010\fH\u0016R\u0010\u0010\u0002\u001A\u0004\u0018\u00010\u0003X\u0082\u000E¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"net/daum/android/cafe/widget/errorlayout/ErrorLayoutType.NO_PERMISSION_FOR_GUEST", "Lnet/daum/android/cafe/widget/errorlayout/ErrorLayoutType;", "_desc", "Landroid/text/Spanned;", "setDesc", "", "desc", "createContent", "Landroid/view/View;", "context", "Landroid/content/Context;", "listener", "Landroid/view/View$OnClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class NO_PERMISSION_FOR_GUEST extends ErrorLayoutType {
        private Spanned _desc;

        public NO_PERMISSION_FOR_GUEST(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public View createContent(Context context0, View.OnClickListener view$OnClickListener0) {
            c c0 = z.v(context0, "context", context0).addIcon(S0.ico_56_exception);
            if(net.daum.android.cafe.util.z.isNotEmpty(this._desc)) {
                Spanned spanned0 = this._desc;
                A.checkNotNull(spanned0);
                c0.addDescriptionWithText(spanned0);
                return c0.addJoinButton(view$OnClickListener0).build();
            }
            c0.addDescription(Z0.ErrorLayout_description_no_permission);
            return c0.addJoinButton(view$OnClickListener0).build();
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public void setDesc(Spanned spanned0) {
            this._desc = spanned0;
        }
    }

    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001A\u00020\u00032\b\u0010\u0004\u001A\u0004\u0018\u00010\u0005H\u0016J\u001A\u0010\u0006\u001A\u00020\u00072\u0006\u0010\b\u001A\u00020\t2\b\u0010\n\u001A\u0004\u0018\u00010\u000BH\u0016¨\u0006\f"}, d2 = {"net/daum/android/cafe/widget/errorlayout/ErrorLayoutType.NO_RESULT_FILTERED", "Lnet/daum/android/cafe/widget/errorlayout/ErrorLayoutType;", "setDesc", "", "desc", "Landroid/text/Spanned;", "createContent", "Landroid/view/View;", "context", "Landroid/content/Context;", "listener", "Landroid/view/View$OnClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class NO_RESULT_FILTERED extends ErrorLayoutType {
        public NO_RESULT_FILTERED(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public View createContent(Context context0, View.OnClickListener view$OnClickListener0) {
            return z.v(context0, "context", context0).addIcon(S0.ico_56_search).addDescription(Z0.ErrorLayout_description_no_result_filtered).build();
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public void setDesc(Spanned spanned0) {
        }
    }

    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001A\u00020\u00032\b\u0010\u0004\u001A\u0004\u0018\u00010\u0005H\u0016J\u001A\u0010\u0006\u001A\u00020\u00072\u0006\u0010\b\u001A\u00020\t2\b\u0010\n\u001A\u0004\u0018\u00010\u000BH\u0016¨\u0006\f"}, d2 = {"net/daum/android/cafe/widget/errorlayout/ErrorLayoutType.OCAFE_NO_LATEST_POST", "Lnet/daum/android/cafe/widget/errorlayout/ErrorLayoutType;", "setDesc", "", "desc", "Landroid/text/Spanned;", "createContent", "Landroid/view/View;", "context", "Landroid/content/Context;", "listener", "Landroid/view/View$OnClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class OCAFE_NO_LATEST_POST extends ErrorLayoutType {
        public OCAFE_NO_LATEST_POST(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public View createContent(Context context0, View.OnClickListener view$OnClickListener0) {
            return z.v(context0, "context", context0).addIcon(S0.ico_56_write).addDescription(Z0.ErrorLayout_description_no_new_article_please_create_new_article).addButton(T0.error_layout_button_write, Z0.write, view$OnClickListener0).build();
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public void setDesc(Spanned spanned0) {
        }
    }

    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001A\u00020\u00032\b\u0010\u0004\u001A\u0004\u0018\u00010\u0005H\u0016J\u001A\u0010\u0006\u001A\u00020\u00072\u0006\u0010\b\u001A\u00020\t2\b\u0010\n\u001A\u0004\u0018\u00010\u000BH\u0016¨\u0006\f"}, d2 = {"net/daum/android/cafe/widget/errorlayout/ErrorLayoutType.OCAFE_NO_POPULAR_ARTICLE", "Lnet/daum/android/cafe/widget/errorlayout/ErrorLayoutType;", "setDesc", "", "desc", "Landroid/text/Spanned;", "createContent", "Landroid/view/View;", "context", "Landroid/content/Context;", "listener", "Landroid/view/View$OnClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class OCAFE_NO_POPULAR_ARTICLE extends ErrorLayoutType {
        public OCAFE_NO_POPULAR_ARTICLE(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public View createContent(Context context0, View.OnClickListener view$OnClickListener0) {
            return z.v(context0, "context", context0).addIcon(S0.ico_56_write).addDescription(Z0.ErrorLayout_description_no_popular_article).build();
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public void setDesc(Spanned spanned0) {
        }
    }

    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001A\u00020\u00032\b\u0010\u0004\u001A\u0004\u0018\u00010\u0005H\u0016J\u001A\u0010\u0006\u001A\u00020\u00072\u0006\u0010\b\u001A\u00020\t2\b\u0010\n\u001A\u0004\u0018\u00010\u000BH\u0016¨\u0006\f"}, d2 = {"net/daum/android/cafe/widget/errorlayout/ErrorLayoutType.OCAFE_PROFILE_NO_BLOCKED_USER", "Lnet/daum/android/cafe/widget/errorlayout/ErrorLayoutType;", "setDesc", "", "desc", "Landroid/text/Spanned;", "createContent", "Landroid/view/View;", "context", "Landroid/content/Context;", "listener", "Landroid/view/View$OnClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class OCAFE_PROFILE_NO_BLOCKED_USER extends ErrorLayoutType {
        public OCAFE_PROFILE_NO_BLOCKED_USER(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public View createContent(Context context0, View.OnClickListener view$OnClickListener0) {
            return z.v(context0, "context", context0).addIcon(S0.ico_56_friend).addDescription(Z0.ErrorLayout_description_no_blocked_user).build();
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public void setDesc(Spanned spanned0) {
        }
    }

    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001A\u00020\u00032\b\u0010\u0004\u001A\u0004\u0018\u00010\u0005H\u0016J\u001A\u0010\u0006\u001A\u00020\u00072\u0006\u0010\b\u001A\u00020\t2\b\u0010\n\u001A\u0004\u0018\u00010\u000BH\u0016¨\u0006\f"}, d2 = {"net/daum/android/cafe/widget/errorlayout/ErrorLayoutType.OCAFE_PROFILE_NO_COMMENT", "Lnet/daum/android/cafe/widget/errorlayout/ErrorLayoutType;", "setDesc", "", "desc", "Landroid/text/Spanned;", "createContent", "Landroid/view/View;", "context", "Landroid/content/Context;", "listener", "Landroid/view/View$OnClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class OCAFE_PROFILE_NO_COMMENT extends ErrorLayoutType {
        public OCAFE_PROFILE_NO_COMMENT(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public View createContent(Context context0, View.OnClickListener view$OnClickListener0) {
            return z.v(context0, "context", context0).addIcon(S0.ico_56_write).addDescription(Z0.ErrorLayout_description_no_comment_user_profile).build();
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public void setDesc(Spanned spanned0) {
        }
    }

    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001A\u00020\u00032\b\u0010\u0004\u001A\u0004\u0018\u00010\u0005H\u0016J\u001A\u0010\u0006\u001A\u00020\u00072\u0006\u0010\b\u001A\u00020\t2\b\u0010\n\u001A\u0004\u0018\u00010\u000BH\u0016¨\u0006\f"}, d2 = {"net/daum/android/cafe/widget/errorlayout/ErrorLayoutType.OCAFE_PROFILE_NO_CREATED_TABLE", "Lnet/daum/android/cafe/widget/errorlayout/ErrorLayoutType;", "setDesc", "", "desc", "Landroid/text/Spanned;", "createContent", "Landroid/view/View;", "context", "Landroid/content/Context;", "listener", "Landroid/view/View$OnClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class OCAFE_PROFILE_NO_CREATED_TABLE extends ErrorLayoutType {
        public OCAFE_PROFILE_NO_CREATED_TABLE(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public View createContent(Context context0, View.OnClickListener view$OnClickListener0) {
            return z.v(context0, "context", context0).addIcon(S0.ico_56_table).addDescription(Z0.ErrorLayout_description_no_created_table).build();
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public void setDesc(Spanned spanned0) {
        }
    }

    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001A\u00020\u00032\b\u0010\u0004\u001A\u0004\u0018\u00010\u0005H\u0016J\u001A\u0010\u0006\u001A\u00020\u00072\u0006\u0010\b\u001A\u00020\t2\b\u0010\n\u001A\u0004\u0018\u00010\u000BH\u0016¨\u0006\f"}, d2 = {"net/daum/android/cafe/widget/errorlayout/ErrorLayoutType.OCAFE_PROFILE_NO_JOINED_TABLE", "Lnet/daum/android/cafe/widget/errorlayout/ErrorLayoutType;", "setDesc", "", "desc", "Landroid/text/Spanned;", "createContent", "Landroid/view/View;", "context", "Landroid/content/Context;", "listener", "Landroid/view/View$OnClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class OCAFE_PROFILE_NO_JOINED_TABLE extends ErrorLayoutType {
        public OCAFE_PROFILE_NO_JOINED_TABLE(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public View createContent(Context context0, View.OnClickListener view$OnClickListener0) {
            return z.v(context0, "context", context0).addIcon(S0.ico_56_table).addDescription(Z0.ErrorLayout_description_no_joined_table).build();
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public void setDesc(Spanned spanned0) {
        }
    }

    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001A\u00020\u00032\b\u0010\u0004\u001A\u0004\u0018\u00010\u0005H\u0016J\u001A\u0010\u0006\u001A\u00020\u00072\u0006\u0010\b\u001A\u00020\t2\b\u0010\n\u001A\u0004\u0018\u00010\u000BH\u0016¨\u0006\f"}, d2 = {"net/daum/android/cafe/widget/errorlayout/ErrorLayoutType.OCAFE_PROFILE_NO_POST", "Lnet/daum/android/cafe/widget/errorlayout/ErrorLayoutType;", "setDesc", "", "desc", "Landroid/text/Spanned;", "createContent", "Landroid/view/View;", "context", "Landroid/content/Context;", "listener", "Landroid/view/View$OnClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class OCAFE_PROFILE_NO_POST extends ErrorLayoutType {
        public OCAFE_PROFILE_NO_POST(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public View createContent(Context context0, View.OnClickListener view$OnClickListener0) {
            return z.v(context0, "context", context0).addIcon(S0.ico_56_write).addDescription(Z0.ErrorLayout_description_no_post_user_profile).build();
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public void setDesc(Spanned spanned0) {
        }
    }

    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001A\u00020\u00032\b\u0010\u0004\u001A\u0004\u0018\u00010\u0005H\u0016J\u001A\u0010\u0006\u001A\u00020\u00072\u0006\u0010\b\u001A\u00020\t2\b\u0010\n\u001A\u0004\u0018\u00010\u000BH\u0016¨\u0006\f"}, d2 = {"net/daum/android/cafe/widget/errorlayout/ErrorLayoutType.OPENCAHT_EMPTY_LIST", "Lnet/daum/android/cafe/widget/errorlayout/ErrorLayoutType;", "setDesc", "", "desc", "Landroid/text/Spanned;", "createContent", "Landroid/view/View;", "context", "Landroid/content/Context;", "listener", "Landroid/view/View$OnClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class OPENCAHT_EMPTY_LIST extends ErrorLayoutType {
        public OPENCAHT_EMPTY_LIST(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public View createContent(Context context0, View.OnClickListener view$OnClickListener0) {
            return z.v(context0, "context", context0).addIcon(S0.ico_56_chating).addDescription(Z0.open_chat_list_empty_description).addReLoadButton(view$OnClickListener0).build();
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public void setDesc(Spanned spanned0) {
        }
    }

    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001A\u00020\u00032\b\u0010\u0004\u001A\u0004\u0018\u00010\u0005H\u0016J\u001A\u0010\u0006\u001A\u00020\u00072\u0006\u0010\b\u001A\u00020\t2\b\u0010\n\u001A\u0004\u0018\u00010\u000BH\u0016¨\u0006\f"}, d2 = {"net/daum/android/cafe/widget/errorlayout/ErrorLayoutType.OPENCAHT_LOAD_ERROR", "Lnet/daum/android/cafe/widget/errorlayout/ErrorLayoutType;", "setDesc", "", "desc", "Landroid/text/Spanned;", "createContent", "Landroid/view/View;", "context", "Landroid/content/Context;", "listener", "Landroid/view/View$OnClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class OPENCAHT_LOAD_ERROR extends ErrorLayoutType {
        public OPENCAHT_LOAD_ERROR(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public View createContent(Context context0, View.OnClickListener view$OnClickListener0) {
            return z.v(context0, "context", context0).addIcon(S0.ico_56_exception).addDescription(Z0.open_chat_list_error_cannot_load_list).addRetryButton(view$OnClickListener0).build();
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public void setDesc(Spanned spanned0) {
        }
    }

    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001A\u00020\u00032\b\u0010\u0004\u001A\u0004\u0018\u00010\u0005H\u0016J\u001A\u0010\u0006\u001A\u00020\u00072\u0006\u0010\b\u001A\u00020\t2\b\u0010\n\u001A\u0004\u0018\u00010\u000BH\u0016¨\u0006\f"}, d2 = {"net/daum/android/cafe/widget/errorlayout/ErrorLayoutType.OTABLE_POST_NOT_FOUND", "Lnet/daum/android/cafe/widget/errorlayout/ErrorLayoutType;", "setDesc", "", "desc", "Landroid/text/Spanned;", "createContent", "Landroid/view/View;", "context", "Landroid/content/Context;", "listener", "Landroid/view/View$OnClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class OTABLE_POST_NOT_FOUND extends ErrorLayoutType {
        public OTABLE_POST_NOT_FOUND(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public View createContent(Context context0, View.OnClickListener view$OnClickListener0) {
            return z.v(context0, "context", context0).addDescription(Z0.ocafe_error_message_for_post_not_found).build();
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public void setDesc(Spanned spanned0) {
        }
    }

    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001A\u00020\u00032\b\u0010\u0004\u001A\u0004\u0018\u00010\u0005H\u0016J\u001A\u0010\u0006\u001A\u00020\u00072\u0006\u0010\b\u001A\u00020\t2\b\u0010\n\u001A\u0004\u0018\u00010\u000BH\u0016¨\u0006\f"}, d2 = {"net/daum/android/cafe/widget/errorlayout/ErrorLayoutType.OTABLE_RESTRICTED_POST_BY_ADMIN", "Lnet/daum/android/cafe/widget/errorlayout/ErrorLayoutType;", "setDesc", "", "desc", "Landroid/text/Spanned;", "createContent", "Landroid/view/View;", "context", "Landroid/content/Context;", "listener", "Landroid/view/View$OnClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class OTABLE_RESTRICTED_POST_BY_ADMIN extends ErrorLayoutType {
        public OTABLE_RESTRICTED_POST_BY_ADMIN(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public View createContent(Context context0, View.OnClickListener view$OnClickListener0) {
            return z.v(context0, "context", context0).addIcon(S0.ico_56_exception).addDescription(Z0.ErrorLayout_description_desc_restricted_post_by_admin).addMoreContentButton(view$OnClickListener0).build();
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public void setDesc(Spanned spanned0) {
        }
    }

    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001A\u00020\u00032\b\u0010\u0004\u001A\u0004\u0018\u00010\u0005H\u0016J\u001A\u0010\u0006\u001A\u00020\u00072\u0006\u0010\b\u001A\u00020\t2\b\u0010\n\u001A\u0004\u0018\u00010\u000BH\u0016¨\u0006\f"}, d2 = {"net/daum/android/cafe/widget/errorlayout/ErrorLayoutType.OTABLE_RESTRICTED_POST_BY_TEMP", "Lnet/daum/android/cafe/widget/errorlayout/ErrorLayoutType;", "setDesc", "", "desc", "Landroid/text/Spanned;", "createContent", "Landroid/view/View;", "context", "Landroid/content/Context;", "listener", "Landroid/view/View$OnClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class OTABLE_RESTRICTED_POST_BY_TEMP extends ErrorLayoutType {
        public OTABLE_RESTRICTED_POST_BY_TEMP(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public View createContent(Context context0, View.OnClickListener view$OnClickListener0) {
            return z.v(context0, "context", context0).addIcon(S0.ico_56_exception).addDescription(Z0.ErrorLayout_description_desc_restricted_post_by_temp).addMoreContentButton(view$OnClickListener0).build();
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public void setDesc(Spanned spanned0) {
        }
    }

    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001A\u00020\u00032\b\u0010\u0004\u001A\u0004\u0018\u00010\u0005H\u0016J\u001A\u0010\u0006\u001A\u00020\u00072\u0006\u0010\b\u001A\u00020\t2\b\u0010\n\u001A\u0004\u0018\u00010\u000BH\u0016¨\u0006\f"}, d2 = {"net/daum/android/cafe/widget/errorlayout/ErrorLayoutType.OTABLE_RESTRICTED_TABLE_BY_ADMIN", "Lnet/daum/android/cafe/widget/errorlayout/ErrorLayoutType;", "setDesc", "", "desc", "Landroid/text/Spanned;", "createContent", "Landroid/view/View;", "context", "Landroid/content/Context;", "listener", "Landroid/view/View$OnClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class OTABLE_RESTRICTED_TABLE_BY_ADMIN extends ErrorLayoutType {
        public OTABLE_RESTRICTED_TABLE_BY_ADMIN(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public View createContent(Context context0, View.OnClickListener view$OnClickListener0) {
            return z.v(context0, "context", context0).addIcon(S0.ico_56_exception).addDescription(Z0.ErrorLayout_description_desc_restricted_table_by_admin).addMoreContentButton(view$OnClickListener0).build();
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public void setDesc(Spanned spanned0) {
        }
    }

    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001A\u00020\u00032\b\u0010\u0004\u001A\u0004\u0018\u00010\u0005H\u0016J\u001A\u0010\u0006\u001A\u00020\u00072\u0006\u0010\b\u001A\u00020\t2\b\u0010\n\u001A\u0004\u0018\u00010\u000BH\u0016¨\u0006\f"}, d2 = {"net/daum/android/cafe/widget/errorlayout/ErrorLayoutType.OTABLE_RESTRICTED_TABLE_BY_TEMP", "Lnet/daum/android/cafe/widget/errorlayout/ErrorLayoutType;", "setDesc", "", "desc", "Landroid/text/Spanned;", "createContent", "Landroid/view/View;", "context", "Landroid/content/Context;", "listener", "Landroid/view/View$OnClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class OTABLE_RESTRICTED_TABLE_BY_TEMP extends ErrorLayoutType {
        public OTABLE_RESTRICTED_TABLE_BY_TEMP(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public View createContent(Context context0, View.OnClickListener view$OnClickListener0) {
            return z.v(context0, "context", context0).addIcon(S0.ico_56_exception).addDescription(Z0.ErrorLayout_description_desc_restricted_table_by_temp).addMoreContentButton(view$OnClickListener0).build();
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public void setDesc(Spanned spanned0) {
        }
    }

    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001A\u00020\u00032\b\u0010\u0004\u001A\u0004\u0018\u00010\u0005H\u0016J\u001A\u0010\u0006\u001A\u00020\u00072\u0006\u0010\b\u001A\u00020\t2\b\u0010\n\u001A\u0004\u0018\u00010\u000BH\u0016¨\u0006\f"}, d2 = {"net/daum/android/cafe/widget/errorlayout/ErrorLayoutType.OTABLE_SUSPEND_PROFILE_LIST_EMPTY", "Lnet/daum/android/cafe/widget/errorlayout/ErrorLayoutType;", "setDesc", "", "desc", "Landroid/text/Spanned;", "createContent", "Landroid/view/View;", "context", "Landroid/content/Context;", "listener", "Landroid/view/View$OnClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class OTABLE_SUSPEND_PROFILE_LIST_EMPTY extends ErrorLayoutType {
        public OTABLE_SUSPEND_PROFILE_LIST_EMPTY(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public View createContent(Context context0, View.OnClickListener view$OnClickListener0) {
            return z.v(context0, "context", context0).addIcon(S0.ico_56_friend).addDescription(Z0.ocafe_error_message_for_empty_suspend_profile_list).build();
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public void setDesc(Spanned spanned0) {
        }
    }

    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001A\u00020\u00032\b\u0010\u0004\u001A\u0004\u0018\u00010\u0005H\u0016J\u001A\u0010\u0006\u001A\u00020\u00072\u0006\u0010\b\u001A\u00020\t2\b\u0010\n\u001A\u0004\u0018\u00010\u000BH\u0016¨\u0006\f"}, d2 = {"net/daum/android/cafe/widget/errorlayout/ErrorLayoutType.OTABLE_WRITE_SELECT", "Lnet/daum/android/cafe/widget/errorlayout/ErrorLayoutType;", "setDesc", "", "desc", "Landroid/text/Spanned;", "createContent", "Landroid/view/View;", "context", "Landroid/content/Context;", "listener", "Landroid/view/View$OnClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class OTABLE_WRITE_SELECT extends ErrorLayoutType {
        public OTABLE_WRITE_SELECT(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public View createContent(Context context0, View.OnClickListener view$OnClickListener0) {
            return z.v(context0, "context", context0).addDescription(Z0.ErrorLayout_description_otable_write_select).build();
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public void setDesc(Spanned spanned0) {
        }
    }

    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001A\u00020\u00032\b\u0010\u0004\u001A\u0004\u0018\u00010\u0005H\u0016J\u001A\u0010\u0006\u001A\u00020\u00072\u0006\u0010\b\u001A\u00020\t2\b\u0010\n\u001A\u0004\u0018\u00010\u000BH\u0016¨\u0006\f"}, d2 = {"net/daum/android/cafe/widget/errorlayout/ErrorLayoutType.POPULAR_ARTICLE_NO_PERMISSION", "Lnet/daum/android/cafe/widget/errorlayout/ErrorLayoutType;", "setDesc", "", "desc", "Landroid/text/Spanned;", "createContent", "Landroid/view/View;", "context", "Landroid/content/Context;", "listener", "Landroid/view/View$OnClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class POPULAR_ARTICLE_NO_PERMISSION extends ErrorLayoutType {
        public POPULAR_ARTICLE_NO_PERMISSION(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public View createContent(Context context0, View.OnClickListener view$OnClickListener0) {
            return z.v(context0, "context", context0).addDescription(Z0.ErrorLayout_description_popular_no_permission).addJoinButton(view$OnClickListener0).build();
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public void setDesc(Spanned spanned0) {
        }
    }

    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001A\u00020\u00032\b\u0010\u0004\u001A\u0004\u0018\u00010\u0005H\u0016J\u001A\u0010\u0006\u001A\u00020\u00072\u0006\u0010\b\u001A\u00020\t2\b\u0010\n\u001A\u0004\u0018\u00010\u000BH\u0016¨\u0006\f"}, d2 = {"net/daum/android/cafe/widget/errorlayout/ErrorLayoutType.SEARCH_CONTENT_BAD_NETWORK", "Lnet/daum/android/cafe/widget/errorlayout/ErrorLayoutType;", "setDesc", "", "desc", "Landroid/text/Spanned;", "createContent", "Landroid/view/View;", "context", "Landroid/content/Context;", "listener", "Landroid/view/View$OnClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class SEARCH_CONTENT_BAD_NETWORK extends ErrorLayoutType {
        public SEARCH_CONTENT_BAD_NETWORK(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public View createContent(Context context0, View.OnClickListener view$OnClickListener0) {
            return z.v(context0, "context", context0).addIcon(S0.ico_56_exception).addDescription(Z0.ErrorLayout_description_bad_network).addReLoadButton(view$OnClickListener0).build();
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public void setDesc(Spanned spanned0) {
        }
    }

    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001A\u00020\u00032\b\u0010\u0004\u001A\u0004\u0018\u00010\u0005H\u0016J\u001A\u0010\u0006\u001A\u00020\u00072\u0006\u0010\b\u001A\u00020\t2\b\u0010\n\u001A\u0004\u0018\u00010\u000BH\u0016¨\u0006\f"}, d2 = {"net/daum/android/cafe/widget/errorlayout/ErrorLayoutType.SELECTABLE_BOARD_NOT_EXIST", "Lnet/daum/android/cafe/widget/errorlayout/ErrorLayoutType;", "setDesc", "", "desc", "Landroid/text/Spanned;", "createContent", "Landroid/view/View;", "context", "Landroid/content/Context;", "listener", "Landroid/view/View$OnClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class SELECTABLE_BOARD_NOT_EXIST extends ErrorLayoutType {
        public SELECTABLE_BOARD_NOT_EXIST(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public View createContent(Context context0, View.OnClickListener view$OnClickListener0) {
            return d.a(z.v(context0, "context", context0).addIcon(S0.ico_56_exception), Z0.ErrorLayout_description_has_not_selectable_board, view$OnClickListener0);
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public void setDesc(Spanned spanned0) {
        }
    }

    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u001A\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u00052\b\u0010\u0006\u001A\u0004\u0018\u00010\u0007H\u0016J\u0012\u0010\b\u001A\u00020\t2\b\u0010\n\u001A\u0004\u0018\u00010\u000BH\u0016¨\u0006\f"}, d2 = {"net/daum/android/cafe/widget/errorlayout/ErrorLayoutType.SUBSCRIBE_NOT_EXIST", "Lnet/daum/android/cafe/widget/errorlayout/ErrorLayoutType;", "createContent", "Landroid/view/View;", "context", "Landroid/content/Context;", "listener", "Landroid/view/View$OnClickListener;", "setDesc", "", "desc", "Landroid/text/Spanned;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class SUBSCRIBE_NOT_EXIST extends ErrorLayoutType {
        public SUBSCRIBE_NOT_EXIST(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public View createContent(Context context0, View.OnClickListener view$OnClickListener0) {
            return c.addDescriptionWithOption$default(z.v(context0, "context", context0).addIcon(S0.img_howto_feed), Z0.ErrorLayout_description_subscribe_not_exist, Q0.type_1, 15.0f, 0, 8, null).addDescriptionWithOption(Z0.ErrorLayout_description_subscribe_not_exist_desc, Q0.type_3, 13.0f, 4).build();
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public void setDesc(Spanned spanned0) {
        }
    }

    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001A\u00020\u00032\b\u0010\u0004\u001A\u0004\u0018\u00010\u0005H\u0016J\u001A\u0010\u0006\u001A\u00020\u00072\u0006\u0010\b\u001A\u00020\t2\b\u0010\n\u001A\u0004\u0018\u00010\u000BH\u0016¨\u0006\f"}, d2 = {"net/daum/android/cafe/widget/errorlayout/ErrorLayoutType.UNKNOWN", "Lnet/daum/android/cafe/widget/errorlayout/ErrorLayoutType;", "setDesc", "", "desc", "Landroid/text/Spanned;", "createContent", "Landroid/view/View;", "context", "Landroid/content/Context;", "listener", "Landroid/view/View$OnClickListener;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class UNKNOWN extends ErrorLayoutType {
        public UNKNOWN(String s, int v) {
            super(s, v, null);
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public View createContent(Context context0, View.OnClickListener view$OnClickListener0) {
            return z.v(context0, "context", context0).addIcon(S0.ico_56_exception).addDescription(Z0.ErrorLayout_description_unknown).addRetryButton(view$OnClickListener0).build();
        }

        @Override  // net.daum.android.cafe.widget.errorlayout.ErrorLayoutType
        public void setDesc(Spanned spanned0) {
        }
    }

    private static final a $ENTRIES;
    private static final ErrorLayoutType[] $VALUES;
    public static final enum ErrorLayoutType ALARM_KEYWORD_NOT_EXIST;
    public static final enum ErrorLayoutType API_RESULT_CONTENT_TYPE_EXCEPTION;
    public static final enum ErrorLayoutType API_RESULT_EXCEPTION;
    public static final enum ErrorLayoutType API_RESULT_EXCEPTION_NOT_LOGINED;
    public static final enum ErrorLayoutType API_RESULT_JSON_PARSE_EXCEPTION;
    public static final enum ErrorLayoutType APPLY_ARTICLE_DELETED;
    public static final enum ErrorLayoutType APPLY_BOARD_DELETED;
    public static final enum ErrorLayoutType APPLY_BOARD_NEED_PERMISSION;
    public static final enum ErrorLayoutType APPLY_DUPLICATED;
    public static final enum ErrorLayoutType APPLY_WRITE_OVER_WRITE_PERIOD;
    public static final enum ErrorLayoutType ARTICLE_ADMIN_DEL_IM;
    public static final enum ErrorLayoutType ARTICLE_BLOCKED;
    public static final enum ErrorLayoutType ARTICLE_NOT_EXIST;
    public static final enum ErrorLayoutType ARTICLE_NO_PERMISSION;
    public static final enum ErrorLayoutType BAD_NETWORK;
    public static final enum ErrorLayoutType BOARD_BLOCKED;
    public static final enum ErrorLayoutType BOARD_NOT_VALID;
    public static final enum ErrorLayoutType BOOKMARK_LOAD_ERROR;
    public static final enum ErrorLayoutType BOOKMARK_TAG_FILTER_LOAD_ERROR;
    public static final enum ErrorLayoutType CAFE_BAN;
    public static final enum ErrorLayoutType CAFE_INSPECT;
    public static final enum ErrorLayoutType CAFE_NON_PUBLIC;
    public static final enum ErrorLayoutType CAFE_NOT_EXIST;
    public static final enum ErrorLayoutType CAFE_STOP;
    public static final enum ErrorLayoutType CAFE_STOP_NOT_SELECTABLE;
    public static final enum ErrorLayoutType COMMENT_NOT_EXIST;
    public static final e Companion;
    public static final enum ErrorLayoutType DRAFT_LIST_LOAD_ERROR;
    public static final enum ErrorLayoutType EMPTY_ARTICLE;
    public static final enum ErrorLayoutType EMPTY_All_ARTICLE;
    public static final enum ErrorLayoutType EMPTY_BLOCK;
    public static final enum ErrorLayoutType EMPTY_BOARD;
    public static final enum ErrorLayoutType EMPTY_CHAT_BLOCK_CAFE;
    public static final enum ErrorLayoutType EMPTY_CHAT_BLOCK_USER;
    public static final enum ErrorLayoutType EMPTY_COMMENT;
    public static final enum ErrorLayoutType EMPTY_COMMENTED_ARTICLE;
    public static final enum ErrorLayoutType EMPTY_DRAFT_ARTICLE;
    public static final enum ErrorLayoutType EMPTY_FANMAGAZINE_BOARD;
    public static final enum ErrorLayoutType EMPTY_FOLLOWER;
    public static final enum ErrorLayoutType EMPTY_FOLLOWING;
    public static final enum ErrorLayoutType EMPTY_MANAGE_ARTICLE;
    public static final enum ErrorLayoutType EMPTY_MY_CAFE;
    public static final enum ErrorLayoutType EMPTY_MY_CAFE_APPHOME;
    public static final enum ErrorLayoutType EMPTY_MY_FAV_BOARD_APPHOME;
    public static final enum ErrorLayoutType EMPTY_NOTICE_CAFE_ACTION;
    public static final enum ErrorLayoutType EMPTY_NOTICE_CHAT;
    public static final enum ErrorLayoutType EMPTY_NOTICE_NEW_ARTICLE;
    public static final enum ErrorLayoutType EMPTY_NOTICE_OCAFE_ACTION;
    public static final enum ErrorLayoutType EMPTY_SHOT_RECENT_QUERY;
    public static final enum ErrorLayoutType EMPTY_SHOT_SEARCH;
    public static final enum ErrorLayoutType FAVBOARD_NOT_EXIST;
    public static final enum ErrorLayoutType FAVCAFE_NOT_EXIST;
    public static final enum ErrorLayoutType HOTPLY_NOT_EXIST;
    public static final enum ErrorLayoutType HOTPLY_NOT_JOINED_ANY_CAFE;
    public static final enum ErrorLayoutType INTEREST_FEED_LIST_LOAD_ERROR;
    public static final enum ErrorLayoutType INTEREST_FEED_LIST_NOT_EXIST;
    public static final enum ErrorLayoutType INTERNAL;
    public static final enum ErrorLayoutType INTERNAL_ERROR;
    public static final enum ErrorLayoutType INTERNAL_ERROR_02;
    public static final enum ErrorLayoutType KEYWORD_LOAD_ERROR;
    public static final enum ErrorLayoutType KEYWORD_NOT_EXIST;
    public static final enum ErrorLayoutType MCAFE_CAFE_RESTRICT;
    public static final enum ErrorLayoutType MCAFE_CAFE_RESTRICT_NOT_SELECTABLE;
    public static final enum ErrorLayoutType MCAFE_NOT_AUTHORIZED;
    public static final enum ErrorLayoutType MEMBER_NOT_EXIST;
    public static final enum ErrorLayoutType MEMBER_NOT_JOIN_MEMBER;
    public static final enum ErrorLayoutType NONE;
    public static final enum ErrorLayoutType NO_PERMISSION;
    public static final enum ErrorLayoutType NO_PERMISSION_FOR_GUEST;
    public static final enum ErrorLayoutType NO_RESULT_FILTERED;
    public static final enum ErrorLayoutType OCAFE_NO_LATEST_POST;
    public static final enum ErrorLayoutType OCAFE_NO_POPULAR_ARTICLE;
    public static final enum ErrorLayoutType OCAFE_PROFILE_NO_BLOCKED_USER;
    public static final enum ErrorLayoutType OCAFE_PROFILE_NO_COMMENT;
    public static final enum ErrorLayoutType OCAFE_PROFILE_NO_CREATED_TABLE;
    public static final enum ErrorLayoutType OCAFE_PROFILE_NO_JOINED_TABLE;
    public static final enum ErrorLayoutType OCAFE_PROFILE_NO_POST;
    public static final enum ErrorLayoutType OPENCAHT_EMPTY_LIST;
    public static final enum ErrorLayoutType OPENCAHT_LOAD_ERROR;
    public static final enum ErrorLayoutType OTABLE_POST_NOT_FOUND;
    public static final enum ErrorLayoutType OTABLE_RESTRICTED_POST_BY_ADMIN;
    public static final enum ErrorLayoutType OTABLE_RESTRICTED_POST_BY_TEMP;
    public static final enum ErrorLayoutType OTABLE_RESTRICTED_TABLE_BY_ADMIN;
    public static final enum ErrorLayoutType OTABLE_RESTRICTED_TABLE_BY_TEMP;
    public static final enum ErrorLayoutType OTABLE_SUSPEND_PROFILE_LIST_EMPTY;
    public static final enum ErrorLayoutType OTABLE_WRITE_SELECT;
    public static final enum ErrorLayoutType POPULAR_ARTICLE_NO_PERMISSION;
    public static final enum ErrorLayoutType SEARCH_CONTENT_BAD_NETWORK;
    public static final enum ErrorLayoutType SELECTABLE_BOARD_NOT_EXIST;
    public static final enum ErrorLayoutType SUBSCRIBE_NOT_EXIST;
    public static final enum ErrorLayoutType UNKNOWN;

    private static final ErrorLayoutType[] $values() [...] // Inlined contents

    static {
        ErrorLayoutType.NONE = new NONE("NONE", 0);
        ErrorLayoutType.EMPTY_MY_CAFE = new EMPTY_MY_CAFE("EMPTY_MY_CAFE", 1);
        ErrorLayoutType.EMPTY_MY_CAFE_APPHOME = new EMPTY_MY_CAFE_APPHOME("EMPTY_MY_CAFE_APPHOME", 2);
        ErrorLayoutType.EMPTY_MY_FAV_BOARD_APPHOME = new EMPTY_MY_FAV_BOARD_APPHOME("EMPTY_MY_FAV_BOARD_APPHOME", 3);
        ErrorLayoutType.EMPTY_NOTICE_CAFE_ACTION = new EMPTY_NOTICE_CAFE_ACTION("EMPTY_NOTICE_CAFE_ACTION", 4);
        ErrorLayoutType.EMPTY_NOTICE_OCAFE_ACTION = new EMPTY_NOTICE_OCAFE_ACTION("EMPTY_NOTICE_OCAFE_ACTION", 5);
        ErrorLayoutType.EMPTY_NOTICE_NEW_ARTICLE = new EMPTY_NOTICE_NEW_ARTICLE("EMPTY_NOTICE_NEW_ARTICLE", 6);
        ErrorLayoutType.EMPTY_NOTICE_CHAT = new EMPTY_NOTICE_CHAT("EMPTY_NOTICE_CHAT", 7);
        ErrorLayoutType.EMPTY_CHAT_BLOCK_USER = new EMPTY_CHAT_BLOCK_USER("EMPTY_CHAT_BLOCK_USER", 8);
        ErrorLayoutType.EMPTY_CHAT_BLOCK_CAFE = new EMPTY_CHAT_BLOCK_CAFE("EMPTY_CHAT_BLOCK_CAFE", 9);
        ErrorLayoutType.EMPTY_ARTICLE = new EMPTY_ARTICLE("EMPTY_ARTICLE", 10);
        ErrorLayoutType.EMPTY_BOARD = new EMPTY_BOARD("EMPTY_BOARD", 11);
        ErrorLayoutType.EMPTY_FANMAGAZINE_BOARD = new EMPTY_FANMAGAZINE_BOARD("EMPTY_FANMAGAZINE_BOARD", 12);
        ErrorLayoutType.EMPTY_COMMENT = new EMPTY_COMMENT("EMPTY_COMMENT", 13);
        ErrorLayoutType.EMPTY_COMMENTED_ARTICLE = new EMPTY_COMMENTED_ARTICLE("EMPTY_COMMENTED_ARTICLE", 14);
        ErrorLayoutType.EMPTY_All_ARTICLE = new EMPTY_All_ARTICLE("EMPTY_All_ARTICLE", 15);
        ErrorLayoutType.EMPTY_FOLLOWING = new EMPTY_FOLLOWING("EMPTY_FOLLOWING", 16);
        ErrorLayoutType.EMPTY_FOLLOWER = new EMPTY_FOLLOWER("EMPTY_FOLLOWER", 17);
        ErrorLayoutType.EMPTY_BLOCK = new EMPTY_BLOCK("EMPTY_BLOCK", 18);
        ErrorLayoutType.EMPTY_DRAFT_ARTICLE = new EMPTY_DRAFT_ARTICLE("EMPTY_DRAFT_ARTICLE", 19);
        ErrorLayoutType.EMPTY_SHOT_SEARCH = new EMPTY_SHOT_SEARCH("EMPTY_SHOT_SEARCH", 20);
        ErrorLayoutType.EMPTY_SHOT_RECENT_QUERY = new EMPTY_SHOT_RECENT_QUERY("EMPTY_SHOT_RECENT_QUERY", 21);
        ErrorLayoutType.DRAFT_LIST_LOAD_ERROR = new DRAFT_LIST_LOAD_ERROR("DRAFT_LIST_LOAD_ERROR", 22);
        ErrorLayoutType.EMPTY_MANAGE_ARTICLE = new EMPTY_MANAGE_ARTICLE("EMPTY_MANAGE_ARTICLE", 23);
        ErrorLayoutType.NO_RESULT_FILTERED = new NO_RESULT_FILTERED("NO_RESULT_FILTERED", 24);
        ErrorLayoutType.CAFE_NOT_EXIST = new CAFE_NOT_EXIST("CAFE_NOT_EXIST", 25);
        ErrorLayoutType.MCAFE_NOT_AUTHORIZED = new MCAFE_NOT_AUTHORIZED("MCAFE_NOT_AUTHORIZED", 26);
        ErrorLayoutType.MCAFE_CAFE_RESTRICT = new MCAFE_CAFE_RESTRICT("MCAFE_CAFE_RESTRICT", 27);
        ErrorLayoutType.MCAFE_CAFE_RESTRICT_NOT_SELECTABLE = new MCAFE_CAFE_RESTRICT_NOT_SELECTABLE("MCAFE_CAFE_RESTRICT_NOT_SELECTABLE", 28);
        ErrorLayoutType.CAFE_NON_PUBLIC = new CAFE_NON_PUBLIC("CAFE_NON_PUBLIC", 29);
        ErrorLayoutType.CAFE_INSPECT = new CAFE_INSPECT("CAFE_INSPECT", 30);
        ErrorLayoutType.CAFE_STOP = new CAFE_STOP("CAFE_STOP", 0x1F);
        ErrorLayoutType.CAFE_STOP_NOT_SELECTABLE = new CAFE_STOP_NOT_SELECTABLE("CAFE_STOP_NOT_SELECTABLE", 0x20);
        ErrorLayoutType.CAFE_BAN = new CAFE_BAN("CAFE_BAN", 33);
        ErrorLayoutType.FAVCAFE_NOT_EXIST = new FAVCAFE_NOT_EXIST("FAVCAFE_NOT_EXIST", 34);
        ErrorLayoutType.FAVBOARD_NOT_EXIST = new FAVBOARD_NOT_EXIST("FAVBOARD_NOT_EXIST", 35);
        ErrorLayoutType.SELECTABLE_BOARD_NOT_EXIST = new SELECTABLE_BOARD_NOT_EXIST("SELECTABLE_BOARD_NOT_EXIST", 36);
        ErrorLayoutType.BOARD_NOT_VALID = new BOARD_NOT_VALID("BOARD_NOT_VALID", 37);
        ErrorLayoutType.BOARD_BLOCKED = new BOARD_BLOCKED("BOARD_BLOCKED", 38);
        ErrorLayoutType.ARTICLE_NOT_EXIST = new ARTICLE_NOT_EXIST("ARTICLE_NOT_EXIST", 39);
        ErrorLayoutType.ARTICLE_NO_PERMISSION = new ARTICLE_NO_PERMISSION("ARTICLE_NO_PERMISSION", 40);
        ErrorLayoutType.POPULAR_ARTICLE_NO_PERMISSION = new POPULAR_ARTICLE_NO_PERMISSION("POPULAR_ARTICLE_NO_PERMISSION", 41);
        ErrorLayoutType.ARTICLE_BLOCKED = new ARTICLE_BLOCKED("ARTICLE_BLOCKED", 42);
        ErrorLayoutType.COMMENT_NOT_EXIST = new COMMENT_NOT_EXIST("COMMENT_NOT_EXIST", 43);
        ErrorLayoutType.MEMBER_NOT_JOIN_MEMBER = new MEMBER_NOT_JOIN_MEMBER("MEMBER_NOT_JOIN_MEMBER", 44);
        ErrorLayoutType.MEMBER_NOT_EXIST = new MEMBER_NOT_EXIST("MEMBER_NOT_EXIST", 45);
        ErrorLayoutType.NO_PERMISSION = new NO_PERMISSION("NO_PERMISSION", 46);
        ErrorLayoutType.NO_PERMISSION_FOR_GUEST = new NO_PERMISSION_FOR_GUEST("NO_PERMISSION_FOR_GUEST", 0x2F);
        ErrorLayoutType.UNKNOWN = new UNKNOWN("UNKNOWN", 0x30);
        ErrorLayoutType.INTERNAL = new INTERNAL("INTERNAL", 49);
        ErrorLayoutType.BAD_NETWORK = new BAD_NETWORK("BAD_NETWORK", 50);
        ErrorLayoutType.SEARCH_CONTENT_BAD_NETWORK = new SEARCH_CONTENT_BAD_NETWORK("SEARCH_CONTENT_BAD_NETWORK", 51);
        ErrorLayoutType.INTERNAL_ERROR = new INTERNAL_ERROR("INTERNAL_ERROR", 52);
        ErrorLayoutType.INTERNAL_ERROR_02 = new INTERNAL_ERROR_02("INTERNAL_ERROR_02", 53);
        ErrorLayoutType.ARTICLE_ADMIN_DEL_IM = new ARTICLE_ADMIN_DEL_IM("ARTICLE_ADMIN_DEL_IM", 54);
        ErrorLayoutType.API_RESULT_EXCEPTION = new API_RESULT_EXCEPTION("API_RESULT_EXCEPTION", 55);
        ErrorLayoutType.API_RESULT_CONTENT_TYPE_EXCEPTION = new API_RESULT_CONTENT_TYPE_EXCEPTION("API_RESULT_CONTENT_TYPE_EXCEPTION", 56);
        ErrorLayoutType.API_RESULT_JSON_PARSE_EXCEPTION = new API_RESULT_JSON_PARSE_EXCEPTION("API_RESULT_JSON_PARSE_EXCEPTION", 57);
        ErrorLayoutType.API_RESULT_EXCEPTION_NOT_LOGINED = new API_RESULT_EXCEPTION_NOT_LOGINED("API_RESULT_EXCEPTION_NOT_LOGINED", 58);
        ErrorLayoutType.KEYWORD_NOT_EXIST = new KEYWORD_NOT_EXIST("KEYWORD_NOT_EXIST", 59);
        ErrorLayoutType.HOTPLY_NOT_EXIST = new HOTPLY_NOT_EXIST("HOTPLY_NOT_EXIST", 60);
        ErrorLayoutType.HOTPLY_NOT_JOINED_ANY_CAFE = new HOTPLY_NOT_JOINED_ANY_CAFE("HOTPLY_NOT_JOINED_ANY_CAFE", 61);
        ErrorLayoutType.ALARM_KEYWORD_NOT_EXIST = new ALARM_KEYWORD_NOT_EXIST("ALARM_KEYWORD_NOT_EXIST", 62);
        ErrorLayoutType.KEYWORD_LOAD_ERROR = new KEYWORD_LOAD_ERROR("KEYWORD_LOAD_ERROR", 0x3F);
        ErrorLayoutType.INTEREST_FEED_LIST_NOT_EXIST = new INTEREST_FEED_LIST_NOT_EXIST("INTEREST_FEED_LIST_NOT_EXIST", 0x40);
        ErrorLayoutType.INTEREST_FEED_LIST_LOAD_ERROR = new INTEREST_FEED_LIST_LOAD_ERROR("INTEREST_FEED_LIST_LOAD_ERROR", 65);
        ErrorLayoutType.BOOKMARK_LOAD_ERROR = new BOOKMARK_LOAD_ERROR("BOOKMARK_LOAD_ERROR", 66);
        ErrorLayoutType.BOOKMARK_TAG_FILTER_LOAD_ERROR = new BOOKMARK_TAG_FILTER_LOAD_ERROR("BOOKMARK_TAG_FILTER_LOAD_ERROR", 67);
        ErrorLayoutType.APPLY_DUPLICATED = new APPLY_DUPLICATED("APPLY_DUPLICATED", 68);
        ErrorLayoutType.APPLY_BOARD_DELETED = new APPLY_BOARD_DELETED("APPLY_BOARD_DELETED", 69);
        ErrorLayoutType.APPLY_ARTICLE_DELETED = new APPLY_ARTICLE_DELETED("APPLY_ARTICLE_DELETED", 70);
        ErrorLayoutType.APPLY_BOARD_NEED_PERMISSION = new APPLY_BOARD_NEED_PERMISSION("APPLY_BOARD_NEED_PERMISSION", 71);
        ErrorLayoutType.APPLY_WRITE_OVER_WRITE_PERIOD = new APPLY_WRITE_OVER_WRITE_PERIOD("APPLY_WRITE_OVER_WRITE_PERIOD", 72);
        ErrorLayoutType.OPENCAHT_EMPTY_LIST = new OPENCAHT_EMPTY_LIST("OPENCAHT_EMPTY_LIST", 73);
        ErrorLayoutType.OPENCAHT_LOAD_ERROR = new OPENCAHT_LOAD_ERROR("OPENCAHT_LOAD_ERROR", 74);
        ErrorLayoutType.SUBSCRIBE_NOT_EXIST = new SUBSCRIBE_NOT_EXIST("SUBSCRIBE_NOT_EXIST", 75);
        ErrorLayoutType.OCAFE_NO_LATEST_POST = new OCAFE_NO_LATEST_POST("OCAFE_NO_LATEST_POST", 76);
        ErrorLayoutType.OCAFE_NO_POPULAR_ARTICLE = new OCAFE_NO_POPULAR_ARTICLE("OCAFE_NO_POPULAR_ARTICLE", 77);
        ErrorLayoutType.OCAFE_PROFILE_NO_POST = new OCAFE_PROFILE_NO_POST("OCAFE_PROFILE_NO_POST", 78);
        ErrorLayoutType.OCAFE_PROFILE_NO_COMMENT = new OCAFE_PROFILE_NO_COMMENT("OCAFE_PROFILE_NO_COMMENT", 0x4F);
        ErrorLayoutType.OCAFE_PROFILE_NO_BLOCKED_USER = new OCAFE_PROFILE_NO_BLOCKED_USER("OCAFE_PROFILE_NO_BLOCKED_USER", 80);
        ErrorLayoutType.OCAFE_PROFILE_NO_CREATED_TABLE = new OCAFE_PROFILE_NO_CREATED_TABLE("OCAFE_PROFILE_NO_CREATED_TABLE", 81);
        ErrorLayoutType.OCAFE_PROFILE_NO_JOINED_TABLE = new OCAFE_PROFILE_NO_JOINED_TABLE("OCAFE_PROFILE_NO_JOINED_TABLE", 82);
        ErrorLayoutType.OTABLE_RESTRICTED_TABLE_BY_TEMP = new OTABLE_RESTRICTED_TABLE_BY_TEMP("OTABLE_RESTRICTED_TABLE_BY_TEMP", 83);
        ErrorLayoutType.OTABLE_RESTRICTED_TABLE_BY_ADMIN = new OTABLE_RESTRICTED_TABLE_BY_ADMIN("OTABLE_RESTRICTED_TABLE_BY_ADMIN", 84);
        ErrorLayoutType.OTABLE_RESTRICTED_POST_BY_TEMP = new OTABLE_RESTRICTED_POST_BY_TEMP("OTABLE_RESTRICTED_POST_BY_TEMP", 85);
        ErrorLayoutType.OTABLE_RESTRICTED_POST_BY_ADMIN = new OTABLE_RESTRICTED_POST_BY_ADMIN("OTABLE_RESTRICTED_POST_BY_ADMIN", 86);
        ErrorLayoutType.OTABLE_POST_NOT_FOUND = new OTABLE_POST_NOT_FOUND("OTABLE_POST_NOT_FOUND", 87);
        ErrorLayoutType.OTABLE_SUSPEND_PROFILE_LIST_EMPTY = new OTABLE_SUSPEND_PROFILE_LIST_EMPTY("OTABLE_SUSPEND_PROFILE_LIST_EMPTY", 88);
        ErrorLayoutType.OTABLE_WRITE_SELECT = new OTABLE_WRITE_SELECT("OTABLE_WRITE_SELECT", 89);
        ErrorLayoutType[] arr_errorLayoutType = {ErrorLayoutType.NONE, ErrorLayoutType.EMPTY_MY_CAFE, ErrorLayoutType.EMPTY_MY_CAFE_APPHOME, ErrorLayoutType.EMPTY_MY_FAV_BOARD_APPHOME, ErrorLayoutType.EMPTY_NOTICE_CAFE_ACTION, ErrorLayoutType.EMPTY_NOTICE_OCAFE_ACTION, ErrorLayoutType.EMPTY_NOTICE_NEW_ARTICLE, ErrorLayoutType.EMPTY_NOTICE_CHAT, ErrorLayoutType.EMPTY_CHAT_BLOCK_USER, ErrorLayoutType.EMPTY_CHAT_BLOCK_CAFE, ErrorLayoutType.EMPTY_ARTICLE, ErrorLayoutType.EMPTY_BOARD, ErrorLayoutType.EMPTY_FANMAGAZINE_BOARD, ErrorLayoutType.EMPTY_COMMENT, ErrorLayoutType.EMPTY_COMMENTED_ARTICLE, ErrorLayoutType.EMPTY_All_ARTICLE, ErrorLayoutType.EMPTY_FOLLOWING, ErrorLayoutType.EMPTY_FOLLOWER, ErrorLayoutType.EMPTY_BLOCK, ErrorLayoutType.EMPTY_DRAFT_ARTICLE, ErrorLayoutType.EMPTY_SHOT_SEARCH, ErrorLayoutType.EMPTY_SHOT_RECENT_QUERY, ErrorLayoutType.DRAFT_LIST_LOAD_ERROR, ErrorLayoutType.EMPTY_MANAGE_ARTICLE, ErrorLayoutType.NO_RESULT_FILTERED, ErrorLayoutType.CAFE_NOT_EXIST, ErrorLayoutType.MCAFE_NOT_AUTHORIZED, ErrorLayoutType.MCAFE_CAFE_RESTRICT, ErrorLayoutType.MCAFE_CAFE_RESTRICT_NOT_SELECTABLE, ErrorLayoutType.CAFE_NON_PUBLIC, ErrorLayoutType.CAFE_INSPECT, ErrorLayoutType.CAFE_STOP, ErrorLayoutType.CAFE_STOP_NOT_SELECTABLE, ErrorLayoutType.CAFE_BAN, ErrorLayoutType.FAVCAFE_NOT_EXIST, ErrorLayoutType.FAVBOARD_NOT_EXIST, ErrorLayoutType.SELECTABLE_BOARD_NOT_EXIST, ErrorLayoutType.BOARD_NOT_VALID, ErrorLayoutType.BOARD_BLOCKED, ErrorLayoutType.ARTICLE_NOT_EXIST, ErrorLayoutType.ARTICLE_NO_PERMISSION, ErrorLayoutType.POPULAR_ARTICLE_NO_PERMISSION, ErrorLayoutType.ARTICLE_BLOCKED, ErrorLayoutType.COMMENT_NOT_EXIST, ErrorLayoutType.MEMBER_NOT_JOIN_MEMBER, ErrorLayoutType.MEMBER_NOT_EXIST, ErrorLayoutType.NO_PERMISSION, ErrorLayoutType.NO_PERMISSION_FOR_GUEST, ErrorLayoutType.UNKNOWN, ErrorLayoutType.INTERNAL, ErrorLayoutType.BAD_NETWORK, ErrorLayoutType.SEARCH_CONTENT_BAD_NETWORK, ErrorLayoutType.INTERNAL_ERROR, ErrorLayoutType.INTERNAL_ERROR_02, ErrorLayoutType.ARTICLE_ADMIN_DEL_IM, ErrorLayoutType.API_RESULT_EXCEPTION, ErrorLayoutType.API_RESULT_CONTENT_TYPE_EXCEPTION, ErrorLayoutType.API_RESULT_JSON_PARSE_EXCEPTION, ErrorLayoutType.API_RESULT_EXCEPTION_NOT_LOGINED, ErrorLayoutType.KEYWORD_NOT_EXIST, ErrorLayoutType.HOTPLY_NOT_EXIST, ErrorLayoutType.HOTPLY_NOT_JOINED_ANY_CAFE, ErrorLayoutType.ALARM_KEYWORD_NOT_EXIST, ErrorLayoutType.KEYWORD_LOAD_ERROR, ErrorLayoutType.INTEREST_FEED_LIST_NOT_EXIST, ErrorLayoutType.INTEREST_FEED_LIST_LOAD_ERROR, ErrorLayoutType.BOOKMARK_LOAD_ERROR, ErrorLayoutType.BOOKMARK_TAG_FILTER_LOAD_ERROR, ErrorLayoutType.APPLY_DUPLICATED, ErrorLayoutType.APPLY_BOARD_DELETED, ErrorLayoutType.APPLY_ARTICLE_DELETED, ErrorLayoutType.APPLY_BOARD_NEED_PERMISSION, ErrorLayoutType.APPLY_WRITE_OVER_WRITE_PERIOD, ErrorLayoutType.OPENCAHT_EMPTY_LIST, ErrorLayoutType.OPENCAHT_LOAD_ERROR, ErrorLayoutType.SUBSCRIBE_NOT_EXIST, ErrorLayoutType.OCAFE_NO_LATEST_POST, ErrorLayoutType.OCAFE_NO_POPULAR_ARTICLE, ErrorLayoutType.OCAFE_PROFILE_NO_POST, ErrorLayoutType.OCAFE_PROFILE_NO_COMMENT, ErrorLayoutType.OCAFE_PROFILE_NO_BLOCKED_USER, ErrorLayoutType.OCAFE_PROFILE_NO_CREATED_TABLE, ErrorLayoutType.OCAFE_PROFILE_NO_JOINED_TABLE, ErrorLayoutType.OTABLE_RESTRICTED_TABLE_BY_TEMP, ErrorLayoutType.OTABLE_RESTRICTED_TABLE_BY_ADMIN, ErrorLayoutType.OTABLE_RESTRICTED_POST_BY_TEMP, ErrorLayoutType.OTABLE_RESTRICTED_POST_BY_ADMIN, ErrorLayoutType.OTABLE_POST_NOT_FOUND, ErrorLayoutType.OTABLE_SUSPEND_PROFILE_LIST_EMPTY, ErrorLayoutType.OTABLE_WRITE_SELECT};
        ErrorLayoutType.$VALUES = arr_errorLayoutType;
        A.checkNotNullParameter(arr_errorLayoutType, "entries");
        ErrorLayoutType.$ENTRIES = new EnumEntriesList(arr_errorLayoutType);
        ErrorLayoutType.Companion = new e(null);
    }

    private ErrorLayoutType(String s, int v) {
        super(s, v);
    }

    public ErrorLayoutType(String s, int v, s s1) {
        this(s, v);
    }

    public abstract View createContent(Context arg1, View.OnClickListener arg2);

    public static a getEntries() {
        return ErrorLayoutType.$ENTRIES;
    }

    public abstract void setDesc(Spanned arg1);

    public static ErrorLayoutType valueOf(String s) {
        return (ErrorLayoutType)Enum.valueOf(ErrorLayoutType.class, s);
    }

    public static ErrorLayoutType[] values() {
        return (ErrorLayoutType[])ErrorLayoutType.$VALUES.clone();
    }
}

