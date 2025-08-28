package com.kakao.sdk.template.model;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001BM\b\u0007\u0012\n\b\u0002\u0010\u0003\u001A\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001A\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001A\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001A\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001A\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001A\u0004\u0018\u00010\b\u00A2\u0006\u0004\b\u000B\u0010\fJ\u0012\u0010\r\u001A\u0004\u0018\u00010\u0002H\u00C6\u0003\u00A2\u0006\u0004\b\r\u0010\u000EJ\u0012\u0010\u000F\u001A\u0004\u0018\u00010\u0002H\u00C6\u0003\u00A2\u0006\u0004\b\u000F\u0010\u000EJ\u0010\u0010\u0010\u001A\u00020\u0005H\u00C6\u0003\u00A2\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0012\u001A\u0004\u0018\u00010\u0002H\u00C6\u0003\u00A2\u0006\u0004\b\u0012\u0010\u000EJ\u0012\u0010\u0013\u001A\u0004\u0018\u00010\bH\u00C6\u0003\u00A2\u0006\u0004\b\u0013\u0010\u0014J\u0012\u0010\u0015\u001A\u0004\u0018\u00010\bH\u00C6\u0003\u00A2\u0006\u0004\b\u0015\u0010\u0014JV\u0010\u0016\u001A\u00020\u00002\n\b\u0002\u0010\u0003\u001A\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001A\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0006\u001A\u00020\u00052\n\b\u0002\u0010\u0007\u001A\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001A\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001A\u0004\u0018\u00010\bH\u00C6\u0001\u00A2\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001A\u00020\u0002H\u00D6\u0001\u00A2\u0006\u0004\b\u0018\u0010\u000EJ\u0010\u0010\u0019\u001A\u00020\bH\u00D6\u0001\u00A2\u0006\u0004\b\u0019\u0010\u001AJ\u001A\u0010\u001E\u001A\u00020\u001D2\b\u0010\u001C\u001A\u0004\u0018\u00010\u001BH\u00D6\u0003\u00A2\u0006\u0004\b\u001E\u0010\u001FJ\u0010\u0010 \u001A\u00020\bH\u00D6\u0001\u00A2\u0006\u0004\b \u0010\u001AJ \u0010%\u001A\u00020$2\u0006\u0010\"\u001A\u00020!2\u0006\u0010#\u001A\u00020\bH\u00D6\u0001\u00A2\u0006\u0004\b%\u0010&R\u0019\u0010\u0003\u001A\u0004\u0018\u00010\u00028\u0006\u00A2\u0006\f\n\u0004\b\u0003\u0010\'\u001A\u0004\b(\u0010\u000ER\u0019\u0010\u0004\u001A\u0004\u0018\u00010\u00028\u0006\u00A2\u0006\f\n\u0004\b\u0004\u0010\'\u001A\u0004\b)\u0010\u000ER\u0017\u0010\u0006\u001A\u00020\u00058\u0006\u00A2\u0006\f\n\u0004\b\u0006\u0010*\u001A\u0004\b+\u0010\u0011R\u0019\u0010\u0007\u001A\u0004\u0018\u00010\u00028\u0006\u00A2\u0006\f\n\u0004\b\u0007\u0010\'\u001A\u0004\b,\u0010\u000ER\u0019\u0010\t\u001A\u0004\u0018\u00010\b8\u0006\u00A2\u0006\f\n\u0004\b\t\u0010-\u001A\u0004\b.\u0010\u0014R\u0019\u0010\n\u001A\u0004\u0018\u00010\b8\u0006\u00A2\u0006\f\n\u0004\b\n\u0010-\u001A\u0004\b/\u0010\u0014\u00A8\u00060"}, d2 = {"Lcom/kakao/sdk/template/model/Content;", "Landroid/os/Parcelable;", "", "title", "imageUrl", "Lcom/kakao/sdk/template/model/Link;", "link", "description", "", "imageWidth", "imageHeight", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/kakao/sdk/template/model/Link;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Lcom/kakao/sdk/template/model/Link;", "component4", "component5", "()Ljava/lang/Integer;", "component6", "copy", "(Ljava/lang/String;Ljava/lang/String;Lcom/kakao/sdk/template/model/Link;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/kakao/sdk/template/model/Content;", "toString", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "Lkotlin/L;", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getTitle", "getImageUrl", "Lcom/kakao/sdk/template/model/Link;", "getLink", "getDescription", "Ljava/lang/Integer;", "getImageWidth", "getImageHeight", "template_release"}, k = 1, mv = {1, 6, 0}, xi = 0x30)
public final class Content implements Parcelable {
    @Metadata(k = 3, mv = {1, 6, 0}, xi = 0x30)
    public static final class Creator implements Parcelable.Creator {
        public Creator() {
            super();
        }

        public final Content createFromParcel(Parcel parcel0) {
            A.checkNotNullParameter(parcel0, "parcel");
            String s = parcel0.readString();
            String s1 = parcel0.readString();
            Object object0 = Link.CREATOR.createFromParcel(parcel0);
            String s2 = parcel0.readString();
            Integer integer0 = parcel0.readInt() == 0 ? null : parcel0.readInt();
            return parcel0.readInt() == 0 ? new Content(s, s1, ((Link)object0), s2, integer0, null) : new Content(s, s1, ((Link)object0), s2, integer0, parcel0.readInt());
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
            return this.createFromParcel(parcel0);
        }

        public final Content[] newArray(int v) {
            return new Content[v];
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
            return this.newArray(v);
        }
    }

    public static final Parcelable.Creator CREATOR;
    private final String description;
    private final Integer imageHeight;
    private final String imageUrl;
    private final Integer imageWidth;
    private final Link link;
    private final String title;

    static {
        Content.CREATOR = new Creator();
    }

    public Content(Link link0) {
        A.checkNotNullParameter(link0, "link");
        this(null, null, link0, null, null, null, 59, null);
    }

    public Content(String s, Link link0) {
        A.checkNotNullParameter(link0, "link");
        this(s, null, link0, null, null, null, 58, null);
    }

    public Content(String s, String s1, Link link0) {
        A.checkNotNullParameter(link0, "link");
        this(s, s1, link0, null, null, null, 56, null);
    }

    public Content(String s, String s1, Link link0, String s2) {
        A.checkNotNullParameter(link0, "link");
        this(s, s1, link0, s2, null, null, 0x30, null);
    }

    public Content(String s, String s1, Link link0, String s2, Integer integer0) {
        A.checkNotNullParameter(link0, "link");
        this(s, s1, link0, s2, integer0, null, 0x20, null);
    }

    public Content(String s, String s1, Link link0, String s2, Integer integer0, Integer integer1) {
        A.checkNotNullParameter(link0, "link");
        super();
        this.title = s;
        this.imageUrl = s1;
        this.link = link0;
        this.description = s2;
        this.imageWidth = integer0;
        this.imageHeight = integer1;
    }

    public Content(String s, String s1, Link link0, String s2, Integer integer0, Integer integer1, int v, s s3) {
        this(((v & 1) == 0 ? s : null), ((v & 2) == 0 ? s1 : null), link0, ((v & 8) == 0 ? s2 : null), ((v & 16) == 0 ? integer0 : null), ((v & 0x20) == 0 ? integer1 : null));
    }

    public final String component1() {
        return this.title;
    }

    public final String component2() {
        return this.imageUrl;
    }

    public final Link component3() {
        return this.link;
    }

    public final String component4() {
        return this.description;
    }

    public final Integer component5() {
        return this.imageWidth;
    }

    public final Integer component6() {
        return this.imageHeight;
    }

    public final Content copy(String s, String s1, Link link0, String s2, Integer integer0, Integer integer1) {
        A.checkNotNullParameter(link0, "link");
        return new Content(s, s1, link0, s2, integer0, integer1);
    }

    public static Content copy$default(Content content0, String s, String s1, Link link0, String s2, Integer integer0, Integer integer1, int v, Object object0) {
        if((v & 1) != 0) {
            s = content0.title;
        }
        if((v & 2) != 0) {
            s1 = content0.imageUrl;
        }
        if((v & 4) != 0) {
            link0 = content0.link;
        }
        if((v & 8) != 0) {
            s2 = content0.description;
        }
        if((v & 16) != 0) {
            integer0 = content0.imageWidth;
        }
        if((v & 0x20) != 0) {
            integer1 = content0.imageHeight;
        }
        return content0.copy(s, s1, link0, s2, integer0, integer1);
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
        if(!(object0 instanceof Content)) {
            return false;
        }
        if(!A.areEqual(this.title, ((Content)object0).title)) {
            return false;
        }
        if(!A.areEqual(this.imageUrl, ((Content)object0).imageUrl)) {
            return false;
        }
        if(!A.areEqual(this.link, ((Content)object0).link)) {
            return false;
        }
        if(!A.areEqual(this.description, ((Content)object0).description)) {
            return false;
        }
        return A.areEqual(this.imageWidth, ((Content)object0).imageWidth) ? A.areEqual(this.imageHeight, ((Content)object0).imageHeight) : false;
    }

    public final String getDescription() {
        return this.description;
    }

    public final Integer getImageHeight() {
        return this.imageHeight;
    }

    public final String getImageUrl() {
        return this.imageUrl;
    }

    public final Integer getImageWidth() {
        return this.imageWidth;
    }

    public final Link getLink() {
        return this.link;
    }

    public final String getTitle() {
        return this.title;
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = this.title == null ? 0 : this.title.hashCode();
        int v2 = this.imageUrl == null ? 0 : this.imageUrl.hashCode();
        int v3 = this.link.hashCode();
        int v4 = this.description == null ? 0 : this.description.hashCode();
        int v5 = this.imageWidth == null ? 0 : this.imageWidth.hashCode();
        Integer integer0 = this.imageHeight;
        if(integer0 != null) {
            v = integer0.hashCode();
        }
        return (((v3 + (v1 * 0x1F + v2) * 0x1F) * 0x1F + v4) * 0x1F + v5) * 0x1F + v;
    }

    @Override
    public String toString() {
        return "Content(title=" + this.title + ", imageUrl=" + this.imageUrl + ", link=" + this.link + ", description=" + this.description + ", imageWidth=" + this.imageWidth + ", imageHeight=" + this.imageHeight + ')';
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        A.checkNotNullParameter(parcel0, "out");
        parcel0.writeString(this.title);
        parcel0.writeString(this.imageUrl);
        this.link.writeToParcel(parcel0, v);
        parcel0.writeString(this.description);
        Integer integer0 = this.imageWidth;
        if(integer0 == null) {
            parcel0.writeInt(0);
        }
        else {
            parcel0.writeInt(1);
            parcel0.writeInt(((int)integer0));
        }
        Integer integer1 = this.imageHeight;
        if(integer1 == null) {
            parcel0.writeInt(0);
            return;
        }
        parcel0.writeInt(1);
        parcel0.writeInt(((int)integer1));
    }
}

