package net.daum.android.cafe.exception;

import Mb.b;
import android.content.Context;
import android.text.SpannableStringBuilder;
import java.io.IOException;
import net.daum.android.cafe.MainApplication;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.dao.base.DAOException;
import net.daum.android.cafe.model.Board;
import net.daum.android.cafe.model.CafeInfo;
import net.daum.android.cafe.model.Member;
import net.daum.android.cafe.util.K;
import net.daum.android.cafe.util.p0;
import net.daum.android.cafe.util.z;
import net.daum.android.cafe.widget.errorlayout.ErrorLayoutType;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class ExceptionCode extends Enum {
    private static final ExceptionCode[] $VALUES;
    public static final enum ExceptionCode API_CAFE_NOT_EXISTS;
    public static final enum ExceptionCode API_NINCKNAME_LENGTH_OVER;
    public static final enum ExceptionCode API_NOT_JOIN_MEMBER;
    public static final enum ExceptionCode API_RESULT_CONTENT_TYPE_EXCEPTION;
    public static final enum ExceptionCode API_RESULT_EXCEPTION;
    public static final enum ExceptionCode API_RESULT_JSON_PARSE_EXCEPTION;
    public static final enum ExceptionCode BOARD_LIST_NOT_EXISTS;
    public static final enum ExceptionCode CAFE_LIST_NOT_EXISTS;
    public static final enum ExceptionCode CANNOT_EXECUTE_TASK;
    public static final enum ExceptionCode DUPLICATION_KEYWORD_ADD_ERROR;
    public static final enum ExceptionCode EXCEPT_HAS_NO_WRITABLE_BOARD;
    public static final enum ExceptionCode HOTPLY_LIST_NOT_EXIST;
    public static final enum ExceptionCode HOTPLY_NOT_JOINED_ANY_CAFE;
    public static final enum ExceptionCode INTEREST_FEED_LIST_LOAD_ERROR;
    public static final enum ExceptionCode INTEREST_FEED_LIST_NOT_EXIST;
    public static final enum ExceptionCode INVALID_KEYWORD_ADD_ERROR;
    public static final enum ExceptionCode KEYWORD_ADD_ERROR;
    public static final enum ExceptionCode KEYWORD_DEL_ERROR;
    public static final enum ExceptionCode KEYWORD_LOAD_ERROR;
    public static final enum ExceptionCode KEYWORD_NOT_EXIST;
    public static final enum ExceptionCode MALBUM_NO_UPLOAD_IMAGE;
    public static final enum ExceptionCode MAX_KEYWORD_ADD_ERROR;
    public static final enum ExceptionCode MBLACKUSER;
    public static final enum ExceptionCode MCAFE_ARTICLE_ADMIN_DEL_IM;
    public static final enum ExceptionCode MCAFE_ARTICLE_IMSI_R1;
    public static final enum ExceptionCode MCAFE_BBS_ADMIN_DEL_IM;
    public static final enum ExceptionCode MCAFE_BBS_BULLETIN_DELETE_DELETEALREADY;
    public static final enum ExceptionCode MCAFE_BBS_BULLETIN_READ_DELALREADY;
    public static final enum ExceptionCode MCAFE_BBS_BULLETIN_WRITE_NOMOREREPLY;
    public static final enum ExceptionCode MCAFE_BBS_BULLETIN_WRITE_TITLEERROR;
    public static final enum ExceptionCode MCAFE_BBS_BULLETIN_WRITE_TITLETAG;
    public static final enum ExceptionCode MCAFE_BBS_DELETE_WRITERONLY;
    public static final enum ExceptionCode MCAFE_BBS_FEEDBACKCOMMENT_NOT_EXISTS;
    public static final enum ExceptionCode MCAFE_BBS_IMSI_R1;
    public static final enum ExceptionCode MCAFE_BBS_IMSI_R3;
    public static final enum ExceptionCode MCAFE_BBS_MWRITE_UPLOADIMAGE_COUNTLIMIT;
    public static final enum ExceptionCode MCAFE_BBS_PERMIT_NOREAD;
    public static final enum ExceptionCode MCAFE_BBS_PROVISIONAL;
    public static final enum ExceptionCode MCAFE_BBS_RESTRICT;
    public static final enum ExceptionCode MCAFE_BBS_SEARCH_NICKNAMEERROR;
    public static final enum ExceptionCode MCAFE_BBS_SHORTCOMMENT_HIDDEN_ERROR;
    public static final enum ExceptionCode MCAFE_BBS_SHORTCOMMENT_NOT_EXISTS;
    public static final enum ExceptionCode MCAFE_BBS_SHORTCOMMENT_NOT_EXISTS2;
    public static final enum ExceptionCode MCAFE_BBS_SHORTCOMMENT_OVER1000;
    public static final enum ExceptionCode MCAFE_BBS_SHORTCOMMENT_WRITE_CONTINUOUS_ATTEMPT_FAILED;
    public static final enum ExceptionCode MCAFE_BBS_SHORTCOMMENT_WRITE_LIMIT_EXCEEDED;
    public static final enum ExceptionCode MCAFE_BBS_WRONGPAGE;
    public static final enum ExceptionCode MCAFE_CAFE_ADMIN_DEL;
    public static final enum ExceptionCode MCAFE_CAFE_IMSI_R1;
    public static final enum ExceptionCode MCAFE_CAFE_IMSI_R3;
    public static final enum ExceptionCode MCAFE_CAFE_JOIN_CHECK;
    public static final enum ExceptionCode MCAFE_CAFE_PERMANENT_BLIND;
    public static final enum ExceptionCode MCAFE_CAFE_RESTRICT;
    public static final enum ExceptionCode MCAFE_CREATE_CHAT_FAILED;
    public static final enum ExceptionCode MCAFE_DETECT_WRITE_ABUSE;
    public static final enum ExceptionCode MCAFE_EMAIL_INVITE_NICKNAMETAGERROR;
    public static final enum ExceptionCode MCAFE_FAILDE_DAUMREGDT;
    public static final enum ExceptionCode MCAFE_FILEUPLOAD_FAIL;
    public static final enum ExceptionCode MCAFE_FILEUPLOAD_FAIL_SIZELIMIT;
    public static final enum ExceptionCode MCAFE_FILEUPLOAD_FAIL_WRONGTYPE;
    public static final enum ExceptionCode MCAFE_FOLDER_DELREADY;
    public static final enum ExceptionCode MCAFE_INTERNAL_ERROR;
    public static final enum ExceptionCode MCAFE_INTERNAL_ERROR_TIMEOUT;
    public static final enum ExceptionCode MCAFE_INTERNAL_MAINTENANCE;
    public static final enum ExceptionCode MCAFE_INTERNAL_NETWORK_ERROR;
    public static final enum ExceptionCode MCAFE_INTERNAL_TOP_ERROR;
    public static final enum ExceptionCode MCAFE_LONG_TIME_NO_VISIT;
    public static final enum ExceptionCode MCAFE_MEMBER_EXIT_FORCE_FORCE;
    public static final enum ExceptionCode MCAFE_MEMBER_EXIT_SAMEDAY_JOINFAIL;
    public static final enum ExceptionCode MCAFE_MEMBER_EXIT_SELF_NOEXITFOUNDER;
    public static final enum ExceptionCode MCAFE_MEMBER_GRADE_MEMBER_ACCESS;
    public static final enum ExceptionCode MCAFE_MEMBER_GRADE_MEMBER_ROLECODEERROR;
    public static final enum ExceptionCode MCAFE_MEMBER_JOIN_NORMAL_4BNICKNAME;
    public static final enum ExceptionCode MCAFE_MEMBER_JOIN_NORMAL_ALREADYJOIN;
    public static final enum ExceptionCode MCAFE_MEMBER_JOIN_NORMAL_NICKTAG;
    public static final enum ExceptionCode MCAFE_MEMBER_JOIN_NORMAL_NOTMEMBER;
    public static final enum ExceptionCode MCAFE_MEMBER_JOIN_NORMAL_SAMENICKEXIST;
    public static final enum ExceptionCode MCAFE_MEMBER_JOIN_NORMAL_SAMENICKEXIST_IN_WITHDRAWAL;
    public static final enum ExceptionCode MCAFE_MEMBER_JOIN_NOT_NORMAL;
    public static final enum ExceptionCode MCAFE_MEMBER_JOIN_WAIT_APPROVAL;
    public static final enum ExceptionCode MCAFE_MEMBER_MODIFY_NICK_NICKNAMEERROR;
    public static final enum ExceptionCode MCAFE_MEMBER_MODIFY_USE_NOT_ALLOW_NICKNAME;
    public static final enum ExceptionCode MCAFE_MEMBER_MODIFY_USE_SPECIALSPACE;
    public static final enum ExceptionCode MCAFE_MEMBER_POPULAR_NOTMEMBER_POPUP;
    public static final enum ExceptionCode MCAFE_MEMBER_SHRTCMTREAD_NOTMEMBER_POPUP;
    public static final enum ExceptionCode MCAFE_NOTICE_UPGRADE;
    public static final enum ExceptionCode MCAFE_NOTICE_URGENCY;
    public static final enum ExceptionCode MCAFE_NOTICE_URGENCY_TITLE;
    public static final enum ExceptionCode MCAFE_NOT_AUTHENTICATED;
    public static final enum ExceptionCode MCAFE_NOT_AUTHENTICATED_ARTICLE;
    public static final enum ExceptionCode MCAFE_NOT_AUTHENTICATED_BBS;
    public static final enum ExceptionCode MCAFE_NOT_AUTHENTICATED_FOR_GUEST;
    public static final enum ExceptionCode MCAFE_NOT_AUTHENTICATED_NEW_ARTICLE;
    public static final enum ExceptionCode MCAFE_NOT_AUTHENTICATED_NEW_COMMENT;
    public static final enum ExceptionCode MCAFE_NOT_AUTHENTICATED_SIMPLEID;
    public static final enum ExceptionCode MCAFE_NOT_AUTHORIZED;
    public static final enum ExceptionCode MCAFE_NOT_EXISTS;
    public static final enum ExceptionCode MCAFE_REALNAMEFAIL;
    public static final enum ExceptionCode MCAFE_SEARCH_DELAY_NOTICE;
    public static final enum ExceptionCode MCAFE_TODAY_JOIN_OVER;
    public static final enum ExceptionCode MCAFE_UNSUPPORTED;
    public static final enum ExceptionCode MCAFE_YIELD_BBS_DELETE;
    public static final enum ExceptionCode MESCROW_API_EXCEPTION;
    public static final enum ExceptionCode MESCROW_DEL_EXCEPTION_002;
    public static final enum ExceptionCode MESCROW_DEL_EXCEPTION_003;
    public static final enum ExceptionCode MESCROW_DEL_EXCEPTION_004;
    public static final enum ExceptionCode MESCROW_PARAM_EXCEPTION;
    public static final enum ExceptionCode MGROUP_MSGBOX_BLOCKED_CAFE;
    public static final enum ExceptionCode MMEMO_NOMORE_MEMO;
    public static final enum ExceptionCode MMEMO_NOMORE_REPLY;
    public static final enum ExceptionCode MPERMIT_ERROR_DELETE_FAIL;
    public static final enum ExceptionCode MPRIVATE;
    public static final enum ExceptionCode MQA_ADMIN_1_CHOICE;
    public static final enum ExceptionCode MQA_ALREADY_RECOMMEND;
    public static final enum ExceptionCode MQA_LIMIT_3_CHOICE;
    public static final enum ExceptionCode MQA_NO_CHOOSE_PERMISSION;
    public static final enum ExceptionCode MQA_NO_SELF_CHOOSE;
    public static final enum ExceptionCode MQA_NO_SELF_RECOMMEND;
    public static final enum ExceptionCode MREGISTER_FORBIDDEN_DAYS;
    public static final enum ExceptionCode MREGISTER_WRONG_ANSWER;
    public static final enum ExceptionCode MREGISTER_WRONG_SEX_OR_BIRTHYEAR_OR_ADDRESS;
    public static final enum ExceptionCode MSEARCH_FORBIDDEN;
    public static final enum ExceptionCode MSEARCH_FORBIDDEN_ADULT;
    public static final enum ExceptionCode MSGBOX_SEND_FAIL_BY_DAILY_TARGET_COUNT;
    public static final enum ExceptionCode MSGBOX_SEND_FAIL_BY_RECEIVER_CAFE_BLOCK;
    public static final enum ExceptionCode MSGBOX_SEND_FAIL_BY_SENDER_CAFE_BLOCK;
    public static final enum ExceptionCode MSLEEP_CAFE_WRITE_RESTRICTION;
    public static final enum ExceptionCode MSPAMWORD_ARTICLE_AUTO_MOVE_OK;
    public static final enum ExceptionCode MWRONG_REQUEST;
    public static final enum ExceptionCode OZCAFE_NOT_AUTHENTICATED;
    public static final enum ExceptionCode PERMIT_ERROR_DELETE_FAIL;
    private Board board;
    private CafeInfo cafeInfo;
    private final ErrorLayoutType errorLayoutType;
    private Member member;

    private static ExceptionCode[] $values() [...] // Inlined contents

    static {
        ExceptionCode.MCAFE_NOT_AUTHORIZED = new ExceptionCode("MCAFE_NOT_AUTHORIZED", 0, ErrorLayoutType.MCAFE_NOT_AUTHORIZED);
        ExceptionCode.MCAFE_NOT_AUTHENTICATED_BBS = new ExceptionCode("MCAFE_NOT_AUTHENTICATED_BBS", 1);
        ExceptionCode.MCAFE_NOT_AUTHENTICATED = new ExceptionCode("MCAFE_NOT_AUTHENTICATED", 2, ErrorLayoutType.NO_PERMISSION);
        ExceptionCode.MCAFE_NOT_AUTHENTICATED_FOR_GUEST = new ExceptionCode("MCAFE_NOT_AUTHENTICATED_FOR_GUEST", 3, ErrorLayoutType.NO_PERMISSION_FOR_GUEST);
        ExceptionCode.MCAFE_BBS_PERMIT_NOREAD = new ExceptionCode("MCAFE_BBS_PERMIT_NOREAD", 4, ErrorLayoutType.NO_PERMISSION);
        ExceptionCode.MCAFE_NOT_AUTHENTICATED_ARTICLE = new ExceptionCode("MCAFE_NOT_AUTHENTICATED_ARTICLE", 5, ErrorLayoutType.ARTICLE_NO_PERMISSION);
        ExceptionCode.MCAFE_NOT_AUTHENTICATED_NEW_ARTICLE = new ExceptionCode("MCAFE_NOT_AUTHENTICATED_NEW_ARTICLE", 6);
        ExceptionCode.MCAFE_BBS_BULLETIN_WRITE_NOMOREREPLY = new ExceptionCode("MCAFE_BBS_BULLETIN_WRITE_NOMOREREPLY", 7);
        ExceptionCode.MCAFE_BBS_FEEDBACKCOMMENT_NOT_EXISTS = new ExceptionCode("MCAFE_BBS_FEEDBACKCOMMENT_NOT_EXISTS", 8);
        ExceptionCode.MCAFE_NOT_AUTHENTICATED_NEW_COMMENT = new ExceptionCode("MCAFE_NOT_AUTHENTICATED_NEW_COMMENT", 9);
        ExceptionCode.MCAFE_MEMBER_SHRTCMTREAD_NOTMEMBER_POPUP = new ExceptionCode("MCAFE_MEMBER_SHRTCMTREAD_NOTMEMBER_POPUP", 10, ErrorLayoutType.ARTICLE_NO_PERMISSION);
        ExceptionCode.MCAFE_MEMBER_POPULAR_NOTMEMBER_POPUP = new ExceptionCode("MCAFE_MEMBER_POPULAR_NOTMEMBER_POPUP", 11, ErrorLayoutType.POPULAR_ARTICLE_NO_PERMISSION);
        ExceptionCode.MCAFE_BBS_BULLETIN_READ_DELALREADY = new ExceptionCode("MCAFE_BBS_BULLETIN_READ_DELALREADY", 12, ErrorLayoutType.ARTICLE_NOT_EXIST);
        ExceptionCode.MCAFE_BBS_BULLETIN_DELETE_DELETEALREADY = new ExceptionCode("MCAFE_BBS_BULLETIN_DELETE_DELETEALREADY", 13, ErrorLayoutType.ARTICLE_NOT_EXIST);
        ExceptionCode.MPERMIT_ERROR_DELETE_FAIL = new ExceptionCode("MPERMIT_ERROR_DELETE_FAIL", 14);
        ExceptionCode.MCAFE_BBS_SHORTCOMMENT_OVER1000 = new ExceptionCode("MCAFE_BBS_SHORTCOMMENT_OVER1000", 15);
        ExceptionCode.MCAFE_BBS_SHORTCOMMENT_HIDDEN_ERROR = new ExceptionCode("MCAFE_BBS_SHORTCOMMENT_HIDDEN_ERROR", 16);
        ExceptionCode.MCAFE_ARTICLE_ADMIN_DEL_IM = new ExceptionCode("MCAFE_ARTICLE_ADMIN_DEL_IM", 17, ErrorLayoutType.ARTICLE_ADMIN_DEL_IM);
        ExceptionCode.MCAFE_BBS_BULLETIN_WRITE_TITLEERROR = new ExceptionCode("MCAFE_BBS_BULLETIN_WRITE_TITLEERROR", 18);
        ExceptionCode.MCAFE_BBS_SHORTCOMMENT_NOT_EXISTS = new ExceptionCode("MCAFE_BBS_SHORTCOMMENT_NOT_EXISTS", 19, ErrorLayoutType.COMMENT_NOT_EXIST);
        ExceptionCode.MCAFE_NOT_EXISTS = new ExceptionCode("MCAFE_NOT_EXISTS", 20, ErrorLayoutType.CAFE_NOT_EXIST);
        ExceptionCode.API_CAFE_NOT_EXISTS = new ExceptionCode("API_CAFE_NOT_EXISTS", 21, ErrorLayoutType.CAFE_NOT_EXIST);
        ExceptionCode.MCAFE_FOLDER_DELREADY = new ExceptionCode("MCAFE_FOLDER_DELREADY", 22, ErrorLayoutType.BOARD_NOT_VALID);
        ExceptionCode.MCAFE_BBS_WRONGPAGE = new ExceptionCode("MCAFE_BBS_WRONGPAGE", 23);
        ExceptionCode.MCAFE_BBS_ADMIN_DEL_IM = new ExceptionCode("MCAFE_BBS_ADMIN_DEL_IM", 24, ErrorLayoutType.ARTICLE_NO_PERMISSION);
        ExceptionCode.MCAFE_BBS_IMSI_R3 = new ExceptionCode("MCAFE_BBS_IMSI_R3", 25, ErrorLayoutType.ARTICLE_NO_PERMISSION);
        ExceptionCode.MCAFE_BBS_IMSI_R1 = new ExceptionCode("MCAFE_BBS_IMSI_R1", 26, ErrorLayoutType.ARTICLE_NO_PERMISSION);
        ExceptionCode.MCAFE_ARTICLE_IMSI_R1 = new ExceptionCode("MCAFE_ARTICLE_IMSI_R1", 27, ErrorLayoutType.ARTICLE_BLOCKED);
        ExceptionCode.MCAFE_CAFE_RESTRICT = new ExceptionCode("MCAFE_CAFE_RESTRICT", 28, ErrorLayoutType.MCAFE_CAFE_RESTRICT);
        ExceptionCode.MCAFE_CAFE_ADMIN_DEL = new ExceptionCode("MCAFE_CAFE_ADMIN_DEL", 29, ErrorLayoutType.MCAFE_CAFE_RESTRICT);
        ExceptionCode.MCAFE_CAFE_PERMANENT_BLIND = new ExceptionCode("MCAFE_CAFE_PERMANENT_BLIND", 30, ErrorLayoutType.MCAFE_CAFE_RESTRICT);
        ExceptionCode.MCAFE_CAFE_IMSI_R1 = new ExceptionCode("MCAFE_CAFE_IMSI_R1", 0x1F);
        ExceptionCode.MCAFE_CAFE_IMSI_R3 = new ExceptionCode("MCAFE_CAFE_IMSI_R3", 0x20);
        ExceptionCode.MCAFE_BBS_RESTRICT = new ExceptionCode("MCAFE_BBS_RESTRICT", 33, ErrorLayoutType.BOARD_BLOCKED);
        ExceptionCode.MPRIVATE = new ExceptionCode("MPRIVATE", 34, ErrorLayoutType.CAFE_NON_PUBLIC);
        ExceptionCode.MCAFE_MEMBER_EXIT_FORCE_FORCE = new ExceptionCode("MCAFE_MEMBER_EXIT_FORCE_FORCE", 35, ErrorLayoutType.CAFE_BAN);
        ExceptionCode.MWRONG_REQUEST = new ExceptionCode("MWRONG_REQUEST", 36);
        ExceptionCode.MCAFE_UNSUPPORTED = new ExceptionCode("MCAFE_UNSUPPORTED", 37);
        ExceptionCode.MCAFE_DETECT_WRITE_ABUSE = new ExceptionCode("MCAFE_DETECT_WRITE_ABUSE", 38);
        ExceptionCode.MCAFE_INTERNAL_TOP_ERROR = new ExceptionCode("MCAFE_INTERNAL_TOP_ERROR", 39);
        ExceptionCode.MCAFE_INTERNAL_ERROR = new ExceptionCode("MCAFE_INTERNAL_ERROR", 40, ErrorLayoutType.INTERNAL_ERROR);
        ExceptionCode.MCAFE_INTERNAL_ERROR_TIMEOUT = new ExceptionCode("MCAFE_INTERNAL_ERROR_TIMEOUT", 41);
        ExceptionCode.MCAFE_MEMBER_GRADE_MEMBER_ROLECODEERROR = new ExceptionCode("MCAFE_MEMBER_GRADE_MEMBER_ROLECODEERROR", 42);
        ExceptionCode.PERMIT_ERROR_DELETE_FAIL = new ExceptionCode("PERMIT_ERROR_DELETE_FAIL", 43);
        ExceptionCode.MSPAMWORD_ARTICLE_AUTO_MOVE_OK = new ExceptionCode("MSPAMWORD_ARTICLE_AUTO_MOVE_OK", 44);
        ExceptionCode.MCAFE_NOTICE_URGENCY = new ExceptionCode("MCAFE_NOTICE_URGENCY", 45, ErrorLayoutType.CAFE_INSPECT);
        ExceptionCode.MCAFE_NOTICE_URGENCY_TITLE = new ExceptionCode("MCAFE_NOTICE_URGENCY_TITLE", 46, ErrorLayoutType.CAFE_INSPECT);
        ExceptionCode.MCAFE_NOTICE_UPGRADE = new ExceptionCode("MCAFE_NOTICE_UPGRADE", 0x2F, ErrorLayoutType.CAFE_INSPECT);
        ExceptionCode.MALBUM_NO_UPLOAD_IMAGE = new ExceptionCode("MALBUM_NO_UPLOAD_IMAGE", 0x30);
        ExceptionCode.MCAFE_MEMBER_JOIN_NORMAL_ALREADYJOIN = new ExceptionCode("MCAFE_MEMBER_JOIN_NORMAL_ALREADYJOIN", 49);
        ExceptionCode.MCAFE_MEMBER_JOIN_NOT_NORMAL = new ExceptionCode("MCAFE_MEMBER_JOIN_NOT_NORMAL", 50);
        ExceptionCode.MCAFE_REALNAMEFAIL = new ExceptionCode("MCAFE_REALNAMEFAIL", 51);
        ExceptionCode.MREGISTER_WRONG_ANSWER = new ExceptionCode("MREGISTER_WRONG_ANSWER", 52);
        ExceptionCode.MREGISTER_WRONG_SEX_OR_BIRTHYEAR_OR_ADDRESS = new ExceptionCode("MREGISTER_WRONG_SEX_OR_BIRTHYEAR_OR_ADDRESS", 53);
        ExceptionCode.MREGISTER_FORBIDDEN_DAYS = new ExceptionCode("MREGISTER_FORBIDDEN_DAYS", 54);
        ExceptionCode.MCAFE_TODAY_JOIN_OVER = new ExceptionCode("MCAFE_TODAY_JOIN_OVER", 55);
        ExceptionCode.MCAFE_MEMBER_JOIN_NORMAL_SAMENICKEXIST = new ExceptionCode("MCAFE_MEMBER_JOIN_NORMAL_SAMENICKEXIST", 56);
        ExceptionCode.OZCAFE_NOT_AUTHENTICATED = new ExceptionCode("OZCAFE_NOT_AUTHENTICATED", 57);
        ExceptionCode.EXCEPT_HAS_NO_WRITABLE_BOARD = new ExceptionCode("EXCEPT_HAS_NO_WRITABLE_BOARD", 58);
        ExceptionCode.MQA_ADMIN_1_CHOICE = new ExceptionCode("MQA_ADMIN_1_CHOICE", 59);
        ExceptionCode.MQA_LIMIT_3_CHOICE = new ExceptionCode("MQA_LIMIT_3_CHOICE", 60);
        ExceptionCode.MQA_NO_CHOOSE_PERMISSION = new ExceptionCode("MQA_NO_CHOOSE_PERMISSION", 61);
        ExceptionCode.MQA_NO_SELF_CHOOSE = new ExceptionCode("MQA_NO_SELF_CHOOSE", 62);
        ExceptionCode.MQA_ALREADY_RECOMMEND = new ExceptionCode("MQA_ALREADY_RECOMMEND", 0x3F);
        ExceptionCode.MCAFE_FAILDE_DAUMREGDT = new ExceptionCode("MCAFE_FAILDE_DAUMREGDT", 0x40);
        ExceptionCode.MCAFE_CAFE_JOIN_CHECK = new ExceptionCode("MCAFE_CAFE_JOIN_CHECK", 65);
        ExceptionCode.MCAFE_MEMBER_JOIN_NORMAL_4BNICKNAME = new ExceptionCode("MCAFE_MEMBER_JOIN_NORMAL_4BNICKNAME", 66);
        ExceptionCode.MCAFE_MEMBER_GRADE_MEMBER_ACCESS = new ExceptionCode("MCAFE_MEMBER_GRADE_MEMBER_ACCESS", 67, ErrorLayoutType.CAFE_STOP);
        ExceptionCode.MSLEEP_CAFE_WRITE_RESTRICTION = new ExceptionCode("MSLEEP_CAFE_WRITE_RESTRICTION", 68);
        ExceptionCode.MQA_NO_SELF_RECOMMEND = new ExceptionCode("MQA_NO_SELF_RECOMMEND", 69);
        ExceptionCode.MCAFE_NOT_AUTHENTICATED_SIMPLEID = new ExceptionCode("MCAFE_NOT_AUTHENTICATED_SIMPLEID", 70);
        ExceptionCode.MESCROW_API_EXCEPTION = new ExceptionCode("MESCROW_API_EXCEPTION", 71);
        ExceptionCode.MESCROW_PARAM_EXCEPTION = new ExceptionCode("MESCROW_PARAM_EXCEPTION", 72);
        ExceptionCode.MESCROW_DEL_EXCEPTION_002 = new ExceptionCode("MESCROW_DEL_EXCEPTION_002", 73);
        ExceptionCode.MESCROW_DEL_EXCEPTION_003 = new ExceptionCode("MESCROW_DEL_EXCEPTION_003", 74);
        ExceptionCode.MESCROW_DEL_EXCEPTION_004 = new ExceptionCode("MESCROW_DEL_EXCEPTION_004", 75);
        ExceptionCode.MCAFE_FILEUPLOAD_FAIL = new ExceptionCode("MCAFE_FILEUPLOAD_FAIL", 76);
        ExceptionCode.MCAFE_FILEUPLOAD_FAIL_SIZELIMIT = new ExceptionCode("MCAFE_FILEUPLOAD_FAIL_SIZELIMIT", 77);
        ExceptionCode.MCAFE_FILEUPLOAD_FAIL_WRONGTYPE = new ExceptionCode("MCAFE_FILEUPLOAD_FAIL_WRONGTYPE", 78);
        ExceptionCode.MCAFE_BBS_MWRITE_UPLOADIMAGE_COUNTLIMIT = new ExceptionCode("MCAFE_BBS_MWRITE_UPLOADIMAGE_COUNTLIMIT", 0x4F);
        ExceptionCode.MCAFE_INTERNAL_NETWORK_ERROR = new ExceptionCode("MCAFE_INTERNAL_NETWORK_ERROR", 80, ErrorLayoutType.BAD_NETWORK);
        ExceptionCode.MCAFE_MEMBER_MODIFY_NICK_NICKNAMEERROR = new ExceptionCode("MCAFE_MEMBER_MODIFY_NICK_NICKNAMEERROR", 81);
        ExceptionCode.MCAFE_MEMBER_MODIFY_USE_SPECIALSPACE = new ExceptionCode("MCAFE_MEMBER_MODIFY_USE_SPECIALSPACE", 82);
        ExceptionCode.MCAFE_EMAIL_INVITE_NICKNAMETAGERROR = new ExceptionCode("MCAFE_EMAIL_INVITE_NICKNAMETAGERROR", 83);
        ExceptionCode.CANNOT_EXECUTE_TASK = new ExceptionCode("CANNOT_EXECUTE_TASK", 84);
        ExceptionCode.MCAFE_MEMBER_JOIN_WAIT_APPROVAL = new ExceptionCode("MCAFE_MEMBER_JOIN_WAIT_APPROVAL", 85);
        ExceptionCode.MCAFE_INTERNAL_MAINTENANCE = new ExceptionCode("MCAFE_INTERNAL_MAINTENANCE", 86);
        ExceptionCode.MCAFE_YIELD_BBS_DELETE = new ExceptionCode("MCAFE_YIELD_BBS_DELETE", 87);
        ExceptionCode.MCAFE_BBS_BULLETIN_WRITE_TITLETAG = new ExceptionCode("MCAFE_BBS_BULLETIN_WRITE_TITLETAG", 88);
        ExceptionCode.MCAFE_BBS_DELETE_WRITERONLY = new ExceptionCode("MCAFE_BBS_DELETE_WRITERONLY", 89);
        ExceptionCode.MCAFE_BBS_SHORTCOMMENT_NOT_EXISTS2 = new ExceptionCode("MCAFE_BBS_SHORTCOMMENT_NOT_EXISTS2", 90);
        ExceptionCode.MBLACKUSER = new ExceptionCode("MBLACKUSER", 91);
        ExceptionCode.MCAFE_MEMBER_JOIN_NORMAL_NOTMEMBER = new ExceptionCode("MCAFE_MEMBER_JOIN_NORMAL_NOTMEMBER", 92);
        ExceptionCode.MCAFE_MEMBER_JOIN_NORMAL_NICKTAG = new ExceptionCode("MCAFE_MEMBER_JOIN_NORMAL_NICKTAG", 93);
        ExceptionCode.MCAFE_BBS_SEARCH_NICKNAMEERROR = new ExceptionCode("MCAFE_BBS_SEARCH_NICKNAMEERROR", 94);
        ExceptionCode.MMEMO_NOMORE_MEMO = new ExceptionCode("MMEMO_NOMORE_MEMO", 0x5F);
        ExceptionCode.MMEMO_NOMORE_REPLY = new ExceptionCode("MMEMO_NOMORE_REPLY", 0x60);
        ExceptionCode.MCAFE_MEMBER_MODIFY_USE_NOT_ALLOW_NICKNAME = new ExceptionCode("MCAFE_MEMBER_MODIFY_USE_NOT_ALLOW_NICKNAME", 97);
        ExceptionCode.MCAFE_MEMBER_JOIN_NORMAL_SAMENICKEXIST_IN_WITHDRAWAL = new ExceptionCode("MCAFE_MEMBER_JOIN_NORMAL_SAMENICKEXIST_IN_WITHDRAWAL", 98);
        ExceptionCode.MSEARCH_FORBIDDEN_ADULT = new ExceptionCode("MSEARCH_FORBIDDEN_ADULT", 99);
        ExceptionCode.MSEARCH_FORBIDDEN = new ExceptionCode("MSEARCH_FORBIDDEN", 100);
        ExceptionCode.API_NINCKNAME_LENGTH_OVER = new ExceptionCode("API_NINCKNAME_LENGTH_OVER", 101);
        ExceptionCode.API_NOT_JOIN_MEMBER = new ExceptionCode("API_NOT_JOIN_MEMBER", 102);
        ExceptionCode.CAFE_LIST_NOT_EXISTS = new ExceptionCode("CAFE_LIST_NOT_EXISTS", 103);
        ExceptionCode.KEYWORD_LOAD_ERROR = new ExceptionCode("KEYWORD_LOAD_ERROR", 104, ErrorLayoutType.KEYWORD_LOAD_ERROR);
        ExceptionCode.KEYWORD_NOT_EXIST = new ExceptionCode("KEYWORD_NOT_EXIST", 105, ErrorLayoutType.KEYWORD_NOT_EXIST);
        ExceptionCode.KEYWORD_DEL_ERROR = new ExceptionCode("KEYWORD_DEL_ERROR", 106);
        ExceptionCode.KEYWORD_ADD_ERROR = new ExceptionCode("KEYWORD_ADD_ERROR", 107);
        ExceptionCode.INVALID_KEYWORD_ADD_ERROR = new ExceptionCode("INVALID_KEYWORD_ADD_ERROR", 108);
        ExceptionCode.BOARD_LIST_NOT_EXISTS = new ExceptionCode("BOARD_LIST_NOT_EXISTS", 109);
        ExceptionCode.DUPLICATION_KEYWORD_ADD_ERROR = new ExceptionCode("DUPLICATION_KEYWORD_ADD_ERROR", 110);
        ExceptionCode.MAX_KEYWORD_ADD_ERROR = new ExceptionCode("MAX_KEYWORD_ADD_ERROR", 0x6F);
        ExceptionCode.INTEREST_FEED_LIST_NOT_EXIST = new ExceptionCode("INTEREST_FEED_LIST_NOT_EXIST", 0x70, ErrorLayoutType.INTEREST_FEED_LIST_NOT_EXIST);
        ExceptionCode.INTEREST_FEED_LIST_LOAD_ERROR = new ExceptionCode("INTEREST_FEED_LIST_LOAD_ERROR", 0x71, ErrorLayoutType.INTEREST_FEED_LIST_LOAD_ERROR);
        ExceptionCode.HOTPLY_LIST_NOT_EXIST = new ExceptionCode("HOTPLY_LIST_NOT_EXIST", 0x72, ErrorLayoutType.HOTPLY_NOT_EXIST);
        ExceptionCode.HOTPLY_NOT_JOINED_ANY_CAFE = new ExceptionCode("HOTPLY_NOT_JOINED_ANY_CAFE", 0x73, ErrorLayoutType.HOTPLY_NOT_JOINED_ANY_CAFE);
        ExceptionCode.MCAFE_SEARCH_DELAY_NOTICE = new ExceptionCode("MCAFE_SEARCH_DELAY_NOTICE", 0x74);
        ExceptionCode.API_RESULT_EXCEPTION = new ExceptionCode("API_RESULT_EXCEPTION", 0x75, ErrorLayoutType.API_RESULT_EXCEPTION);
        ExceptionCode.MCAFE_MEMBER_EXIT_SAMEDAY_JOINFAIL = new ExceptionCode("MCAFE_MEMBER_EXIT_SAMEDAY_JOINFAIL", 0x76);
        ExceptionCode.MCAFE_MEMBER_EXIT_SELF_NOEXITFOUNDER = new ExceptionCode("MCAFE_MEMBER_EXIT_SELF_NOEXITFOUNDER", 0x77);
        ExceptionCode.API_RESULT_CONTENT_TYPE_EXCEPTION = new ExceptionCode("API_RESULT_CONTENT_TYPE_EXCEPTION", 120, ErrorLayoutType.API_RESULT_CONTENT_TYPE_EXCEPTION);
        ExceptionCode.API_RESULT_JSON_PARSE_EXCEPTION = new ExceptionCode("API_RESULT_JSON_PARSE_EXCEPTION", 0x79, ErrorLayoutType.API_RESULT_JSON_PARSE_EXCEPTION);
        ExceptionCode.MGROUP_MSGBOX_BLOCKED_CAFE = new ExceptionCode("MGROUP_MSGBOX_BLOCKED_CAFE", 0x7A);
        ExceptionCode.MSGBOX_SEND_FAIL_BY_DAILY_TARGET_COUNT = new ExceptionCode("MSGBOX_SEND_FAIL_BY_DAILY_TARGET_COUNT", 0x7B);
        ExceptionCode.MSGBOX_SEND_FAIL_BY_RECEIVER_CAFE_BLOCK = new ExceptionCode("MSGBOX_SEND_FAIL_BY_RECEIVER_CAFE_BLOCK", 0x7C);
        ExceptionCode.MSGBOX_SEND_FAIL_BY_SENDER_CAFE_BLOCK = new ExceptionCode("MSGBOX_SEND_FAIL_BY_SENDER_CAFE_BLOCK", 0x7D);
        ExceptionCode.MCAFE_LONG_TIME_NO_VISIT = new ExceptionCode("MCAFE_LONG_TIME_NO_VISIT", 0x7E);
        ExceptionCode.MCAFE_BBS_PROVISIONAL = new ExceptionCode("MCAFE_BBS_PROVISIONAL", 0x7F);
        ExceptionCode.MCAFE_CREATE_CHAT_FAILED = new ExceptionCode("MCAFE_CREATE_CHAT_FAILED", 0x80);
        ExceptionCode.MCAFE_BBS_SHORTCOMMENT_WRITE_LIMIT_EXCEEDED = new ExceptionCode("MCAFE_BBS_SHORTCOMMENT_WRITE_LIMIT_EXCEEDED", 0x81);
        ExceptionCode.MCAFE_BBS_SHORTCOMMENT_WRITE_CONTINUOUS_ATTEMPT_FAILED = new ExceptionCode("MCAFE_BBS_SHORTCOMMENT_WRITE_CONTINUOUS_ATTEMPT_FAILED", 130);
        ExceptionCode.$VALUES = new ExceptionCode[]{ExceptionCode.MCAFE_NOT_AUTHORIZED, ExceptionCode.MCAFE_NOT_AUTHENTICATED_BBS, ExceptionCode.MCAFE_NOT_AUTHENTICATED, ExceptionCode.MCAFE_NOT_AUTHENTICATED_FOR_GUEST, ExceptionCode.MCAFE_BBS_PERMIT_NOREAD, ExceptionCode.MCAFE_NOT_AUTHENTICATED_ARTICLE, ExceptionCode.MCAFE_NOT_AUTHENTICATED_NEW_ARTICLE, ExceptionCode.MCAFE_BBS_BULLETIN_WRITE_NOMOREREPLY, ExceptionCode.MCAFE_BBS_FEEDBACKCOMMENT_NOT_EXISTS, ExceptionCode.MCAFE_NOT_AUTHENTICATED_NEW_COMMENT, ExceptionCode.MCAFE_MEMBER_SHRTCMTREAD_NOTMEMBER_POPUP, ExceptionCode.MCAFE_MEMBER_POPULAR_NOTMEMBER_POPUP, ExceptionCode.MCAFE_BBS_BULLETIN_READ_DELALREADY, ExceptionCode.MCAFE_BBS_BULLETIN_DELETE_DELETEALREADY, ExceptionCode.MPERMIT_ERROR_DELETE_FAIL, ExceptionCode.MCAFE_BBS_SHORTCOMMENT_OVER1000, ExceptionCode.MCAFE_BBS_SHORTCOMMENT_HIDDEN_ERROR, ExceptionCode.MCAFE_ARTICLE_ADMIN_DEL_IM, ExceptionCode.MCAFE_BBS_BULLETIN_WRITE_TITLEERROR, ExceptionCode.MCAFE_BBS_SHORTCOMMENT_NOT_EXISTS, ExceptionCode.MCAFE_NOT_EXISTS, ExceptionCode.API_CAFE_NOT_EXISTS, ExceptionCode.MCAFE_FOLDER_DELREADY, ExceptionCode.MCAFE_BBS_WRONGPAGE, ExceptionCode.MCAFE_BBS_ADMIN_DEL_IM, ExceptionCode.MCAFE_BBS_IMSI_R3, ExceptionCode.MCAFE_BBS_IMSI_R1, ExceptionCode.MCAFE_ARTICLE_IMSI_R1, ExceptionCode.MCAFE_CAFE_RESTRICT, ExceptionCode.MCAFE_CAFE_ADMIN_DEL, ExceptionCode.MCAFE_CAFE_PERMANENT_BLIND, ExceptionCode.MCAFE_CAFE_IMSI_R1, ExceptionCode.MCAFE_CAFE_IMSI_R3, ExceptionCode.MCAFE_BBS_RESTRICT, ExceptionCode.MPRIVATE, ExceptionCode.MCAFE_MEMBER_EXIT_FORCE_FORCE, ExceptionCode.MWRONG_REQUEST, ExceptionCode.MCAFE_UNSUPPORTED, ExceptionCode.MCAFE_DETECT_WRITE_ABUSE, ExceptionCode.MCAFE_INTERNAL_TOP_ERROR, ExceptionCode.MCAFE_INTERNAL_ERROR, ExceptionCode.MCAFE_INTERNAL_ERROR_TIMEOUT, ExceptionCode.MCAFE_MEMBER_GRADE_MEMBER_ROLECODEERROR, ExceptionCode.PERMIT_ERROR_DELETE_FAIL, ExceptionCode.MSPAMWORD_ARTICLE_AUTO_MOVE_OK, ExceptionCode.MCAFE_NOTICE_URGENCY, ExceptionCode.MCAFE_NOTICE_URGENCY_TITLE, ExceptionCode.MCAFE_NOTICE_UPGRADE, ExceptionCode.MALBUM_NO_UPLOAD_IMAGE, ExceptionCode.MCAFE_MEMBER_JOIN_NORMAL_ALREADYJOIN, ExceptionCode.MCAFE_MEMBER_JOIN_NOT_NORMAL, ExceptionCode.MCAFE_REALNAMEFAIL, ExceptionCode.MREGISTER_WRONG_ANSWER, ExceptionCode.MREGISTER_WRONG_SEX_OR_BIRTHYEAR_OR_ADDRESS, ExceptionCode.MREGISTER_FORBIDDEN_DAYS, ExceptionCode.MCAFE_TODAY_JOIN_OVER, ExceptionCode.MCAFE_MEMBER_JOIN_NORMAL_SAMENICKEXIST, ExceptionCode.OZCAFE_NOT_AUTHENTICATED, ExceptionCode.EXCEPT_HAS_NO_WRITABLE_BOARD, ExceptionCode.MQA_ADMIN_1_CHOICE, ExceptionCode.MQA_LIMIT_3_CHOICE, ExceptionCode.MQA_NO_CHOOSE_PERMISSION, ExceptionCode.MQA_NO_SELF_CHOOSE, ExceptionCode.MQA_ALREADY_RECOMMEND, ExceptionCode.MCAFE_FAILDE_DAUMREGDT, ExceptionCode.MCAFE_CAFE_JOIN_CHECK, ExceptionCode.MCAFE_MEMBER_JOIN_NORMAL_4BNICKNAME, ExceptionCode.MCAFE_MEMBER_GRADE_MEMBER_ACCESS, ExceptionCode.MSLEEP_CAFE_WRITE_RESTRICTION, ExceptionCode.MQA_NO_SELF_RECOMMEND, ExceptionCode.MCAFE_NOT_AUTHENTICATED_SIMPLEID, ExceptionCode.MESCROW_API_EXCEPTION, ExceptionCode.MESCROW_PARAM_EXCEPTION, ExceptionCode.MESCROW_DEL_EXCEPTION_002, ExceptionCode.MESCROW_DEL_EXCEPTION_003, ExceptionCode.MESCROW_DEL_EXCEPTION_004, ExceptionCode.MCAFE_FILEUPLOAD_FAIL, ExceptionCode.MCAFE_FILEUPLOAD_FAIL_SIZELIMIT, ExceptionCode.MCAFE_FILEUPLOAD_FAIL_WRONGTYPE, ExceptionCode.MCAFE_BBS_MWRITE_UPLOADIMAGE_COUNTLIMIT, ExceptionCode.MCAFE_INTERNAL_NETWORK_ERROR, ExceptionCode.MCAFE_MEMBER_MODIFY_NICK_NICKNAMEERROR, ExceptionCode.MCAFE_MEMBER_MODIFY_USE_SPECIALSPACE, ExceptionCode.MCAFE_EMAIL_INVITE_NICKNAMETAGERROR, ExceptionCode.CANNOT_EXECUTE_TASK, ExceptionCode.MCAFE_MEMBER_JOIN_WAIT_APPROVAL, ExceptionCode.MCAFE_INTERNAL_MAINTENANCE, ExceptionCode.MCAFE_YIELD_BBS_DELETE, ExceptionCode.MCAFE_BBS_BULLETIN_WRITE_TITLETAG, ExceptionCode.MCAFE_BBS_DELETE_WRITERONLY, ExceptionCode.MCAFE_BBS_SHORTCOMMENT_NOT_EXISTS2, ExceptionCode.MBLACKUSER, ExceptionCode.MCAFE_MEMBER_JOIN_NORMAL_NOTMEMBER, ExceptionCode.MCAFE_MEMBER_JOIN_NORMAL_NICKTAG, ExceptionCode.MCAFE_BBS_SEARCH_NICKNAMEERROR, ExceptionCode.MMEMO_NOMORE_MEMO, ExceptionCode.MMEMO_NOMORE_REPLY, ExceptionCode.MCAFE_MEMBER_MODIFY_USE_NOT_ALLOW_NICKNAME, ExceptionCode.MCAFE_MEMBER_JOIN_NORMAL_SAMENICKEXIST_IN_WITHDRAWAL, ExceptionCode.MSEARCH_FORBIDDEN_ADULT, ExceptionCode.MSEARCH_FORBIDDEN, ExceptionCode.API_NINCKNAME_LENGTH_OVER, ExceptionCode.API_NOT_JOIN_MEMBER, ExceptionCode.CAFE_LIST_NOT_EXISTS, ExceptionCode.KEYWORD_LOAD_ERROR, ExceptionCode.KEYWORD_NOT_EXIST, ExceptionCode.KEYWORD_DEL_ERROR, ExceptionCode.KEYWORD_ADD_ERROR, ExceptionCode.INVALID_KEYWORD_ADD_ERROR, ExceptionCode.BOARD_LIST_NOT_EXISTS, ExceptionCode.DUPLICATION_KEYWORD_ADD_ERROR, ExceptionCode.MAX_KEYWORD_ADD_ERROR, ExceptionCode.INTEREST_FEED_LIST_NOT_EXIST, ExceptionCode.INTEREST_FEED_LIST_LOAD_ERROR, ExceptionCode.HOTPLY_LIST_NOT_EXIST, ExceptionCode.HOTPLY_NOT_JOINED_ANY_CAFE, ExceptionCode.MCAFE_SEARCH_DELAY_NOTICE, ExceptionCode.API_RESULT_EXCEPTION, ExceptionCode.MCAFE_MEMBER_EXIT_SAMEDAY_JOINFAIL, ExceptionCode.MCAFE_MEMBER_EXIT_SELF_NOEXITFOUNDER, ExceptionCode.API_RESULT_CONTENT_TYPE_EXCEPTION, ExceptionCode.API_RESULT_JSON_PARSE_EXCEPTION, ExceptionCode.MGROUP_MSGBOX_BLOCKED_CAFE, ExceptionCode.MSGBOX_SEND_FAIL_BY_DAILY_TARGET_COUNT, ExceptionCode.MSGBOX_SEND_FAIL_BY_RECEIVER_CAFE_BLOCK, ExceptionCode.MSGBOX_SEND_FAIL_BY_SENDER_CAFE_BLOCK, ExceptionCode.MCAFE_LONG_TIME_NO_VISIT, ExceptionCode.MCAFE_BBS_PROVISIONAL, ExceptionCode.MCAFE_CREATE_CHAT_FAILED, ExceptionCode.MCAFE_BBS_SHORTCOMMENT_WRITE_LIMIT_EXCEEDED, ExceptionCode.MCAFE_BBS_SHORTCOMMENT_WRITE_CONTINUOUS_ATTEMPT_FAILED};
    }

    private ExceptionCode(String s, int v) {
        super(s, v);
        this.errorLayoutType = null;
    }

    private ExceptionCode(String s, int v, ErrorLayoutType errorLayoutType0) {
        super(s, v);
        this.errorLayoutType = errorLayoutType0;
    }

    public Board getBoard() {
        return this.board;
    }

    public CafeInfo getCafeInfo() {
        return this.cafeInfo;
    }

    public static ErrorLayoutType getErrorLayoutType(Exception exception0) {
        return ExceptionCode.getExceptionCode(exception0).getErrorLayoutType();
    }

    public static ErrorLayoutType getErrorLayoutType(Throwable throwable0) {
        if(throwable0 instanceof IOException) {
            return ErrorLayoutType.BAD_NETWORK;
        }
        if(throwable0 instanceof ApiResponseContentTypeException) {
            return ErrorLayoutType.API_RESULT_CONTENT_TYPE_EXCEPTION;
        }
        return throwable0 instanceof Exception ? ExceptionCode.getExceptionCode(((Exception)throwable0)).getErrorLayoutType() : ErrorLayoutType.INTERNAL_ERROR;
    }

    public ErrorLayoutType getErrorLayoutType() {
        return this.errorLayoutType == null ? ErrorLayoutType.INTERNAL_ERROR : this.errorLayoutType;
    }

    public ErrorLayoutType getErrorLayoutTypeForBoard() {
        if(this.isBoardNotValidException()) {
            return ErrorLayoutType.BOARD_NOT_VALID;
        }
        if(this.isBoardBlockedException()) {
            return ErrorLayoutType.BOARD_BLOCKED;
        }
        return this.isNetworkError() ? ErrorLayoutType.BAD_NETWORK : ErrorLayoutType.INTERNAL_ERROR;
    }

    public static ErrorLayoutType getErrorLayoutTypeForProfile(int v, Exception exception0) {
        switch(v) {
            case 200: {
                return ErrorLayoutType.MEMBER_NOT_EXIST;
            }
            case 402: {
                return ErrorLayoutType.MEMBER_NOT_JOIN_MEMBER;
            }
            case 20019: {
                return ErrorLayoutType.MEMBER_NOT_JOIN_MEMBER;
            }
            case 20020: {
                return ErrorLayoutType.MEMBER_NOT_EXIST;
            }
            default: {
                try {
                    return ((NestedCafeException)exception0).getExceptionCode().getErrorLayoutType();
                }
                catch(Exception unused_ex) {
                    return ErrorLayoutType.INTERNAL_ERROR;
                }
            }
        }
    }

    public static ExceptionCode getExceptionCode(Exception exception0) {
        ExceptionCode exceptionCode0;
        if(exception0 instanceof DAOException) {
            exceptionCode0 = ((DAOException)exception0).getExceptionCode();
        }
        else {
            exceptionCode0 = exception0 instanceof IOException ? ExceptionCode.MCAFE_INTERNAL_NETWORK_ERROR : ExceptionCode.MCAFE_INTERNAL_ERROR;
        }
        b.log(exception0);
        return exceptionCode0;
    }

    public static ExceptionCode getExceptionCode(Throwable throwable0) {
        ExceptionCode exceptionCode0;
        if(throwable0 instanceof DAOException) {
            exceptionCode0 = ((DAOException)throwable0).getExceptionCode();
        }
        else {
            exceptionCode0 = throwable0 instanceof IOException ? ExceptionCode.MCAFE_INTERNAL_NETWORK_ERROR : ExceptionCode.MCAFE_INTERNAL_ERROR;
        }
        b.log(new Exception(throwable0));
        return exceptionCode0;
    }

    public Member getMember() {
        return this.member;
    }

    // 去混淆评级： 低(40)
    private boolean isBoardBlockedException() {
        return ExceptionCode.MCAFE_BBS_RESTRICT.equals(this) || ExceptionCode.MCAFE_BBS_ADMIN_DEL_IM.equals(this) || ExceptionCode.MCAFE_BBS_IMSI_R1.equals(this) || ExceptionCode.MCAFE_BBS_IMSI_R3.equals(this);
    }

    // 去混淆评级： 中等(50)
    public boolean isBoardNotValidException() {
        return ExceptionCode.MCAFE_NOT_AUTHENTICATED.equals(this) || ExceptionCode.MCAFE_NOT_AUTHENTICATED_FOR_GUEST.equals(this) || ExceptionCode.MCAFE_NOT_AUTHENTICATED_BBS.equals(this) || ExceptionCode.MCAFE_BBS_PERMIT_NOREAD.equals(this) || ExceptionCode.MCAFE_FOLDER_DELREADY.equals(this);
    }

    // 去混淆评级： 中等(60)
    public boolean isHideTabbarException() {
        return ExceptionCode.MCAFE_CAFE_ADMIN_DEL.equals(this) || ExceptionCode.MCAFE_BBS_RESTRICT.equals(this) || ExceptionCode.MCAFE_FOLDER_DELREADY.equals(this) || ExceptionCode.MCAFE_BBS_PERMIT_NOREAD.equals(this) || ExceptionCode.MCAFE_ARTICLE_IMSI_R1.equals(this) || ExceptionCode.MCAFE_MEMBER_EXIT_FORCE_FORCE.equals(this);
    }

    public boolean isLongTimeNoVisit() {
        return ExceptionCode.MCAFE_LONG_TIME_NO_VISIT.equals(this);
    }

    private boolean isNetworkError() {
        return ExceptionCode.MCAFE_INTERNAL_NETWORK_ERROR.equals(this);
    }

    public void setBoard(Board board0) {
        this.board = board0;
    }

    public void setCafeInfo(CafeInfo cafeInfo0) {
        this.cafeInfo = cafeInfo0;
    }

    public void setLayoutDesc(ExceptionType exceptionType0) {
        ErrorLayoutType errorLayoutType0 = this.getErrorLayoutType();
        SpannableStringBuilder spannableStringBuilder0 = new SpannableStringBuilder();
        Context context0 = MainApplication.getInstance().getApplicationContext();
        try {
            if(ExceptionCode.API_RESULT_EXCEPTION.equals(this)) {
                if("402".equals(exceptionType0.getResultCode())) {
                    exceptionType0.setResultMessage(context0.getString(Z0.MCAFE_NOT_LOGIN));
                }
                spannableStringBuilder0.append(exceptionType0.getResultMessage());
            }
            else if(ExceptionCode.MCAFE_NOT_AUTHENTICATED.equals(this) || ExceptionCode.MCAFE_NOT_AUTHENTICATED_FOR_GUEST.equals(this)) {
                spannableStringBuilder0.append(p0.getReadNoPermString(context0, exceptionType0.getCafeInfo(), exceptionType0.getBoard(), exceptionType0.getMember(), Z0.MCAFE_NOT_AUTHENTICATED_ARTICLE));
            }
            else if(ExceptionCode.MCAFE_NOTICE_URGENCY.equals(this) || ExceptionCode.MCAFE_NOTICE_URGENCY_TITLE.equals(this) || ExceptionCode.MCAFE_NOTICE_UPGRADE.equals(this)) {
                String[] arr_s = {K.convertToDateFormatForMeridiem(K.parseForArticle(exceptionType0.getStartTime())), K.defaultMobileTime(K.parseForArticle(exceptionType0.getEndTime()))};
                spannableStringBuilder0.append(z.getTemplateMessage(context0, Z0.MCAFE_NOTICE_URGENCY, arr_s));
            }
        }
        catch(Exception unused_ex) {
        }
        errorLayoutType0.setDesc(spannableStringBuilder0);
    }

    public void setMember(Member member0) {
        this.member = member0;
    }

    public static ExceptionCode valueOf(String s) {
        return (ExceptionCode)Enum.valueOf(ExceptionCode.class, s);
    }

    public static ExceptionCode[] values() {
        return (ExceptionCode[])ExceptionCode.$VALUES.clone();
    }
}

