package Q8;

import net.daum.android.cafe.activity.articleview.article.common.entity.ArticleBottomSheetMenuType;

public abstract class h {
    public static final int[] $EnumSwitchMapping$0;

    static {
        int[] arr_v = new int[ArticleBottomSheetMenuType.values().length];
        try {
            arr_v[ArticleBottomSheetMenuType.VIEW_MODE.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[ArticleBottomSheetMenuType.PC_VIEW.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[ArticleBottomSheetMenuType.EXTERNAL_BROWSER.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[ArticleBottomSheetMenuType.BLOCK.ordinal()] = 4;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[ArticleBottomSheetMenuType.MOVE.ordinal()] = 5;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[ArticleBottomSheetMenuType.DELETE.ordinal()] = 6;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[ArticleBottomSheetMenuType.REPLY.ordinal()] = 7;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[ArticleBottomSheetMenuType.EDIT.ordinal()] = 8;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[ArticleBottomSheetMenuType.REPORT_ARTICLE.ordinal()] = 9;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[ArticleBottomSheetMenuType.TIP_OFF.ordinal()] = 10;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[ArticleBottomSheetMenuType.SPAM.ordinal()] = 11;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        h.$EnumSwitchMapping$0 = arr_v;
    }
}

