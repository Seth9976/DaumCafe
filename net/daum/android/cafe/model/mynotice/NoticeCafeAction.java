package net.daum.android.cafe.model.mynotice;

import B.e;
import androidx.compose.ui.contentcapture.a;
import com.google.common.base.z;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000E\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u0000 \u001D2\u00020\u00012\u00020\u0002:\u0001\u001DB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0006\u0010\u0005\u001A\u00020\u0016J\b\u0010\u0017\u001A\u00020\u0006H\u0016J\u0013\u0010\u0018\u001A\u00020\u00192\b\u0010\u001A\u001A\u0004\u0018\u00010\u001BH\u0096\u0002J\b\u0010\u001C\u001A\u00020\u0013H\u0016R\u0013\u0010\u0005\u001A\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001A\u0004\b\u0007\u0010\bR\u0013\u0010\t\u001A\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001A\u0004\b\n\u0010\bR\u0014\u0010\u000B\u001A\u00020\u0006X\u0086D¢\u0006\b\n\u0000\u001A\u0004\b\f\u0010\bR\u0010\u0010\r\u001A\u0004\u0018\u00010\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\u000E\u001A\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001A\u0004\b\u000F\u0010\bR\u0013\u0010\u0010\u001A\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001A\u0004\b\u0011\u0010\bR\u0014\u0010\u0012\u001A\u00020\u0013X\u0086D¢\u0006\b\n\u0000\u001A\u0004\b\u0014\u0010\u0015¨\u0006\u001E"}, d2 = {"Lnet/daum/android/cafe/model/mynotice/NoticeCafeAction;", "Lnet/daum/android/cafe/model/mynotice/NoticeCafeItemCompat;", "Ljava/io/Serializable;", "<init>", "()V", "type", "", "getType", "()Ljava/lang/String;", "htmltitle", "getHtmltitle", "title", "getTitle", "node", "atype", "getAtype", "alim_seq", "getAlim_seq", "cmtdataid", "", "getCmtdataid", "()I", "Lnet/daum/android/cafe/model/mynotice/NoticeType;", "toString", "equals", "", "o", "", "hashCode", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class NoticeCafeAction extends NoticeCafeItemCompat implements Serializable {
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lnet/daum/android/cafe/model/mynotice/NoticeCafeAction$Companion;", "", "<init>", "()V", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }
    }

    public static final int $stable;
    public static final Companion Companion;
    private final String alim_seq;
    private final String atype;
    private final int cmtdataid;
    private final String htmltitle;
    private final String node;
    private final String title;
    private final String type;

    static {
        NoticeCafeAction.Companion = new Companion(null);
        NoticeCafeAction.$stable = 8;
    }

    public NoticeCafeAction() {
        super();
        this.title = "";
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(object0 != null) {
            Class class0 = object0.getClass();
            if(A.areEqual(NoticeCafeAction.class, class0)) {
                String s = this.alim_seq;
                if(s != null) {
                    if(!A.areEqual(s, ((NoticeCafeAction)object0).alim_seq)) {
                        return false;
                    }
                }
                else if(((NoticeCafeAction)object0).alim_seq != null) {
                    return false;
                }
                String s1 = this.atype;
                if(s1 != null) {
                    if(!A.areEqual(s1, ((NoticeCafeAction)object0).atype)) {
                        return false;
                    }
                }
                else if(((NoticeCafeAction)object0).atype != null) {
                    return false;
                }
                if(!A.areEqual(this.getDataid(), ((NoticeCafeAction)object0).getDataid())) {
                    return false;
                }
                if(this.cmtdataid != ((NoticeCafeAction)object0).cmtdataid) {
                    return false;
                }
                if(!A.areEqual(this.getFldid(), ((NoticeCafeAction)object0).getFldid())) {
                    return false;
                }
                if(!A.areEqual(this.getGrpcode(), ((NoticeCafeAction)object0).getGrpcode())) {
                    return false;
                }
                if(!A.areEqual(this.getGrpid(), ((NoticeCafeAction)object0).getGrpid())) {
                    return false;
                }
                if(!A.areEqual(this.getGrpname(), ((NoticeCafeAction)object0).getGrpname())) {
                    return false;
                }
                String s2 = this.htmltitle;
                if(s2 != null) {
                    if(!A.areEqual(s2, ((NoticeCafeAction)object0).htmltitle)) {
                        return false;
                    }
                }
                else if(((NoticeCafeAction)object0).htmltitle != null) {
                    return false;
                }
                String s3 = this.node;
                if(s3 != null) {
                    if(!A.areEqual(s3, ((NoticeCafeAction)object0).node)) {
                        return false;
                    }
                }
                else if(((NoticeCafeAction)object0).node != null) {
                    return false;
                }
                if(!A.areEqual(this.getRegdttm(), ((NoticeCafeAction)object0).getRegdttm())) {
                    return false;
                }
                String s4 = this.title;
                if(s4 != null) {
                    if(!A.areEqual(s4, ((NoticeCafeAction)object0).title)) {
                        return false;
                    }
                }
                else if(((NoticeCafeAction)object0).title != null) {
                    return false;
                }
                String s5 = this.type;
                String s6 = ((NoticeCafeAction)object0).type;
                if(s5 != null) {
                    return A.areEqual(s5, s6) ? 1 : 0;
                }
                return s6 == null ? 1 : 0;
            }
        }
        return false;
    }

    public final String getAlim_seq() {
        return this.alim_seq;
    }

    public final String getAtype() {
        return this.atype;
    }

    public final int getCmtdataid() {
        return this.cmtdataid;
    }

    public final String getHtmltitle() {
        return this.htmltitle;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getType() {
        return this.type;
    }

    @Override
    public int hashCode() {
        int v = this.getFldid().hashCode();
        int v1 = this.getRegdttm().hashCode();
        int v2 = 0;
        int v3 = this.type == null ? 0 : this.type.hashCode();
        int v4 = this.htmltitle == null ? 0 : this.htmltitle.hashCode();
        int v5 = this.getGrpname().hashCode();
        int v6 = this.title == null ? 0 : this.title.hashCode();
        int v7 = this.node == null ? 0 : this.node.hashCode();
        int v8 = this.atype == null ? 0 : this.atype.hashCode();
        int v9 = this.getGrpcode().hashCode();
        int v10 = this.getGrpid().hashCode();
        String s = this.alim_seq;
        if(s != null) {
            v2 = s.hashCode();
        }
        return (this.getDataid().hashCode() + ((v10 + (v9 + ((((v5 + (((v1 + v * 0x1F) * 0x1F + v3) * 0x1F + v4) * 0x1F) * 0x1F + v6) * 0x1F + v7) * 0x1F + v8) * 0x1F) * 0x1F) * 0x1F + v2) * 0x1F) * 0x1F + this.cmtdataid;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = a.w("NoticeCafeAction{fldid=\'", this.getFldid(), "\', regdttm=\'", this.getRegdttm(), "\', type=\'");
        z.z(stringBuilder0, this.type, "\', htmltitle=\'", this.htmltitle, "\', grpname=\'");
        z.z(stringBuilder0, this.getGrpname(), "\', title=\'", this.title, "\', node=\'");
        z.z(stringBuilder0, this.node, "\', atype=\'", this.atype, "\', grpcode=\'");
        z.z(stringBuilder0, this.getGrpcode(), "\', grpid=\'", this.getGrpid(), "\', alim_seq=\'");
        z.z(stringBuilder0, this.alim_seq, "\', dataid=\'", this.getDataid(), "\', cmtdataid=\'");
        return e.l(this.cmtdataid, "\'}", stringBuilder0);
    }

    public final NoticeType type() {
        return new NoticeType(this.type, this.atype);
    }
}

