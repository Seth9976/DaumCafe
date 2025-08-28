package net.daum.android.cafe.db.history.cafearticle;

import Kb.g;
import Kb.h;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import androidx.compose.animation.j0;
import androidx.compose.ui.contentcapture.a;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\'\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u0000 =2\u00020\u0001:\u0001=Bm\u0012\b\b\u0002\u0010\u0002\u001A\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001A\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001A\u00020\u0007\u0012\u0006\u0010\b\u001A\u00020\u0005\u0012\u0006\u0010\t\u001A\u00020\u0005\u0012\u0006\u0010\n\u001A\u00020\u000B\u0012\u0006\u0010\f\u001A\u00020\u0005\u0012\u0006\u0010\r\u001A\u00020\u0005\u0012\u0006\u0010\u000E\u001A\u00020\u0005\u0012\u0006\u0010\u000F\u001A\u00020\u0005\u0012\u0006\u0010\u0010\u001A\u00020\u0003\u0012\u0006\u0010\u0011\u001A\u00020\u0005\u00A2\u0006\u0004\b\u0012\u0010\u0013J\t\u0010$\u001A\u00020\u0003H\u00C6\u0003J\t\u0010%\u001A\u00020\u0005H\u00C6\u0003J\t\u0010&\u001A\u00020\u0007H\u00C6\u0003J\t\u0010\'\u001A\u00020\u0005H\u00C6\u0003J\t\u0010(\u001A\u00020\u0005H\u00C6\u0003J\t\u0010)\u001A\u00020\u000BH\u00C6\u0003J\t\u0010*\u001A\u00020\u0005H\u00C6\u0003J\t\u0010+\u001A\u00020\u0005H\u00C6\u0003J\t\u0010,\u001A\u00020\u0005H\u00C6\u0003J\t\u0010-\u001A\u00020\u0005H\u00C6\u0003J\t\u0010.\u001A\u00020\u0003H\u00C6\u0003J\t\u0010/\u001A\u00020\u0005H\u00C6\u0003J\u0081\u0001\u00100\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00052\b\b\u0002\u0010\u0006\u001A\u00020\u00072\b\b\u0002\u0010\b\u001A\u00020\u00052\b\b\u0002\u0010\t\u001A\u00020\u00052\b\b\u0002\u0010\n\u001A\u00020\u000B2\b\b\u0002\u0010\f\u001A\u00020\u00052\b\b\u0002\u0010\r\u001A\u00020\u00052\b\b\u0002\u0010\u000E\u001A\u00020\u00052\b\b\u0002\u0010\u000F\u001A\u00020\u00052\b\b\u0002\u0010\u0010\u001A\u00020\u00032\b\b\u0002\u0010\u0011\u001A\u00020\u0005H\u00C6\u0001J\u0006\u00101\u001A\u00020\u000BJ\u0013\u00102\u001A\u0002032\b\u00104\u001A\u0004\u0018\u000105H\u00D6\u0003J\t\u00106\u001A\u00020\u000BH\u00D6\u0001J\t\u00107\u001A\u00020\u0005H\u00D6\u0001J\u0016\u00108\u001A\u0002092\u0006\u0010:\u001A\u00020;2\u0006\u0010<\u001A\u00020\u000BR\u0016\u0010\u0002\u001A\u00020\u00038\u0006X\u0087\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0004\u001A\u00020\u0005\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0006\u001A\u00020\u0007\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0018\u0010\u0019R\u0011\u0010\b\u001A\u00020\u0005\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001A\u0010\u0017R\u0011\u0010\t\u001A\u00020\u0005\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001B\u0010\u0017R\u0011\u0010\n\u001A\u00020\u000B\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001C\u0010\u001DR\u0011\u0010\f\u001A\u00020\u0005\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001E\u0010\u0017R\u0011\u0010\r\u001A\u00020\u0005\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001F\u0010\u0017R\u0011\u0010\u000E\u001A\u00020\u0005\u00A2\u0006\b\n\u0000\u001A\u0004\b \u0010\u0017R\u0011\u0010\u000F\u001A\u00020\u0005\u00A2\u0006\b\n\u0000\u001A\u0004\b!\u0010\u0017R\u0011\u0010\u0010\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\"\u0010\u0015R\u0011\u0010\u0011\u001A\u00020\u0005\u00A2\u0006\b\n\u0000\u001A\u0004\b#\u0010\u0017\u00A8\u0006>"}, d2 = {"Lnet/daum/android/cafe/db/history/cafearticle/ArticleHistoryItem;", "Landroid/os/Parcelable;", "id", "", "userId", "", "readDate", "Ljava/util/Date;", "grpcode", "fldid", "dataid", "", "cafeName", "boardName", "title", "thumbnail", "regDttm", "boardType", "<init>", "(JLjava/lang/String;Ljava/util/Date;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;)V", "getId", "()J", "getUserId", "()Ljava/lang/String;", "getReadDate", "()Ljava/util/Date;", "getGrpcode", "getFldid", "getDataid", "()I", "getCafeName", "getBoardName", "getTitle", "getThumbnail", "getRegDttm", "getBoardType", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "describeContents", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class ArticleHistoryItem implements Parcelable {
    public static final int $stable;
    public static final Parcelable.Creator CREATOR;
    public static final g Companion;
    public final long b;
    public final String c;
    public final Date d;
    public final String e;
    public final String f;
    public final int g;
    public final String h;
    public final String i;
    public final String j;
    public final String k;
    public final long l;
    public final String m;

    static {
        ArticleHistoryItem.Companion = new g(null);
        ArticleHistoryItem.CREATOR = new h();
        ArticleHistoryItem.$stable = 8;
    }

    public ArticleHistoryItem(long v, String s, Date date0, String s1, String s2, int v1, String s3, String s4, String s5, String s6, long v2, String s7) {
        A.checkNotNullParameter(s, "userId");
        A.checkNotNullParameter(date0, "readDate");
        A.checkNotNullParameter(s1, "grpcode");
        A.checkNotNullParameter(s2, "fldid");
        A.checkNotNullParameter(s3, "cafeName");
        A.checkNotNullParameter(s4, "boardName");
        A.checkNotNullParameter(s5, "title");
        A.checkNotNullParameter(s6, "thumbnail");
        A.checkNotNullParameter(s7, "boardType");
        super();
        this.b = v;
        this.c = s;
        this.d = date0;
        this.e = s1;
        this.f = s2;
        this.g = v1;
        this.h = s3;
        this.i = s4;
        this.j = s5;
        this.k = s6;
        this.l = v2;
        this.m = s7;
    }

    public ArticleHistoryItem(long v, String s, Date date0, String s1, String s2, int v1, String s3, String s4, String s5, String s6, long v2, String s7, int v3, s s8) {
        this(((v3 & 1) == 0 ? v : 0L), ((v3 & 2) == 0 ? s : ""), ((v3 & 4) == 0 ? date0 : new Date()), s1, s2, v1, s3, s4, s5, s6, v2, s7);
    }

    public final long component1() {
        return this.b;
    }

    public final String component10() {
        return this.k;
    }

    public final long component11() {
        return this.l;
    }

    public final String component12() {
        return this.m;
    }

    public final String component2() {
        return this.c;
    }

    public final Date component3() {
        return this.d;
    }

    public final String component4() {
        return this.e;
    }

    public final String component5() {
        return this.f;
    }

    public final int component6() {
        return this.g;
    }

    public final String component7() {
        return this.h;
    }

    public final String component8() {
        return this.i;
    }

    public final String component9() {
        return this.j;
    }

    public final ArticleHistoryItem copy(long v, String s, Date date0, String s1, String s2, int v1, String s3, String s4, String s5, String s6, long v2, String s7) {
        A.checkNotNullParameter(s, "userId");
        A.checkNotNullParameter(date0, "readDate");
        A.checkNotNullParameter(s1, "grpcode");
        A.checkNotNullParameter(s2, "fldid");
        A.checkNotNullParameter(s3, "cafeName");
        A.checkNotNullParameter(s4, "boardName");
        A.checkNotNullParameter(s5, "title");
        A.checkNotNullParameter(s6, "thumbnail");
        A.checkNotNullParameter(s7, "boardType");
        return new ArticleHistoryItem(v, s, date0, s1, s2, v1, s3, s4, s5, s6, v2, s7);
    }

    public static ArticleHistoryItem copy$default(ArticleHistoryItem articleHistoryItem0, long v, String s, Date date0, String s1, String s2, int v1, String s3, String s4, String s5, String s6, long v2, String s7, int v3, Object object0) {
        long v4 = (v3 & 1) == 0 ? v : articleHistoryItem0.b;
        String s8 = (v3 & 2) == 0 ? s : articleHistoryItem0.c;
        Date date1 = (v3 & 4) == 0 ? date0 : articleHistoryItem0.d;
        String s9 = (v3 & 8) == 0 ? s1 : articleHistoryItem0.e;
        String s10 = (v3 & 16) == 0 ? s2 : articleHistoryItem0.f;
        int v5 = (v3 & 0x20) == 0 ? v1 : articleHistoryItem0.g;
        String s11 = (v3 & 0x40) == 0 ? s3 : articleHistoryItem0.h;
        String s12 = (v3 & 0x80) == 0 ? s4 : articleHistoryItem0.i;
        String s13 = (v3 & 0x100) == 0 ? s5 : articleHistoryItem0.j;
        String s14 = (v3 & 0x200) == 0 ? s6 : articleHistoryItem0.k;
        long v6 = (v3 & 0x400) == 0 ? v2 : articleHistoryItem0.l;
        return (v3 & 0x800) == 0 ? articleHistoryItem0.copy(v4, s8, date1, s9, s10, v5, s11, s12, s13, s14, v6, s7) : articleHistoryItem0.copy(v4, s8, date1, s9, s10, v5, s11, s12, s13, s14, v6, articleHistoryItem0.m);
    }

    @Override  // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof ArticleHistoryItem)) {
            return false;
        }
        if(this.b != ((ArticleHistoryItem)object0).b) {
            return false;
        }
        if(!A.areEqual(this.c, ((ArticleHistoryItem)object0).c)) {
            return false;
        }
        if(!A.areEqual(this.d, ((ArticleHistoryItem)object0).d)) {
            return false;
        }
        if(!A.areEqual(this.e, ((ArticleHistoryItem)object0).e)) {
            return false;
        }
        if(!A.areEqual(this.f, ((ArticleHistoryItem)object0).f)) {
            return false;
        }
        if(this.g != ((ArticleHistoryItem)object0).g) {
            return false;
        }
        if(!A.areEqual(this.h, ((ArticleHistoryItem)object0).h)) {
            return false;
        }
        if(!A.areEqual(this.i, ((ArticleHistoryItem)object0).i)) {
            return false;
        }
        if(!A.areEqual(this.j, ((ArticleHistoryItem)object0).j)) {
            return false;
        }
        if(!A.areEqual(this.k, ((ArticleHistoryItem)object0).k)) {
            return false;
        }
        return this.l == ((ArticleHistoryItem)object0).l ? A.areEqual(this.m, ((ArticleHistoryItem)object0).m) : false;
    }

    public final String getBoardName() {
        return this.i;
    }

    public final String getBoardType() {
        return this.m;
    }

    public final String getCafeName() {
        return this.h;
    }

    public final int getDataid() {
        return this.g;
    }

    public final String getFldid() {
        return this.f;
    }

    public final String getGrpcode() {
        return this.e;
    }

    public final long getId() {
        return this.b;
    }

    public final Date getReadDate() {
        return this.d;
    }

    public final long getRegDttm() {
        return this.l;
    }

    public final String getThumbnail() {
        return this.k;
    }

    public final String getTitle() {
        return this.j;
    }

    public final String getUserId() {
        return this.c;
    }

    @Override
    public int hashCode() {
        return this.m.hashCode() + a.c(j0.e(j0.e(j0.e(j0.e(j0.c(this.g, j0.e(j0.e((this.d.hashCode() + j0.e(Long.hashCode(this.b) * 0x1F, 0x1F, this.c)) * 0x1F, 0x1F, this.e), 0x1F, this.f), 0x1F), 0x1F, this.h), 0x1F, this.i), 0x1F, this.j), 0x1F, this.k), 0x1F, this.l);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("ArticleHistoryItem(id=");
        stringBuilder0.append(this.b);
        stringBuilder0.append(", userId=");
        stringBuilder0.append(this.c);
        stringBuilder0.append(", readDate=");
        stringBuilder0.append(this.d);
        stringBuilder0.append(", grpcode=");
        stringBuilder0.append(this.e);
        stringBuilder0.append(", fldid=");
        stringBuilder0.append(this.f);
        stringBuilder0.append(", dataid=");
        stringBuilder0.append(this.g);
        stringBuilder0.append(", cafeName=");
        stringBuilder0.append(this.h);
        stringBuilder0.append(", boardName=");
        stringBuilder0.append(this.i);
        stringBuilder0.append(", title=");
        stringBuilder0.append(this.j);
        stringBuilder0.append(", thumbnail=");
        stringBuilder0.append(this.k);
        stringBuilder0.append(", regDttm=");
        stringBuilder0.append(this.l);
        stringBuilder0.append(", boardType=");
        return j0.r(stringBuilder0, this.m, ")");
    }

    @Override  // android.os.Parcelable
    public final void writeToParcel(Parcel parcel0, int v) {
        A.checkNotNullParameter(parcel0, "dest");
        parcel0.writeLong(this.b);
        parcel0.writeString(this.c);
        parcel0.writeSerializable(this.d);
        parcel0.writeString(this.e);
        parcel0.writeString(this.f);
        parcel0.writeInt(this.g);
        parcel0.writeString(this.h);
        parcel0.writeString(this.i);
        parcel0.writeString(this.j);
        parcel0.writeString(this.k);
        parcel0.writeLong(this.l);
        parcel0.writeString(this.m);
    }
}

