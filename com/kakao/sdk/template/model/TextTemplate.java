package com.kakao.sdk.template.model;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000E\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000E\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B7\b\u0007\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\u0006\u0010\u0006\u001A\u00020\u0005\u0012\u0010\b\u0002\u0010\t\u001A\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001A\u0004\u0018\u00010\u0003\u00A2\u0006\u0004\b\u000B\u0010\fJ\u0010\u0010\r\u001A\u00020\u0003H\u00C6\u0003\u00A2\u0006\u0004\b\r\u0010\u000EJ\u0010\u0010\u000F\u001A\u00020\u0005H\u00C6\u0003\u00A2\u0006\u0004\b\u000F\u0010\u0010J\u0018\u0010\u0011\u001A\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007H\u00C6\u0003\u00A2\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0013\u001A\u0004\u0018\u00010\u0003H\u00C6\u0003\u00A2\u0006\u0004\b\u0013\u0010\u000EJB\u0010\u0014\u001A\u00020\u00002\b\b\u0002\u0010\u0004\u001A\u00020\u00032\b\b\u0002\u0010\u0006\u001A\u00020\u00052\u0010\b\u0002\u0010\t\u001A\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\n\b\u0002\u0010\n\u001A\u0004\u0018\u00010\u0003H\u00C6\u0001\u00A2\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001A\u00020\u0003H\u00D6\u0001\u00A2\u0006\u0004\b\u0016\u0010\u000EJ\u0010\u0010\u0018\u001A\u00020\u0017H\u00D6\u0001\u00A2\u0006\u0004\b\u0018\u0010\u0019J\u001A\u0010\u001D\u001A\u00020\u001C2\b\u0010\u001B\u001A\u0004\u0018\u00010\u001AH\u00D6\u0003\u00A2\u0006\u0004\b\u001D\u0010\u001EJ\u0010\u0010\u001F\u001A\u00020\u0017H\u00D6\u0001\u00A2\u0006\u0004\b\u001F\u0010\u0019J \u0010$\u001A\u00020#2\u0006\u0010!\u001A\u00020 2\u0006\u0010\"\u001A\u00020\u0017H\u00D6\u0001\u00A2\u0006\u0004\b$\u0010%R\u0017\u0010\u0004\u001A\u00020\u00038\u0006\u00A2\u0006\f\n\u0004\b\u0004\u0010&\u001A\u0004\b\'\u0010\u000ER\u0017\u0010\u0006\u001A\u00020\u00058\u0006\u00A2\u0006\f\n\u0004\b\u0006\u0010(\u001A\u0004\b)\u0010\u0010R\u001F\u0010\t\u001A\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00078\u0006\u00A2\u0006\f\n\u0004\b\t\u0010*\u001A\u0004\b+\u0010\u0012R\u0019\u0010\n\u001A\u0004\u0018\u00010\u00038\u0006\u00A2\u0006\f\n\u0004\b\n\u0010&\u001A\u0004\b,\u0010\u000ER \u0010-\u001A\u00020\u00038\u0006X\u0086D\u00A2\u0006\u0012\n\u0004\b-\u0010&\u0012\u0004\b/\u00100\u001A\u0004\b.\u0010\u000E\u00A8\u00061"}, d2 = {"Lcom/kakao/sdk/template/model/TextTemplate;", "Lcom/kakao/sdk/template/model/DefaultTemplate;", "Landroid/os/Parcelable;", "", "text", "Lcom/kakao/sdk/template/model/Link;", "link", "", "Lcom/kakao/sdk/template/model/Button;", "buttons", "buttonTitle", "<init>", "(Ljava/lang/String;Lcom/kakao/sdk/template/model/Link;Ljava/util/List;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "()Lcom/kakao/sdk/template/model/Link;", "component3", "()Ljava/util/List;", "component4", "copy", "(Ljava/lang/String;Lcom/kakao/sdk/template/model/Link;Ljava/util/List;Ljava/lang/String;)Lcom/kakao/sdk/template/model/TextTemplate;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "Lkotlin/L;", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getText", "Lcom/kakao/sdk/template/model/Link;", "getLink", "Ljava/util/List;", "getButtons", "getButtonTitle", "objectType", "getObjectType", "getObjectType$annotations", "()V", "template_release"}, k = 1, mv = {1, 6, 0}, xi = 0x30)
public final class TextTemplate implements Parcelable, DefaultTemplate {
    @Metadata(k = 3, mv = {1, 6, 0}, xi = 0x30)
    public static final class Creator implements Parcelable.Creator {
        public Creator() {
            super();
        }

        public final TextTemplate createFromParcel(Parcel parcel0) {
            A.checkNotNullParameter(parcel0, "parcel");
            String s = parcel0.readString();
            Link link0 = (Link)Link.CREATOR.createFromParcel(parcel0);
            if(parcel0.readInt() == 0) {
                return new TextTemplate(s, link0, null, parcel0.readString());
            }
            int v = parcel0.readInt();
            ArrayList arrayList0 = new ArrayList(v);
            for(int v1 = 0; v1 != v; ++v1) {
                arrayList0.add(Button.CREATOR.createFromParcel(parcel0));
            }
            return new TextTemplate(s, link0, arrayList0, parcel0.readString());
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
            return this.createFromParcel(parcel0);
        }

        public final TextTemplate[] newArray(int v) {
            return new TextTemplate[v];
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
            return this.newArray(v);
        }
    }

    public static final Parcelable.Creator CREATOR;
    private final String buttonTitle;
    private final List buttons;
    private final Link link;
    private final String objectType;
    private final String text;

    static {
        TextTemplate.CREATOR = new Creator();
    }

    public TextTemplate(String s, Link link0) {
        A.checkNotNullParameter(s, "text");
        A.checkNotNullParameter(link0, "link");
        this(s, link0, null, null, 12, null);
    }

    public TextTemplate(String s, Link link0, List list0) {
        A.checkNotNullParameter(s, "text");
        A.checkNotNullParameter(link0, "link");
        this(s, link0, list0, null, 8, null);
    }

    public TextTemplate(String s, Link link0, List list0, String s1) {
        A.checkNotNullParameter(s, "text");
        A.checkNotNullParameter(link0, "link");
        super();
        this.text = s;
        this.link = link0;
        this.buttons = list0;
        this.buttonTitle = s1;
        this.objectType = "text";
    }

    public TextTemplate(String s, Link link0, List list0, String s1, int v, s s2) {
        if((v & 4) != 0) {
            list0 = null;
        }
        if((v & 8) != 0) {
            s1 = null;
        }
        this(s, link0, list0, s1);
    }

    public final String component1() {
        return this.text;
    }

    public final Link component2() {
        return this.link;
    }

    public final List component3() {
        return this.buttons;
    }

    public final String component4() {
        return this.buttonTitle;
    }

    public final TextTemplate copy(String s, Link link0, List list0, String s1) {
        A.checkNotNullParameter(s, "text");
        A.checkNotNullParameter(link0, "link");
        return new TextTemplate(s, link0, list0, s1);
    }

    public static TextTemplate copy$default(TextTemplate textTemplate0, String s, Link link0, List list0, String s1, int v, Object object0) {
        if((v & 1) != 0) {
            s = textTemplate0.text;
        }
        if((v & 2) != 0) {
            link0 = textTemplate0.link;
        }
        if((v & 4) != 0) {
            list0 = textTemplate0.buttons;
        }
        if((v & 8) != 0) {
            s1 = textTemplate0.buttonTitle;
        }
        return textTemplate0.copy(s, link0, list0, s1);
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
        if(!(object0 instanceof TextTemplate)) {
            return false;
        }
        if(!A.areEqual(this.text, ((TextTemplate)object0).text)) {
            return false;
        }
        if(!A.areEqual(this.link, ((TextTemplate)object0).link)) {
            return false;
        }
        return A.areEqual(this.buttons, ((TextTemplate)object0).buttons) ? A.areEqual(this.buttonTitle, ((TextTemplate)object0).buttonTitle) : false;
    }

    public final String getButtonTitle() {
        return this.buttonTitle;
    }

    public final List getButtons() {
        return this.buttons;
    }

    public final Link getLink() {
        return this.link;
    }

    public final String getObjectType() {
        return this.objectType;
    }

    public static void getObjectType$annotations() {
    }

    public final String getText() {
        return this.text;
    }

    @Override
    public int hashCode() {
        int v = this.text.hashCode();
        int v1 = this.link.hashCode();
        int v2 = 0;
        int v3 = this.buttons == null ? 0 : this.buttons.hashCode();
        String s = this.buttonTitle;
        if(s != null) {
            v2 = s.hashCode();
        }
        return ((v1 + v * 0x1F) * 0x1F + v3) * 0x1F + v2;
    }

    @Override
    public String toString() {
        return "TextTemplate(text=" + this.text + ", link=" + this.link + ", buttons=" + this.buttons + ", buttonTitle=" + this.buttonTitle + ')';
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        A.checkNotNullParameter(parcel0, "out");
        parcel0.writeString(this.text);
        this.link.writeToParcel(parcel0, v);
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

