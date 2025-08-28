package com.kakao.sdk.user.model;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import androidx.compose.ui.contentcapture.a;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u001F\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\u000E\u0010\u0006\u001A\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001A\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\u000B\u001A\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u000B\u0010\fJ,\u0010\r\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00022\u0010\b\u0002\u0010\u0006\u001A\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\r\u0010\u000EJ\u0010\u0010\u0010\u001A\u00020\u000FHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001A\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001A\u0010\u0018\u001A\u00020\u00172\b\u0010\u0016\u001A\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001A\u001A\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u001A\u0010\u0014J \u0010\u001F\u001A\u00020\u001E2\u0006\u0010\u001C\u001A\u00020\u001B2\u0006\u0010\u001D\u001A\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u001F\u0010 R\u0017\u0010\u0003\u001A\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010!\u001A\u0004\b\"\u0010\nR\u001F\u0010\u0006\u001A\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010#\u001A\u0004\b$\u0010\f¨\u0006%"}, d2 = {"Lcom/kakao/sdk/user/model/ScopeInfo;", "Landroid/os/Parcelable;", "", "id", "", "Lcom/kakao/sdk/user/model/Scope;", "scopes", "<init>", "(JLjava/util/List;)V", "component1", "()J", "component2", "()Ljava/util/List;", "copy", "(JLjava/util/List;)Lcom/kakao/sdk/user/model/ScopeInfo;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "Lkotlin/L;", "writeToParcel", "(Landroid/os/Parcel;I)V", "J", "getId", "Ljava/util/List;", "getScopes", "user_release"}, k = 1, mv = {1, 6, 0}, xi = 0x30)
public final class ScopeInfo implements Parcelable {
    @Metadata(k = 3, mv = {1, 6, 0}, xi = 0x30)
    public static final class Creator implements Parcelable.Creator {
        public Creator() {
            super();
        }

        public final ScopeInfo createFromParcel(Parcel parcel0) {
            A.checkNotNullParameter(parcel0, "parcel");
            long v = parcel0.readLong();
            if(parcel0.readInt() == 0) {
                return new ScopeInfo(v, null);
            }
            int v1 = parcel0.readInt();
            ArrayList arrayList0 = new ArrayList(v1);
            for(int v2 = 0; v2 != v1; ++v2) {
                arrayList0.add(Scope.CREATOR.createFromParcel(parcel0));
            }
            return new ScopeInfo(v, arrayList0);
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
            return this.createFromParcel(parcel0);
        }

        public final ScopeInfo[] newArray(int v) {
            return new ScopeInfo[v];
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
            return this.newArray(v);
        }
    }

    public static final Parcelable.Creator CREATOR;
    private final long id;
    private final List scopes;

    static {
        ScopeInfo.CREATOR = new Creator();
    }

    public ScopeInfo(long v, List list0) {
        super();
        this.id = v;
        this.scopes = list0;
    }

    public final long component1() {
        return this.id;
    }

    public final List component2() {
        return this.scopes;
    }

    public final ScopeInfo copy(long v, List list0) {
        return new ScopeInfo(v, list0);
    }

    public static ScopeInfo copy$default(ScopeInfo scopeInfo0, long v, List list0, int v1, Object object0) {
        if((v1 & 1) != 0) {
            v = scopeInfo0.id;
        }
        if((v1 & 2) != 0) {
            list0 = scopeInfo0.scopes;
        }
        return scopeInfo0.copy(v, list0);
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof ScopeInfo)) {
            return false;
        }
        return this.id == ((ScopeInfo)object0).id ? A.areEqual(this.scopes, ((ScopeInfo)object0).scopes) : false;
    }

    public final long getId() {
        return this.id;
    }

    public final List getScopes() {
        return this.scopes;
    }

    @Override
    public int hashCode() {
        int v = Long.hashCode(this.id);
        return this.scopes == null ? v * 0x1F : v * 0x1F + this.scopes.hashCode();
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("ScopeInfo(id=");
        stringBuilder0.append(this.id);
        stringBuilder0.append(", scopes=");
        return a.u(stringBuilder0, this.scopes, ')');
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        A.checkNotNullParameter(parcel0, "out");
        parcel0.writeLong(this.id);
        List list0 = this.scopes;
        if(list0 == null) {
            parcel0.writeInt(0);
            return;
        }
        parcel0.writeInt(1);
        parcel0.writeInt(list0.size());
        for(Object object0: list0) {
            ((Scope)object0).writeToParcel(parcel0, v);
        }
    }
}

