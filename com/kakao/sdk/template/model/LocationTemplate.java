package com.kakao.sdk.template.model;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002BO\b\u0007\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\u0006\u0010\u0006\u001A\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001A\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001A\u0004\u0018\u00010\b\u0012\u0010\b\u0002\u0010\f\u001A\n\u0012\u0004\u0012\u00020\u000B\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001A\u0004\u0018\u00010\u0003\u00A2\u0006\u0004\b\u000E\u0010\u000FJ\u0010\u0010\u0010\u001A\u00020\u0003H\u00C6\u0003\u00A2\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001A\u00020\u0005H\u00C6\u0003\u00A2\u0006\u0004\b\u0012\u0010\u0013J\u0012\u0010\u0014\u001A\u0004\u0018\u00010\u0003H\u00C6\u0003\u00A2\u0006\u0004\b\u0014\u0010\u0011J\u0012\u0010\u0015\u001A\u0004\u0018\u00010\bH\u00C6\u0003\u00A2\u0006\u0004\b\u0015\u0010\u0016J\u0018\u0010\u0017\u001A\n\u0012\u0004\u0012\u00020\u000B\u0018\u00010\nH\u00C6\u0003\u00A2\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010\u0019\u001A\u0004\u0018\u00010\u0003H\u00C6\u0003\u00A2\u0006\u0004\b\u0019\u0010\u0011JZ\u0010\u001A\u001A\u00020\u00002\b\b\u0002\u0010\u0004\u001A\u00020\u00032\b\b\u0002\u0010\u0006\u001A\u00020\u00052\n\b\u0002\u0010\u0007\u001A\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001A\u0004\u0018\u00010\b2\u0010\b\u0002\u0010\f\u001A\n\u0012\u0004\u0012\u00020\u000B\u0018\u00010\n2\n\b\u0002\u0010\r\u001A\u0004\u0018\u00010\u0003H\u00C6\u0001\u00A2\u0006\u0004\b\u001A\u0010\u001BJ\u0010\u0010\u001C\u001A\u00020\u0003H\u00D6\u0001\u00A2\u0006\u0004\b\u001C\u0010\u0011J\u0010\u0010\u001E\u001A\u00020\u001DH\u00D6\u0001\u00A2\u0006\u0004\b\u001E\u0010\u001FJ\u001A\u0010#\u001A\u00020\"2\b\u0010!\u001A\u0004\u0018\u00010 H\u00D6\u0003\u00A2\u0006\u0004\b#\u0010$J\u0010\u0010%\u001A\u00020\u001DH\u00D6\u0001\u00A2\u0006\u0004\b%\u0010\u001FJ \u0010*\u001A\u00020)2\u0006\u0010\'\u001A\u00020&2\u0006\u0010(\u001A\u00020\u001DH\u00D6\u0001\u00A2\u0006\u0004\b*\u0010+R\u0017\u0010\u0004\u001A\u00020\u00038\u0006\u00A2\u0006\f\n\u0004\b\u0004\u0010,\u001A\u0004\b-\u0010\u0011R\u0017\u0010\u0006\u001A\u00020\u00058\u0006\u00A2\u0006\f\n\u0004\b\u0006\u0010.\u001A\u0004\b/\u0010\u0013R\u0019\u0010\u0007\u001A\u0004\u0018\u00010\u00038\u0006\u00A2\u0006\f\n\u0004\b\u0007\u0010,\u001A\u0004\b0\u0010\u0011R\u0019\u0010\t\u001A\u0004\u0018\u00010\b8\u0006\u00A2\u0006\f\n\u0004\b\t\u00101\u001A\u0004\b2\u0010\u0016R\u001F\u0010\f\u001A\n\u0012\u0004\u0012\u00020\u000B\u0018\u00010\n8\u0006\u00A2\u0006\f\n\u0004\b\f\u00103\u001A\u0004\b4\u0010\u0018R\u0019\u0010\r\u001A\u0004\u0018\u00010\u00038\u0006\u00A2\u0006\f\n\u0004\b\r\u0010,\u001A\u0004\b5\u0010\u0011R \u00106\u001A\u00020\u00038\u0006X\u0086D\u00A2\u0006\u0012\n\u0004\b6\u0010,\u0012\u0004\b8\u00109\u001A\u0004\b7\u0010\u0011\u00A8\u0006:"}, d2 = {"Lcom/kakao/sdk/template/model/LocationTemplate;", "Lcom/kakao/sdk/template/model/DefaultTemplate;", "Landroid/os/Parcelable;", "", "address", "Lcom/kakao/sdk/template/model/Content;", "content", "addressTitle", "Lcom/kakao/sdk/template/model/Social;", "social", "", "Lcom/kakao/sdk/template/model/Button;", "buttons", "buttonTitle", "<init>", "(Ljava/lang/String;Lcom/kakao/sdk/template/model/Content;Ljava/lang/String;Lcom/kakao/sdk/template/model/Social;Ljava/util/List;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "()Lcom/kakao/sdk/template/model/Content;", "component3", "component4", "()Lcom/kakao/sdk/template/model/Social;", "component5", "()Ljava/util/List;", "component6", "copy", "(Ljava/lang/String;Lcom/kakao/sdk/template/model/Content;Ljava/lang/String;Lcom/kakao/sdk/template/model/Social;Ljava/util/List;Ljava/lang/String;)Lcom/kakao/sdk/template/model/LocationTemplate;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "Lkotlin/L;", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getAddress", "Lcom/kakao/sdk/template/model/Content;", "getContent", "getAddressTitle", "Lcom/kakao/sdk/template/model/Social;", "getSocial", "Ljava/util/List;", "getButtons", "getButtonTitle", "objectType", "getObjectType", "getObjectType$annotations", "()V", "template_release"}, k = 1, mv = {1, 6, 0}, xi = 0x30)
public final class LocationTemplate implements Parcelable, DefaultTemplate {
    @Metadata(k = 3, mv = {1, 6, 0}, xi = 0x30)
    public static final class Creator implements Parcelable.Creator {
        public Creator() {
            super();
        }

        public final LocationTemplate createFromParcel(Parcel parcel0) {
            A.checkNotNullParameter(parcel0, "parcel");
            String s = parcel0.readString();
            Object object0 = Content.CREATOR.createFromParcel(parcel0);
            String s1 = parcel0.readString();
            ArrayList arrayList0 = null;
            Object object1 = parcel0.readInt() == 0 ? null : Social.CREATOR.createFromParcel(parcel0);
            if(parcel0.readInt() != 0) {
                int v = parcel0.readInt();
                arrayList0 = new ArrayList(v);
                for(int v1 = 0; v1 != v; ++v1) {
                    arrayList0.add(Button.CREATOR.createFromParcel(parcel0));
                }
            }
            return new LocationTemplate(s, ((Content)object0), s1, ((Social)object1), arrayList0, parcel0.readString());
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
            return this.createFromParcel(parcel0);
        }

        public final LocationTemplate[] newArray(int v) {
            return new LocationTemplate[v];
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
            return this.newArray(v);
        }
    }

    public static final Parcelable.Creator CREATOR;
    private final String address;
    private final String addressTitle;
    private final String buttonTitle;
    private final List buttons;
    private final Content content;
    private final String objectType;
    private final Social social;

    static {
        LocationTemplate.CREATOR = new Creator();
    }

    public LocationTemplate(String s, Content content0) {
        A.checkNotNullParameter(s, "address");
        A.checkNotNullParameter(content0, "content");
        this(s, content0, null, null, null, null, 60, null);
    }

    public LocationTemplate(String s, Content content0, String s1) {
        A.checkNotNullParameter(s, "address");
        A.checkNotNullParameter(content0, "content");
        this(s, content0, s1, null, null, null, 56, null);
    }

    public LocationTemplate(String s, Content content0, String s1, Social social0) {
        A.checkNotNullParameter(s, "address");
        A.checkNotNullParameter(content0, "content");
        this(s, content0, s1, social0, null, null, 0x30, null);
    }

    public LocationTemplate(String s, Content content0, String s1, Social social0, List list0) {
        A.checkNotNullParameter(s, "address");
        A.checkNotNullParameter(content0, "content");
        this(s, content0, s1, social0, list0, null, 0x20, null);
    }

    public LocationTemplate(String s, Content content0, String s1, Social social0, List list0, String s2) {
        A.checkNotNullParameter(s, "address");
        A.checkNotNullParameter(content0, "content");
        super();
        this.address = s;
        this.content = content0;
        this.addressTitle = s1;
        this.social = social0;
        this.buttons = list0;
        this.buttonTitle = s2;
        this.objectType = "location";
    }

    public LocationTemplate(String s, Content content0, String s1, Social social0, List list0, String s2, int v, s s3) {
        this(s, content0, ((v & 4) == 0 ? s1 : null), ((v & 8) == 0 ? social0 : null), ((v & 16) == 0 ? list0 : null), ((v & 0x20) == 0 ? s2 : null));
    }

    public final String component1() {
        return this.address;
    }

    public final Content component2() {
        return this.content;
    }

    public final String component3() {
        return this.addressTitle;
    }

    public final Social component4() {
        return this.social;
    }

    public final List component5() {
        return this.buttons;
    }

    public final String component6() {
        return this.buttonTitle;
    }

    public final LocationTemplate copy(String s, Content content0, String s1, Social social0, List list0, String s2) {
        A.checkNotNullParameter(s, "address");
        A.checkNotNullParameter(content0, "content");
        return new LocationTemplate(s, content0, s1, social0, list0, s2);
    }

    public static LocationTemplate copy$default(LocationTemplate locationTemplate0, String s, Content content0, String s1, Social social0, List list0, String s2, int v, Object object0) {
        if((v & 1) != 0) {
            s = locationTemplate0.address;
        }
        if((v & 2) != 0) {
            content0 = locationTemplate0.content;
        }
        if((v & 4) != 0) {
            s1 = locationTemplate0.addressTitle;
        }
        if((v & 8) != 0) {
            social0 = locationTemplate0.social;
        }
        if((v & 16) != 0) {
            list0 = locationTemplate0.buttons;
        }
        if((v & 0x20) != 0) {
            s2 = locationTemplate0.buttonTitle;
        }
        return locationTemplate0.copy(s, content0, s1, social0, list0, s2);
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
        if(!(object0 instanceof LocationTemplate)) {
            return false;
        }
        if(!A.areEqual(this.address, ((LocationTemplate)object0).address)) {
            return false;
        }
        if(!A.areEqual(this.content, ((LocationTemplate)object0).content)) {
            return false;
        }
        if(!A.areEqual(this.addressTitle, ((LocationTemplate)object0).addressTitle)) {
            return false;
        }
        if(!A.areEqual(this.social, ((LocationTemplate)object0).social)) {
            return false;
        }
        return A.areEqual(this.buttons, ((LocationTemplate)object0).buttons) ? A.areEqual(this.buttonTitle, ((LocationTemplate)object0).buttonTitle) : false;
    }

    public final String getAddress() {
        return this.address;
    }

    public final String getAddressTitle() {
        return this.addressTitle;
    }

    public final String getButtonTitle() {
        return this.buttonTitle;
    }

    public final List getButtons() {
        return this.buttons;
    }

    public final Content getContent() {
        return this.content;
    }

    public final String getObjectType() {
        return this.objectType;
    }

    public static void getObjectType$annotations() {
    }

    public final Social getSocial() {
        return this.social;
    }

    @Override
    public int hashCode() {
        int v = this.address.hashCode();
        int v1 = this.content.hashCode();
        int v2 = 0;
        int v3 = this.addressTitle == null ? 0 : this.addressTitle.hashCode();
        int v4 = this.social == null ? 0 : this.social.hashCode();
        int v5 = this.buttons == null ? 0 : this.buttons.hashCode();
        String s = this.buttonTitle;
        if(s != null) {
            v2 = s.hashCode();
        }
        return ((((v1 + v * 0x1F) * 0x1F + v3) * 0x1F + v4) * 0x1F + v5) * 0x1F + v2;
    }

    @Override
    public String toString() {
        return "LocationTemplate(address=" + this.address + ", content=" + this.content + ", addressTitle=" + this.addressTitle + ", social=" + this.social + ", buttons=" + this.buttons + ", buttonTitle=" + this.buttonTitle + ')';
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        A.checkNotNullParameter(parcel0, "out");
        parcel0.writeString(this.address);
        this.content.writeToParcel(parcel0, v);
        parcel0.writeString(this.addressTitle);
        Social social0 = this.social;
        if(social0 == null) {
            parcel0.writeInt(0);
        }
        else {
            parcel0.writeInt(1);
            social0.writeToParcel(parcel0, v);
        }
        List list0 = this.buttons;
        if(list0 == null) {
            parcel0.writeInt(0);
        }
        else {
            parcel0.writeInt(1);
            parcel0.writeInt(list0.size());
            for(Object object0: list0) {
                ((Button)object0).writeToParcel(parcel0, v);
            }
        }
        parcel0.writeString(this.buttonTitle);
    }
}

