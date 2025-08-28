package net.daum.android.cafe.model.search;

import B.e;
import androidx.compose.animation.j0;
import androidx.compose.ui.contentcapture.a;
import com.google.common.base.z;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.h0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b*\n\u0002\u0010\u000B\n\u0002\b\u0013\b\u0087\b\u0018\u00002\u00020\u0001B\u0091\u0001\u0012\n\b\u0002\u0010\u0002\u001A\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001A\u00020\u0003\u0012\u000E\b\u0002\u0010\u0005\u001A\b\u0012\u0004\u0012\u00020\u00030\u0006\u0012\n\b\u0002\u0010\u0007\u001A\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\b\u001A\u00020\t\u0012\b\b\u0002\u0010\n\u001A\u00020\t\u0012\n\b\u0002\u0010\u000B\u001A\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001A\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001A\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u000E\u001A\u00020\t\u0012\n\b\u0002\u0010\u000F\u001A\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0010\u001A\u00020\t\u00A2\u0006\u0004\b\u0011\u0010\u0012J\u000B\u00106\u001A\u0004\u0018\u00010\u0003H\u00C6\u0003J\t\u00107\u001A\u00020\u0003H\u00C6\u0003J\u000F\u00108\u001A\b\u0012\u0004\u0012\u00020\u00030\u0006H\u00C6\u0003J\u000B\u00109\u001A\u0004\u0018\u00010\u0003H\u00C6\u0003J\t\u0010:\u001A\u00020\tH\u00C6\u0003J\t\u0010;\u001A\u00020\tH\u00C6\u0003J\u000B\u0010<\u001A\u0004\u0018\u00010\u0003H\u00C6\u0003J\u000B\u0010=\u001A\u0004\u0018\u00010\u0003H\u00C6\u0003J\u000B\u0010>\u001A\u0004\u0018\u00010\u0003H\u00C6\u0003J\t\u0010?\u001A\u00020\tH\u00C6\u0003J\u000B\u0010@\u001A\u0004\u0018\u00010\u0003H\u00C6\u0003J\t\u0010A\u001A\u00020\tH\u00C6\u0003J\u0093\u0001\u0010B\u001A\u00020\u00002\n\b\u0002\u0010\u0002\u001A\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00032\u000E\b\u0002\u0010\u0005\u001A\b\u0012\u0004\u0012\u00020\u00030\u00062\n\b\u0002\u0010\u0007\u001A\u0004\u0018\u00010\u00032\b\b\u0002\u0010\b\u001A\u00020\t2\b\b\u0002\u0010\n\u001A\u00020\t2\n\b\u0002\u0010\u000B\u001A\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001A\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001A\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000E\u001A\u00020\t2\n\b\u0002\u0010\u000F\u001A\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0010\u001A\u00020\tH\u00C6\u0001J\u0013\u0010C\u001A\u0002042\b\u0010D\u001A\u0004\u0018\u00010\u0001H\u00D6\u0003J\t\u0010E\u001A\u00020\tH\u00D6\u0001J\t\u0010F\u001A\u00020\u0003H\u00D6\u0001R\u001C\u0010\u0002\u001A\u0004\u0018\u00010\u0003X\u0086\u000E\u00A2\u0006\u000E\n\u0000\u001A\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001A\u0010\u0004\u001A\u00020\u0003X\u0086\u000E\u00A2\u0006\u000E\n\u0000\u001A\u0004\b\u0017\u0010\u0014\"\u0004\b\u0018\u0010\u0016R \u0010\u0005\u001A\b\u0012\u0004\u0012\u00020\u00030\u0006X\u0086\u000E\u00A2\u0006\u000E\n\u0000\u001A\u0004\b\u0019\u0010\u001A\"\u0004\b\u001B\u0010\u001CR\u001C\u0010\u0007\u001A\u0004\u0018\u00010\u0003X\u0086\u000E\u00A2\u0006\u000E\n\u0000\u001A\u0004\b\u001D\u0010\u0014\"\u0004\b\u001E\u0010\u0016R\u001A\u0010\b\u001A\u00020\tX\u0086\u000E\u00A2\u0006\u000E\n\u0000\u001A\u0004\b\u001F\u0010 \"\u0004\b!\u0010\"R\u001A\u0010\n\u001A\u00020\tX\u0086\u000E\u00A2\u0006\u000E\n\u0000\u001A\u0004\b#\u0010 \"\u0004\b$\u0010\"R\u001C\u0010\u000B\u001A\u0004\u0018\u00010\u0003X\u0086\u000E\u00A2\u0006\u000E\n\u0000\u001A\u0004\b%\u0010\u0014\"\u0004\b&\u0010\u0016R\u001C\u0010\f\u001A\u0004\u0018\u00010\u0003X\u0086\u000E\u00A2\u0006\u000E\n\u0000\u001A\u0004\b\'\u0010\u0014\"\u0004\b(\u0010\u0016R\u001C\u0010\r\u001A\u0004\u0018\u00010\u0003X\u0086\u000E\u00A2\u0006\u000E\n\u0000\u001A\u0004\b)\u0010\u0014\"\u0004\b*\u0010\u0016R\u001A\u0010\u000E\u001A\u00020\tX\u0086\u000E\u00A2\u0006\u000E\n\u0000\u001A\u0004\b+\u0010 \"\u0004\b,\u0010\"R\u001C\u0010\u000F\u001A\u0004\u0018\u00010\u0003X\u0086\u000E\u00A2\u0006\u000E\n\u0000\u001A\u0004\b-\u0010\u0014\"\u0004\b.\u0010\u0016R\u001A\u0010\u0010\u001A\u00020\tX\u0086\u000E\u00A2\u0006\u000E\n\u0000\u001A\u0004\b/\u0010 \"\u0004\b0\u0010\"R\u0011\u00101\u001A\u00020\u00038F\u00A2\u0006\u0006\u001A\u0004\b2\u0010\u0014R\u0011\u00103\u001A\u0002048F\u00A2\u0006\u0006\u001A\u0004\b3\u00105\u00A8\u0006G"}, d2 = {"Lnet/daum/android/cafe/model/search/SearchArticleEntity;", "", "grpcode", "", "fldid", "fldIdList", "", "query", "pageNum", "", "listNum", "searchType", "sortType", "headContent", "lastmemoid", "lastnick", "lastid", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;I)V", "getGrpcode", "()Ljava/lang/String;", "setGrpcode", "(Ljava/lang/String;)V", "getFldid", "setFldid", "getFldIdList", "()Ljava/util/List;", "setFldIdList", "(Ljava/util/List;)V", "getQuery", "setQuery", "getPageNum", "()I", "setPageNum", "(I)V", "getListNum", "setListNum", "getSearchType", "setSearchType", "getSortType", "setSortType", "getHeadContent", "setHeadContent", "getLastmemoid", "setLastmemoid", "getLastnick", "setLastnick", "getLastid", "setLastid", "fldids", "getFldids", "isMoreLoading", "", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "equals", "other", "hashCode", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class SearchArticleEntity {
    public static final int $stable = 8;
    private List fldIdList;
    private String fldid;
    private String grpcode;
    private String headContent;
    private int lastid;
    private int lastmemoid;
    private String lastnick;
    private int listNum;
    private int pageNum;
    private String query;
    private String searchType;
    private String sortType;

    public SearchArticleEntity() {
        this(null, null, null, null, 0, 0, null, null, null, 0, null, 0, 0xFFF, null);
    }

    public SearchArticleEntity(String s, String s1, List list0, String s2, int v, int v1, String s3, String s4, String s5, int v2, String s6, int v3) {
        A.checkNotNullParameter(s1, "fldid");
        A.checkNotNullParameter(list0, "fldIdList");
        super();
        this.grpcode = s;
        this.fldid = s1;
        this.fldIdList = list0;
        this.query = s2;
        this.pageNum = v;
        this.listNum = v1;
        this.searchType = s3;
        this.sortType = s4;
        this.headContent = s5;
        this.lastmemoid = v2;
        this.lastnick = s6;
        this.lastid = v3;
    }

    public SearchArticleEntity(String s, String s1, List list0, String s2, int v, int v1, String s3, String s4, String s5, int v2, String s6, int v3, int v4, s s7) {
        String s8 = null;
        List list1 = (v4 & 4) == 0 ? list0 : h0.emptyList();
        int v5 = 0;
        if((v4 & 0x400) == 0) {
            s8 = s6;
        }
        if((v4 & 0x800) == 0) {
            v5 = v3;
        }
        this(((v4 & 1) == 0 ? s : null), ((v4 & 2) == 0 ? s1 : ""), list1, ((v4 & 8) == 0 ? s2 : null), ((v4 & 16) == 0 ? v : 0), ((v4 & 0x20) == 0 ? v1 : 0), ((v4 & 0x40) == 0 ? s3 : null), ((v4 & 0x80) == 0 ? s4 : null), ((v4 & 0x100) == 0 ? s5 : null), ((v4 & 0x200) == 0 ? v2 : 0), s8, v5);
    }

    public final String component1() {
        return this.grpcode;
    }

    public final int component10() {
        return this.lastmemoid;
    }

    public final String component11() {
        return this.lastnick;
    }

    public final int component12() {
        return this.lastid;
    }

    public final String component2() {
        return this.fldid;
    }

    public final List component3() {
        return this.fldIdList;
    }

    public final String component4() {
        return this.query;
    }

    public final int component5() {
        return this.pageNum;
    }

    public final int component6() {
        return this.listNum;
    }

    public final String component7() {
        return this.searchType;
    }

    public final String component8() {
        return this.sortType;
    }

    public final String component9() {
        return this.headContent;
    }

    public final SearchArticleEntity copy(String s, String s1, List list0, String s2, int v, int v1, String s3, String s4, String s5, int v2, String s6, int v3) {
        A.checkNotNullParameter(s1, "fldid");
        A.checkNotNullParameter(list0, "fldIdList");
        return new SearchArticleEntity(s, s1, list0, s2, v, v1, s3, s4, s5, v2, s6, v3);
    }

    public static SearchArticleEntity copy$default(SearchArticleEntity searchArticleEntity0, String s, String s1, List list0, String s2, int v, int v1, String s3, String s4, String s5, int v2, String s6, int v3, int v4, Object object0) {
        String s7 = (v4 & 1) == 0 ? s : searchArticleEntity0.grpcode;
        String s8 = (v4 & 2) == 0 ? s1 : searchArticleEntity0.fldid;
        List list1 = (v4 & 4) == 0 ? list0 : searchArticleEntity0.fldIdList;
        String s9 = (v4 & 8) == 0 ? s2 : searchArticleEntity0.query;
        int v5 = (v4 & 16) == 0 ? v : searchArticleEntity0.pageNum;
        int v6 = (v4 & 0x20) == 0 ? v1 : searchArticleEntity0.listNum;
        String s10 = (v4 & 0x40) == 0 ? s3 : searchArticleEntity0.searchType;
        String s11 = (v4 & 0x80) == 0 ? s4 : searchArticleEntity0.sortType;
        String s12 = (v4 & 0x100) == 0 ? s5 : searchArticleEntity0.headContent;
        int v7 = (v4 & 0x200) == 0 ? v2 : searchArticleEntity0.lastmemoid;
        String s13 = (v4 & 0x400) == 0 ? s6 : searchArticleEntity0.lastnick;
        return (v4 & 0x800) == 0 ? searchArticleEntity0.copy(s7, s8, list1, s9, v5, v6, s10, s11, s12, v7, s13, v3) : searchArticleEntity0.copy(s7, s8, list1, s9, v5, v6, s10, s11, s12, v7, s13, searchArticleEntity0.lastid);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof SearchArticleEntity)) {
            return false;
        }
        if(!A.areEqual(this.grpcode, ((SearchArticleEntity)object0).grpcode)) {
            return false;
        }
        if(!A.areEqual(this.fldid, ((SearchArticleEntity)object0).fldid)) {
            return false;
        }
        if(!A.areEqual(this.fldIdList, ((SearchArticleEntity)object0).fldIdList)) {
            return false;
        }
        if(!A.areEqual(this.query, ((SearchArticleEntity)object0).query)) {
            return false;
        }
        if(this.pageNum != ((SearchArticleEntity)object0).pageNum) {
            return false;
        }
        if(this.listNum != ((SearchArticleEntity)object0).listNum) {
            return false;
        }
        if(!A.areEqual(this.searchType, ((SearchArticleEntity)object0).searchType)) {
            return false;
        }
        if(!A.areEqual(this.sortType, ((SearchArticleEntity)object0).sortType)) {
            return false;
        }
        if(!A.areEqual(this.headContent, ((SearchArticleEntity)object0).headContent)) {
            return false;
        }
        if(this.lastmemoid != ((SearchArticleEntity)object0).lastmemoid) {
            return false;
        }
        return A.areEqual(this.lastnick, ((SearchArticleEntity)object0).lastnick) ? this.lastid == ((SearchArticleEntity)object0).lastid : false;
    }

    public final List getFldIdList() {
        return this.fldIdList;
    }

    public final String getFldid() {
        return this.fldid;
    }

    public final String getFldids() {
        return s0.joinToString$default(this.fldIdList, ",", null, null, 0, null, null, 62, null);
    }

    public final String getGrpcode() {
        return this.grpcode;
    }

    public final String getHeadContent() {
        return this.headContent;
    }

    public final int getLastid() {
        return this.lastid;
    }

    public final int getLastmemoid() {
        return this.lastmemoid;
    }

    public final String getLastnick() {
        return this.lastnick;
    }

    public final int getListNum() {
        return this.listNum;
    }

    public final int getPageNum() {
        return this.pageNum;
    }

    public final String getQuery() {
        return this.query;
    }

    public final String getSearchType() {
        return this.searchType;
    }

    public final String getSortType() {
        return this.sortType;
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = j0.c(this.lastmemoid, (((j0.c(this.listNum, j0.c(this.pageNum, (j0.i(this.fldIdList, j0.e((this.grpcode == null ? 0 : this.grpcode.hashCode()) * 0x1F, 0x1F, this.fldid), 0x1F) + (this.query == null ? 0 : this.query.hashCode())) * 0x1F, 0x1F), 0x1F) + (this.searchType == null ? 0 : this.searchType.hashCode())) * 0x1F + (this.sortType == null ? 0 : this.sortType.hashCode())) * 0x1F + (this.headContent == null ? 0 : this.headContent.hashCode())) * 0x1F, 0x1F);
        String s = this.lastnick;
        if(s != null) {
            v = s.hashCode();
        }
        return this.lastid + (v1 + v) * 0x1F;
    }

    public final boolean isMoreLoading() {
        return this.pageNum > 1 || this.lastmemoid > -1;
    }

    public final void setFldIdList(List list0) {
        A.checkNotNullParameter(list0, "<set-?>");
        this.fldIdList = list0;
    }

    public final void setFldid(String s) {
        A.checkNotNullParameter(s, "<set-?>");
        this.fldid = s;
    }

    public final void setGrpcode(String s) {
        this.grpcode = s;
    }

    public final void setHeadContent(String s) {
        this.headContent = s;
    }

    public final void setLastid(int v) {
        this.lastid = v;
    }

    public final void setLastmemoid(int v) {
        this.lastmemoid = v;
    }

    public final void setLastnick(String s) {
        this.lastnick = s;
    }

    public final void setListNum(int v) {
        this.listNum = v;
    }

    public final void setPageNum(int v) {
        this.pageNum = v;
    }

    public final void setQuery(String s) {
        this.query = s;
    }

    public final void setSearchType(String s) {
        this.searchType = s;
    }

    public final void setSortType(String s) {
        this.sortType = s;
    }

    @Override
    public String toString() {
        List list0 = this.fldIdList;
        String s = this.query;
        int v = this.pageNum;
        int v1 = this.listNum;
        String s1 = this.searchType;
        String s2 = this.sortType;
        String s3 = this.headContent;
        int v2 = this.lastmemoid;
        String s4 = this.lastnick;
        int v3 = this.lastid;
        StringBuilder stringBuilder0 = a.w("SearchArticleEntity(grpcode=", this.grpcode, ", fldid=", this.fldid, ", fldIdList=");
        stringBuilder0.append(list0);
        stringBuilder0.append(", query=");
        stringBuilder0.append(s);
        stringBuilder0.append(", pageNum=");
        e.D(stringBuilder0, v, ", listNum=", v1, ", searchType=");
        z.z(stringBuilder0, s1, ", sortType=", s2, ", headContent=");
        a.A(v2, s3, ", lastmemoid=", ", lastnick=", stringBuilder0);
        stringBuilder0.append(s4);
        stringBuilder0.append(", lastid=");
        stringBuilder0.append(v3);
        stringBuilder0.append(")");
        return stringBuilder0.toString();
    }
}

