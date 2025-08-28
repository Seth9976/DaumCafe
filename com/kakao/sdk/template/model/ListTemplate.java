package com.kakao.sdk.template.model;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import androidx.compose.animation.j0;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000F\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000F\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002BE\b\u0007\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\u0006\u0010\u0006\u001A\u00020\u0005\u0012\f\u0010\t\u001A\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0010\b\u0002\u0010\u000B\u001A\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0007\u0012\n\b\u0002\u0010\f\u001A\u0004\u0018\u00010\u0003\u00A2\u0006\u0004\b\r\u0010\u000EJ\u0010\u0010\u000F\u001A\u00020\u0003H\u00C6\u0003\u00A2\u0006\u0004\b\u000F\u0010\u0010J\u0010\u0010\u0011\u001A\u00020\u0005H\u00C6\u0003\u00A2\u0006\u0004\b\u0011\u0010\u0012J\u0016\u0010\u0013\u001A\b\u0012\u0004\u0012\u00020\b0\u0007H\u00C6\u0003\u00A2\u0006\u0004\b\u0013\u0010\u0014J\u0018\u0010\u0015\u001A\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0007H\u00C6\u0003\u00A2\u0006\u0004\b\u0015\u0010\u0014J\u0012\u0010\u0016\u001A\u0004\u0018\u00010\u0003H\u00C6\u0003\u00A2\u0006\u0004\b\u0016\u0010\u0010JR\u0010\u0017\u001A\u00020\u00002\b\b\u0002\u0010\u0004\u001A\u00020\u00032\b\b\u0002\u0010\u0006\u001A\u00020\u00052\u000E\b\u0002\u0010\t\u001A\b\u0012\u0004\u0012\u00020\b0\u00072\u0010\b\u0002\u0010\u000B\u001A\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00072\n\b\u0002\u0010\f\u001A\u0004\u0018\u00010\u0003H\u00C6\u0001\u00A2\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001A\u00020\u0003H\u00D6\u0001\u00A2\u0006\u0004\b\u0019\u0010\u0010J\u0010\u0010\u001B\u001A\u00020\u001AH\u00D6\u0001\u00A2\u0006\u0004\b\u001B\u0010\u001CJ\u001A\u0010 \u001A\u00020\u001F2\b\u0010\u001E\u001A\u0004\u0018\u00010\u001DH\u00D6\u0003\u00A2\u0006\u0004\b \u0010!J\u0010\u0010\"\u001A\u00020\u001AH\u00D6\u0001\u00A2\u0006\u0004\b\"\u0010\u001CJ \u0010\'\u001A\u00020&2\u0006\u0010$\u001A\u00020#2\u0006\u0010%\u001A\u00020\u001AH\u00D6\u0001\u00A2\u0006\u0004\b\'\u0010(R\u0017\u0010\u0004\u001A\u00020\u00038\u0006\u00A2\u0006\f\n\u0004\b\u0004\u0010)\u001A\u0004\b*\u0010\u0010R\u0017\u0010\u0006\u001A\u00020\u00058\u0006\u00A2\u0006\f\n\u0004\b\u0006\u0010+\u001A\u0004\b,\u0010\u0012R\u001D\u0010\t\u001A\b\u0012\u0004\u0012\u00020\b0\u00078\u0006\u00A2\u0006\f\n\u0004\b\t\u0010-\u001A\u0004\b.\u0010\u0014R\u001F\u0010\u000B\u001A\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00078\u0006\u00A2\u0006\f\n\u0004\b\u000B\u0010-\u001A\u0004\b/\u0010\u0014R\u0019\u0010\f\u001A\u0004\u0018\u00010\u00038\u0006\u00A2\u0006\f\n\u0004\b\f\u0010)\u001A\u0004\b0\u0010\u0010R \u00101\u001A\u00020\u00038\u0006X\u0086D\u00A2\u0006\u0012\n\u0004\b1\u0010)\u0012\u0004\b3\u00104\u001A\u0004\b2\u0010\u0010\u00A8\u00065"}, d2 = {"Lcom/kakao/sdk/template/model/ListTemplate;", "Lcom/kakao/sdk/template/model/DefaultTemplate;", "Landroid/os/Parcelable;", "", "headerTitle", "Lcom/kakao/sdk/template/model/Link;", "headerLink", "", "Lcom/kakao/sdk/template/model/Content;", "contents", "Lcom/kakao/sdk/template/model/Button;", "buttons", "buttonTitle", "<init>", "(Ljava/lang/String;Lcom/kakao/sdk/template/model/Link;Ljava/util/List;Ljava/util/List;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "()Lcom/kakao/sdk/template/model/Link;", "component3", "()Ljava/util/List;", "component4", "component5", "copy", "(Ljava/lang/String;Lcom/kakao/sdk/template/model/Link;Ljava/util/List;Ljava/util/List;Ljava/lang/String;)Lcom/kakao/sdk/template/model/ListTemplate;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "Lkotlin/L;", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getHeaderTitle", "Lcom/kakao/sdk/template/model/Link;", "getHeaderLink", "Ljava/util/List;", "getContents", "getButtons", "getButtonTitle", "objectType", "getObjectType", "getObjectType$annotations", "()V", "template_release"}, k = 1, mv = {1, 6, 0}, xi = 0x30)
public final class ListTemplate implements Parcelable, DefaultTemplate {
    @Metadata(k = 3, mv = {1, 6, 0}, xi = 0x30)
    public static final class Creator implements Parcelable.Creator {
        public Creator() {
            super();
        }

        public final ListTemplate createFromParcel(Parcel parcel0) {
            A.checkNotNullParameter(parcel0, "parcel");
            String s = parcel0.readString();
            Object object0 = Link.CREATOR.createFromParcel(parcel0);
            int v = parcel0.readInt();
            ArrayList arrayList0 = new ArrayList(v);
            for(int v2 = 0; v2 != v; ++v2) {
                arrayList0.add(Content.CREATOR.createFromParcel(parcel0));
            }
            if(parcel0.readInt() == 0) {
                return new ListTemplate(s, ((Link)object0), arrayList0, null, parcel0.readString());
            }
            int v3 = parcel0.readInt();
            ArrayList arrayList1 = new ArrayList(v3);
            for(int v1 = 0; v1 != v3; ++v1) {
                arrayList1.add(Button.CREATOR.createFromParcel(parcel0));
            }
            return new ListTemplate(s, ((Link)object0), arrayList0, arrayList1, parcel0.readString());
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
            return this.createFromParcel(parcel0);
        }

        public final ListTemplate[] newArray(int v) {
            return new ListTemplate[v];
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
            return this.newArray(v);
        }
    }

    public static final Parcelable.Creator CREATOR;
    private final String buttonTitle;
    private final List buttons;
    private final List contents;
    private final Link headerLink;
    private final String headerTitle;
    private final String objectType;

    static {
        ListTemplate.CREATOR = new Creator();
    }

    public ListTemplate(String s, Link link0, List list0) {
        A.checkNotNullParameter(s, "headerTitle");
        A.checkNotNullParameter(link0, "headerLink");
        A.checkNotNullParameter(list0, "contents");
        this(s, link0, list0, null, null, 24, null);
    }

    public ListTemplate(String s, Link link0, List list0, List list1) {
        A.checkNotNullParameter(s, "headerTitle");
        A.checkNotNullParameter(link0, "headerLink");
        A.checkNotNullParameter(list0, "contents");
        this(s, link0, list0, list1, null, 16, null);
    }

    public ListTemplate(String s, Link link0, List list0, List list1, String s1) {
        A.checkNotNullParameter(s, "headerTitle");
        A.checkNotNullParameter(link0, "headerLink");
        A.checkNotNullParameter(list0, "contents");
        super();
        this.headerTitle = s;
        this.headerLink = link0;
        this.contents = list0;
        this.buttons = list1;
        this.buttonTitle = s1;
        this.objectType = "list";
    }

    public ListTemplate(String s, Link link0, List list0, List list1, String s1, int v, s s2) {
        this(s, link0, list0, ((v & 8) == 0 ? list1 : null), ((v & 16) == 0 ? s1 : null));
    }

    public final String component1() {
        return this.headerTitle;
    }

    public final Link component2() {
        return this.headerLink;
    }

    public final List component3() {
        return this.contents;
    }

    public final List component4() {
        return this.buttons;
    }

    public final String component5() {
        return this.buttonTitle;
    }

    public final ListTemplate copy(String s, Link link0, List list0, List list1, String s1) {
        A.checkNotNullParameter(s, "headerTitle");
        A.checkNotNullParameter(link0, "headerLink");
        A.checkNotNullParameter(list0, "contents");
        return new ListTemplate(s, link0, list0, list1, s1);
    }

    public static ListTemplate copy$default(ListTemplate listTemplate0, String s, Link link0, List list0, List list1, String s1, int v, Object object0) {
        if((v & 1) != 0) {
            s = listTemplate0.headerTitle;
        }
        if((v & 2) != 0) {
            link0 = listTemplate0.headerLink;
        }
        if((v & 4) != 0) {
            list0 = listTemplate0.contents;
        }
        if((v & 8) != 0) {
            list1 = listTemplate0.buttons;
        }
        if((v & 16) != 0) {
            s1 = listTemplate0.buttonTitle;
        }
        return listTemplate0.copy(s, link0, list0, list1, s1);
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
        if(!(object0 instanceof ListTemplate)) {
            return false;
        }
        if(!A.areEqual(this.headerTitle, ((ListTemplate)object0).headerTitle)) {
            return false;
        }
        if(!A.areEqual(this.headerLink, ((ListTemplate)object0).headerLink)) {
            return false;
        }
        if(!A.areEqual(this.contents, ((ListTemplate)object0).contents)) {
            return false;
        }
        return A.areEqual(this.buttons, ((ListTemplate)object0).buttons) ? A.areEqual(this.buttonTitle, ((ListTemplate)object0).buttonTitle) : false;
    }

    public final String getButtonTitle() {
        return this.buttonTitle;
    }

    public final List getButtons() {
        return this.buttons;
    }

    public final List getContents() {
        return this.contents;
    }

    public final Link getHeaderLink() {
        return this.headerLink;
    }

    public final String getHeaderTitle() {
        return this.headerTitle;
    }

    public final String getObjectType() {
        return this.objectType;
    }

    public static void getObjectType$annotations() {
    }

    @Override
    public int hashCode() {
        int v = j0.i(this.contents, (this.headerLink.hashCode() + this.headerTitle.hashCode() * 0x1F) * 0x1F, 0x1F);
        int v1 = 0;
        int v2 = this.buttons == null ? 0 : this.buttons.hashCode();
        String s = this.buttonTitle;
        if(s != null) {
            v1 = s.hashCode();
        }
        return (v + v2) * 0x1F + v1;
    }

    @Override
    public String toString() {
        return "ListTemplate(headerTitle=" + this.headerTitle + ", headerLink=" + this.headerLink + ", contents=" + this.contents + ", buttons=" + this.buttons + ", buttonTitle=" + this.buttonTitle + ')';
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        A.checkNotNullParameter(parcel0, "out");
        parcel0.writeString(this.headerTitle);
        this.headerLink.writeToParcel(parcel0, v);
        parcel0.writeInt(this.contents.size());
        for(Object object0: this.contents) {
            ((Content)object0).writeToParcel(parcel0, v);
        }
        List list0 = this.buttons;
        if(list0 == null) {
            parcel0.writeInt(0);
        }
        else {
            parcel0.writeInt(1);
            parcel0.writeInt(list0.size());
            for(Object object1: list0) {
                ((Button)object1).writeToParcel(parcel0, v);
            }
        }
        parcel0.writeString(this.buttonTitle);
    }
}

