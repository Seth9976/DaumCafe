package net.daum.android.cafe.v5.domain.model;

import androidx.compose.animation.j0;
import com.google.common.base.z;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.v5.domain.base.a;
import net.daum.android.cafe.widget.errorlayout.d;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001BU\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001A\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001A\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001A\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001A\u00020\t\u0012\n\b\u0002\u0010\n\u001A\u0004\u0018\u00010\u0005\u0012\f\u0010\u000B\u001A\b\u0012\u0004\u0012\u00020\r0\f\u00A2\u0006\u0004\b\u000E\u0010\u000FJ\t\u0010\u001B\u001A\u00020\u0003H\u00C6\u0003J\u000B\u0010\u001C\u001A\u0004\u0018\u00010\u0005H\u00C6\u0003J\u000B\u0010\u001D\u001A\u0004\u0018\u00010\u0005H\u00C6\u0003J\u000B\u0010\u001E\u001A\u0004\u0018\u00010\u0005H\u00C6\u0003J\t\u0010\u001F\u001A\u00020\tH\u00C6\u0003J\u000B\u0010 \u001A\u0004\u0018\u00010\u0005H\u00C6\u0003J\u000F\u0010!\u001A\b\u0012\u0004\u0012\u00020\r0\fH\u00C6\u0003J]\u0010\"\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\n\b\u0002\u0010\u0004\u001A\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001A\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001A\u0004\u0018\u00010\u00052\b\b\u0002\u0010\b\u001A\u00020\t2\n\b\u0002\u0010\n\u001A\u0004\u0018\u00010\u00052\u000E\b\u0002\u0010\u000B\u001A\b\u0012\u0004\u0012\u00020\r0\fH\u00C6\u0001J\u0013\u0010#\u001A\u00020\u00032\b\u0010$\u001A\u0004\u0018\u00010%H\u00D6\u0003J\t\u0010&\u001A\u00020\tH\u00D6\u0001J\t\u0010\'\u001A\u00020\u0005H\u00D6\u0001R\u0011\u0010\u0002\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0004\u001A\u0004\u0018\u00010\u0005\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0006\u001A\u0004\u0018\u00010\u0005\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0014\u0010\u0013R\u0013\u0010\u0007\u001A\u0004\u0018\u00010\u0005\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0015\u0010\u0013R\u0011\u0010\b\u001A\u00020\t\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0016\u0010\u0017R\u0013\u0010\n\u001A\u0004\u0018\u00010\u0005\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0018\u0010\u0013R\u0017\u0010\u000B\u001A\b\u0012\u0004\u0012\u00020\r0\f\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0019\u0010\u001A\u00A8\u0006("}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/OcafeMainHomeItemListModel;", "Lnet/daum/android/cafe/v5/domain/base/BaseModel;", "hasMore", "", "lastToken", "", "firstToken", "secondLastToken", "poolDepth", "", "postsType", "items", "", "Lnet/daum/android/cafe/v5/domain/model/OcafeMainHomeItemModel;", "<init>", "(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/util/List;)V", "getHasMore", "()Z", "getLastToken", "()Ljava/lang/String;", "getFirstToken", "getSecondLastToken", "getPoolDepth", "()I", "getPostsType", "getItems", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "", "hashCode", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OcafeMainHomeItemListModel implements a {
    public static final int $stable = 8;
    private final String firstToken;
    private final boolean hasMore;
    private final List items;
    private final String lastToken;
    private final int poolDepth;
    private final String postsType;
    private final String secondLastToken;

    public OcafeMainHomeItemListModel(boolean z, String s, String s1, String s2, int v, String s3, List list0) {
        A.checkNotNullParameter(list0, "items");
        super();
        this.hasMore = z;
        this.lastToken = s;
        this.firstToken = s1;
        this.secondLastToken = s2;
        this.poolDepth = v;
        this.postsType = s3;
        this.items = list0;
    }

    public OcafeMainHomeItemListModel(boolean z, String s, String s1, String s2, int v, String s3, List list0, int v1, s s4) {
        this(z, ((v1 & 2) == 0 ? s : null), ((v1 & 4) == 0 ? s1 : null), ((v1 & 8) == 0 ? s2 : null), v, ((v1 & 0x20) == 0 ? s3 : null), list0);
    }

    public final boolean component1() {
        return this.hasMore;
    }

    public final String component2() {
        return this.lastToken;
    }

    public final String component3() {
        return this.firstToken;
    }

    public final String component4() {
        return this.secondLastToken;
    }

    public final int component5() {
        return this.poolDepth;
    }

    public final String component6() {
        return this.postsType;
    }

    public final List component7() {
        return this.items;
    }

    public final OcafeMainHomeItemListModel copy(boolean z, String s, String s1, String s2, int v, String s3, List list0) {
        A.checkNotNullParameter(list0, "items");
        return new OcafeMainHomeItemListModel(z, s, s1, s2, v, s3, list0);
    }

    public static OcafeMainHomeItemListModel copy$default(OcafeMainHomeItemListModel ocafeMainHomeItemListModel0, boolean z, String s, String s1, String s2, int v, String s3, List list0, int v1, Object object0) {
        if((v1 & 1) != 0) {
            z = ocafeMainHomeItemListModel0.hasMore;
        }
        if((v1 & 2) != 0) {
            s = ocafeMainHomeItemListModel0.lastToken;
        }
        if((v1 & 4) != 0) {
            s1 = ocafeMainHomeItemListModel0.firstToken;
        }
        if((v1 & 8) != 0) {
            s2 = ocafeMainHomeItemListModel0.secondLastToken;
        }
        if((v1 & 16) != 0) {
            v = ocafeMainHomeItemListModel0.poolDepth;
        }
        if((v1 & 0x20) != 0) {
            s3 = ocafeMainHomeItemListModel0.postsType;
        }
        if((v1 & 0x40) != 0) {
            list0 = ocafeMainHomeItemListModel0.items;
        }
        return ocafeMainHomeItemListModel0.copy(z, s, s1, s2, v, s3, list0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof OcafeMainHomeItemListModel)) {
            return false;
        }
        if(this.hasMore != ((OcafeMainHomeItemListModel)object0).hasMore) {
            return false;
        }
        if(!A.areEqual(this.lastToken, ((OcafeMainHomeItemListModel)object0).lastToken)) {
            return false;
        }
        if(!A.areEqual(this.firstToken, ((OcafeMainHomeItemListModel)object0).firstToken)) {
            return false;
        }
        if(!A.areEqual(this.secondLastToken, ((OcafeMainHomeItemListModel)object0).secondLastToken)) {
            return false;
        }
        if(this.poolDepth != ((OcafeMainHomeItemListModel)object0).poolDepth) {
            return false;
        }
        return A.areEqual(this.postsType, ((OcafeMainHomeItemListModel)object0).postsType) ? A.areEqual(this.items, ((OcafeMainHomeItemListModel)object0).items) : false;
    }

    public final String getFirstToken() {
        return this.firstToken;
    }

    public final boolean getHasMore() {
        return this.hasMore;
    }

    public final List getItems() {
        return this.items;
    }

    public final String getLastToken() {
        return this.lastToken;
    }

    public final int getPoolDepth() {
        return this.poolDepth;
    }

    public final String getPostsType() {
        return this.postsType;
    }

    public final String getSecondLastToken() {
        return this.secondLastToken;
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = j0.c(this.poolDepth, (((Boolean.hashCode(this.hasMore) * 0x1F + (this.lastToken == null ? 0 : this.lastToken.hashCode())) * 0x1F + (this.firstToken == null ? 0 : this.firstToken.hashCode())) * 0x1F + (this.secondLastToken == null ? 0 : this.secondLastToken.hashCode())) * 0x1F, 0x1F);
        String s = this.postsType;
        if(s != null) {
            v = s.hashCode();
        }
        return this.items.hashCode() + (v1 + v) * 0x1F;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("OcafeMainHomeItemListModel(hasMore=");
        stringBuilder0.append(this.hasMore);
        stringBuilder0.append(", lastToken=");
        stringBuilder0.append(this.lastToken);
        stringBuilder0.append(", firstToken=");
        z.z(stringBuilder0, this.firstToken, ", secondLastToken=", this.secondLastToken, ", poolDepth=");
        j0.y(this.poolDepth, ", postsType=", this.postsType, ", items=", stringBuilder0);
        return d.d(stringBuilder0, this.items, ")");
    }
}

