package net.daum.android.cafe.external.tiara;

import com.kakao.tiara.data.ActionKind;
import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.activity.write.article.data.WriteType;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u001C\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0002\bZ\b\u0086\u0081\u0002\u0018\u0000 _2\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002:\u0001_B)\b\u0002\u0012\u0006\u0010\u0003\u001A\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001A\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001A\u0004\u0018\u00010\u0000¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u0003\u001A\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001A\u0004\b\n\u0010\u000BR\u0013\u0010\u0005\u001A\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001A\u0004\b\f\u0010\rR\u0010\u0010\u0007\u001A\u0004\u0018\u00010\u0000X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010]\u001A\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001A\u0004\b^\u0010\u000Bj\u0002\b\u000Ej\u0002\b\u000Fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001Aj\u0002\b\u001Bj\u0002\b\u001Cj\u0002\b\u001Dj\u0002\b\u001Ej\u0002\b\u001Fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b\'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,j\u0002\b-j\u0002\b.j\u0002\b/j\u0002\b0j\u0002\b1j\u0002\b2j\u0002\b3j\u0002\b4j\u0002\b5j\u0002\b6j\u0002\b7j\u0002\b8j\u0002\b9j\u0002\b:j\u0002\b;j\u0002\b<j\u0002\b=j\u0002\b>j\u0002\b?j\u0002\b@j\u0002\bAj\u0002\bBj\u0002\bCj\u0002\bDj\u0002\bEj\u0002\bFj\u0002\bGj\u0002\bHj\u0002\bIj\u0002\bJj\u0002\bKj\u0002\bLj\u0002\bMj\u0002\bNj\u0002\bOj\u0002\bPj\u0002\bQj\u0002\bRj\u0002\bSj\u0002\bTj\u0002\bUj\u0002\bVj\u0002\bWj\u0002\bXj\u0002\bYj\u0002\bZj\u0002\b[j\u0002\b\\¨\u0006`"}, d2 = {"Lnet/daum/android/cafe/external/tiara/Page;", "Lnet/daum/android/cafe/external/tiara/TiaraCode;", "", "actionName", "", "actionKind", "Lcom/kakao/tiara/data/ActionKind;", "page", "<init>", "(Ljava/lang/String;ILjava/lang/String;Lcom/kakao/tiara/data/ActionKind;Lnet/daum/android/cafe/external/tiara/Page;)V", "getActionName", "()Ljava/lang/String;", "getActionKind", "()Lcom/kakao/tiara/data/ActionKind;", "app_home", "home_edit", "cafe_category_view", "table_category_view", "my_cafe", "table", "table_explore", "table_recent", "hot_article", "hot_article_2", "hot_article_view", "table_hot_post", "my_feed", "my_noti", "setting_page", "all_search", "all_search_result", "search_article_view", "search_table_post_view", "cafe_home", "all_article", "img_article", "cafe_profile", "slide_menu", "member_profile", "member_profile_2", "cafe_search", "cafe_join", "chat_list", "openchat_list", "openchat_create", "chat_create", "chatroom", "management", "write_page", "write_page_2", "modify_page", "reply_page", "write_setting", "img_edit_page", "article_list", "article_view", "comment_view", "comment_search", "comment_write", "image_viewer_page", "cafe_home_tab", "article_list_tab", "article_view_tab", "comment_view_tab", "table_create", "table_join", "table_home", "recent_post", "hot_post", "table_profile", "member_profile_create", "member_profile_all", "member_profile_select", "my_verify", "table_home_tab", "table_search", "table_hot_post_view", "post_view", "post_view_tab", "shot_edit", "shot_search", "widget", "table_post_view", "table_shot_search", "recommend_table_post", "favorite_table_feed", "all_table_recent_feed", "table_recent_post", "table_popular_post", "table_search_2", "unified_search", "popular_list_view", "tosomeplace_table", "code", "getCode", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class Page extends Enum implements j {
    private static final a $ENTRIES;
    private static final Page[] $VALUES;
    public static final g Companion;
    private final ActionKind actionKind;
    private final String actionName;
    public static final enum Page all_article;
    public static final enum Page all_search;
    public static final enum Page all_search_result;
    public static final enum Page all_table_recent_feed;
    public static final enum Page app_home;
    public static final enum Page article_list;
    public static final enum Page article_list_tab;
    public static final enum Page article_view;
    public static final enum Page article_view_tab;
    public static final enum Page cafe_category_view;
    public static final enum Page cafe_home;
    public static final enum Page cafe_home_tab;
    public static final enum Page cafe_join;
    public static final enum Page cafe_profile;
    public static final enum Page cafe_search;
    public static final enum Page chat_create;
    public static final enum Page chat_list;
    public static final enum Page chatroom;
    public static final enum Page comment_search;
    public static final enum Page comment_view;
    public static final enum Page comment_view_tab;
    public static final enum Page comment_write;
    public static final enum Page favorite_table_feed;
    public static final enum Page home_edit;
    public static final enum Page hot_article;
    public static final enum Page hot_article_2;
    public static final enum Page hot_article_view;
    public static final enum Page hot_post;
    public static final enum Page image_viewer_page;
    public static final enum Page img_article;
    public static final enum Page img_edit_page;
    public static final enum Page management;
    public static final enum Page member_profile;
    public static final enum Page member_profile_2;
    public static final enum Page member_profile_all;
    public static final enum Page member_profile_create;
    public static final enum Page member_profile_select;
    public static final enum Page modify_page;
    public static final enum Page my_cafe;
    public static final enum Page my_feed;
    public static final enum Page my_noti;
    public static final enum Page my_verify;
    public static final enum Page openchat_create;
    public static final enum Page openchat_list;
    private final Page page;
    public static final enum Page popular_list_view;
    public static final enum Page post_view;
    public static final enum Page post_view_tab;
    public static final enum Page recent_post;
    public static final enum Page recommend_table_post;
    public static final enum Page reply_page;
    public static final enum Page search_article_view;
    public static final enum Page search_table_post_view;
    public static final enum Page setting_page;
    public static final enum Page shot_edit;
    public static final enum Page shot_search;
    public static final enum Page slide_menu;
    public static final enum Page table;
    public static final enum Page table_category_view;
    public static final enum Page table_create;
    public static final enum Page table_explore;
    public static final enum Page table_home;
    public static final enum Page table_home_tab;
    public static final enum Page table_hot_post;
    public static final enum Page table_hot_post_view;
    public static final enum Page table_join;
    public static final enum Page table_popular_post;
    public static final enum Page table_post_view;
    public static final enum Page table_profile;
    public static final enum Page table_recent;
    public static final enum Page table_recent_post;
    public static final enum Page table_search;
    public static final enum Page table_search_2;
    public static final enum Page table_shot_search;
    public static final enum Page tosomeplace_table;
    public static final enum Page unified_search;
    public static final enum Page widget;
    public static final enum Page write_page;
    public static final enum Page write_page_2;
    public static final enum Page write_setting;

    private static final Page[] $values() [...] // Inlined contents

    static {
        Page.app_home = new Page("app_home", 0, "앱홈", null, null, 6, null);
        Page.home_edit = new Page("home_edit", 1, "홈화면편집", null, null, 6, null);
        Page.cafe_category_view = new Page("cafe_category_view", 2, "카페카테고리글뷰", null, null, 6, null);
        Page.table_category_view = new Page("table_category_view", 3, "테이블카테고리글뷰", null, null, 6, null);
        Page.my_cafe = new Page("my_cafe", 4, "내카페", null, null, 6, null);
        Page.table = new Page("table", 5, "테이블", null, null, 6, null);
        Page.table_explore = new Page("table_explore", 6, "테이블탐색", null, null, 6, null);
        Page.table_recent = new Page("table_recent", 7, "테이블최신글", null, null, 6, null);
        Page.hot_article = new Page("hot_article", 8, "인기글", null, null, 6, null);
        Page.hot_article_2 = new Page("hot_article_2", 9, "인기", null, Page.hot_article, 2, null);
        Page.hot_article_view = new Page("hot_article_view", 10, "인기글뷰", ActionKind.ViewContent, null, 4, null);
        Page.table_hot_post = new Page("table_hot_post", 11, "테이블인기글", null, null, 6, null);
        Page.my_feed = new Page("my_feed", 12, "내피드", null, null, 6, null);
        Page.my_noti = new Page("my_noti", 13, "내소식", null, null, 6, null);
        Page.setting_page = new Page("setting_page", 14, "설정", null, null, 6, null);
        Page.all_search = new Page("all_search", 15, "전체검색", null, null, 6, null);
        Page.all_search_result = new Page("all_search_result", 16, "전체검색결과", null, null, 6, null);
        Page.search_article_view = new Page("search_article_view", 17, "검색게시글뷰", ActionKind.ViewContent, null, 4, null);
        Page.search_table_post_view = new Page("search_table_post_view", 18, "테이블검색게시글뷰", null, null, 6, null);
        Page.cafe_home = new Page("cafe_home", 19, "카페홈", null, null, 6, null);
        Page.all_article = new Page("all_article", 20, "전체", null, null, 6, null);
        Page.img_article = new Page("img_article", 21, "갤러리", null, null, 6, null);
        Page.cafe_profile = new Page("cafe_profile", 22, "카페프로필", null, null, 6, null);
        Page.slide_menu = new Page("slide_menu", 23, "슬라이드메뉴", null, null, 6, null);
        Page.member_profile = new Page("member_profile", 24, "회원프로필", null, null, 6, null);
        Page.member_profile_2 = new Page("member_profile_2", 25, "유저프로필", null, Page.member_profile, 2, null);
        Page.cafe_search = new Page("cafe_search", 26, "카페내검색", null, null, 6, null);
        Page.cafe_join = new Page("cafe_join", 27, "카페가입", null, null, 6, null);
        Page.chat_list = new Page("chat_list", 28, "채팅리스트", null, null, 6, null);
        Page.openchat_list = new Page("openchat_list", 29, "오픈채팅리스트", null, null, 6, null);
        Page.openchat_create = new Page("openchat_create", 30, "오픈채팅만들기", null, null, 6, null);
        Page.chat_create = new Page("chat_create", 0x1F, "채팅방만들기", null, null, 6, null);
        Page.chatroom = new Page("chatroom", 0x20, "채팅방", null, null, 6, null);
        Page.management = new Page("management", 33, "카페관리", null, null, 6, null);
        Page.write_page = new Page("write_page", 34, "글쓰기", ActionKind.Write, null, 4, null);
        Page.write_page_2 = new Page("write_page_2", 35, "스케줄등록", ActionKind.Write, Page.write_page);
        Page.modify_page = new Page("modify_page", 36, "글수정", ActionKind.Write, null, 4, null);
        Page.reply_page = new Page("reply_page", 37, "답글쓰기", ActionKind.Write, null, 4, null);
        Page.write_setting = new Page("write_setting", 38, "글쓰기설정", null, null, 6, null);
        Page.img_edit_page = new Page("img_edit_page", 39, "이미지편집", null, null, 6, null);
        Page.article_list = new Page("article_list", 40, "게시글리스트", null, null, 6, null);
        Page.article_view = new Page("article_view", 41, "게시글뷰", ActionKind.ViewContent, null, 4, null);
        Page.comment_view = new Page("comment_view", 42, "댓글뷰", null, null, 6, null);
        Page.comment_search = new Page("comment_search", 43, "댓글검색모드", null, null, 6, null);
        Page.comment_write = new Page("comment_write", 44, "댓글쓰기창", null, null, 6, null);
        Page.image_viewer_page = new Page("image_viewer_page", 45, "이미지뷰어페이지", null, null, 6, null);
        Page.cafe_home_tab = new Page("cafe_home_tab", 46, "카페홈하단탭바", null, null, 6, null);
        Page.article_list_tab = new Page("article_list_tab", 0x2F, "게시글리스트하단탭바", null, null, 6, null);
        Page.article_view_tab = new Page("article_view_tab", 0x30, "게시글뷰하단탭바", null, null, 6, null);
        Page.comment_view_tab = new Page("comment_view_tab", 49, "댓글뷰하단탭바", null, null, 6, null);
        Page.table_create = new Page("table_create", 50, "테이블만들기", null, null, 6, null);
        Page.table_join = new Page("table_join", 51, "인증테이블입장팝업", null, null, 6, null);
        Page.table_home = new Page("table_home", 52, "개별테이블홈", null, null, 6, null);
        Page.recent_post = new Page("recent_post", 53, "최신", null, null, 6, null);
        Page.hot_post = new Page("hot_post", 54, "인기", null, null, 6, null);
        Page.table_profile = new Page("table_profile", 55, "테이블프로필", null, null, 6, null);
        Page.member_profile_create = new Page("member_profile_create", 56, "유저프로필만들기", null, null, 6, null);
        Page.member_profile_all = new Page("member_profile_all", 57, "유저전체프로필", null, null, 6, null);
        Page.member_profile_select = new Page("member_profile_select", 58, "유저프로필선택", null, null, 6, null);
        Page.my_verify = new Page("my_verify", 59, "나의인증", null, null, 6, null);
        Page.table_home_tab = new Page("table_home_tab", 60, "개별테이블홈하단탭바", null, null, 6, null);
        Page.table_search = new Page("table_search", 61, "개별테이블내검색", null, null, 6, null);
        Page.table_hot_post_view = new Page("table_hot_post_view", 62, "테이블인기글뷰", null, null, 6, null);
        Page.post_view = new Page("post_view", 0x3F, "게시글뷰", ActionKind.ViewContent, null, 4, null);
        Page.post_view_tab = new Page("post_view_tab", 0x40, "게시글뷰하단탭바", null, null, 6, null);
        Page.shot_edit = new Page("shot_edit", 65, "샷추가", null, null, 6, null);
        Page.shot_search = new Page("shot_search", 66, "샷검색", null, null, 6, null);
        Page.widget = new Page("widget", 67, "위젯", null, null, 6, null);
        Page.table_post_view = new Page("table_post_view", 68, "게시글뷰", null, null, 6, null);
        Page.table_shot_search = new Page("table_shot_search", 69, "샷검색결과페이지피드", null, null, 6, null);
        Page.recommend_table_post = new Page("recommend_table_post", 70, "추천테이블게시글목록", null, null, 6, null);
        Page.favorite_table_feed = new Page("favorite_table_feed", 71, "즐겨찾는테이블최신글피드", null, null, 6, null);
        Page.all_table_recent_feed = new Page("all_table_recent_feed", 72, "전체테이블최신글피드", null, null, 6, null);
        Page.table_recent_post = new Page("table_recent_post", 73, "개별테이블최근글피드", null, null, 6, null);
        Page.table_popular_post = new Page("table_popular_post", 74, "개별테이블인기글피드", null, null, 6, null);
        Page.table_search_2 = new Page("table_search_2", 75, "테이블검색결과페이지피드", null, Page.table_search, 2, null);
        Page.unified_search = new Page("unified_search", 76, "통합검색페이지피드", null, null, 6, null);
        Page.popular_list_view = new Page("popular_list_view", 77, "카페인기글리스트뷰", null, null, 6, null);
        Page.tosomeplace_table = new Page("tosomeplace_table", 78, "투썸플레이스테이블목록", null, null, 6, null);
        Page[] arr_page = {Page.app_home, Page.home_edit, Page.cafe_category_view, Page.table_category_view, Page.my_cafe, Page.table, Page.table_explore, Page.table_recent, Page.hot_article, Page.hot_article_2, Page.hot_article_view, Page.table_hot_post, Page.my_feed, Page.my_noti, Page.setting_page, Page.all_search, Page.all_search_result, Page.search_article_view, Page.search_table_post_view, Page.cafe_home, Page.all_article, Page.img_article, Page.cafe_profile, Page.slide_menu, Page.member_profile, Page.member_profile_2, Page.cafe_search, Page.cafe_join, Page.chat_list, Page.openchat_list, Page.openchat_create, Page.chat_create, Page.chatroom, Page.management, Page.write_page, Page.write_page_2, Page.modify_page, Page.reply_page, Page.write_setting, Page.img_edit_page, Page.article_list, Page.article_view, Page.comment_view, Page.comment_search, Page.comment_write, Page.image_viewer_page, Page.cafe_home_tab, Page.article_list_tab, Page.article_view_tab, Page.comment_view_tab, Page.table_create, Page.table_join, Page.table_home, Page.recent_post, Page.hot_post, Page.table_profile, Page.member_profile_create, Page.member_profile_all, Page.member_profile_select, Page.my_verify, Page.table_home_tab, Page.table_search, Page.table_hot_post_view, Page.post_view, Page.post_view_tab, Page.shot_edit, Page.shot_search, Page.widget, Page.table_post_view, Page.table_shot_search, Page.recommend_table_post, Page.favorite_table_feed, Page.all_table_recent_feed, Page.table_recent_post, Page.table_popular_post, Page.table_search_2, Page.unified_search, Page.popular_list_view, Page.tosomeplace_table};
        Page.$VALUES = arr_page;
        A.checkNotNullParameter(arr_page, "entries");
        Page.$ENTRIES = new EnumEntriesList(arr_page);
        Page.Companion = new g(null);
    }

    private Page(String s, int v, String s1, ActionKind actionKind0, Page page0) {
        super(s, v);
        this.actionName = s1;
        this.actionKind = actionKind0;
        this.page = page0;
    }

    public Page(String s, int v, String s1, ActionKind actionKind0, Page page0, int v1, s s2) {
        this(s, v, s1, ((v1 & 2) == 0 ? actionKind0 : null), ((v1 & 4) == 0 ? page0 : null));
    }

    public final ActionKind getActionKind() {
        return this.actionKind;
    }

    @Override  // net.daum.android.cafe.external.tiara.j
    public String getActionName() {
        return this.actionName;
    }

    @Override  // net.daum.android.cafe.external.tiara.j
    public String getCode() {
        Page page0 = this.page;
        if(page0 != null) {
            String s = page0.name();
            return s == null ? this.name() : s;
        }
        return this.name();
    }

    public static a getEntries() {
        return Page.$ENTRIES;
    }

    public static final Page getWritePageType(WriteType writeType0) {
        return Page.Companion.getWritePageType(writeType0);
    }

    public static Page valueOf(String s) {
        return (Page)Enum.valueOf(Page.class, s);
    }

    public static Page[] values() {
        return (Page[])Page.$VALUES.clone();
    }
}

