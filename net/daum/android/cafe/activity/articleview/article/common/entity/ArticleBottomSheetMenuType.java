package net.daum.android.cafe.activity.articleview.article.common.entity;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.external.tiara.Layer;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000F\n\u0002\u0010\u000B\n\u0000\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000E\u0010\u0011\u001A\u00020\u00032\u0006\u0010\u0012\u001A\u00020\u0013R\u000E\u0010\u0002\u001A\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000Bj\u0002\b\fj\u0002\b\rj\u0002\b\u000Ej\u0002\b\u000Fj\u0002\b\u0010¨\u0006\u0014"}, d2 = {"Lnet/daum/android/cafe/activity/articleview/article/common/entity/ArticleBottomSheetMenuType;", "", "layer", "Lnet/daum/android/cafe/external/tiara/Layer;", "<init>", "(Ljava/lang/String;ILnet/daum/android/cafe/external/tiara/Layer;)V", "VIEW_MODE", "PC_VIEW", "EXTERNAL_BROWSER", "BLOCK", "REPORT_ARTICLE", "TIP_OFF", "MOVE", "REPLY", "EDIT", "SPAM", "DELETE", "getLayer", "isNightMode", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class ArticleBottomSheetMenuType extends Enum {
    private static final a $ENTRIES;
    private static final ArticleBottomSheetMenuType[] $VALUES;
    public static final enum ArticleBottomSheetMenuType BLOCK;
    public static final enum ArticleBottomSheetMenuType DELETE;
    public static final enum ArticleBottomSheetMenuType EDIT;
    public static final enum ArticleBottomSheetMenuType EXTERNAL_BROWSER;
    public static final enum ArticleBottomSheetMenuType MOVE;
    public static final enum ArticleBottomSheetMenuType PC_VIEW;
    public static final enum ArticleBottomSheetMenuType REPLY;
    public static final enum ArticleBottomSheetMenuType REPORT_ARTICLE;
    public static final enum ArticleBottomSheetMenuType SPAM;
    public static final enum ArticleBottomSheetMenuType TIP_OFF;
    public static final enum ArticleBottomSheetMenuType VIEW_MODE;
    private final Layer layer;

    private static final ArticleBottomSheetMenuType[] $values() [...] // Inlined contents

    static {
        ArticleBottomSheetMenuType.VIEW_MODE = new ArticleBottomSheetMenuType("VIEW_MODE", 0, Layer.light_mode_btn);
        ArticleBottomSheetMenuType.PC_VIEW = new ArticleBottomSheetMenuType("PC_VIEW", 1, Layer.pcweb_view_btn);
        ArticleBottomSheetMenuType.EXTERNAL_BROWSER = new ArticleBottomSheetMenuType("EXTERNAL_BROWSER", 2, Layer.browser_view_btn);
        ArticleBottomSheetMenuType.BLOCK = new ArticleBottomSheetMenuType("BLOCK", 3, Layer.block_btn);
        ArticleBottomSheetMenuType.REPORT_ARTICLE = new ArticleBottomSheetMenuType("REPORT_ARTICLE", 4, Layer.report_btn);
        ArticleBottomSheetMenuType.TIP_OFF = new ArticleBottomSheetMenuType("TIP_OFF", 5, Layer.report_admin_btn);
        ArticleBottomSheetMenuType.MOVE = new ArticleBottomSheetMenuType("MOVE", 6, Layer.move_btn);
        ArticleBottomSheetMenuType.REPLY = new ArticleBottomSheetMenuType("REPLY", 7, Layer.reply_btn);
        ArticleBottomSheetMenuType.EDIT = new ArticleBottomSheetMenuType("EDIT", 8, Layer.modify_btn_2);
        ArticleBottomSheetMenuType.SPAM = new ArticleBottomSheetMenuType("SPAM", 9, Layer.spam_btn);
        ArticleBottomSheetMenuType.DELETE = new ArticleBottomSheetMenuType("DELETE", 10, Layer.delete_btn_2);
        ArticleBottomSheetMenuType[] arr_articleBottomSheetMenuType = {ArticleBottomSheetMenuType.VIEW_MODE, ArticleBottomSheetMenuType.PC_VIEW, ArticleBottomSheetMenuType.EXTERNAL_BROWSER, ArticleBottomSheetMenuType.BLOCK, ArticleBottomSheetMenuType.REPORT_ARTICLE, ArticleBottomSheetMenuType.TIP_OFF, ArticleBottomSheetMenuType.MOVE, ArticleBottomSheetMenuType.REPLY, ArticleBottomSheetMenuType.EDIT, ArticleBottomSheetMenuType.SPAM, ArticleBottomSheetMenuType.DELETE};
        ArticleBottomSheetMenuType.$VALUES = arr_articleBottomSheetMenuType;
        A.checkNotNullParameter(arr_articleBottomSheetMenuType, "entries");
        ArticleBottomSheetMenuType.$ENTRIES = new EnumEntriesList(arr_articleBottomSheetMenuType);
    }

    private ArticleBottomSheetMenuType(String s, int v, Layer layer0) {
        super(s, v);
        this.layer = layer0;
    }

    public static a getEntries() {
        return ArticleBottomSheetMenuType.$ENTRIES;
    }

    public final Layer getLayer(boolean z) {
        if(this == ArticleBottomSheetMenuType.VIEW_MODE) {
            return z ? Layer.light_mode_btn : Layer.dark_mode_btn;
        }
        return this.layer;
    }

    public static ArticleBottomSheetMenuType valueOf(String s) {
        return (ArticleBottomSheetMenuType)Enum.valueOf(ArticleBottomSheetMenuType.class, s);
    }

    public static ArticleBottomSheetMenuType[] values() {
        return (ArticleBottomSheetMenuType[])ArticleBottomSheetMenuType.$VALUES.clone();
    }
}

