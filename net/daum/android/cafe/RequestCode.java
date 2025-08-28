package net.daum.android.cafe;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class RequestCode extends Enum {
    private static final RequestCode[] $VALUES;
    public static final enum RequestCode ACTION_IMAGE_CAPTURE;
    public static final enum RequestCode ACTION_SEND_IMAGE;
    public static final enum RequestCode ACTION_VIDEO_CAPTURE;
    public static final enum RequestCode ADD_FILE_ACTIVITY;
    public static final enum RequestCode APPLY_WRITE_ACTIVITY;
    public static final enum RequestCode APP_SETTING_ACTIVITY;
    public static final enum RequestCode BEST_POST_PAGE;
    public static final enum RequestCode CAFE_ACTIVITY;
    public static final enum RequestCode COMMENT_ACTIVITY;
    public static final enum RequestCode CREATE_ACTIVITY_CHECK_REALNAME;
    public static final enum RequestCode EDIT_MY_BOARD;
    public static final enum RequestCode EDIT_MY_BOOKMARK;
    public static final enum RequestCode EDIT_MY_CAFE;
    public static final enum RequestCode EVENT_VIEW;
    public static final enum RequestCode FROM_NOTIFICATION;
    public static final enum RequestCode GET_PHOTO;
    public static final enum RequestCode IMAGE_VIEWER_ACTIVITY;
    public static final enum RequestCode IMAGE_VIEWER_COMMENT_LAND;
    public static final enum RequestCode JOIN_ACTIVITY;
    public static final enum RequestCode JOIN_ACTIVITY_CHECK_REALNAME;
    public static final enum RequestCode PICK_PHOTO_MULTI;
    public static final enum RequestCode PICK_PHOTO_SINGLE;
    public static final enum RequestCode PICK_VIDEO_MULTI;
    public static final enum RequestCode PICK_VIDEO_SINGLE;
    public static final enum RequestCode PROFILE_ACTIVITY;
    public static final enum RequestCode PROFILE_SETTING_ACTIVITY;
    public static final enum RequestCode REQUEST_GOOGLE_PLAY_SERVICES;
    public static final enum RequestCode REQUEST_WRITE_EXTERNAL_STORAGE_FOR_FILE;
    public static final enum RequestCode REQUEST_WRITE_EXTERNAL_STORAGE_FOR_PHOTO;
    public static final enum RequestCode REQUEST_WRITE_EXTERNAL_STORAGE_FOR_SEND_MEDIA;
    public static final enum RequestCode REQUEST_WRITE_EXTERNAL_STORAGE_FOR_VIDEO;
    public static final enum RequestCode SCHEDULE_DETAIL;
    public static final enum RequestCode SCHEDULE_EDIT;
    public static final enum RequestCode SCHEDULE_OPEN;
    public static final enum RequestCode SCHEDULE_WRITE;
    public static final enum RequestCode SELECT_CATEGORY;
    public static final enum RequestCode SELECT_HOTPLY;
    public static final enum RequestCode SELECT_LOCATION;
    public static final enum RequestCode SETTING_ACTIVITY_CUSTOM_FONT_ATTACH_FILE;
    public static final enum RequestCode SETTING_ACTIVITY_FROM_CAFE_ACTIVITY;
    public static final enum RequestCode SETTING_ACTIVITY_RESIGN_KAKAO_CONNECTION;
    public static final enum RequestCode SETTING_ACTIVITY_START_KAKAO_CONNECTION;
    public static final enum RequestCode SETTING_ACTIVITY_WRITE;
    public static final enum RequestCode UNLOCK_REST_USER;
    public static final enum RequestCode WRITE_ACTIVITY;
    public static final enum RequestCode WRITE_ACTIVITY_ARTICLE_TEMP_WRITE_ARTICLE_LIST;
    public static final enum RequestCode WRITE_ACTIVITY_ATTACH_MAP;
    public static final enum RequestCode WRITE_ACTIVITY_EDIT;
    public static final enum RequestCode WRITE_ACTIVITY_MEMO;
    public static final enum RequestCode WRITE_ACTIVITY_MEMO_TEMP_WRITE_ARTICLE_LIST;
    public static final enum RequestCode WRITE_ACTIVITY_REPLY;

    private static RequestCode[] $values() [...] // Inlined contents

    static {
        RequestCode.EDIT_MY_CAFE = new RequestCode("EDIT_MY_CAFE", 0);
        RequestCode.EDIT_MY_BOARD = new RequestCode("EDIT_MY_BOARD", 1);
        RequestCode.EDIT_MY_BOOKMARK = new RequestCode("EDIT_MY_BOOKMARK", 2);
        RequestCode.GET_PHOTO = new RequestCode("GET_PHOTO", 3);
        RequestCode.PICK_PHOTO_SINGLE = new RequestCode("PICK_PHOTO_SINGLE", 4);
        RequestCode.PICK_PHOTO_MULTI = new RequestCode("PICK_PHOTO_MULTI", 5);
        RequestCode.PICK_VIDEO_SINGLE = new RequestCode("PICK_VIDEO_SINGLE", 6);
        RequestCode.PICK_VIDEO_MULTI = new RequestCode("PICK_VIDEO_MULTI", 7);
        RequestCode.ACTION_IMAGE_CAPTURE = new RequestCode("ACTION_IMAGE_CAPTURE", 8);
        RequestCode.ACTION_VIDEO_CAPTURE = new RequestCode("ACTION_VIDEO_CAPTURE", 9);
        RequestCode.ACTION_SEND_IMAGE = new RequestCode("ACTION_SEND_IMAGE", 10);
        RequestCode.SCHEDULE_OPEN = new RequestCode("SCHEDULE_OPEN", 11);
        RequestCode.SCHEDULE_WRITE = new RequestCode("SCHEDULE_WRITE", 12);
        RequestCode.SCHEDULE_EDIT = new RequestCode("SCHEDULE_EDIT", 13);
        RequestCode.SCHEDULE_DETAIL = new RequestCode("SCHEDULE_DETAIL", 14);
        RequestCode.SELECT_LOCATION = new RequestCode("SELECT_LOCATION", 15);
        RequestCode.SELECT_CATEGORY = new RequestCode("SELECT_CATEGORY", 16);
        RequestCode.WRITE_ACTIVITY = new RequestCode("WRITE_ACTIVITY", 17);
        RequestCode.WRITE_ACTIVITY_ATTACH_MAP = new RequestCode("WRITE_ACTIVITY_ATTACH_MAP", 18);
        RequestCode.WRITE_ACTIVITY_REPLY = new RequestCode("WRITE_ACTIVITY_REPLY", 19);
        RequestCode.WRITE_ACTIVITY_EDIT = new RequestCode("WRITE_ACTIVITY_EDIT", 20);
        RequestCode.WRITE_ACTIVITY_MEMO = new RequestCode("WRITE_ACTIVITY_MEMO", 21);
        RequestCode.WRITE_ACTIVITY_MEMO_TEMP_WRITE_ARTICLE_LIST = new RequestCode("WRITE_ACTIVITY_MEMO_TEMP_WRITE_ARTICLE_LIST", 22);
        RequestCode.WRITE_ACTIVITY_ARTICLE_TEMP_WRITE_ARTICLE_LIST = new RequestCode("WRITE_ACTIVITY_ARTICLE_TEMP_WRITE_ARTICLE_LIST", 23);
        RequestCode.SETTING_ACTIVITY_WRITE = new RequestCode("SETTING_ACTIVITY_WRITE", 24);
        RequestCode.CAFE_ACTIVITY = new RequestCode("CAFE_ACTIVITY", 25);
        RequestCode.COMMENT_ACTIVITY = new RequestCode("COMMENT_ACTIVITY", 26);
        RequestCode.SETTING_ACTIVITY_FROM_CAFE_ACTIVITY = new RequestCode("SETTING_ACTIVITY_FROM_CAFE_ACTIVITY", 27);
        RequestCode.SETTING_ACTIVITY_START_KAKAO_CONNECTION = new RequestCode("SETTING_ACTIVITY_START_KAKAO_CONNECTION", 28);
        RequestCode.SETTING_ACTIVITY_RESIGN_KAKAO_CONNECTION = new RequestCode("SETTING_ACTIVITY_RESIGN_KAKAO_CONNECTION", 29);
        RequestCode.CREATE_ACTIVITY_CHECK_REALNAME = new RequestCode("CREATE_ACTIVITY_CHECK_REALNAME", 30);
        RequestCode.JOIN_ACTIVITY_CHECK_REALNAME = new RequestCode("JOIN_ACTIVITY_CHECK_REALNAME", 0x1F);
        RequestCode.JOIN_ACTIVITY = new RequestCode("JOIN_ACTIVITY", 0x20);
        RequestCode.BEST_POST_PAGE = new RequestCode("BEST_POST_PAGE", 33);
        RequestCode.PROFILE_ACTIVITY = new RequestCode("PROFILE_ACTIVITY", 34);
        RequestCode.PROFILE_SETTING_ACTIVITY = new RequestCode("PROFILE_SETTING_ACTIVITY", 35);
        RequestCode.REQUEST_WRITE_EXTERNAL_STORAGE_FOR_PHOTO = new RequestCode("REQUEST_WRITE_EXTERNAL_STORAGE_FOR_PHOTO", 36);
        RequestCode.REQUEST_WRITE_EXTERNAL_STORAGE_FOR_VIDEO = new RequestCode("REQUEST_WRITE_EXTERNAL_STORAGE_FOR_VIDEO", 37);
        RequestCode.REQUEST_WRITE_EXTERNAL_STORAGE_FOR_FILE = new RequestCode("REQUEST_WRITE_EXTERNAL_STORAGE_FOR_FILE", 38);
        RequestCode.REQUEST_WRITE_EXTERNAL_STORAGE_FOR_SEND_MEDIA = new RequestCode("REQUEST_WRITE_EXTERNAL_STORAGE_FOR_SEND_MEDIA", 39);
        RequestCode.REQUEST_GOOGLE_PLAY_SERVICES = new RequestCode("REQUEST_GOOGLE_PLAY_SERVICES", 40);
        RequestCode.APP_SETTING_ACTIVITY = new RequestCode("APP_SETTING_ACTIVITY", 41);
        RequestCode.SELECT_HOTPLY = new RequestCode("SELECT_HOTPLY", 42);
        RequestCode.SETTING_ACTIVITY_CUSTOM_FONT_ATTACH_FILE = new RequestCode("SETTING_ACTIVITY_CUSTOM_FONT_ATTACH_FILE", 43);
        RequestCode.UNLOCK_REST_USER = new RequestCode("UNLOCK_REST_USER", 44);
        RequestCode.EVENT_VIEW = new RequestCode("EVENT_VIEW", 45);
        RequestCode.FROM_NOTIFICATION = new RequestCode("FROM_NOTIFICATION", 46);
        RequestCode.IMAGE_VIEWER_ACTIVITY = new RequestCode("IMAGE_VIEWER_ACTIVITY", 0x2F);
        RequestCode.IMAGE_VIEWER_COMMENT_LAND = new RequestCode("IMAGE_VIEWER_COMMENT_LAND", 0x30);
        RequestCode.ADD_FILE_ACTIVITY = new RequestCode("ADD_FILE_ACTIVITY", 49);
        RequestCode.APPLY_WRITE_ACTIVITY = new RequestCode("APPLY_WRITE_ACTIVITY", 50);
        RequestCode.$VALUES = new RequestCode[]{RequestCode.EDIT_MY_CAFE, RequestCode.EDIT_MY_BOARD, RequestCode.EDIT_MY_BOOKMARK, RequestCode.GET_PHOTO, RequestCode.PICK_PHOTO_SINGLE, RequestCode.PICK_PHOTO_MULTI, RequestCode.PICK_VIDEO_SINGLE, RequestCode.PICK_VIDEO_MULTI, RequestCode.ACTION_IMAGE_CAPTURE, RequestCode.ACTION_VIDEO_CAPTURE, RequestCode.ACTION_SEND_IMAGE, RequestCode.SCHEDULE_OPEN, RequestCode.SCHEDULE_WRITE, RequestCode.SCHEDULE_EDIT, RequestCode.SCHEDULE_DETAIL, RequestCode.SELECT_LOCATION, RequestCode.SELECT_CATEGORY, RequestCode.WRITE_ACTIVITY, RequestCode.WRITE_ACTIVITY_ATTACH_MAP, RequestCode.WRITE_ACTIVITY_REPLY, RequestCode.WRITE_ACTIVITY_EDIT, RequestCode.WRITE_ACTIVITY_MEMO, RequestCode.WRITE_ACTIVITY_MEMO_TEMP_WRITE_ARTICLE_LIST, RequestCode.WRITE_ACTIVITY_ARTICLE_TEMP_WRITE_ARTICLE_LIST, RequestCode.SETTING_ACTIVITY_WRITE, RequestCode.CAFE_ACTIVITY, RequestCode.COMMENT_ACTIVITY, RequestCode.SETTING_ACTIVITY_FROM_CAFE_ACTIVITY, RequestCode.SETTING_ACTIVITY_START_KAKAO_CONNECTION, RequestCode.SETTING_ACTIVITY_RESIGN_KAKAO_CONNECTION, RequestCode.CREATE_ACTIVITY_CHECK_REALNAME, RequestCode.JOIN_ACTIVITY_CHECK_REALNAME, RequestCode.JOIN_ACTIVITY, RequestCode.BEST_POST_PAGE, RequestCode.PROFILE_ACTIVITY, RequestCode.PROFILE_SETTING_ACTIVITY, RequestCode.REQUEST_WRITE_EXTERNAL_STORAGE_FOR_PHOTO, RequestCode.REQUEST_WRITE_EXTERNAL_STORAGE_FOR_VIDEO, RequestCode.REQUEST_WRITE_EXTERNAL_STORAGE_FOR_FILE, RequestCode.REQUEST_WRITE_EXTERNAL_STORAGE_FOR_SEND_MEDIA, RequestCode.REQUEST_GOOGLE_PLAY_SERVICES, RequestCode.APP_SETTING_ACTIVITY, RequestCode.SELECT_HOTPLY, RequestCode.SETTING_ACTIVITY_CUSTOM_FONT_ATTACH_FILE, RequestCode.UNLOCK_REST_USER, RequestCode.EVENT_VIEW, RequestCode.FROM_NOTIFICATION, RequestCode.IMAGE_VIEWER_ACTIVITY, RequestCode.IMAGE_VIEWER_COMMENT_LAND, RequestCode.ADD_FILE_ACTIVITY, RequestCode.APPLY_WRITE_ACTIVITY};
    }

    private RequestCode(String s, int v) {
        super(s, v);
    }

    public boolean equals(int v) {
        return this.ordinal() == v;
    }

    public static RequestCode get(int v) {
        return RequestCode.values()[v];
    }

    public int getCode() {
        return this.ordinal();
    }

    public static RequestCode valueOf(String s) {
        return (RequestCode)Enum.valueOf(RequestCode.class, s);
    }

    public static RequestCode[] values() {
        return (RequestCode[])RequestCode.$VALUES.clone();
    }
}

