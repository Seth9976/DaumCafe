package com.kakao.sdk.template.model;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000E\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001Bo\b\u0007\u0012\n\b\u0002\u0010\u0003\u001A\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001A\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001A\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001A\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001A\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\n\u001A\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\n\b\u0002\u0010\u000B\u001A\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\f\u001A\u0004\u0018\u00010\u0002\u00A2\u0006\u0004\b\r\u0010\u000EJ\u0012\u0010\u000F\u001A\u0004\u0018\u00010\u0002H\u00C6\u0003\u00A2\u0006\u0004\b\u000F\u0010\u0010J\u0012\u0010\u0011\u001A\u0004\u0018\u00010\u0002H\u00C6\u0003\u00A2\u0006\u0004\b\u0011\u0010\u0010J\u0012\u0010\u0012\u001A\u0004\u0018\u00010\u0002H\u00C6\u0003\u00A2\u0006\u0004\b\u0012\u0010\u0010J\u0012\u0010\u0013\u001A\u0004\u0018\u00010\u0002H\u00C6\u0003\u00A2\u0006\u0004\b\u0013\u0010\u0010J\u0012\u0010\u0014\u001A\u0004\u0018\u00010\u0002H\u00C6\u0003\u00A2\u0006\u0004\b\u0014\u0010\u0010J\u0018\u0010\u0015\u001A\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bH\u00C6\u0003\u00A2\u0006\u0004\b\u0015\u0010\u0016J\u0012\u0010\u0017\u001A\u0004\u0018\u00010\u0002H\u00C6\u0003\u00A2\u0006\u0004\b\u0017\u0010\u0010J\u0012\u0010\u0018\u001A\u0004\u0018\u00010\u0002H\u00C6\u0003\u00A2\u0006\u0004\b\u0018\u0010\u0010Jv\u0010\u0019\u001A\u00020\u00002\n\b\u0002\u0010\u0003\u001A\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001A\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001A\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001A\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001A\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010\n\u001A\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\n\b\u0002\u0010\u000B\u001A\u0004\u0018\u00010\u00022\n\b\u0002\u0010\f\u001A\u0004\u0018\u00010\u0002H\u00C6\u0001\u00A2\u0006\u0004\b\u0019\u0010\u001AJ\u0010\u0010\u001B\u001A\u00020\u0002H\u00D6\u0001\u00A2\u0006\u0004\b\u001B\u0010\u0010J\u0010\u0010\u001D\u001A\u00020\u001CH\u00D6\u0001\u00A2\u0006\u0004\b\u001D\u0010\u001EJ\u001A\u0010\"\u001A\u00020!2\b\u0010 \u001A\u0004\u0018\u00010\u001FH\u00D6\u0003\u00A2\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001A\u00020\u001CH\u00D6\u0001\u00A2\u0006\u0004\b$\u0010\u001EJ \u0010)\u001A\u00020(2\u0006\u0010&\u001A\u00020%2\u0006\u0010\'\u001A\u00020\u001CH\u00D6\u0001\u00A2\u0006\u0004\b)\u0010*R\u0019\u0010\u0003\u001A\u0004\u0018\u00010\u00028\u0006\u00A2\u0006\f\n\u0004\b\u0003\u0010+\u001A\u0004\b,\u0010\u0010R\u0019\u0010\u0004\u001A\u0004\u0018\u00010\u00028\u0006\u00A2\u0006\f\n\u0004\b\u0004\u0010+\u001A\u0004\b-\u0010\u0010R\u0019\u0010\u0005\u001A\u0004\u0018\u00010\u00028\u0006\u00A2\u0006\f\n\u0004\b\u0005\u0010+\u001A\u0004\b.\u0010\u0010R\u0019\u0010\u0006\u001A\u0004\u0018\u00010\u00028\u0006\u00A2\u0006\f\n\u0004\b\u0006\u0010+\u001A\u0004\b/\u0010\u0010R\u0019\u0010\u0007\u001A\u0004\u0018\u00010\u00028\u0006\u00A2\u0006\f\n\u0004\b\u0007\u0010+\u001A\u0004\b0\u0010\u0010R\u001F\u0010\n\u001A\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0006\u00A2\u0006\f\n\u0004\b\n\u00101\u001A\u0004\b2\u0010\u0016R\u0019\u0010\u000B\u001A\u0004\u0018\u00010\u00028\u0006\u00A2\u0006\f\n\u0004\b\u000B\u0010+\u001A\u0004\b3\u0010\u0010R\u0019\u0010\f\u001A\u0004\u0018\u00010\u00028\u0006\u00A2\u0006\f\n\u0004\b\f\u0010+\u001A\u0004\b4\u0010\u0010\u00A8\u00065"}, d2 = {"Lcom/kakao/sdk/template/model/ItemContent;", "Landroid/os/Parcelable;", "", "profileText", "profileImageUrl", "titleImageText", "titleImageUrl", "titleImageCategory", "", "Lcom/kakao/sdk/template/model/ItemInfo;", "items", "sum", "sumOp", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "()Ljava/util/List;", "component7", "component8", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)Lcom/kakao/sdk/template/model/ItemContent;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "Lkotlin/L;", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getProfileText", "getProfileImageUrl", "getTitleImageText", "getTitleImageUrl", "getTitleImageCategory", "Ljava/util/List;", "getItems", "getSum", "getSumOp", "template_release"}, k = 1, mv = {1, 6, 0}, xi = 0x30)
public final class ItemContent implements Parcelable {
    @Metadata(k = 3, mv = {1, 6, 0}, xi = 0x30)
    public static final class Creator implements Parcelable.Creator {
        public Creator() {
            super();
        }

        public final ItemContent createFromParcel(Parcel parcel0) {
            A.checkNotNullParameter(parcel0, "parcel");
            String s = parcel0.readString();
            String s1 = parcel0.readString();
            String s2 = parcel0.readString();
            String s3 = parcel0.readString();
            String s4 = parcel0.readString();
            if(parcel0.readInt() == 0) {
                return new ItemContent(s, s1, s2, s3, s4, null, parcel0.readString(), parcel0.readString());
            }
            int v = parcel0.readInt();
            ArrayList arrayList0 = new ArrayList(v);
            for(int v1 = 0; v1 != v; ++v1) {
                arrayList0.add(ItemInfo.CREATOR.createFromParcel(parcel0));
            }
            return new ItemContent(s, s1, s2, s3, s4, arrayList0, parcel0.readString(), parcel0.readString());
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
            return this.createFromParcel(parcel0);
        }

        public final ItemContent[] newArray(int v) {
            return new ItemContent[v];
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
            return this.newArray(v);
        }
    }

    public static final Parcelable.Creator CREATOR;
    private final List items;
    private final String profileImageUrl;
    private final String profileText;
    private final String sum;
    private final String sumOp;
    private final String titleImageCategory;
    private final String titleImageText;
    private final String titleImageUrl;

    static {
        ItemContent.CREATOR = new Creator();
    }

    public ItemContent() {
        this(null, null, null, null, null, null, null, null, 0xFF, null);
    }

    public ItemContent(String s) {
        this(s, null, null, null, null, null, null, null, 0xFE, null);
    }

    public ItemContent(String s, String s1) {
        this(s, s1, null, null, null, null, null, null, 0xFC, null);
    }

    public ItemContent(String s, String s1, String s2) {
        this(s, s1, s2, null, null, null, null, null, 0xF8, null);
    }

    public ItemContent(String s, String s1, String s2, String s3) {
        this(s, s1, s2, s3, null, null, null, null, 0xF0, null);
    }

    public ItemContent(String s, String s1, String s2, String s3, String s4) {
        this(s, s1, s2, s3, s4, null, null, null, 0xE0, null);
    }

    public ItemContent(String s, String s1, String s2, String s3, String s4, List list0) {
        this(s, s1, s2, s3, s4, list0, null, null, 0xC0, null);
    }

    public ItemContent(String s, String s1, String s2, String s3, String s4, List list0, String s5) {
        this(s, s1, s2, s3, s4, list0, s5, null, 0x80, null);
    }

    public ItemContent(String s, String s1, String s2, String s3, String s4, List list0, String s5, String s6) {
        super();
        this.profileText = s;
        this.profileImageUrl = s1;
        this.titleImageText = s2;
        this.titleImageUrl = s3;
        this.titleImageCategory = s4;
        this.items = list0;
        this.sum = s5;
        this.sumOp = s6;
    }

    public ItemContent(String s, String s1, String s2, String s3, String s4, List list0, String s5, String s6, int v, s s7) {
        this(((v & 1) == 0 ? s : null), ((v & 2) == 0 ? s1 : null), ((v & 4) == 0 ? s2 : null), ((v & 8) == 0 ? s3 : null), ((v & 16) == 0 ? s4 : null), ((v & 0x20) == 0 ? list0 : null), ((v & 0x40) == 0 ? s5 : null), ((v & 0x80) == 0 ? s6 : null));
    }

    public final String component1() {
        return this.profileText;
    }

    public final String component2() {
        return this.profileImageUrl;
    }

    public final String component3() {
        return this.titleImageText;
    }

    public final String component4() {
        return this.titleImageUrl;
    }

    public final String component5() {
        return this.titleImageCategory;
    }

    public final List component6() {
        return this.items;
    }

    public final String component7() {
        return this.sum;
    }

    public final String component8() {
        return this.sumOp;
    }

    public final ItemContent copy(String s, String s1, String s2, String s3, String s4, List list0, String s5, String s6) {
        return new ItemContent(s, s1, s2, s3, s4, list0, s5, s6);
    }

    public static ItemContent copy$default(ItemContent itemContent0, String s, String s1, String s2, String s3, String s4, List list0, String s5, String s6, int v, Object object0) {
        String s7 = (v & 1) == 0 ? s : itemContent0.profileText;
        String s8 = (v & 2) == 0 ? s1 : itemContent0.profileImageUrl;
        String s9 = (v & 4) == 0 ? s2 : itemContent0.titleImageText;
        String s10 = (v & 8) == 0 ? s3 : itemContent0.titleImageUrl;
        String s11 = (v & 16) == 0 ? s4 : itemContent0.titleImageCategory;
        List list1 = (v & 0x20) == 0 ? list0 : itemContent0.items;
        String s12 = (v & 0x40) == 0 ? s5 : itemContent0.sum;
        return (v & 0x80) == 0 ? itemContent0.copy(s7, s8, s9, s10, s11, list1, s12, s6) : itemContent0.copy(s7, s8, s9, s10, s11, list1, s12, itemContent0.sumOp);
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
        if(!(object0 instanceof ItemContent)) {
            return false;
        }
        if(!A.areEqual(this.profileText, ((ItemContent)object0).profileText)) {
            return false;
        }
        if(!A.areEqual(this.profileImageUrl, ((ItemContent)object0).profileImageUrl)) {
            return false;
        }
        if(!A.areEqual(this.titleImageText, ((ItemContent)object0).titleImageText)) {
            return false;
        }
        if(!A.areEqual(this.titleImageUrl, ((ItemContent)object0).titleImageUrl)) {
            return false;
        }
        if(!A.areEqual(this.titleImageCategory, ((ItemContent)object0).titleImageCategory)) {
            return false;
        }
        if(!A.areEqual(this.items, ((ItemContent)object0).items)) {
            return false;
        }
        return A.areEqual(this.sum, ((ItemContent)object0).sum) ? A.areEqual(this.sumOp, ((ItemContent)object0).sumOp) : false;
    }

    public final List getItems() {
        return this.items;
    }

    public final String getProfileImageUrl() {
        return this.profileImageUrl;
    }

    public final String getProfileText() {
        return this.profileText;
    }

    public final String getSum() {
        return this.sum;
    }

    public final String getSumOp() {
        return this.sumOp;
    }

    public final String getTitleImageCategory() {
        return this.titleImageCategory;
    }

    public final String getTitleImageText() {
        return this.titleImageText;
    }

    public final String getTitleImageUrl() {
        return this.titleImageUrl;
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = this.profileText == null ? 0 : this.profileText.hashCode();
        int v2 = this.profileImageUrl == null ? 0 : this.profileImageUrl.hashCode();
        int v3 = this.titleImageText == null ? 0 : this.titleImageText.hashCode();
        int v4 = this.titleImageUrl == null ? 0 : this.titleImageUrl.hashCode();
        int v5 = this.titleImageCategory == null ? 0 : this.titleImageCategory.hashCode();
        int v6 = this.items == null ? 0 : this.items.hashCode();
        int v7 = this.sum == null ? 0 : this.sum.hashCode();
        String s = this.sumOp;
        if(s != null) {
            v = s.hashCode();
        }
        return ((((((v1 * 0x1F + v2) * 0x1F + v3) * 0x1F + v4) * 0x1F + v5) * 0x1F + v6) * 0x1F + v7) * 0x1F + v;
    }

    @Override
    public String toString() {
        return "ItemContent(profileText=" + this.profileText + ", profileImageUrl=" + this.profileImageUrl + ", titleImageText=" + this.titleImageText + ", titleImageUrl=" + this.titleImageUrl + ", titleImageCategory=" + this.titleImageCategory + ", items=" + this.items + ", sum=" + this.sum + ", sumOp=" + this.sumOp + ')';
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        A.checkNotNullParameter(parcel0, "out");
        parcel0.writeString(this.profileText);
        parcel0.writeString(this.profileImageUrl);
        parcel0.writeString(this.titleImageText);
        parcel0.writeString(this.titleImageUrl);
        parcel0.writeString(this.titleImageCategory);
        List list0 = this.items;
        if(list0 == null) {
            parcel0.writeInt(0);
        }
        else {
            parcel0.writeInt(1);
            parcel0.writeInt(list0.size());
            for(Object object0: list0) {
                ((ItemInfo)object0).writeToParcel(parcel0, v);
            }
        }
        parcel0.writeString(this.sum);
        parcel0.writeString(this.sumOp);
    }
}

