package com.kakao.sdk.template.model;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\u0006\u0010\u0005\u001A\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001A\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001A\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000BJ$\u0010\f\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00022\b\b\u0002\u0010\u0005\u001A\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000E\u001A\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000E\u0010\tJ\u0010\u0010\u0010\u001A\u00020\u000FHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001A\u0010\u0015\u001A\u00020\u00142\b\u0010\u0013\u001A\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001A\u00020\u000FHÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0011J \u0010\u001C\u001A\u00020\u001B2\u0006\u0010\u0019\u001A\u00020\u00182\u0006\u0010\u001A\u001A\u00020\u000FHÖ\u0001¢\u0006\u0004\b\u001C\u0010\u001DR\u0017\u0010\u0003\u001A\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001E\u001A\u0004\b\u001F\u0010\tR\u0017\u0010\u0005\u001A\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010 \u001A\u0004\b!\u0010\u000B¨\u0006\""}, d2 = {"Lcom/kakao/sdk/template/model/Button;", "Landroid/os/Parcelable;", "", "title", "Lcom/kakao/sdk/template/model/Link;", "link", "<init>", "(Ljava/lang/String;Lcom/kakao/sdk/template/model/Link;)V", "component1", "()Ljava/lang/String;", "component2", "()Lcom/kakao/sdk/template/model/Link;", "copy", "(Ljava/lang/String;Lcom/kakao/sdk/template/model/Link;)Lcom/kakao/sdk/template/model/Button;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "Lkotlin/L;", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getTitle", "Lcom/kakao/sdk/template/model/Link;", "getLink", "template_release"}, k = 1, mv = {1, 6, 0}, xi = 0x30)
public final class Button implements Parcelable {
    @Metadata(k = 3, mv = {1, 6, 0}, xi = 0x30)
    public static final class Creator implements Parcelable.Creator {
        public Creator() {
            super();
        }

        public final Button createFromParcel(Parcel parcel0) {
            A.checkNotNullParameter(parcel0, "parcel");
            return new Button(parcel0.readString(), ((Link)Link.CREATOR.createFromParcel(parcel0)));
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
            return this.createFromParcel(parcel0);
        }

        public final Button[] newArray(int v) {
            return new Button[v];
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
            return this.newArray(v);
        }
    }

    public static final Parcelable.Creator CREATOR;
    private final Link link;
    private final String title;

    static {
        Button.CREATOR = new Creator();
    }

    public Button(String s, Link link0) {
        A.checkNotNullParameter(s, "title");
        A.checkNotNullParameter(link0, "link");
        super();
        this.title = s;
        this.link = link0;
    }

    public final String component1() {
        return this.title;
    }

    public final Link component2() {
        return this.link;
    }

    public final Button copy(String s, Link link0) {
        A.checkNotNullParameter(s, "title");
        A.checkNotNullParameter(link0, "link");
        return new Button(s, link0);
    }

    public static Button copy$default(Button button0, String s, Link link0, int v, Object object0) {
        if((v & 1) != 0) {
            s = button0.title;
        }
        if((v & 2) != 0) {
            link0 = button0.link;
        }
        return button0.copy(s, link0);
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
        if(!(object0 instanceof Button)) {
            return false;
        }
        return A.areEqual(this.title, ((Button)object0).title) ? A.areEqual(this.link, ((Button)object0).link) : false;
    }

    public final Link getLink() {
        return this.link;
    }

    public final String getTitle() {
        return this.title;
    }

    @Override
    public int hashCode() {
        return this.link.hashCode() + this.title.hashCode() * 0x1F;
    }

    @Override
    public String toString() {
        return "Button(title=" + this.title + ", link=" + this.link + ')';
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        A.checkNotNullParameter(parcel0, "out");
        parcel0.writeString(this.title);
        this.link.writeToParcel(parcel0, v);
    }
}

