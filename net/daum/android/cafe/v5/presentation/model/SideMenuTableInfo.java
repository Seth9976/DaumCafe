package net.daum.android.cafe.v5.presentation.model;

import androidx.compose.animation.j0;
import com.google.common.base.z;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.favorite.FavoriteState;
import net.daum.android.cafe.v5.domain.model.SideMenuTableInfoModel;
import net.daum.android.cafe.v5.domain.model.TableRestrictionStatusModel;
import net.daum.android.cafe.v5.domain.model.TableTypeModel;
import net.daum.android.cafe.v5.presentation.base.V;
import net.daum.android.cafe.v5.presentation.base.a;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u001F\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0087\b\u0018\u0000 52\u00020\u00012\u00020\u0002:\u00015BS\u0012\u0006\u0010\u0003\u001A\u00020\u0004\u0012\u0006\u0010\u0005\u001A\u00020\u0006\u0012\u0006\u0010\u0007\u001A\u00020\b\u0012\u0006\u0010\t\u001A\u00020\n\u0012\u0006\u0010\u000B\u001A\u00020\f\u0012\u0006\u0010\r\u001A\u00020\u000E\u0012\u0006\u0010\u000F\u001A\u00020\u0010\u0012\b\b\u0002\u0010\u0011\u001A\u00020\u0012\u0012\b\b\u0002\u0010\u0013\u001A\u00020\u0012\u00A2\u0006\u0004\b\u0014\u0010\u0015J\t\u0010&\u001A\u00020\u0004H\u00C6\u0003J\t\u0010\'\u001A\u00020\u0006H\u00C6\u0003J\t\u0010(\u001A\u00020\bH\u00C6\u0003J\t\u0010)\u001A\u00020\nH\u00C6\u0003J\t\u0010*\u001A\u00020\fH\u00C6\u0003J\t\u0010+\u001A\u00020\u000EH\u00C6\u0003J\t\u0010,\u001A\u00020\u0010H\u00C6\u0003J\t\u0010-\u001A\u00020\u0012H\u00C6\u0003J\t\u0010.\u001A\u00020\u0012H\u00C6\u0003Jc\u0010/\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00042\b\b\u0002\u0010\u0005\u001A\u00020\u00062\b\b\u0002\u0010\u0007\u001A\u00020\b2\b\b\u0002\u0010\t\u001A\u00020\n2\b\b\u0002\u0010\u000B\u001A\u00020\f2\b\b\u0002\u0010\r\u001A\u00020\u000E2\b\b\u0002\u0010\u000F\u001A\u00020\u00102\b\b\u0002\u0010\u0011\u001A\u00020\u00122\b\b\u0002\u0010\u0013\u001A\u00020\u0012H\u00C6\u0001J\u0013\u00100\u001A\u00020\u000E2\b\u00101\u001A\u0004\u0018\u000102H\u00D6\u0003J\t\u00103\u001A\u00020\u0012H\u00D6\u0001J\t\u00104\u001A\u00020\u0006H\u00D6\u0001R\u0011\u0010\u0003\u001A\u00020\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0005\u001A\u00020\u0006X\u0096\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0007\u001A\u00020\b\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001A\u0010\u001BR\u0011\u0010\t\u001A\u00020\n\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001C\u0010\u001DR\u0011\u0010\u000B\u001A\u00020\f\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001E\u0010\u001FR\u0011\u0010\r\u001A\u00020\u000E\u00A2\u0006\b\n\u0000\u001A\u0004\b\r\u0010 R\u0011\u0010\u000F\u001A\u00020\u0010\u00A2\u0006\b\n\u0000\u001A\u0004\b!\u0010\"R\u0014\u0010\u0011\u001A\u00020\u0012X\u0096\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b#\u0010$R\u0014\u0010\u0013\u001A\u00020\u0012X\u0096\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b%\u0010$\u00A8\u00066"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/SideMenuTableInfo;", "Lnet/daum/android/cafe/v5/presentation/base/OtableNameDelegator;", "Lnet/daum/android/cafe/v5/presentation/model/KeywordMatchInfo;", "tableId", "", "name", "", "image", "Lnet/daum/android/cafe/v5/presentation/model/OcafeImage;", "type", "Lnet/daum/android/cafe/v5/presentation/model/TableType;", "favoriteState", "Lnet/daum/android/cafe/favorite/FavoriteState;", "isExistNewPost", "", "tableRestrictionStatus", "Lnet/daum/android/cafe/v5/presentation/model/TableRestrictionStatus;", "matchStartIndex", "", "keywordLength", "<init>", "(JLjava/lang/String;Lnet/daum/android/cafe/v5/presentation/model/OcafeImage;Lnet/daum/android/cafe/v5/presentation/model/TableType;Lnet/daum/android/cafe/favorite/FavoriteState;ZLnet/daum/android/cafe/v5/presentation/model/TableRestrictionStatus;II)V", "getTableId", "()J", "getName", "()Ljava/lang/String;", "getImage", "()Lnet/daum/android/cafe/v5/presentation/model/OcafeImage;", "getType", "()Lnet/daum/android/cafe/v5/presentation/model/TableType;", "getFavoriteState", "()Lnet/daum/android/cafe/favorite/FavoriteState;", "()Z", "getTableRestrictionStatus", "()Lnet/daum/android/cafe/v5/presentation/model/TableRestrictionStatus;", "getMatchStartIndex", "()I", "getKeywordLength", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "", "hashCode", "toString", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class SideMenuTableInfo extends V implements KeywordMatchInfo {
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001A\u00020\u00032\u0006\u0010\u0007\u001A\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/SideMenuTableInfo$Companion;", "Lnet/daum/android/cafe/v5/presentation/base/BaseView;", "Lnet/daum/android/cafe/v5/domain/model/SideMenuTableInfoModel;", "Lnet/daum/android/cafe/v5/presentation/model/SideMenuTableInfo;", "<init>", "()V", "from", "model", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion implements a {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        @Override  // net.daum.android.cafe.v5.presentation.base.a
        public Object from(net.daum.android.cafe.v5.domain.base.a a0) {
            return this.from(((SideMenuTableInfoModel)a0));
        }

        public SideMenuTableInfo from(SideMenuTableInfoModel sideMenuTableInfoModel0) {
            A.checkNotNullParameter(sideMenuTableInfoModel0, "model");
            long v = sideMenuTableInfoModel0.getTable().getTableId();
            String s = sideMenuTableInfoModel0.getTable().getName();
            OcafeImage ocafeImage0 = new OcafeImage(sideMenuTableInfoModel0.getTable().getImageUrl());
            TableTypeModel tableTypeModel0 = sideMenuTableInfoModel0.getTable().getTableType();
            TableType tableType0 = TableType.Companion.from(tableTypeModel0);
            FavoriteState favoriteState0 = FavoriteState.Companion.from(sideMenuTableInfoModel0.isFavorite(), sideMenuTableInfoModel0.getNewPostAlimOn());
            TableRestrictionStatusModel tableRestrictionStatusModel0 = sideMenuTableInfoModel0.getTable().getRestrictionStatusModel();
            return new SideMenuTableInfo(v, s, ocafeImage0, tableType0, favoriteState0, sideMenuTableInfoModel0.isExistNewPost(), TableRestrictionStatus.Companion.from(tableRestrictionStatusModel0), 0, 0, 0x180, null);
        }
    }

    public static final int $stable;
    public static final Companion Companion;
    private final FavoriteState favoriteState;
    private final OcafeImage image;
    private final boolean isExistNewPost;
    private final int keywordLength;
    private final int matchStartIndex;
    private final String name;
    private final long tableId;
    private final TableRestrictionStatus tableRestrictionStatus;
    private final TableType type;

    static {
        SideMenuTableInfo.Companion = new Companion(null);
    }

    public SideMenuTableInfo(long v, String s, OcafeImage ocafeImage0, TableType tableType0, FavoriteState favoriteState0, boolean z, TableRestrictionStatus tableRestrictionStatus0, int v1, int v2) {
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(ocafeImage0, "image");
        A.checkNotNullParameter(tableType0, "type");
        A.checkNotNullParameter(favoriteState0, "favoriteState");
        A.checkNotNullParameter(tableRestrictionStatus0, "tableRestrictionStatus");
        super(s, tableRestrictionStatus0);
        this.tableId = v;
        this.name = s;
        this.image = ocafeImage0;
        this.type = tableType0;
        this.favoriteState = favoriteState0;
        this.isExistNewPost = z;
        this.tableRestrictionStatus = tableRestrictionStatus0;
        this.matchStartIndex = v1;
        this.keywordLength = v2;
    }

    public SideMenuTableInfo(long v, String s, OcafeImage ocafeImage0, TableType tableType0, FavoriteState favoriteState0, boolean z, TableRestrictionStatus tableRestrictionStatus0, int v1, int v2, int v3, s s1) {
        this(v, s, ocafeImage0, tableType0, favoriteState0, z, tableRestrictionStatus0, ((v3 & 0x80) == 0 ? v1 : 0), ((v3 & 0x100) == 0 ? v2 : 0));
    }

    public final long component1() {
        return this.tableId;
    }

    public final String component2() {
        return this.name;
    }

    public final OcafeImage component3() {
        return this.image;
    }

    public final TableType component4() {
        return this.type;
    }

    public final FavoriteState component5() {
        return this.favoriteState;
    }

    public final boolean component6() {
        return this.isExistNewPost;
    }

    public final TableRestrictionStatus component7() {
        return this.tableRestrictionStatus;
    }

    public final int component8() {
        return this.matchStartIndex;
    }

    public final int component9() {
        return this.keywordLength;
    }

    public final SideMenuTableInfo copy(long v, String s, OcafeImage ocafeImage0, TableType tableType0, FavoriteState favoriteState0, boolean z, TableRestrictionStatus tableRestrictionStatus0, int v1, int v2) {
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(ocafeImage0, "image");
        A.checkNotNullParameter(tableType0, "type");
        A.checkNotNullParameter(favoriteState0, "favoriteState");
        A.checkNotNullParameter(tableRestrictionStatus0, "tableRestrictionStatus");
        return new SideMenuTableInfo(v, s, ocafeImage0, tableType0, favoriteState0, z, tableRestrictionStatus0, v1, v2);
    }

    public static SideMenuTableInfo copy$default(SideMenuTableInfo sideMenuTableInfo0, long v, String s, OcafeImage ocafeImage0, TableType tableType0, FavoriteState favoriteState0, boolean z, TableRestrictionStatus tableRestrictionStatus0, int v1, int v2, int v3, Object object0) {
        long v4 = (v3 & 1) == 0 ? v : sideMenuTableInfo0.tableId;
        String s1 = (v3 & 2) == 0 ? s : sideMenuTableInfo0.name;
        OcafeImage ocafeImage1 = (v3 & 4) == 0 ? ocafeImage0 : sideMenuTableInfo0.image;
        TableType tableType1 = (v3 & 8) == 0 ? tableType0 : sideMenuTableInfo0.type;
        FavoriteState favoriteState1 = (v3 & 16) == 0 ? favoriteState0 : sideMenuTableInfo0.favoriteState;
        boolean z1 = (v3 & 0x20) == 0 ? z : sideMenuTableInfo0.isExistNewPost;
        TableRestrictionStatus tableRestrictionStatus1 = (v3 & 0x40) == 0 ? tableRestrictionStatus0 : sideMenuTableInfo0.tableRestrictionStatus;
        int v5 = (v3 & 0x80) == 0 ? v1 : sideMenuTableInfo0.matchStartIndex;
        return (v3 & 0x100) == 0 ? sideMenuTableInfo0.copy(v4, s1, ocafeImage1, tableType1, favoriteState1, z1, tableRestrictionStatus1, v5, v2) : sideMenuTableInfo0.copy(v4, s1, ocafeImage1, tableType1, favoriteState1, z1, tableRestrictionStatus1, v5, sideMenuTableInfo0.keywordLength);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof SideMenuTableInfo)) {
            return false;
        }
        if(this.tableId != ((SideMenuTableInfo)object0).tableId) {
            return false;
        }
        if(!A.areEqual(this.name, ((SideMenuTableInfo)object0).name)) {
            return false;
        }
        if(!A.areEqual(this.image, ((SideMenuTableInfo)object0).image)) {
            return false;
        }
        if(this.type != ((SideMenuTableInfo)object0).type) {
            return false;
        }
        if(!A.areEqual(this.favoriteState, ((SideMenuTableInfo)object0).favoriteState)) {
            return false;
        }
        if(this.isExistNewPost != ((SideMenuTableInfo)object0).isExistNewPost) {
            return false;
        }
        if(!A.areEqual(this.tableRestrictionStatus, ((SideMenuTableInfo)object0).tableRestrictionStatus)) {
            return false;
        }
        return this.matchStartIndex == ((SideMenuTableInfo)object0).matchStartIndex ? this.keywordLength == ((SideMenuTableInfo)object0).keywordLength : false;
    }

    public final FavoriteState getFavoriteState() {
        return this.favoriteState;
    }

    public final OcafeImage getImage() {
        return this.image;
    }

    @Override  // net.daum.android.cafe.v5.presentation.model.KeywordMatchInfo
    public int getKeywordLength() {
        return this.keywordLength;
    }

    @Override  // net.daum.android.cafe.v5.presentation.model.KeywordMatchInfo
    public int getMatchStartIndex() {
        return this.matchStartIndex;
    }

    @Override  // net.daum.android.cafe.v5.presentation.model.KeywordMatchInfo
    public String getName() {
        return this.name;
    }

    public final long getTableId() {
        return this.tableId;
    }

    public final TableRestrictionStatus getTableRestrictionStatus() {
        return this.tableRestrictionStatus;
    }

    public final TableType getType() {
        return this.type;
    }

    @Override
    public int hashCode() {
        return this.keywordLength + j0.c(this.matchStartIndex, (this.tableRestrictionStatus.hashCode() + j0.f((this.favoriteState.hashCode() + (this.type.hashCode() + z.d(this.image, j0.e(Long.hashCode(this.tableId) * 0x1F, 0x1F, this.name), 0x1F)) * 0x1F) * 0x1F, 0x1F, this.isExistNewPost)) * 0x1F, 0x1F);
    }

    public final boolean isExistNewPost() {
        return this.isExistNewPost;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = z.n("SideMenuTableInfo(tableId=", this.tableId, ", name=", this.name);
        stringBuilder0.append(", image=");
        stringBuilder0.append(this.image);
        stringBuilder0.append(", type=");
        stringBuilder0.append(this.type);
        stringBuilder0.append(", favoriteState=");
        stringBuilder0.append(this.favoriteState);
        stringBuilder0.append(", isExistNewPost=");
        stringBuilder0.append(this.isExistNewPost);
        stringBuilder0.append(", tableRestrictionStatus=");
        stringBuilder0.append(this.tableRestrictionStatus);
        stringBuilder0.append(", matchStartIndex=");
        stringBuilder0.append(this.matchStartIndex);
        stringBuilder0.append(", keywordLength=");
        stringBuilder0.append(this.keywordLength);
        stringBuilder0.append(")");
        return stringBuilder0.toString();
    }
}

