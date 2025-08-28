package com.kakao.sdk.template.model;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import androidx.compose.animation.j0;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000E\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\u0006\u0010\u0004\u001A\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001A\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001A\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ$\u0010\n\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00022\b\b\u0002\u0010\u0004\u001A\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000BJ\u0010\u0010\f\u001A\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\bJ\u0010\u0010\u000E\u001A\u00020\rHÖ\u0001¢\u0006\u0004\b\u000E\u0010\u000FJ\u001A\u0010\u0013\u001A\u00020\u00122\b\u0010\u0011\u001A\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001A\u00020\rHÖ\u0001¢\u0006\u0004\b\u0015\u0010\u000FJ \u0010\u001A\u001A\u00020\u00192\u0006\u0010\u0017\u001A\u00020\u00162\u0006\u0010\u0018\u001A\u00020\rHÖ\u0001¢\u0006\u0004\b\u001A\u0010\u001BR\u0017\u0010\u0003\u001A\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001C\u001A\u0004\b\u001D\u0010\bR\u0017\u0010\u0004\u001A\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001C\u001A\u0004\b\u001E\u0010\b¨\u0006\u001F"}, d2 = {"Lcom/kakao/sdk/template/model/ItemInfo;", "Landroid/os/Parcelable;", "", "item", "itemOp", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lcom/kakao/sdk/template/model/ItemInfo;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "Lkotlin/L;", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getItem", "getItemOp", "template_release"}, k = 1, mv = {1, 6, 0}, xi = 0x30)
public final class ItemInfo implements Parcelable {
    @Metadata(k = 3, mv = {1, 6, 0}, xi = 0x30)
    public static final class Creator implements Parcelable.Creator {
        public Creator() {
            super();
        }

        public final ItemInfo createFromParcel(Parcel parcel0) {
            A.checkNotNullParameter(parcel0, "parcel");
            return new ItemInfo(parcel0.readString(), parcel0.readString());
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
            return this.createFromParcel(parcel0);
        }

        public final ItemInfo[] newArray(int v) {
            return new ItemInfo[v];
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
            return this.newArray(v);
        }
    }

    public static final Parcelable.Creator CREATOR;
    private final String item;
    private final String itemOp;

    static {
        ItemInfo.CREATOR = new Creator();
    }

    public ItemInfo(String s, String s1) {
        A.checkNotNullParameter(s, "item");
        A.checkNotNullParameter(s1, "itemOp");
        super();
        this.item = s;
        this.itemOp = s1;
    }

    public final String component1() {
        return this.item;
    }

    public final String component2() {
        return this.itemOp;
    }

    public final ItemInfo copy(String s, String s1) {
        A.checkNotNullParameter(s, "item");
        A.checkNotNullParameter(s1, "itemOp");
        return new ItemInfo(s, s1);
    }

    public static ItemInfo copy$default(ItemInfo itemInfo0, String s, String s1, int v, Object object0) {
        if((v & 1) != 0) {
            s = itemInfo0.item;
        }
        if((v & 2) != 0) {
            s1 = itemInfo0.itemOp;
        }
        return itemInfo0.copy(s, s1);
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
        if(!(object0 instanceof ItemInfo)) {
            return false;
        }
        return A.areEqual(this.item, ((ItemInfo)object0).item) ? A.areEqual(this.itemOp, ((ItemInfo)object0).itemOp) : false;
    }

    public final String getItem() {
        return this.item;
    }

    public final String getItemOp() {
        return this.itemOp;
    }

    @Override
    public int hashCode() {
        return this.itemOp.hashCode() + this.item.hashCode() * 0x1F;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("ItemInfo(item=");
        stringBuilder0.append(this.item);
        stringBuilder0.append(", itemOp=");
        return j0.q(stringBuilder0, this.itemOp, ')');
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        A.checkNotNullParameter(parcel0, "out");
        parcel0.writeString(this.item);
        parcel0.writeString(this.itemOp);
    }
}

