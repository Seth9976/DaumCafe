package net.daum.android.cafe.model.mynotice;

import androidx.compose.animation.j0;
import androidx.compose.ui.contentcapture.a;
import com.google.common.base.z;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0017\n\u0002\u0010\u000B\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0087\b\u0018\u00002\u00020\u0001B}\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\u0006\u0010\u0005\u001A\u00020\u0006\u0012\u0006\u0010\u0007\u001A\u00020\u0003\u0012\u0006\u0010\b\u001A\u00020\u0003\u0012\u0006\u0010\t\u001A\u00020\u0003\u0012\b\u0010\n\u001A\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u000B\u001A\u00020\u0003\u0012\u0006\u0010\f\u001A\u00020\r\u0012\u0006\u0010\u000E\u001A\u00020\u0003\u0012\n\b\u0002\u0010\u000F\u001A\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0010\u001A\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0011\u001A\u0004\u0018\u00010\u0003\u00A2\u0006\u0004\b\u0012\u0010\u0013J\u0006\u0010\u000F\u001A\u00020)J\t\u0010*\u001A\u00020\u0003H\u00C6\u0003J\t\u0010+\u001A\u00020\u0003H\u00C6\u0003J\t\u0010,\u001A\u00020\u0006H\u00C6\u0003J\t\u0010-\u001A\u00020\u0003H\u00C6\u0003J\t\u0010.\u001A\u00020\u0003H\u00C6\u0003J\t\u0010/\u001A\u00020\u0003H\u00C6\u0003J\u000B\u00100\u001A\u0004\u0018\u00010\u0003H\u00C6\u0003J\t\u00101\u001A\u00020\u0003H\u00C6\u0003J\t\u00102\u001A\u00020\rH\u00C6\u0003J\t\u00103\u001A\u00020\u0003H\u00C6\u0003J\u000B\u00104\u001A\u0004\u0018\u00010\u0003H\u00C6\u0003J\u000B\u00105\u001A\u0004\u0018\u00010\u0003H\u00C6\u0003J\u000B\u00106\u001A\u0004\u0018\u00010\u0003H\u00C6\u0003J\u0093\u0001\u00107\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00032\b\b\u0002\u0010\u0005\u001A\u00020\u00062\b\b\u0002\u0010\u0007\u001A\u00020\u00032\b\b\u0002\u0010\b\u001A\u00020\u00032\b\b\u0002\u0010\t\u001A\u00020\u00032\n\b\u0002\u0010\n\u001A\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000B\u001A\u00020\u00032\b\b\u0002\u0010\f\u001A\u00020\r2\b\b\u0002\u0010\u000E\u001A\u00020\u00032\n\b\u0002\u0010\u000F\u001A\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001A\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001A\u0004\u0018\u00010\u0003H\u00C6\u0001J\u0013\u00108\u001A\u00020%2\b\u00109\u001A\u0004\u0018\u00010\u0001H\u00D6\u0003J\t\u0010:\u001A\u00020\rH\u00D6\u0001J\t\u0010;\u001A\u00020\u0003H\u00D6\u0001R\u0011\u0010\u0002\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0004\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0016\u0010\u0015R\u0011\u0010\u0005\u001A\u00020\u0006\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0007\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0019\u0010\u0015R\u0011\u0010\b\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001A\u0010\u0015R\u0011\u0010\t\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001B\u0010\u0015R\u0013\u0010\n\u001A\u0004\u0018\u00010\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001C\u0010\u0015R\u0011\u0010\u000B\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001D\u0010\u0015R\u0011\u0010\f\u001A\u00020\r\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001E\u0010\u001FR\u0011\u0010\u000E\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b \u0010\u0015R\u0013\u0010\u000F\u001A\u0004\u0018\u00010\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b!\u0010\u0015R\u0013\u0010\u0010\u001A\u0004\u0018\u00010\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\"\u0010\u0015R\u0013\u0010\u0011\u001A\u0004\u0018\u00010\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b#\u0010\u0015R\u001A\u0010$\u001A\u00020%X\u0086\u000E\u00A2\u0006\u000E\n\u0000\u001A\u0004\b$\u0010&\"\u0004\b\'\u0010(\u00A8\u0006<"}, d2 = {"Lnet/daum/android/cafe/model/mynotice/NoticeOcafeAction;", "", "id", "", "category", "tableId", "", "title", "tableName", "postId", "commentId", "regdttm", "count", "", "htmltitle", "type", "atype", "alimType", "<init>", "(Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getCategory", "getTableId", "()J", "getTitle", "getTableName", "getPostId", "getCommentId", "getRegdttm", "getCount", "()I", "getHtmltitle", "getType", "getAtype", "getAlimType", "isChecked", "", "()Z", "setChecked", "(Z)V", "Lnet/daum/android/cafe/model/mynotice/NoticeType;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "equals", "other", "hashCode", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class NoticeOcafeAction {
    public static final int $stable = 8;
    private final String alimType;
    private final String atype;
    private final String category;
    private final String commentId;
    private final int count;
    private final String htmltitle;
    private final String id;
    private transient boolean isChecked;
    private final String postId;
    private final String regdttm;
    private final long tableId;
    private final String tableName;
    private final String title;
    private final String type;

    public NoticeOcafeAction(String s, String s1, long v, String s2, String s3, String s4, String s5, String s6, int v1, String s7, String s8, String s9, String s10) {
        A.checkNotNullParameter(s, "id");
        A.checkNotNullParameter(s1, "category");
        A.checkNotNullParameter(s2, "title");
        A.checkNotNullParameter(s3, "tableName");
        A.checkNotNullParameter(s4, "postId");
        A.checkNotNullParameter(s6, "regdttm");
        A.checkNotNullParameter(s7, "htmltitle");
        super();
        this.id = s;
        this.category = s1;
        this.tableId = v;
        this.title = s2;
        this.tableName = s3;
        this.postId = s4;
        this.commentId = s5;
        this.regdttm = s6;
        this.count = v1;
        this.htmltitle = s7;
        this.type = s8;
        this.atype = s9;
        this.alimType = s10;
    }

    public NoticeOcafeAction(String s, String s1, long v, String s2, String s3, String s4, String s5, String s6, int v1, String s7, String s8, String s9, String s10, int v2, s s11) {
        this(s, s1, v, s2, s3, s4, s5, s6, v1, s7, ((v2 & 0x400) == 0 ? s8 : null), ((v2 & 0x800) == 0 ? s9 : null), ((v2 & 0x1000) == 0 ? s10 : null));
    }

    public final String component1() {
        return this.id;
    }

    public final String component10() {
        return this.htmltitle;
    }

    public final String component11() {
        return this.type;
    }

    public final String component12() {
        return this.atype;
    }

    public final String component13() {
        return this.alimType;
    }

    public final String component2() {
        return this.category;
    }

    public final long component3() {
        return this.tableId;
    }

    public final String component4() {
        return this.title;
    }

    public final String component5() {
        return this.tableName;
    }

    public final String component6() {
        return this.postId;
    }

    public final String component7() {
        return this.commentId;
    }

    public final String component8() {
        return this.regdttm;
    }

    public final int component9() {
        return this.count;
    }

    public final NoticeOcafeAction copy(String s, String s1, long v, String s2, String s3, String s4, String s5, String s6, int v1, String s7, String s8, String s9, String s10) {
        A.checkNotNullParameter(s, "id");
        A.checkNotNullParameter(s1, "category");
        A.checkNotNullParameter(s2, "title");
        A.checkNotNullParameter(s3, "tableName");
        A.checkNotNullParameter(s4, "postId");
        A.checkNotNullParameter(s6, "regdttm");
        A.checkNotNullParameter(s7, "htmltitle");
        return new NoticeOcafeAction(s, s1, v, s2, s3, s4, s5, s6, v1, s7, s8, s9, s10);
    }

    public static NoticeOcafeAction copy$default(NoticeOcafeAction noticeOcafeAction0, String s, String s1, long v, String s2, String s3, String s4, String s5, String s6, int v1, String s7, String s8, String s9, String s10, int v2, Object object0) {
        String s11 = (v2 & 1) == 0 ? s : noticeOcafeAction0.id;
        String s12 = (v2 & 2) == 0 ? s1 : noticeOcafeAction0.category;
        long v3 = (v2 & 4) == 0 ? v : noticeOcafeAction0.tableId;
        String s13 = (v2 & 8) == 0 ? s2 : noticeOcafeAction0.title;
        String s14 = (v2 & 16) == 0 ? s3 : noticeOcafeAction0.tableName;
        String s15 = (v2 & 0x20) == 0 ? s4 : noticeOcafeAction0.postId;
        String s16 = (v2 & 0x40) == 0 ? s5 : noticeOcafeAction0.commentId;
        String s17 = (v2 & 0x80) == 0 ? s6 : noticeOcafeAction0.regdttm;
        int v4 = (v2 & 0x100) == 0 ? v1 : noticeOcafeAction0.count;
        String s18 = (v2 & 0x200) == 0 ? s7 : noticeOcafeAction0.htmltitle;
        String s19 = (v2 & 0x400) == 0 ? s8 : noticeOcafeAction0.type;
        String s20 = (v2 & 0x800) == 0 ? s9 : noticeOcafeAction0.atype;
        return (v2 & 0x1000) == 0 ? noticeOcafeAction0.copy(s11, s12, v3, s13, s14, s15, s16, s17, v4, s18, s19, s20, s10) : noticeOcafeAction0.copy(s11, s12, v3, s13, s14, s15, s16, s17, v4, s18, s19, s20, noticeOcafeAction0.alimType);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof NoticeOcafeAction)) {
            return false;
        }
        if(!A.areEqual(this.id, ((NoticeOcafeAction)object0).id)) {
            return false;
        }
        if(!A.areEqual(this.category, ((NoticeOcafeAction)object0).category)) {
            return false;
        }
        if(this.tableId != ((NoticeOcafeAction)object0).tableId) {
            return false;
        }
        if(!A.areEqual(this.title, ((NoticeOcafeAction)object0).title)) {
            return false;
        }
        if(!A.areEqual(this.tableName, ((NoticeOcafeAction)object0).tableName)) {
            return false;
        }
        if(!A.areEqual(this.postId, ((NoticeOcafeAction)object0).postId)) {
            return false;
        }
        if(!A.areEqual(this.commentId, ((NoticeOcafeAction)object0).commentId)) {
            return false;
        }
        if(!A.areEqual(this.regdttm, ((NoticeOcafeAction)object0).regdttm)) {
            return false;
        }
        if(this.count != ((NoticeOcafeAction)object0).count) {
            return false;
        }
        if(!A.areEqual(this.htmltitle, ((NoticeOcafeAction)object0).htmltitle)) {
            return false;
        }
        if(!A.areEqual(this.type, ((NoticeOcafeAction)object0).type)) {
            return false;
        }
        return A.areEqual(this.atype, ((NoticeOcafeAction)object0).atype) ? A.areEqual(this.alimType, ((NoticeOcafeAction)object0).alimType) : false;
    }

    public final String getAlimType() {
        return this.alimType;
    }

    public final String getAtype() {
        return this.atype;
    }

    public final String getCategory() {
        return this.category;
    }

    public final String getCommentId() {
        return this.commentId;
    }

    public final int getCount() {
        return this.count;
    }

    public final String getHtmltitle() {
        return this.htmltitle;
    }

    public final String getId() {
        return this.id;
    }

    public final String getPostId() {
        return this.postId;
    }

    public final String getRegdttm() {
        return this.regdttm;
    }

    public final long getTableId() {
        return this.tableId;
    }

    public final String getTableName() {
        return this.tableName;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getType() {
        return this.type;
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = j0.e(j0.c(this.count, j0.e((j0.e(j0.e(j0.e(a.c(j0.e(this.id.hashCode() * 0x1F, 0x1F, this.category), 0x1F, this.tableId), 0x1F, this.title), 0x1F, this.tableName), 0x1F, this.postId) + (this.commentId == null ? 0 : this.commentId.hashCode())) * 0x1F, 0x1F, this.regdttm), 0x1F), 0x1F, this.htmltitle);
        int v2 = this.type == null ? 0 : this.type.hashCode();
        int v3 = this.atype == null ? 0 : this.atype.hashCode();
        String s = this.alimType;
        if(s != null) {
            v = s.hashCode();
        }
        return ((v1 + v2) * 0x1F + v3) * 0x1F + v;
    }

    public final boolean isChecked() {
        return this.isChecked;
    }

    public final void setChecked(boolean z) {
        this.isChecked = z;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = a.w("NoticeOcafeAction(id=", this.id, ", category=", this.category, ", tableId=");
        stringBuilder0.append(this.tableId);
        stringBuilder0.append(", title=");
        stringBuilder0.append(this.title);
        z.z(stringBuilder0, ", tableName=", this.tableName, ", postId=", this.postId);
        z.z(stringBuilder0, ", commentId=", this.commentId, ", regdttm=", this.regdttm);
        stringBuilder0.append(", count=");
        stringBuilder0.append(this.count);
        stringBuilder0.append(", htmltitle=");
        stringBuilder0.append(this.htmltitle);
        z.z(stringBuilder0, ", type=", this.type, ", atype=", this.atype);
        return a.s(stringBuilder0, ", alimType=", this.alimType, ")");
    }

    public final NoticeType type() {
        return new NoticeType(this.type, this.atype);
    }
}

