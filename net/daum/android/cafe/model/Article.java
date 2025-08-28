package net.daum.android.cafe.model;

import B.e;
import androidx.compose.animation.j0;
import androidx.compose.ui.contentcapture.a;
import com.google.common.base.z;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.text.Regex;
import net.daum.android.cafe.model.article.SequenceArticleMeta;
import net.daum.android.cafe.model.block.Block;
import net.daum.android.cafe.model.history.ReadUnreadCheckable;
import r6.c;

@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000B\n\u0002\b\u0006\n\u0002\u0010\u000E\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b,\n\u0002\u0010\t\n\u0002\b/\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000F\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u000B\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b$\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0017\u0018\u0000 \u00DA\u00012\u00020\u0001:\u0004\u00D9\u0001\u00DA\u0001B\u0007\u00A2\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u00AF\u0001\u001A\u00030\u00B0\u00012\u0007\u0010\u00B1\u0001\u001A\u00020\u000BJ\b\u0010\u00B2\u0001\u001A\u00030\u00B0\u0001J\u0013\u0010\u00B9\u0001\u001A\u00030\u00A8\u00012\u0007\u0010\u00BA\u0001\u001A\u00020\u0012H\u0002J\u0007\u0010\u00BB\u0001\u001A\u00020\u0012J\u0007\u0010\u00BF\u0001\u001A\u00020\u000BJ\u001A\u0010\u00C1\u0001\u001A\u00030\u00B0\u00012\u0007\u0010\u0097\u0001\u001A\u00020\u00162\u0007\u0010\u0096\u0001\u001A\u00020\u000BJ\u0007\u0010\u0098\u0001\u001A\u00020\u0012J\u0010\u0010\u00C2\u0001\u001A\u00020\u00122\u0007\u0010\u00C3\u0001\u001A\u00020\u0016J\u0010\u0010\u00C4\u0001\u001A\u00020\u000B2\u0007\u0010\u00C3\u0001\u001A\u00020\u0016J\u0010\u0010\u00C5\u0001\u001A\u00020\u000B2\u0007\u0010\u00C3\u0001\u001A\u00020\u0016J\u0010\u0010\u00C6\u0001\u001A\u00020\u00162\u0007\u0010\u00C3\u0001\u001A\u00020\u0016J\u0013\u0010\u00D0\u0001\u001A\u0005\u0018\u00010\u00A8\u00012\u0007\u0010\u00D1\u0001\u001A\u00020\u0016J\u0012\u0010\u00D2\u0001\u001A\u00020\u00122\u0007\u0010\u00D3\u0001\u001A\u00020\u0012H\u0002J\t\u0010\u00D8\u0001\u001A\u00020\u0012H\u0016R\u001C\u0010\u0004\u001A\u0004\u0018\u00010\u0005X\u0086\u000E\u00A2\u0006\u000E\n\u0000\u001A\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u0016\u0010\n\u001A\u00020\u000B8\u0006X\u0087D\u00A2\u0006\b\n\u0000\u001A\u0004\b\n\u0010\fR\u001A\u0010\r\u001A\u00020\u000BX\u0086\u000E\u00A2\u0006\u000E\n\u0000\u001A\u0004\b\u000E\u0010\f\"\u0004\b\u000F\u0010\u0010R\u0014\u0010\u0011\u001A\u00020\u0012X\u0086D\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014R\u001A\u0010\u0015\u001A\u00020\u0016X\u0086\u000E\u00A2\u0006\u000E\n\u0000\u001A\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001AR\u0014\u0010\u001B\u001A\u00020\u000BX\u0086D\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001C\u0010\fR\u001A\u0010\u001D\u001A\u00020\u0016X\u0086\u000E\u00A2\u0006\u000E\n\u0000\u001A\u0004\b\u001E\u0010\u0018\"\u0004\b\u001F\u0010\u001AR\u001A\u0010 \u001A\u00020\u0012X\u0086\u000E\u00A2\u0006\u000E\n\u0000\u001A\u0004\b!\u0010\u0014\"\u0004\b\"\u0010#R\u001A\u0010$\u001A\u00020\u0012X\u0086\u000E\u00A2\u0006\u000E\n\u0000\u001A\u0004\b%\u0010\u0014\"\u0004\b&\u0010#R\u0014\u0010\'\u001A\u00020\u000BX\u0086D\u00A2\u0006\b\n\u0000\u001A\u0004\b(\u0010\fR\u0014\u0010)\u001A\u00020\u000BX\u0086D\u00A2\u0006\b\n\u0000\u001A\u0004\b*\u0010\fR\u0014\u0010+\u001A\u00020\u000BX\u0086D\u00A2\u0006\b\n\u0000\u001A\u0004\b,\u0010\fR\u0014\u0010-\u001A\u00020\u0012X\u0086D\u00A2\u0006\b\n\u0000\u001A\u0004\b.\u0010\u0014R\u0014\u0010/\u001A\u00020\u000BX\u0086D\u00A2\u0006\b\n\u0000\u001A\u0004\b0\u0010\fR\u0014\u00101\u001A\u00020\u0012X\u0086D\u00A2\u0006\b\n\u0000\u001A\u0004\b2\u0010\u0014R\u0016\u00103\u001A\u00020\u000B8\u0006X\u0087D\u00A2\u0006\b\n\u0000\u001A\u0004\b3\u0010\fR\u0014\u00104\u001A\u00020\u0016X\u0086D\u00A2\u0006\b\n\u0000\u001A\u0004\b5\u0010\u0018R\u0014\u00106\u001A\u00020\u0016X\u0086D\u00A2\u0006\b\n\u0000\u001A\u0004\b7\u0010\u0018R\u0014\u00108\u001A\u00020\u000BX\u0086D\u00A2\u0006\b\n\u0000\u001A\u0004\b9\u0010\fR\u0014\u0010:\u001A\u00020\u0016X\u0086D\u00A2\u0006\b\n\u0000\u001A\u0004\b;\u0010\u0018R\u0014\u0010<\u001A\u00020\u0012X\u0086D\u00A2\u0006\b\n\u0000\u001A\u0004\b=\u0010\u0014R\u0014\u0010>\u001A\u00020\u0016X\u0086D\u00A2\u0006\b\n\u0000\u001A\u0004\b?\u0010\u0018R\u0014\u0010@\u001A\u00020\u0016X\u0086D\u00A2\u0006\b\n\u0000\u001A\u0004\bA\u0010\u0018R\u0014\u0010B\u001A\u00020CX\u0086D\u00A2\u0006\b\n\u0000\u001A\u0004\bD\u0010ER\u0014\u0010F\u001A\u00020\u0012X\u0086D\u00A2\u0006\b\n\u0000\u001A\u0004\bG\u0010\u0014R\u0014\u0010H\u001A\u00020\u0016X\u0086D\u00A2\u0006\b\n\u0000\u001A\u0004\bI\u0010\u0018R\u0014\u0010J\u001A\u00020\u0012X\u0086D\u00A2\u0006\b\n\u0000\u001A\u0004\bK\u0010\u0014R\u001A\u0010L\u001A\u00020\u0012X\u0086\u000E\u00A2\u0006\u000E\n\u0000\u001A\u0004\bM\u0010\u0014\"\u0004\bN\u0010#R\u001A\u0010O\u001A\u00020\u0016X\u0086\u000E\u00A2\u0006\u000E\n\u0000\u001A\u0004\bP\u0010\u0018\"\u0004\bQ\u0010\u001AR\u0014\u0010R\u001A\u00020\u0012X\u0086D\u00A2\u0006\b\n\u0000\u001A\u0004\bS\u0010\u0014R\u0014\u0010T\u001A\u00020\u0012X\u0086D\u00A2\u0006\b\n\u0000\u001A\u0004\bU\u0010\u0014R\u001A\u0010V\u001A\u00020\u0012X\u0086\u000E\u00A2\u0006\u000E\n\u0000\u001A\u0004\bW\u0010\u0014\"\u0004\bX\u0010#R\u001A\u0010Y\u001A\u00020\u0012X\u0086\u000E\u00A2\u0006\u000E\n\u0000\u001A\u0004\bZ\u0010\u0014\"\u0004\b[\u0010#R\u0014\u0010\\\u001A\u00020\u0012X\u0086D\u00A2\u0006\b\n\u0000\u001A\u0004\b]\u0010\u0014R\u0014\u0010^\u001A\u00020\u0012X\u0086D\u00A2\u0006\b\n\u0000\u001A\u0004\b_\u0010\u0014R\u0014\u0010`\u001A\u00020\u0012X\u0086D\u00A2\u0006\b\n\u0000\u001A\u0004\ba\u0010\u0014R\u0014\u0010b\u001A\u00020\u0012X\u0086D\u00A2\u0006\b\n\u0000\u001A\u0004\bb\u0010\u0014R\u0014\u0010c\u001A\u00020\u0012X\u0086D\u00A2\u0006\b\n\u0000\u001A\u0004\bc\u0010\u0014R\u0016\u0010d\u001A\u00020\u000B8\u0006X\u0087D\u00A2\u0006\b\n\u0000\u001A\u0004\bd\u0010\fR\u0014\u0010e\u001A\u00020\u000BX\u0086D\u00A2\u0006\b\n\u0000\u001A\u0004\bf\u0010\fR\u0014\u0010g\u001A\u00020\u0012X\u0086D\u00A2\u0006\b\n\u0000\u001A\u0004\bh\u0010\u0014R\u001C\u0010i\u001A\u0004\u0018\u00010\u0012X\u0086\u000E\u00A2\u0006\u000E\n\u0000\u001A\u0004\bj\u0010\u0014\"\u0004\bk\u0010#R\u001C\u0010l\u001A\u0004\u0018\u00010\u0012X\u0086\u000E\u00A2\u0006\u000E\n\u0000\u001A\u0004\bm\u0010\u0014\"\u0004\bn\u0010#R\u001A\u0010o\u001A\u00020\u0016X\u0086\u000E\u00A2\u0006\u000E\n\u0000\u001A\u0004\bp\u0010\u0018\"\u0004\bq\u0010\u001AR\"\u0010r\u001A\n\u0012\u0004\u0012\u00020t\u0018\u00010sX\u0086\u000E\u00A2\u0006\u000E\n\u0000\u001A\u0004\bu\u0010v\"\u0004\bw\u0010xR\u000E\u0010y\u001A\u00020\u0012X\u0082D\u00A2\u0006\u0002\n\u0000R\u0013\u0010z\u001A\u0004\u0018\u00010{\u00A2\u0006\b\n\u0000\u001A\u0004\b|\u0010}R\u0013\u0010~\u001A\u0004\u0018\u00010{\u00A2\u0006\b\n\u0000\u001A\u0004\b\u007F\u0010}R\u0016\u0010\u0080\u0001\u001A\u00020\u0012X\u0086D\u00A2\u0006\t\n\u0000\u001A\u0005\b\u0081\u0001\u0010\u0014R\u001D\u0010\u0082\u0001\u001A\u00020\u000BX\u0086\u000E\u00A2\u0006\u0010\n\u0000\u001A\u0005\b\u0082\u0001\u0010\f\"\u0005\b\u0083\u0001\u0010\u0010R\u0016\u0010\u0084\u0001\u001A\u00020\u0012X\u0086D\u00A2\u0006\t\n\u0000\u001A\u0005\b\u0085\u0001\u0010\u0014R\u0015\u0010\u0086\u0001\u001A\u0004\u0018\u00010\u0012\u00A2\u0006\t\n\u0000\u001A\u0005\b\u0087\u0001\u0010\u0014R\u001B\u0010\u0088\u0001\u001A\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010s\u00A2\u0006\t\n\u0000\u001A\u0005\b\u0089\u0001\u0010vR\u0017\u0010\u008A\u0001\u001A\u0005\u0018\u00010\u008B\u0001\u00A2\u0006\n\n\u0000\u001A\u0006\b\u008C\u0001\u0010\u008D\u0001R\u0016\u0010\u008E\u0001\u001A\u00020\u0016X\u0086D\u00A2\u0006\t\n\u0000\u001A\u0005\b\u008F\u0001\u0010\u0018R\u0013\u0010\u0090\u0001\u001A\u00020\u000B8F\u00A2\u0006\u0007\u001A\u0005\b\u0090\u0001\u0010\fR\u001F\u0010\u0091\u0001\u001A\u0004\u0018\u00010\u0012X\u0086\u000E\u00A2\u0006\u0010\n\u0000\u001A\u0005\b\u0092\u0001\u0010\u0014\"\u0005\b\u0093\u0001\u0010#R\u0016\u0010\u0094\u0001\u001A\u00020\u000BX\u0086D\u00A2\u0006\t\n\u0000\u001A\u0005\b\u0094\u0001\u0010\fR!\u0010\u0096\u0001\u001A\u00020\u000B2\u0007\u0010\u0095\u0001\u001A\u00020\u000B@BX\u0086\u000E\u00A2\u0006\t\n\u0000\u001A\u0005\b\u0096\u0001\u0010\fR\u001D\u0010\u0097\u0001\u001A\u00020\u0016X\u0086\u000E\u00A2\u0006\u0010\n\u0000\u001A\u0005\b\u0098\u0001\u0010\u0018\"\u0005\b\u0099\u0001\u0010\u001AR\u0016\u0010\u009A\u0001\u001A\u00020\u000BX\u0086D\u00A2\u0006\t\n\u0000\u001A\u0005\b\u009A\u0001\u0010\fR\"\u0010\u009B\u0001\u001A\u0005\u0018\u00010\u009C\u0001X\u0086\u000E\u00A2\u0006\u0012\n\u0000\u001A\u0006\b\u009D\u0001\u0010\u009E\u0001\"\u0006\b\u009F\u0001\u0010\u00A0\u0001R$\u0010\u00A1\u0001\u001A\u0004\u0018\u00010CX\u0086\u000E\u00A2\u0006\u0015\n\u0003\u0010\u00A6\u0001\u001A\u0006\b\u00A2\u0001\u0010\u00A3\u0001\"\u0006\b\u00A4\u0001\u0010\u00A5\u0001R\u0017\u0010\u00A7\u0001\u001A\u0005\u0018\u00010\u00A8\u00018F\u00A2\u0006\b\u001A\u0006\b\u00A9\u0001\u0010\u00AA\u0001R\u0013\u0010\u00AB\u0001\u001A\u00020\u00128F\u00A2\u0006\u0007\u001A\u0005\b\u00AC\u0001\u0010\u0014R\u0013\u0010\u00AD\u0001\u001A\u00020\u000B8F\u00A2\u0006\u0007\u001A\u0005\b\u00AD\u0001\u0010\fR\u0013\u0010\u00AE\u0001\u001A\u00020\u000B8F\u00A2\u0006\u0007\u001A\u0005\b\u00AE\u0001\u0010\fR\u0013\u0010\u00B3\u0001\u001A\u00020\u00128F\u00A2\u0006\u0007\u001A\u0005\b\u00B4\u0001\u0010\u0014R\u0013\u0010\u00B5\u0001\u001A\u00020\u00128F\u00A2\u0006\u0007\u001A\u0005\b\u00B6\u0001\u0010\u0014R\u0013\u0010\u00B7\u0001\u001A\u00020\u000B8F\u00A2\u0006\u0007\u001A\u0005\b\u00B7\u0001\u0010\fR\u0013\u0010\u00B8\u0001\u001A\u00020\u000B8F\u00A2\u0006\u0007\u001A\u0005\b\u00B8\u0001\u0010\fR(\u0010\u00BC\u0001\u001A\u00020\u00122\u0007\u0010\u00BA\u0001\u001A\u00020\u00128F@FX\u0086\u000E\u00A2\u0006\u000E\u001A\u0005\b\u00BD\u0001\u0010\u0014\"\u0005\b\u00BE\u0001\u0010#R\u0013\u0010\u00C0\u0001\u001A\u00020\u000B8F\u00A2\u0006\u0007\u001A\u0005\b\u00C0\u0001\u0010\fR\u0013\u0010\u00C7\u0001\u001A\u00020\u00128F\u00A2\u0006\u0007\u001A\u0005\b\u00C8\u0001\u0010\u0014R\u0013\u0010\u00C9\u0001\u001A\u00020\u00128F\u00A2\u0006\u0007\u001A\u0005\b\u00CA\u0001\u0010\u0014R\u0013\u0010\u00CB\u0001\u001A\u00020\u00128F\u00A2\u0006\u0007\u001A\u0005\b\u00CC\u0001\u0010\u0014R\u0013\u0010\u00CD\u0001\u001A\u00020\u000B8F\u00A2\u0006\u0007\u001A\u0005\b\u00CD\u0001\u0010\fR\u0013\u0010\u00CE\u0001\u001A\u00020\u000B8F\u00A2\u0006\u0007\u001A\u0005\b\u00CE\u0001\u0010\fR\u0013\u0010\u00CF\u0001\u001A\u00020\u000B8F\u00A2\u0006\u0007\u001A\u0005\b\u00CF\u0001\u0010\fR\u0015\u0010\u00D4\u0001\u001A\u00030\u00D5\u00018F\u00A2\u0006\b\u001A\u0006\b\u00D6\u0001\u0010\u00D7\u0001\u00A8\u0006\u00DB\u0001"}, d2 = {"Lnet/daum/android/cafe/model/Article;", "Lnet/daum/android/cafe/model/BasicInfoRequestResult;", "<init>", "()V", "addfiles", "Lnet/daum/android/cafe/model/Addfiles;", "getAddfiles", "()Lnet/daum/android/cafe/model/Addfiles;", "setAddfiles", "(Lnet/daum/android/cafe/model/Addfiles;)V", "isAllowSnsShare", "", "()Z", "anonymous", "getAnonymous", "setAnonymous", "(Z)V", "bbsdepth", "", "getBbsdepth", "()Ljava/lang/String;", "commentCount", "", "getCommentCount", "()I", "setCommentCount", "(I)V", "copy", "getCopy", "dataid", "getDataid", "setDataid", "fldid", "getFldid", "setFldid", "(Ljava/lang/String;)V", "fldname", "getFldname", "setFldname", "hidden", "getHidden", "mobileEditable", "getMobileEditable", "mustreadnoti", "getMustreadnoti", "name", "getName", "nameBold", "getNameBold", "nameColor", "getNameColor", "isNewArticle", "nextDataid", "getNextDataid", "nextShrtCmtCnt", "getNextShrtCmtCnt", "notice", "getNotice", "parid", "getParid", "plainTextOfName", "getPlainTextOfName", "preDataid", "getPreDataid", "preShrtCmtCnt", "getPreShrtCmtCnt", "regDateTime", "", "getRegDateTime", "()J", "regDttm", "getRegDttm", "replycount", "getReplycount", "userid", "getUserid", "username", "getUsername", "setUsername", "viewCount", "getViewCount", "setViewCount", "viewTitle", "getViewTitle", "htmlArticleContent", "getHtmlArticleContent", "preFldid", "getPreFldid", "setPreFldid", "nextFldid", "getNextFldid", "setNextFldid", "preDataname", "getPreDataname", "nextDataname", "getNextDataname", "vldstatus", "getVldstatus", "isPreHideYn", "isNextHideYn", "isSearchOpen", "nickcover", "getNickcover", "subcontent", "getSubcontent", "mode", "getMode", "setMode", "searchCtx", "getSearchCtx", "setSearchCtx", "rownum", "getRownum", "setRownum", "comment", "", "Lnet/daum/android/cafe/model/Comment;", "getComment", "()Ljava/util/List;", "setComment", "(Ljava/util/List;)V", "headCont", "previousArticle", "Lnet/daum/android/cafe/model/article/SequenceArticleMeta;", "getPreviousArticle", "()Lnet/daum/android/cafe/model/article/SequenceArticleMeta;", "nextArticle", "getNextArticle", "content", "getContent", "isKnow", "setKnow", "userProfileImg", "getUserProfileImg", "imgurl", "getImgurl", "imageList", "getImageList", "salesItemSummary", "Lnet/daum/android/cafe/model/Article$SalesItemSummary;", "getSalesItemSummary", "()Lnet/daum/android/cafe/model/Article$SalesItemSummary;", "seq", "getSeq", "isAnonymous", "searchQuery", "getSearchQuery", "setSearchQuery", "isSaved", "value", "isBookmarked", "bookmarkId", "getBookmarkId", "setBookmarkId", "isFragileModifying", "block", "Lnet/daum/android/cafe/model/block/Block;", "getBlock", "()Lnet/daum/android/cafe/model/block/Block;", "setBlock", "(Lnet/daum/android/cafe/model/block/Block;)V", "latestCmtdataid", "getLatestCmtdataid", "()Ljava/lang/Long;", "setLatestCmtdataid", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "attachedItem", "Lnet/daum/android/cafe/model/Addfiles$Addfile;", "getAttachedItem", "()Lnet/daum/android/cafe/model/Addfiles$Addfile;", "dataidToString", "getDataidToString", "isExistPreArticle", "isExistNextArticle", "addKnow", "", "know", "trimFolderName", "nextDataidToString", "getNextDataidToString", "preDataidToString", "getPreDataidToString", "isAdmin", "isMine", "createAttachFile", "url", "getHeadContent", "downurl", "getDownurl", "setDownurl", "hasImage", "isMemo", "setBookmarkInfo", "getPrevNextDataname", "type", "isPrevNextHidden", "isExistPrevNextArticle", "getPrevNextShrtCmtCnt", "boardName", "getBoardName", "grpid", "getGrpid", "grpcode", "getGrpcode", "isBlocked", "isBlockable", "isAnonymousBoard", "getAddFileAt", "index", "replaceForAndroidTextView", "string", "readUnreadCheckable", "Lnet/daum/android/cafe/model/history/ReadUnreadCheckable;", "getReadUnreadCheckable", "()Lnet/daum/android/cafe/model/history/ReadUnreadCheckable;", "toString", "SalesItemSummary", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public class Article extends BasicInfoRequestResult {
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000E\u0010\u0004\u001A\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000E\u0010\u0006\u001A\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lnet/daum/android/cafe/model/Article$Companion;", "", "<init>", "()V", "serialVersionUID", "", "NEXT", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u000E\u0010\u0004\u001A\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000E\u0010\u0006\u001A\u00020\u0007X\u0082D¢\u0006\u0002\n\u0000R\u0011\u0010\b\u001A\u00020\t8F¢\u0006\u0006\u001A\u0004\b\b\u0010\nR\u0011\u0010\u000B\u001A\u00020\t8F¢\u0006\u0006\u001A\u0004\b\u000B\u0010\nR\u0011\u0010\f\u001A\u00020\t8F¢\u0006\u0006\u001A\u0004\b\f\u0010\n¨\u0006\r"}, d2 = {"Lnet/daum/android/cafe/model/Article$SalesItemSummary;", "Ljava/io/Serializable;", "<init>", "()V", "itemstatus", "", "escrowyn", "", "isStop", "", "()Z", "isSoldout", "isSafety", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class SalesItemSummary implements Serializable {
        public static final int $stable;
        private final String escrowyn;
        private final int itemstatus;

        public SalesItemSummary() {
            super();
            this.escrowyn = "N";
        }

        public final boolean isSafety() {
            return A.areEqual("Y", this.escrowyn);
        }

        public final boolean isSoldout() {
            return this.itemstatus == 33;
        }

        public final boolean isStop() {
            return this.itemstatus == 36;
        }
    }

    public static final int $stable = 0;
    public static final Companion Companion = null;
    private static final int NEXT = 1;
    private Addfiles addfiles;
    private boolean anonymous;
    private final String bbsdepth;
    private Block block;
    private int bookmarkId;
    private List comment;
    private int commentCount;
    private final String content;
    private final boolean copy;
    private int dataid;
    private String fldid;
    private String fldname;
    private final String headCont;
    private final boolean hidden;
    private final String htmlArticleContent;
    private final List imageList;
    private final String imgurl;
    @c("allowSnsShare")
    private final boolean isAllowSnsShare;
    private boolean isBookmarked;
    private final boolean isFragileModifying;
    private boolean isKnow;
    @c("new")
    private final boolean isNewArticle;
    private final String isNextHideYn;
    private final String isPreHideYn;
    private final boolean isSaved;
    @c("searchOpen")
    private final boolean isSearchOpen;
    private Long latestCmtdataid;
    private final boolean mobileEditable;
    private String mode;
    private final boolean mustreadnoti;
    private final String name;
    private final boolean nameBold;
    private final String nameColor;
    private final SequenceArticleMeta nextArticle;
    private final int nextDataid;
    private final String nextDataname;
    private String nextFldid;
    private final int nextShrtCmtCnt;
    private final boolean nickcover;
    private final boolean notice;
    private final int parid;
    private final String plainTextOfName;
    private final int preDataid;
    private final String preDataname;
    private String preFldid;
    private final int preShrtCmtCnt;
    private final SequenceArticleMeta previousArticle;
    private final long regDateTime;
    private final String regDttm;
    private final int replycount;
    private int rownum;
    private final SalesItemSummary salesItemSummary;
    private String searchCtx;
    private String searchQuery;
    private final int seq;
    private static final long serialVersionUID = 0x46596C01AEBC0850L;
    private final String subcontent;
    private final String userProfileImg;
    private final String userid;
    private String username;
    private int viewCount;
    private final String viewTitle;
    private final String vldstatus;

    static {
        Article.Companion = new Companion(null);
        Article.$stable = 8;
    }

    public Article() {
        super();
        this.bbsdepth = "";
        this.fldid = "";
        this.fldname = "";
        this.name = "";
        this.nameColor = "";
        this.plainTextOfName = "";
        this.regDttm = "";
        this.userid = "";
        this.username = "";
        this.viewTitle = "";
        this.htmlArticleContent = "";
        this.preFldid = "";
        this.nextFldid = "";
        this.preDataname = "";
        this.nextDataname = "";
        this.vldstatus = "";
        this.isPreHideYn = "";
        this.isNextHideYn = "";
        this.subcontent = "";
        this.mode = "";
        this.rownum = -1;
        this.headCont = "";
        this.content = "";
        this.userProfileImg = "";
    }

    public final void addKnow(boolean z) {
        this.isKnow = z;
    }

    private final Addfile createAttachFile(String s) {
        Addfile addfiles$Addfile0 = new Addfile();
        addfiles$Addfile0.setDownurl(s);
        return addfiles$Addfile0;
    }

    public final Addfile getAddFileAt(int v) {
        Addfiles addfiles0 = this.addfiles;
        if(addfiles0 != null) {
            return addfiles0.addfile == null ? null : ((Addfile)s0.getOrNull(addfiles0.addfile, v));
        }
        return null;
    }

    public final Addfiles getAddfiles() {
        return this.addfiles;
    }

    public final boolean getAnonymous() {
        return this.anonymous;
    }

    public final Addfile getAttachedItem() {
        return this.getAddFileAt(0);
    }

    public final String getBbsdepth() {
        return this.bbsdepth;
    }

    public final Block getBlock() {
        return this.block;
    }

    public final String getBoardName() {
        Board board0 = this.getBoard();
        if(board0 != null) {
            String s = board0.getName();
            return s == null ? "" : s;
        }
        return "";
    }

    public final int getBookmarkId() {
        return this.bookmarkId;
    }

    public final String getBookmarkId() {
        return String.valueOf(this.bookmarkId);
    }

    public final List getComment() {
        return this.comment;
    }

    public final int getCommentCount() {
        return this.commentCount;
    }

    public final String getContent() {
        return this.content;
    }

    public final boolean getCopy() {
        return this.copy;
    }

    public final int getDataid() {
        return this.dataid;
    }

    public final String getDataidToString() {
        return String.valueOf(this.dataid);
    }

    public final String getDownurl() {
        if(this.addfiles == null || this.addfiles.isHasImage()) {
            Addfile addfiles$Addfile0 = this.getAddFileAt(0);
            if(addfiles$Addfile0 != null) {
                String s = addfiles$Addfile0.getDownurl();
                return s == null ? "" : s;
            }
        }
        return "";
    }

    public final String getFldid() {
        return this.fldid;
    }

    public final String getFldname() {
        return this.fldname;
    }

    public final String getGrpcode() {
        CafeInfo cafeInfo0 = this.cafeInfo;
        if(cafeInfo0 != null) {
            String s = cafeInfo0.getGrpcode();
            return s == null ? "" : s;
        }
        return "";
    }

    public final String getGrpid() {
        CafeInfo cafeInfo0 = this.cafeInfo;
        if(cafeInfo0 != null) {
            String s = cafeInfo0.getGrpid();
            return s == null ? "" : s;
        }
        return "";
    }

    public final String getHeadContent() {
        return this.replaceForAndroidTextView(this.headCont);
    }

    public final boolean getHidden() {
        return this.hidden;
    }

    public final String getHtmlArticleContent() {
        return this.htmlArticleContent;
    }

    public final List getImageList() {
        return this.imageList;
    }

    public final String getImgurl() {
        return this.imgurl;
    }

    public final Long getLatestCmtdataid() {
        return this.latestCmtdataid;
    }

    public final boolean getMobileEditable() {
        return this.mobileEditable;
    }

    public final String getMode() {
        return this.mode;
    }

    public final boolean getMustreadnoti() {
        return this.mustreadnoti;
    }

    public final String getName() {
        return this.name;
    }

    public final boolean getNameBold() {
        return this.nameBold;
    }

    public final String getNameColor() {
        return this.nameColor;
    }

    public final SequenceArticleMeta getNextArticle() {
        return this.nextArticle;
    }

    public final int getNextDataid() {
        return this.nextDataid;
    }

    public final String getNextDataidToString() {
        return String.valueOf(this.nextDataid);
    }

    public final String getNextDataname() {
        return this.nextDataname;
    }

    public final String getNextFldid() {
        return this.nextFldid;
    }

    public final int getNextShrtCmtCnt() {
        return this.nextShrtCmtCnt;
    }

    public final boolean getNickcover() {
        return this.nickcover;
    }

    public final boolean getNotice() {
        return this.notice;
    }

    public final int getParid() {
        return this.parid;
    }

    public final String getPlainTextOfName() {
        return this.plainTextOfName;
    }

    public final int getPreDataid() {
        return this.preDataid;
    }

    public final String getPreDataidToString() {
        return String.valueOf(this.preDataid);
    }

    public final String getPreDataname() {
        return this.preDataname;
    }

    public final String getPreFldid() {
        return this.preFldid;
    }

    public final int getPreShrtCmtCnt() {
        return this.preShrtCmtCnt;
    }

    public final String getPrevNextDataname(int v) {
        return v == 1 ? this.nextDataname : this.preDataname;
    }

    public final int getPrevNextShrtCmtCnt(int v) {
        return v == 1 ? this.nextShrtCmtCnt : this.preShrtCmtCnt;
    }

    public final SequenceArticleMeta getPreviousArticle() {
        return this.previousArticle;
    }

    public final ReadUnreadCheckable getReadUnreadCheckable() {
        String s = this.getGrpid();
        return ReadUnreadCheckable.Companion.createCafeParam(s, this.fldid, String.valueOf(this.dataid));
    }

    public final long getRegDateTime() {
        return this.regDateTime;
    }

    public final String getRegDttm() {
        return this.regDttm;
    }

    public final int getReplycount() {
        return this.replycount;
    }

    public final int getRownum() {
        return this.rownum;
    }

    public final SalesItemSummary getSalesItemSummary() {
        return this.salesItemSummary;
    }

    public final String getSearchCtx() {
        return this.searchCtx;
    }

    public final String getSearchQuery() {
        return this.searchQuery;
    }

    public final int getSeq() {
        return this.seq;
    }

    public final String getSubcontent() {
        return this.subcontent;
    }

    public final String getUserProfileImg() {
        return this.userProfileImg;
    }

    public final String getUserid() {
        return this.userid;
    }

    public final String getUsername() {
        return this.username;
    }

    public final int getViewCount() {
        return this.viewCount;
    }

    public final String getViewTitle() {
        return this.viewTitle;
    }

    public final String getVldstatus() {
        return this.vldstatus;
    }

    public final boolean hasImage() {
        return this.addfiles != null && this.addfiles.isHasImage();
    }

    public final boolean isAdmin() {
        return this.member != null && this.member.isAdmin();
    }

    public final boolean isAllowSnsShare() {
        return this.isAllowSnsShare;
    }

    public final boolean isAnonymous() {
        return this.anonymous || this.username.length() == 0;
    }

    public final boolean isAnonymousBoard() {
        return this.board != null && this.board.isAnonymous();
    }

    // 去混淆评级： 低(30)
    public final boolean isBlockable() {
        return !this.isAnonymousBoard() && !this.isAnonymous() && this.block == null && !this.nickcover;
    }

    // 去混淆评级： 低(20)
    public final boolean isBlocked() {
        return !this.isAnonymousBoard() && !this.isAnonymous() && this.block != null;
    }

    public final boolean isBookmarked() {
        return this.isBookmarked;
    }

    public final boolean isExistNextArticle() {
        return this.nextDataid > 0;
    }

    public final boolean isExistPreArticle() {
        return this.preDataid > 0;
    }

    public final boolean isExistPrevNextArticle(int v) {
        return v == 1 ? this.isExistNextArticle() : this.isExistPreArticle();
    }

    public final boolean isFragileModifying() {
        return this.isFragileModifying;
    }

    public final boolean isKnow() {
        return this.isKnow;
    }

    public final boolean isMemo() {
        return this.board != null && this.board.isMemoBoard();
    }

    public final boolean isMine() {
        return this.userid.length() <= 0 ? false : A.areEqual((this.member == null ? null : this.member.getUserid()), this.userid);
    }

    public final boolean isNewArticle() {
        return this.isNewArticle;
    }

    public final String isNextHideYn() {
        return this.isNextHideYn;
    }

    public final String isPreHideYn() {
        return this.isPreHideYn;
    }

    public final boolean isPrevNextHidden(int v) {
        return v == 1 ? A.areEqual(this.isNextHideYn, "Y") : A.areEqual(this.isPreHideYn, "Y");
    }

    public final boolean isSaved() {
        return this.isSaved;
    }

    public final boolean isSearchOpen() {
        return this.isSearchOpen;
    }

    private final String replaceForAndroidTextView(String s) {
        return new Regex("<").replace(s, "＜");
    }

    public final void setAddfiles(Addfiles addfiles0) {
        this.addfiles = addfiles0;
    }

    public final void setAnonymous(boolean z) {
        this.anonymous = z;
    }

    public final void setBlock(Block block0) {
        this.block = block0;
    }

    public final void setBookmarkId(int v) {
        this.bookmarkId = v;
    }

    public final void setBookmarkInfo(int v, boolean z) {
        this.bookmarkId = v;
        this.isBookmarked = z;
    }

    public final void setComment(List list0) {
        this.comment = list0;
    }

    public final void setCommentCount(int v) {
        this.commentCount = v;
    }

    public final void setDataid(int v) {
        this.dataid = v;
    }

    public final void setDownurl(String s) {
        A.checkNotNullParameter(s, "url");
        Addfiles addfiles0 = new Addfiles();
        addfiles0.setHasImage(s.length() > 0);
        if(addfiles0.isHasImage()) {
            addfiles0.getAddfile().add(this.createAttachFile(s));
        }
        this.addfiles = addfiles0;
    }

    public final void setFldid(String s) {
        A.checkNotNullParameter(s, "<set-?>");
        this.fldid = s;
    }

    public final void setFldname(String s) {
        A.checkNotNullParameter(s, "<set-?>");
        this.fldname = s;
    }

    public final void setKnow(boolean z) {
        this.isKnow = z;
    }

    public final void setLatestCmtdataid(Long long0) {
        this.latestCmtdataid = long0;
    }

    public final void setMode(String s) {
        this.mode = s;
    }

    public final void setNextFldid(String s) {
        A.checkNotNullParameter(s, "<set-?>");
        this.nextFldid = s;
    }

    public final void setPreFldid(String s) {
        A.checkNotNullParameter(s, "<set-?>");
        this.preFldid = s;
    }

    public final void setRownum(int v) {
        this.rownum = v;
    }

    public final void setSearchCtx(String s) {
        this.searchCtx = s;
    }

    public final void setSearchQuery(String s) {
        this.searchQuery = s;
    }

    public final void setUsername(String s) {
        A.checkNotNullParameter(s, "<set-?>");
        this.username = s;
    }

    public final void setViewCount(int v) {
        this.viewCount = v;
    }

    @Override  // net.daum.android.cafe.model.RequestResult
    public String toString() {
        String s = this.fldid;
        String s1 = this.fldname;
        String s2 = this.username;
        int v = this.viewCount;
        String s3 = this.mode;
        String s4 = this.searchCtx;
        int v1 = this.rownum;
        List list0 = this.comment;
        boolean z = this.isBookmarked;
        int v2 = this.bookmarkId;
        StringBuilder stringBuilder0 = e.t(this.commentCount, this.dataid, "Article(commentCount=", ", dataid=", ", fldid=\'");
        z.z(stringBuilder0, s, "\', fldname=\'", s1, "\' name=\'");
        stringBuilder0.append(this.name);
        stringBuilder0.append("\', nameBold=");
        stringBuilder0.append(this.nameBold);
        stringBuilder0.append(", replycount=");
        j0.y(this.replycount, ", userid=\'", this.userid, "\', username=\'", stringBuilder0);
        a.A(v, s2, "\', viewCount=", ", viewTitle=\'", stringBuilder0);
        stringBuilder0.append(this.viewTitle);
        stringBuilder0.append("\',  isSearchOpen=");
        stringBuilder0.append(this.isSearchOpen);
        stringBuilder0.append(", subcontent=\'");
        z.z(stringBuilder0, this.subcontent, "\', mode=", s3, ", searchCtx=");
        a.A(v1, s4, ", rownum=", ", comment=", stringBuilder0);
        stringBuilder0.append(list0);
        stringBuilder0.append(", headCont=\'");
        stringBuilder0.append(this.headCont);
        stringBuilder0.append("\', content=\'");
        a.A(this.seq, this.content, "\',  seq=", ", isBookmarked=", stringBuilder0);
        stringBuilder0.append(z);
        stringBuilder0.append(", bookmarkId=");
        stringBuilder0.append(v2);
        stringBuilder0.append(")");
        return stringBuilder0.toString();
    }

    public final void trimFolderName() {
        if(this.fldname.length() > 0) {
            String s = net.daum.android.cafe.util.z.replaceFullSpaceToHalfSpace(this.fldname);
            A.checkNotNullExpressionValue(s, "replaceFullSpaceToHalfSpace(...)");
            this.fldname = s;
        }
    }
}

