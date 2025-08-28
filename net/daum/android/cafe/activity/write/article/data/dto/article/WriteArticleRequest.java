package net.daum.android.cafe.activity.write.article.data.dto.article;

import androidx.compose.animation.j0;
import androidx.compose.ui.contentcapture.a;
import com.google.common.base.z;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.activity.write.article.data.Setting;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000E\n\u0002\b\b\n\u0002\u0010\u000B\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b:\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u001B\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u00F5\u0001\u0012\b\b\u0002\u0010\u0002\u001A\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001A\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001A\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001A\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001A\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001A\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001A\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\n\u001A\u00020\u0003\u0012\b\b\u0002\u0010\u000B\u001A\u00020\f\u0012\n\b\u0002\u0010\r\u001A\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u000E\u001A\u00020\u0003\u0012\u000E\b\u0002\u0010\u000F\u001A\b\u0012\u0004\u0012\u00020\u00110\u0010\u0012\u000E\b\u0002\u0010\u0012\u001A\b\u0012\u0004\u0012\u00020\u00130\u0010\u0012\u000E\b\u0002\u0010\u0014\u001A\b\u0012\u0004\u0012\u00020\u00150\u0010\u0012\b\b\u0002\u0010\u0016\u001A\u00020\u0003\u0012\b\b\u0002\u0010\u0017\u001A\u00020\u0003\u0012\b\b\u0002\u0010\u0018\u001A\u00020\u0003\u0012\b\b\u0002\u0010\u0019\u001A\u00020\u0003\u0012\b\b\u0002\u0010\u001A\u001A\u00020\u0003\u0012\b\b\u0002\u0010\u001B\u001A\u00020\u0003\u0012\b\b\u0002\u0010\u001C\u001A\u00020\u0003\u00A2\u0006\u0004\b\u001D\u0010\u001EJ\u000E\u0010O\u001A\u00020P2\u0006\u0010O\u001A\u00020QJ\u0010\u0010R\u001A\u00020\u00032\u0006\u0010S\u001A\u00020\fH\u0002J\t\u0010T\u001A\u00020\u0003H\u00C6\u0003J\t\u0010U\u001A\u00020\u0003H\u00C6\u0003J\t\u0010V\u001A\u00020\u0003H\u00C6\u0003J\u000B\u0010W\u001A\u0004\u0018\u00010\u0003H\u00C6\u0003J\u000B\u0010X\u001A\u0004\u0018\u00010\u0003H\u00C6\u0003J\u000B\u0010Y\u001A\u0004\u0018\u00010\u0003H\u00C6\u0003J\u000B\u0010Z\u001A\u0004\u0018\u00010\u0003H\u00C6\u0003J\t\u0010[\u001A\u00020\u0003H\u00C6\u0003J\t\u0010\\\u001A\u00020\fH\u00C6\u0003J\u000B\u0010]\u001A\u0004\u0018\u00010\u0003H\u00C6\u0003J\t\u0010^\u001A\u00020\u0003H\u00C6\u0003J\u000F\u0010_\u001A\b\u0012\u0004\u0012\u00020\u00110\u0010H\u00C6\u0003J\u000F\u0010`\u001A\b\u0012\u0004\u0012\u00020\u00130\u0010H\u00C6\u0003J\u000F\u0010a\u001A\b\u0012\u0004\u0012\u00020\u00150\u0010H\u00C6\u0003J\t\u0010b\u001A\u00020\u0003H\u00C6\u0003J\t\u0010c\u001A\u00020\u0003H\u00C6\u0003J\t\u0010d\u001A\u00020\u0003H\u00C6\u0003J\t\u0010e\u001A\u00020\u0003H\u00C6\u0003J\t\u0010f\u001A\u00020\u0003H\u00C6\u0003J\t\u0010g\u001A\u00020\u0003H\u00C6\u0003J\t\u0010h\u001A\u00020\u0003H\u00C6\u0003J\u00F7\u0001\u0010i\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00032\b\b\u0002\u0010\u0005\u001A\u00020\u00032\n\b\u0002\u0010\u0006\u001A\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001A\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001A\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001A\u0004\u0018\u00010\u00032\b\b\u0002\u0010\n\u001A\u00020\u00032\b\b\u0002\u0010\u000B\u001A\u00020\f2\n\b\u0002\u0010\r\u001A\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000E\u001A\u00020\u00032\u000E\b\u0002\u0010\u000F\u001A\b\u0012\u0004\u0012\u00020\u00110\u00102\u000E\b\u0002\u0010\u0012\u001A\b\u0012\u0004\u0012\u00020\u00130\u00102\u000E\b\u0002\u0010\u0014\u001A\b\u0012\u0004\u0012\u00020\u00150\u00102\b\b\u0002\u0010\u0016\u001A\u00020\u00032\b\b\u0002\u0010\u0017\u001A\u00020\u00032\b\b\u0002\u0010\u0018\u001A\u00020\u00032\b\b\u0002\u0010\u0019\u001A\u00020\u00032\b\b\u0002\u0010\u001A\u001A\u00020\u00032\b\b\u0002\u0010\u001B\u001A\u00020\u00032\b\b\u0002\u0010\u001C\u001A\u00020\u0003H\u00C6\u0001J\u0013\u0010j\u001A\u00020\f2\b\u0010k\u001A\u0004\u0018\u00010\u0001H\u00D6\u0003J\t\u0010l\u001A\u00020mH\u00D6\u0001J\t\u0010n\u001A\u00020\u0003H\u00D6\u0001R\u001A\u0010\u0002\u001A\u00020\u0003X\u0086\u000E\u00A2\u0006\u000E\n\u0000\u001A\u0004\b\u001F\u0010 \"\u0004\b!\u0010\"R\u001A\u0010\u0004\u001A\u00020\u0003X\u0086\u000E\u00A2\u0006\u000E\n\u0000\u001A\u0004\b#\u0010 \"\u0004\b$\u0010\"R\u001A\u0010\u0005\u001A\u00020\u0003X\u0086\u000E\u00A2\u0006\u000E\n\u0000\u001A\u0004\b%\u0010 \"\u0004\b&\u0010\"R\u001C\u0010\u0006\u001A\u0004\u0018\u00010\u0003X\u0086\u000E\u00A2\u0006\u000E\n\u0000\u001A\u0004\b\'\u0010 \"\u0004\b(\u0010\"R\u001C\u0010\u0007\u001A\u0004\u0018\u00010\u0003X\u0086\u000E\u00A2\u0006\u000E\n\u0000\u001A\u0004\b)\u0010 \"\u0004\b*\u0010\"R\u001C\u0010\b\u001A\u0004\u0018\u00010\u0003X\u0086\u000E\u00A2\u0006\u000E\n\u0000\u001A\u0004\b+\u0010 \"\u0004\b,\u0010\"R\u001C\u0010\t\u001A\u0004\u0018\u00010\u0003X\u0086\u000E\u00A2\u0006\u000E\n\u0000\u001A\u0004\b-\u0010 \"\u0004\b.\u0010\"R\u001A\u0010\n\u001A\u00020\u0003X\u0086\u000E\u00A2\u0006\u000E\n\u0000\u001A\u0004\b/\u0010 \"\u0004\b0\u0010\"R\u001A\u0010\u000B\u001A\u00020\fX\u0086\u000E\u00A2\u0006\u000E\n\u0000\u001A\u0004\b1\u00102\"\u0004\b3\u00104R\u001C\u0010\r\u001A\u0004\u0018\u00010\u0003X\u0086\u000E\u00A2\u0006\u000E\n\u0000\u001A\u0004\b5\u0010 \"\u0004\b6\u0010\"R\u001A\u0010\u000E\u001A\u00020\u0003X\u0086\u000E\u00A2\u0006\u000E\n\u0000\u001A\u0004\b7\u0010 \"\u0004\b8\u0010\"R \u0010\u000F\u001A\b\u0012\u0004\u0012\u00020\u00110\u0010X\u0086\u000E\u00A2\u0006\u000E\n\u0000\u001A\u0004\b9\u0010:\"\u0004\b;\u0010<R \u0010\u0012\u001A\b\u0012\u0004\u0012\u00020\u00130\u0010X\u0086\u000E\u00A2\u0006\u000E\n\u0000\u001A\u0004\b=\u0010:\"\u0004\b>\u0010<R \u0010\u0014\u001A\b\u0012\u0004\u0012\u00020\u00150\u0010X\u0086\u000E\u00A2\u0006\u000E\n\u0000\u001A\u0004\b?\u0010:\"\u0004\b@\u0010<R\u001A\u0010\u0016\u001A\u00020\u0003X\u0086\u000E\u00A2\u0006\u000E\n\u0000\u001A\u0004\bA\u0010 \"\u0004\bB\u0010\"R\u001A\u0010\u0017\u001A\u00020\u0003X\u0086\u000E\u00A2\u0006\u000E\n\u0000\u001A\u0004\bC\u0010 \"\u0004\bD\u0010\"R\u001A\u0010\u0018\u001A\u00020\u0003X\u0086\u000E\u00A2\u0006\u000E\n\u0000\u001A\u0004\bE\u0010 \"\u0004\bF\u0010\"R\u001A\u0010\u0019\u001A\u00020\u0003X\u0086\u000E\u00A2\u0006\u000E\n\u0000\u001A\u0004\bG\u0010 \"\u0004\bH\u0010\"R\u001A\u0010\u001A\u001A\u00020\u0003X\u0086\u000E\u00A2\u0006\u000E\n\u0000\u001A\u0004\bI\u0010 \"\u0004\bJ\u0010\"R\u001A\u0010\u001B\u001A\u00020\u0003X\u0086\u000E\u00A2\u0006\u000E\n\u0000\u001A\u0004\bK\u0010 \"\u0004\bL\u0010\"R\u001A\u0010\u001C\u001A\u00020\u0003X\u0086\u000E\u00A2\u0006\u000E\n\u0000\u001A\u0004\bM\u0010 \"\u0004\bN\u0010\"\u00A8\u0006o"}, d2 = {"Lnet/daum/android/cafe/activity/write/article/data/dto/article/WriteArticleRequest;", "", "grpCode", "", "fldId", "boardType", "headCont", "dataId", "parentDataId", "parentBbsDepth", "subject", "subjectBold", "", "subjectFontColor", "editorCdm", "attachFiles", "", "Lnet/daum/android/cafe/activity/write/article/data/dto/article/AttachFile;", "imageFiles", "Lnet/daum/android/cafe/activity/write/article/data/dto/article/ImageFile;", "movieFiles", "Lnet/daum/android/cafe/activity/write/article/data/dto/article/MovieFile;", "dragPermYn", "noticeYn", "noticeType", "mustreadnoti", "scrapPermYn", "guestOpenYn", "searchOpenYn", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getGrpCode", "()Ljava/lang/String;", "setGrpCode", "(Ljava/lang/String;)V", "getFldId", "setFldId", "getBoardType", "setBoardType", "getHeadCont", "setHeadCont", "getDataId", "setDataId", "getParentDataId", "setParentDataId", "getParentBbsDepth", "setParentBbsDepth", "getSubject", "setSubject", "getSubjectBold", "()Z", "setSubjectBold", "(Z)V", "getSubjectFontColor", "setSubjectFontColor", "getEditorCdm", "setEditorCdm", "getAttachFiles", "()Ljava/util/List;", "setAttachFiles", "(Ljava/util/List;)V", "getImageFiles", "setImageFiles", "getMovieFiles", "setMovieFiles", "getDragPermYn", "setDragPermYn", "getNoticeYn", "setNoticeYn", "getNoticeType", "setNoticeType", "getMustreadnoti", "setMustreadnoti", "getScrapPermYn", "setScrapPermYn", "getGuestOpenYn", "setGuestOpenYn", "getSearchOpenYn", "setSearchOpenYn", "setting", "", "Lnet/daum/android/cafe/activity/write/article/data/Setting;", "getYN", "b", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "copy", "equals", "other", "hashCode", "", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class WriteArticleRequest {
    public static final int $stable = 8;
    private List attachFiles;
    private String boardType;
    private String dataId;
    private String dragPermYn;
    private String editorCdm;
    private String fldId;
    private String grpCode;
    private String guestOpenYn;
    private String headCont;
    private List imageFiles;
    private List movieFiles;
    private String mustreadnoti;
    private String noticeType;
    private String noticeYn;
    private String parentBbsDepth;
    private String parentDataId;
    private String scrapPermYn;
    private String searchOpenYn;
    private String subject;
    private boolean subjectBold;
    private String subjectFontColor;

    public WriteArticleRequest() {
        this(null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, 0x1FFFFF, null);
    }

    public WriteArticleRequest(String s, String s1, String s2, String s3, String s4, String s5, String s6, String s7, boolean z, String s8, String s9, List list0, List list1, List list2, String s10, String s11, String s12, String s13, String s14, String s15, String s16) {
        A.checkNotNullParameter(s, "grpCode");
        A.checkNotNullParameter(s1, "fldId");
        A.checkNotNullParameter(s2, "boardType");
        A.checkNotNullParameter(s7, "subject");
        A.checkNotNullParameter(s9, "editorCdm");
        A.checkNotNullParameter(list0, "attachFiles");
        A.checkNotNullParameter(list1, "imageFiles");
        A.checkNotNullParameter(list2, "movieFiles");
        A.checkNotNullParameter(s10, "dragPermYn");
        A.checkNotNullParameter(s11, "noticeYn");
        A.checkNotNullParameter(s12, "noticeType");
        A.checkNotNullParameter(s13, "mustreadnoti");
        A.checkNotNullParameter(s14, "scrapPermYn");
        A.checkNotNullParameter(s15, "guestOpenYn");
        A.checkNotNullParameter(s16, "searchOpenYn");
        super();
        this.grpCode = s;
        this.fldId = s1;
        this.boardType = s2;
        this.headCont = s3;
        this.dataId = s4;
        this.parentDataId = s5;
        this.parentBbsDepth = s6;
        this.subject = s7;
        this.subjectBold = z;
        this.subjectFontColor = s8;
        this.editorCdm = s9;
        this.attachFiles = list0;
        this.imageFiles = list1;
        this.movieFiles = list2;
        this.dragPermYn = s10;
        this.noticeYn = s11;
        this.noticeType = s12;
        this.mustreadnoti = s13;
        this.scrapPermYn = s14;
        this.guestOpenYn = s15;
        this.searchOpenYn = s16;
    }

    public WriteArticleRequest(String s, String s1, String s2, String s3, String s4, String s5, String s6, String s7, boolean z, String s8, String s9, List list0, List list1, List list2, String s10, String s11, String s12, String s13, String s14, String s15, String s16, int v, s s17) {
        this(((v & 1) == 0 ? s : ""), ((v & 2) == 0 ? s1 : ""), ((v & 4) == 0 ? s2 : ""), ((v & 8) == 0 ? s3 : ""), ((v & 16) == 0 ? s4 : null), ((v & 0x20) == 0 ? s5 : null), ((v & 0x40) == 0 ? s6 : null), ((v & 0x80) == 0 ? s7 : ""), ((v & 0x100) == 0 ? z : false), ((v & 0x200) == 0 ? s8 : null), ((v & 0x400) == 0 ? s9 : ""), ((v & 0x800) == 0 ? list0 : h0.emptyList()), ((v & 0x1000) == 0 ? list1 : h0.emptyList()), ((v & 0x2000) == 0 ? list2 : h0.emptyList()), ((v & 0x4000) == 0 ? s10 : "N"), ((v & 0x8000) == 0 ? s11 : "N"), ((v & 0x10000) == 0 ? s12 : ""), ((v & 0x20000) == 0 ? s13 : "N"), ((v & 0x40000) == 0 ? s14 : "N"), ((v & 0x80000) == 0 ? s15 : "N"), ((v & 0x100000) == 0 ? s16 : "N"));
    }

    public final String component1() {
        return this.grpCode;
    }

    public final String component10() {
        return this.subjectFontColor;
    }

    public final String component11() {
        return this.editorCdm;
    }

    public final List component12() {
        return this.attachFiles;
    }

    public final List component13() {
        return this.imageFiles;
    }

    public final List component14() {
        return this.movieFiles;
    }

    public final String component15() {
        return this.dragPermYn;
    }

    public final String component16() {
        return this.noticeYn;
    }

    public final String component17() {
        return this.noticeType;
    }

    public final String component18() {
        return this.mustreadnoti;
    }

    public final String component19() {
        return this.scrapPermYn;
    }

    public final String component2() {
        return this.fldId;
    }

    public final String component20() {
        return this.guestOpenYn;
    }

    public final String component21() {
        return this.searchOpenYn;
    }

    public final String component3() {
        return this.boardType;
    }

    public final String component4() {
        return this.headCont;
    }

    public final String component5() {
        return this.dataId;
    }

    public final String component6() {
        return this.parentDataId;
    }

    public final String component7() {
        return this.parentBbsDepth;
    }

    public final String component8() {
        return this.subject;
    }

    public final boolean component9() {
        return this.subjectBold;
    }

    public final WriteArticleRequest copy(String s, String s1, String s2, String s3, String s4, String s5, String s6, String s7, boolean z, String s8, String s9, List list0, List list1, List list2, String s10, String s11, String s12, String s13, String s14, String s15, String s16) {
        A.checkNotNullParameter(s, "grpCode");
        A.checkNotNullParameter(s1, "fldId");
        A.checkNotNullParameter(s2, "boardType");
        A.checkNotNullParameter(s7, "subject");
        A.checkNotNullParameter(s9, "editorCdm");
        A.checkNotNullParameter(list0, "attachFiles");
        A.checkNotNullParameter(list1, "imageFiles");
        A.checkNotNullParameter(list2, "movieFiles");
        A.checkNotNullParameter(s10, "dragPermYn");
        A.checkNotNullParameter(s11, "noticeYn");
        A.checkNotNullParameter(s12, "noticeType");
        A.checkNotNullParameter(s13, "mustreadnoti");
        A.checkNotNullParameter(s14, "scrapPermYn");
        A.checkNotNullParameter(s15, "guestOpenYn");
        A.checkNotNullParameter(s16, "searchOpenYn");
        return new WriteArticleRequest(s, s1, s2, s3, s4, s5, s6, s7, z, s8, s9, list0, list1, list2, s10, s11, s12, s13, s14, s15, s16);
    }

    public static WriteArticleRequest copy$default(WriteArticleRequest writeArticleRequest0, String s, String s1, String s2, String s3, String s4, String s5, String s6, String s7, boolean z, String s8, String s9, List list0, List list1, List list2, String s10, String s11, String s12, String s13, String s14, String s15, String s16, int v, Object object0) {
        String s17 = (v & 1) == 0 ? s : writeArticleRequest0.grpCode;
        String s18 = (v & 2) == 0 ? s1 : writeArticleRequest0.fldId;
        String s19 = (v & 4) == 0 ? s2 : writeArticleRequest0.boardType;
        String s20 = (v & 8) == 0 ? s3 : writeArticleRequest0.headCont;
        String s21 = (v & 16) == 0 ? s4 : writeArticleRequest0.dataId;
        String s22 = (v & 0x20) == 0 ? s5 : writeArticleRequest0.parentDataId;
        String s23 = (v & 0x40) == 0 ? s6 : writeArticleRequest0.parentBbsDepth;
        String s24 = (v & 0x80) == 0 ? s7 : writeArticleRequest0.subject;
        boolean z1 = (v & 0x100) == 0 ? z : writeArticleRequest0.subjectBold;
        String s25 = (v & 0x200) == 0 ? s8 : writeArticleRequest0.subjectFontColor;
        String s26 = (v & 0x400) == 0 ? s9 : writeArticleRequest0.editorCdm;
        List list3 = (v & 0x800) == 0 ? list0 : writeArticleRequest0.attachFiles;
        List list4 = (v & 0x1000) == 0 ? list1 : writeArticleRequest0.imageFiles;
        List list5 = (v & 0x2000) == 0 ? list2 : writeArticleRequest0.movieFiles;
        String s27 = (v & 0x4000) == 0 ? s10 : writeArticleRequest0.dragPermYn;
        String s28 = (v & 0x8000) == 0 ? s11 : writeArticleRequest0.noticeYn;
        String s29 = (v & 0x10000) == 0 ? s12 : writeArticleRequest0.noticeType;
        String s30 = (v & 0x20000) == 0 ? s13 : writeArticleRequest0.mustreadnoti;
        String s31 = (v & 0x40000) == 0 ? s14 : writeArticleRequest0.scrapPermYn;
        String s32 = (v & 0x80000) == 0 ? s15 : writeArticleRequest0.guestOpenYn;
        return (v & 0x100000) == 0 ? writeArticleRequest0.copy(s17, s18, s19, s20, s21, s22, s23, s24, z1, s25, s26, list3, list4, list5, s27, s28, s29, s30, s31, s32, s16) : writeArticleRequest0.copy(s17, s18, s19, s20, s21, s22, s23, s24, z1, s25, s26, list3, list4, list5, s27, s28, s29, s30, s31, s32, writeArticleRequest0.searchOpenYn);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof WriteArticleRequest)) {
            return false;
        }
        WriteArticleRequest writeArticleRequest0 = (WriteArticleRequest)object0;
        if(!A.areEqual(this.grpCode, writeArticleRequest0.grpCode)) {
            return false;
        }
        if(!A.areEqual(this.fldId, writeArticleRequest0.fldId)) {
            return false;
        }
        if(!A.areEqual(this.boardType, writeArticleRequest0.boardType)) {
            return false;
        }
        if(!A.areEqual(this.headCont, writeArticleRequest0.headCont)) {
            return false;
        }
        if(!A.areEqual(this.dataId, writeArticleRequest0.dataId)) {
            return false;
        }
        if(!A.areEqual(this.parentDataId, writeArticleRequest0.parentDataId)) {
            return false;
        }
        if(!A.areEqual(this.parentBbsDepth, writeArticleRequest0.parentBbsDepth)) {
            return false;
        }
        if(!A.areEqual(this.subject, writeArticleRequest0.subject)) {
            return false;
        }
        if(this.subjectBold != writeArticleRequest0.subjectBold) {
            return false;
        }
        if(!A.areEqual(this.subjectFontColor, writeArticleRequest0.subjectFontColor)) {
            return false;
        }
        if(!A.areEqual(this.editorCdm, writeArticleRequest0.editorCdm)) {
            return false;
        }
        if(!A.areEqual(this.attachFiles, writeArticleRequest0.attachFiles)) {
            return false;
        }
        if(!A.areEqual(this.imageFiles, writeArticleRequest0.imageFiles)) {
            return false;
        }
        if(!A.areEqual(this.movieFiles, writeArticleRequest0.movieFiles)) {
            return false;
        }
        if(!A.areEqual(this.dragPermYn, writeArticleRequest0.dragPermYn)) {
            return false;
        }
        if(!A.areEqual(this.noticeYn, writeArticleRequest0.noticeYn)) {
            return false;
        }
        if(!A.areEqual(this.noticeType, writeArticleRequest0.noticeType)) {
            return false;
        }
        if(!A.areEqual(this.mustreadnoti, writeArticleRequest0.mustreadnoti)) {
            return false;
        }
        if(!A.areEqual(this.scrapPermYn, writeArticleRequest0.scrapPermYn)) {
            return false;
        }
        return A.areEqual(this.guestOpenYn, writeArticleRequest0.guestOpenYn) ? A.areEqual(this.searchOpenYn, writeArticleRequest0.searchOpenYn) : false;
    }

    public final List getAttachFiles() {
        return this.attachFiles;
    }

    public final String getBoardType() {
        return this.boardType;
    }

    public final String getDataId() {
        return this.dataId;
    }

    public final String getDragPermYn() {
        return this.dragPermYn;
    }

    public final String getEditorCdm() {
        return this.editorCdm;
    }

    public final String getFldId() {
        return this.fldId;
    }

    public final String getGrpCode() {
        return this.grpCode;
    }

    public final String getGuestOpenYn() {
        return this.guestOpenYn;
    }

    public final String getHeadCont() {
        return this.headCont;
    }

    public final List getImageFiles() {
        return this.imageFiles;
    }

    public final List getMovieFiles() {
        return this.movieFiles;
    }

    public final String getMustreadnoti() {
        return this.mustreadnoti;
    }

    public final String getNoticeType() {
        return this.noticeType;
    }

    public final String getNoticeYn() {
        return this.noticeYn;
    }

    public final String getParentBbsDepth() {
        return this.parentBbsDepth;
    }

    public final String getParentDataId() {
        return this.parentDataId;
    }

    public final String getScrapPermYn() {
        return this.scrapPermYn;
    }

    public final String getSearchOpenYn() {
        return this.searchOpenYn;
    }

    public final String getSubject() {
        return this.subject;
    }

    public final boolean getSubjectBold() {
        return this.subjectBold;
    }

    public final String getSubjectFontColor() {
        return this.subjectFontColor;
    }

    // 去混淆评级： 低(20)
    private final String getYN(boolean z) {
        return z ? "Y" : "N";
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = j0.f(j0.e(((((j0.e(j0.e(this.grpCode.hashCode() * 0x1F, 0x1F, this.fldId), 0x1F, this.boardType) + (this.headCont == null ? 0 : this.headCont.hashCode())) * 0x1F + (this.dataId == null ? 0 : this.dataId.hashCode())) * 0x1F + (this.parentDataId == null ? 0 : this.parentDataId.hashCode())) * 0x1F + (this.parentBbsDepth == null ? 0 : this.parentBbsDepth.hashCode())) * 0x1F, 0x1F, this.subject), 0x1F, this.subjectBold);
        String s = this.subjectFontColor;
        if(s != null) {
            v = s.hashCode();
        }
        return this.searchOpenYn.hashCode() + j0.e(j0.e(j0.e(j0.e(j0.e(j0.e(j0.i(this.movieFiles, j0.i(this.imageFiles, j0.i(this.attachFiles, j0.e((v1 + v) * 0x1F, 0x1F, this.editorCdm), 0x1F), 0x1F), 0x1F), 0x1F, this.dragPermYn), 0x1F, this.noticeYn), 0x1F, this.noticeType), 0x1F, this.mustreadnoti), 0x1F, this.scrapPermYn), 0x1F, this.guestOpenYn);
    }

    public final void setAttachFiles(List list0) {
        A.checkNotNullParameter(list0, "<set-?>");
        this.attachFiles = list0;
    }

    public final void setBoardType(String s) {
        A.checkNotNullParameter(s, "<set-?>");
        this.boardType = s;
    }

    public final void setDataId(String s) {
        this.dataId = s;
    }

    public final void setDragPermYn(String s) {
        A.checkNotNullParameter(s, "<set-?>");
        this.dragPermYn = s;
    }

    public final void setEditorCdm(String s) {
        A.checkNotNullParameter(s, "<set-?>");
        this.editorCdm = s;
    }

    public final void setFldId(String s) {
        A.checkNotNullParameter(s, "<set-?>");
        this.fldId = s;
    }

    public final void setGrpCode(String s) {
        A.checkNotNullParameter(s, "<set-?>");
        this.grpCode = s;
    }

    public final void setGuestOpenYn(String s) {
        A.checkNotNullParameter(s, "<set-?>");
        this.guestOpenYn = s;
    }

    public final void setHeadCont(String s) {
        this.headCont = s;
    }

    public final void setImageFiles(List list0) {
        A.checkNotNullParameter(list0, "<set-?>");
        this.imageFiles = list0;
    }

    public final void setMovieFiles(List list0) {
        A.checkNotNullParameter(list0, "<set-?>");
        this.movieFiles = list0;
    }

    public final void setMustreadnoti(String s) {
        A.checkNotNullParameter(s, "<set-?>");
        this.mustreadnoti = s;
    }

    public final void setNoticeType(String s) {
        A.checkNotNullParameter(s, "<set-?>");
        this.noticeType = s;
    }

    public final void setNoticeYn(String s) {
        A.checkNotNullParameter(s, "<set-?>");
        this.noticeYn = s;
    }

    public final void setParentBbsDepth(String s) {
        this.parentBbsDepth = s;
    }

    public final void setParentDataId(String s) {
        this.parentDataId = s;
    }

    public final void setScrapPermYn(String s) {
        A.checkNotNullParameter(s, "<set-?>");
        this.scrapPermYn = s;
    }

    public final void setSearchOpenYn(String s) {
        A.checkNotNullParameter(s, "<set-?>");
        this.searchOpenYn = s;
    }

    public final void setSubject(String s) {
        A.checkNotNullParameter(s, "<set-?>");
        this.subject = s;
    }

    public final void setSubjectBold(boolean z) {
        this.subjectBold = z;
    }

    public final void setSubjectFontColor(String s) {
        this.subjectFontColor = s;
    }

    public final void setting(Setting setting0) {
        A.checkNotNullParameter(setting0, "setting");
        this.dragPermYn = this.getYN(setting0.getCopy());
        this.noticeYn = this.getYN(setting0.getNotice());
        this.noticeType = setting0.getAllNotice() ? "H" : "";
        this.mustreadnoti = this.getYN(setting0.getMustreadnoti());
        this.scrapPermYn = this.getYN(setting0.getScrap());
        this.guestOpenYn = this.getYN(setting0.getGuestOpen());
        this.searchOpenYn = this.getYN(setting0.getSearchOpen());
    }

    @Override
    public String toString() {
        String s = this.boardType;
        String s1 = this.headCont;
        String s2 = this.dataId;
        String s3 = this.parentDataId;
        String s4 = this.parentBbsDepth;
        String s5 = this.subject;
        boolean z = this.subjectBold;
        String s6 = this.subjectFontColor;
        String s7 = this.editorCdm;
        List list0 = this.attachFiles;
        List list1 = this.imageFiles;
        String s8 = this.dragPermYn;
        String s9 = this.noticeYn;
        String s10 = this.noticeType;
        String s11 = this.mustreadnoti;
        String s12 = this.scrapPermYn;
        String s13 = this.guestOpenYn;
        String s14 = this.searchOpenYn;
        List list2 = this.movieFiles;
        StringBuilder stringBuilder0 = a.w("WriteArticleRequest(grpCode=", this.grpCode, ", fldId=", this.fldId, ", boardType=");
        z.z(stringBuilder0, s, ", headCont=", s1, ", dataId=");
        z.z(stringBuilder0, s2, ", parentDataId=", s3, ", parentBbsDepth=");
        z.z(stringBuilder0, s4, ", subject=", s5, ", subjectBold=");
        stringBuilder0.append(z);
        stringBuilder0.append(", subjectFontColor=");
        stringBuilder0.append(s6);
        stringBuilder0.append(", editorCdm=");
        stringBuilder0.append(s7);
        stringBuilder0.append(", attachFiles=");
        stringBuilder0.append(list0);
        stringBuilder0.append(", imageFiles=");
        stringBuilder0.append(list1);
        stringBuilder0.append(", movieFiles=");
        stringBuilder0.append(list2);
        stringBuilder0.append(", dragPermYn=");
        z.z(stringBuilder0, s8, ", noticeYn=", s9, ", noticeType=");
        z.z(stringBuilder0, s10, ", mustreadnoti=", s11, ", scrapPermYn=");
        z.z(stringBuilder0, s12, ", guestOpenYn=", s13, ", searchOpenYn=");
        return j0.r(stringBuilder0, s14, ")");
    }
}

