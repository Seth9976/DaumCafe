package com.kakao.sdk.template.model;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000E\n\u0002\b\u0013\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001BY\b\u0007\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001A\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001A\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001A\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001A\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001A\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001A\u0004\u0018\u00010\u0002\u00A2\u0006\u0004\b\u000B\u0010\fJ\u0010\u0010\r\u001A\u00020\u0002H\u00C6\u0003\u00A2\u0006\u0004\b\r\u0010\u000EJ\u0012\u0010\u000F\u001A\u0004\u0018\u00010\u0002H\u00C6\u0003\u00A2\u0006\u0004\b\u000F\u0010\u0010J\u0012\u0010\u0011\u001A\u0004\u0018\u00010\u0002H\u00C6\u0003\u00A2\u0006\u0004\b\u0011\u0010\u0010J\u0012\u0010\u0012\u001A\u0004\u0018\u00010\u0002H\u00C6\u0003\u00A2\u0006\u0004\b\u0012\u0010\u0010J\u0012\u0010\u0013\u001A\u0004\u0018\u00010\u0007H\u00C6\u0003\u00A2\u0006\u0004\b\u0013\u0010\u0014J\u0012\u0010\u0015\u001A\u0004\u0018\u00010\u0007H\u00C6\u0003\u00A2\u0006\u0004\b\u0015\u0010\u0014J\u0012\u0010\u0016\u001A\u0004\u0018\u00010\u0002H\u00C6\u0003\u00A2\u0006\u0004\b\u0016\u0010\u0010Jb\u0010\u0017\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00022\n\b\u0002\u0010\u0004\u001A\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001A\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001A\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001A\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001A\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001A\u0004\u0018\u00010\u0002H\u00C6\u0001\u00A2\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001A\u00020\u0007H\u00D6\u0001\u00A2\u0006\u0004\b\u0019\u0010\u0014J\u0010\u0010\u001A\u001A\u00020\u0002H\u00D6\u0001\u00A2\u0006\u0004\b\u001A\u0010\u000EJ\u001A\u0010\u001E\u001A\u00020\u001D2\b\u0010\u001C\u001A\u0004\u0018\u00010\u001BH\u00D6\u0003\u00A2\u0006\u0004\b\u001E\u0010\u001FJ\u0010\u0010 \u001A\u00020\u0002H\u00D6\u0001\u00A2\u0006\u0004\b \u0010\u000EJ \u0010%\u001A\u00020$2\u0006\u0010\"\u001A\u00020!2\u0006\u0010#\u001A\u00020\u0002H\u00D6\u0001\u00A2\u0006\u0004\b%\u0010&R\u0017\u0010\u0003\u001A\u00020\u00028\u0006\u00A2\u0006\f\n\u0004\b\u0003\u0010\'\u001A\u0004\b(\u0010\u000ER\u0019\u0010\u0004\u001A\u0004\u0018\u00010\u00028\u0006\u00A2\u0006\f\n\u0004\b\u0004\u0010)\u001A\u0004\b*\u0010\u0010R\u0019\u0010\u0005\u001A\u0004\u0018\u00010\u00028\u0006\u00A2\u0006\f\n\u0004\b\u0005\u0010)\u001A\u0004\b+\u0010\u0010R\u0019\u0010\u0006\u001A\u0004\u0018\u00010\u00028\u0006\u00A2\u0006\f\n\u0004\b\u0006\u0010)\u001A\u0004\b,\u0010\u0010R\u0019\u0010\b\u001A\u0004\u0018\u00010\u00078\u0006\u00A2\u0006\f\n\u0004\b\b\u0010-\u001A\u0004\b.\u0010\u0014R\u0019\u0010\t\u001A\u0004\u0018\u00010\u00078\u0006\u00A2\u0006\f\n\u0004\b\t\u0010-\u001A\u0004\b/\u0010\u0014R\u0019\u0010\n\u001A\u0004\u0018\u00010\u00028\u0006\u00A2\u0006\f\n\u0004\b\n\u0010)\u001A\u0004\b0\u0010\u0010\u00A8\u00061"}, d2 = {"Lcom/kakao/sdk/template/model/Commerce;", "Landroid/os/Parcelable;", "", "regularPrice", "discountPrice", "fixedDiscountPrice", "discountRate", "", "productName", "currencyUnit", "currencyUnitPosition", "<init>", "(ILjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "component1", "()I", "component2", "()Ljava/lang/Integer;", "component3", "component4", "component5", "()Ljava/lang/String;", "component6", "component7", "copy", "(ILjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)Lcom/kakao/sdk/template/model/Commerce;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "Lkotlin/L;", "writeToParcel", "(Landroid/os/Parcel;I)V", "I", "getRegularPrice", "Ljava/lang/Integer;", "getDiscountPrice", "getFixedDiscountPrice", "getDiscountRate", "Ljava/lang/String;", "getProductName", "getCurrencyUnit", "getCurrencyUnitPosition", "template_release"}, k = 1, mv = {1, 6, 0}, xi = 0x30)
public final class Commerce implements Parcelable {
    @Metadata(k = 3, mv = {1, 6, 0}, xi = 0x30)
    public static final class Creator implements Parcelable.Creator {
        public Creator() {
            super();
        }

        public final Commerce createFromParcel(Parcel parcel0) {
            A.checkNotNullParameter(parcel0, "parcel");
            int v = parcel0.readInt();
            Integer integer0 = parcel0.readInt() == 0 ? null : parcel0.readInt();
            Integer integer1 = parcel0.readInt() == 0 ? null : parcel0.readInt();
            Integer integer2 = parcel0.readInt() == 0 ? null : parcel0.readInt();
            String s = parcel0.readString();
            String s1 = parcel0.readString();
            return parcel0.readInt() == 0 ? new Commerce(v, integer0, integer1, integer2, s, s1, null) : new Commerce(v, integer0, integer1, integer2, s, s1, parcel0.readInt());
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
            return this.createFromParcel(parcel0);
        }

        public final Commerce[] newArray(int v) {
            return new Commerce[v];
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
            return this.newArray(v);
        }
    }

    public static final Parcelable.Creator CREATOR;
    private final String currencyUnit;
    private final Integer currencyUnitPosition;
    private final Integer discountPrice;
    private final Integer discountRate;
    private final Integer fixedDiscountPrice;
    private final String productName;
    private final int regularPrice;

    static {
        Commerce.CREATOR = new Creator();
    }

    public Commerce(int v) {
        this(v, null, null, null, null, null, null, 0x7E, null);
    }

    public Commerce(int v, Integer integer0) {
        this(v, integer0, null, null, null, null, null, 0x7C, null);
    }

    public Commerce(int v, Integer integer0, Integer integer1) {
        this(v, integer0, integer1, null, null, null, null, 120, null);
    }

    public Commerce(int v, Integer integer0, Integer integer1, Integer integer2) {
        this(v, integer0, integer1, integer2, null, null, null, 0x70, null);
    }

    public Commerce(int v, Integer integer0, Integer integer1, Integer integer2, String s) {
        this(v, integer0, integer1, integer2, s, null, null, 0x60, null);
    }

    public Commerce(int v, Integer integer0, Integer integer1, Integer integer2, String s, String s1) {
        this(v, integer0, integer1, integer2, s, s1, null, 0x40, null);
    }

    public Commerce(int v, Integer integer0, Integer integer1, Integer integer2, String s, String s1, Integer integer3) {
        super();
        this.regularPrice = v;
        this.discountPrice = integer0;
        this.fixedDiscountPrice = integer1;
        this.discountRate = integer2;
        this.productName = s;
        this.currencyUnit = s1;
        this.currencyUnitPosition = integer3;
    }

    public Commerce(int v, Integer integer0, Integer integer1, Integer integer2, String s, String s1, Integer integer3, int v1, s s2) {
        this(v, ((v1 & 2) == 0 ? integer0 : null), ((v1 & 4) == 0 ? integer1 : null), ((v1 & 8) == 0 ? integer2 : null), ((v1 & 16) == 0 ? s : null), ((v1 & 0x20) == 0 ? s1 : null), ((v1 & 0x40) == 0 ? integer3 : null));
    }

    public final int component1() {
        return this.regularPrice;
    }

    public final Integer component2() {
        return this.discountPrice;
    }

    public final Integer component3() {
        return this.fixedDiscountPrice;
    }

    public final Integer component4() {
        return this.discountRate;
    }

    public final String component5() {
        return this.productName;
    }

    public final String component6() {
        return this.currencyUnit;
    }

    public final Integer component7() {
        return this.currencyUnitPosition;
    }

    public final Commerce copy(int v, Integer integer0, Integer integer1, Integer integer2, String s, String s1, Integer integer3) {
        return new Commerce(v, integer0, integer1, integer2, s, s1, integer3);
    }

    public static Commerce copy$default(Commerce commerce0, int v, Integer integer0, Integer integer1, Integer integer2, String s, String s1, Integer integer3, int v1, Object object0) {
        if((v1 & 1) != 0) {
            v = commerce0.regularPrice;
        }
        if((v1 & 2) != 0) {
            integer0 = commerce0.discountPrice;
        }
        if((v1 & 4) != 0) {
            integer1 = commerce0.fixedDiscountPrice;
        }
        if((v1 & 8) != 0) {
            integer2 = commerce0.discountRate;
        }
        if((v1 & 16) != 0) {
            s = commerce0.productName;
        }
        if((v1 & 0x20) != 0) {
            s1 = commerce0.currencyUnit;
        }
        if((v1 & 0x40) != 0) {
            integer3 = commerce0.currencyUnitPosition;
        }
        return commerce0.copy(v, integer0, integer1, integer2, s, s1, integer3);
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
        if(!(object0 instanceof Commerce)) {
            return false;
        }
        if(this.regularPrice != ((Commerce)object0).regularPrice) {
            return false;
        }
        if(!A.areEqual(this.discountPrice, ((Commerce)object0).discountPrice)) {
            return false;
        }
        if(!A.areEqual(this.fixedDiscountPrice, ((Commerce)object0).fixedDiscountPrice)) {
            return false;
        }
        if(!A.areEqual(this.discountRate, ((Commerce)object0).discountRate)) {
            return false;
        }
        if(!A.areEqual(this.productName, ((Commerce)object0).productName)) {
            return false;
        }
        return A.areEqual(this.currencyUnit, ((Commerce)object0).currencyUnit) ? A.areEqual(this.currencyUnitPosition, ((Commerce)object0).currencyUnitPosition) : false;
    }

    public final String getCurrencyUnit() {
        return this.currencyUnit;
    }

    public final Integer getCurrencyUnitPosition() {
        return this.currencyUnitPosition;
    }

    public final Integer getDiscountPrice() {
        return this.discountPrice;
    }

    public final Integer getDiscountRate() {
        return this.discountRate;
    }

    public final Integer getFixedDiscountPrice() {
        return this.fixedDiscountPrice;
    }

    public final String getProductName() {
        return this.productName;
    }

    public final int getRegularPrice() {
        return this.regularPrice;
    }

    @Override
    public int hashCode() {
        int v = this.regularPrice;
        int v1 = 0;
        int v2 = this.discountPrice == null ? 0 : this.discountPrice.hashCode();
        int v3 = this.fixedDiscountPrice == null ? 0 : this.fixedDiscountPrice.hashCode();
        int v4 = this.discountRate == null ? 0 : this.discountRate.hashCode();
        int v5 = this.productName == null ? 0 : this.productName.hashCode();
        int v6 = this.currencyUnit == null ? 0 : this.currencyUnit.hashCode();
        Integer integer0 = this.currencyUnitPosition;
        if(integer0 != null) {
            v1 = integer0.hashCode();
        }
        return (((((v * 0x1F + v2) * 0x1F + v3) * 0x1F + v4) * 0x1F + v5) * 0x1F + v6) * 0x1F + v1;
    }

    @Override
    public String toString() {
        return "Commerce(regularPrice=" + this.regularPrice + ", discountPrice=" + this.discountPrice + ", fixedDiscountPrice=" + this.fixedDiscountPrice + ", discountRate=" + this.discountRate + ", productName=" + this.productName + ", currencyUnit=" + this.currencyUnit + ", currencyUnitPosition=" + this.currencyUnitPosition + ')';
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        A.checkNotNullParameter(parcel0, "out");
        parcel0.writeInt(this.regularPrice);
        Integer integer0 = this.discountPrice;
        if(integer0 == null) {
            parcel0.writeInt(0);
        }
        else {
            parcel0.writeInt(1);
            parcel0.writeInt(((int)integer0));
        }
        Integer integer1 = this.fixedDiscountPrice;
        if(integer1 == null) {
            parcel0.writeInt(0);
        }
        else {
            parcel0.writeInt(1);
            parcel0.writeInt(((int)integer1));
        }
        Integer integer2 = this.discountRate;
        if(integer2 == null) {
            parcel0.writeInt(0);
        }
        else {
            parcel0.writeInt(1);
            parcel0.writeInt(((int)integer2));
        }
        parcel0.writeString(this.productName);
        parcel0.writeString(this.currencyUnit);
        Integer integer3 = this.currencyUnitPosition;
        if(integer3 == null) {
            parcel0.writeInt(0);
            return;
        }
        parcel0.writeInt(1);
        parcel0.writeInt(((int)integer3));
    }
}

