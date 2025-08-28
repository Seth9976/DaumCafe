package com.kakao.sdk.template.model;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u000E\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000F\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B7\b\u0007\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\u0006\u0010\u0006\u001A\u00020\u0005\u0012\u0010\b\u0002\u0010\t\u001A\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u000B\u001A\u0004\u0018\u00010\n\u00A2\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000E\u001A\u00020\u0003H\u00C6\u0003\u00A2\u0006\u0004\b\u000E\u0010\u000FJ\u0010\u0010\u0010\u001A\u00020\u0005H\u00C6\u0003\u00A2\u0006\u0004\b\u0010\u0010\u0011J\u0018\u0010\u0012\u001A\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007H\u00C6\u0003\u00A2\u0006\u0004\b\u0012\u0010\u0013J\u0012\u0010\u0014\u001A\u0004\u0018\u00010\nH\u00C6\u0003\u00A2\u0006\u0004\b\u0014\u0010\u0015JB\u0010\u0016\u001A\u00020\u00002\b\b\u0002\u0010\u0004\u001A\u00020\u00032\b\b\u0002\u0010\u0006\u001A\u00020\u00052\u0010\b\u0002\u0010\t\u001A\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\n\b\u0002\u0010\u000B\u001A\u0004\u0018\u00010\nH\u00C6\u0001\u00A2\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001A\u00020\nH\u00D6\u0001\u00A2\u0006\u0004\b\u0018\u0010\u0015J\u0010\u0010\u001A\u001A\u00020\u0019H\u00D6\u0001\u00A2\u0006\u0004\b\u001A\u0010\u001BJ\u001A\u0010\u001F\u001A\u00020\u001E2\b\u0010\u001D\u001A\u0004\u0018\u00010\u001CH\u00D6\u0003\u00A2\u0006\u0004\b\u001F\u0010 J\u0010\u0010!\u001A\u00020\u0019H\u00D6\u0001\u00A2\u0006\u0004\b!\u0010\u001BJ \u0010&\u001A\u00020%2\u0006\u0010#\u001A\u00020\"2\u0006\u0010$\u001A\u00020\u0019H\u00D6\u0001\u00A2\u0006\u0004\b&\u0010\'R\u0017\u0010\u0004\u001A\u00020\u00038\u0006\u00A2\u0006\f\n\u0004\b\u0004\u0010(\u001A\u0004\b)\u0010\u000FR\u0017\u0010\u0006\u001A\u00020\u00058\u0006\u00A2\u0006\f\n\u0004\b\u0006\u0010*\u001A\u0004\b+\u0010\u0011R\u001F\u0010\t\u001A\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00078\u0006\u00A2\u0006\f\n\u0004\b\t\u0010,\u001A\u0004\b-\u0010\u0013R\u0019\u0010\u000B\u001A\u0004\u0018\u00010\n8\u0006\u00A2\u0006\f\n\u0004\b\u000B\u0010.\u001A\u0004\b/\u0010\u0015R \u00100\u001A\u00020\n8\u0006X\u0086D\u00A2\u0006\u0012\n\u0004\b0\u0010.\u0012\u0004\b2\u00103\u001A\u0004\b1\u0010\u0015\u00A8\u00064"}, d2 = {"Lcom/kakao/sdk/template/model/CommerceTemplate;", "Lcom/kakao/sdk/template/model/DefaultTemplate;", "Landroid/os/Parcelable;", "Lcom/kakao/sdk/template/model/Content;", "content", "Lcom/kakao/sdk/template/model/Commerce;", "commerce", "", "Lcom/kakao/sdk/template/model/Button;", "buttons", "", "buttonTitle", "<init>", "(Lcom/kakao/sdk/template/model/Content;Lcom/kakao/sdk/template/model/Commerce;Ljava/util/List;Ljava/lang/String;)V", "component1", "()Lcom/kakao/sdk/template/model/Content;", "component2", "()Lcom/kakao/sdk/template/model/Commerce;", "component3", "()Ljava/util/List;", "component4", "()Ljava/lang/String;", "copy", "(Lcom/kakao/sdk/template/model/Content;Lcom/kakao/sdk/template/model/Commerce;Ljava/util/List;Ljava/lang/String;)Lcom/kakao/sdk/template/model/CommerceTemplate;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "Lkotlin/L;", "writeToParcel", "(Landroid/os/Parcel;I)V", "Lcom/kakao/sdk/template/model/Content;", "getContent", "Lcom/kakao/sdk/template/model/Commerce;", "getCommerce", "Ljava/util/List;", "getButtons", "Ljava/lang/String;", "getButtonTitle", "objectType", "getObjectType", "getObjectType$annotations", "()V", "template_release"}, k = 1, mv = {1, 6, 0}, xi = 0x30)
public final class CommerceTemplate implements Parcelable, DefaultTemplate {
    @Metadata(k = 3, mv = {1, 6, 0}, xi = 0x30)
    public static final class Creator implements Parcelable.Creator {
        public Creator() {
            super();
        }

        public final CommerceTemplate createFromParcel(Parcel parcel0) {
            A.checkNotNullParameter(parcel0, "parcel");
            Content content0 = (Content)Content.CREATOR.createFromParcel(parcel0);
            Commerce commerce0 = (Commerce)Commerce.CREATOR.createFromParcel(parcel0);
            if(parcel0.readInt() == 0) {
                return new CommerceTemplate(content0, commerce0, null, parcel0.readString());
            }
            int v = parcel0.readInt();
            ArrayList arrayList0 = new ArrayList(v);
            for(int v1 = 0; v1 != v; ++v1) {
                arrayList0.add(Button.CREATOR.createFromParcel(parcel0));
            }
            return new CommerceTemplate(content0, commerce0, arrayList0, parcel0.readString());
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
            return this.createFromParcel(parcel0);
        }

        public final CommerceTemplate[] newArray(int v) {
            return new CommerceTemplate[v];
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
            return this.newArray(v);
        }
    }

    public static final Parcelable.Creator CREATOR;
    private final String buttonTitle;
    private final List buttons;
    private final Commerce commerce;
    private final Content content;
    private final String objectType;

    static {
        CommerceTemplate.CREATOR = new Creator();
    }

    public CommerceTemplate(Content content0, Commerce commerce0) {
        A.checkNotNullParameter(content0, "content");
        A.checkNotNullParameter(commerce0, "commerce");
        this(content0, commerce0, null, null, 12, null);
    }

    public CommerceTemplate(Content content0, Commerce commerce0, List list0) {
        A.checkNotNullParameter(content0, "content");
        A.checkNotNullParameter(commerce0, "commerce");
        this(content0, commerce0, list0, null, 8, null);
    }

    public CommerceTemplate(Content content0, Commerce commerce0, List list0, String s) {
        A.checkNotNullParameter(content0, "content");
        A.checkNotNullParameter(commerce0, "commerce");
        super();
        this.content = content0;
        this.commerce = commerce0;
        this.buttons = list0;
        this.buttonTitle = s;
        this.objectType = "commerce";
    }

    public CommerceTemplate(Content content0, Commerce commerce0, List list0, String s, int v, s s1) {
        if((v & 4) != 0) {
            list0 = null;
        }
        if((v & 8) != 0) {
            s = null;
        }
        this(content0, commerce0, list0, s);
    }

    public final Content component1() {
        return this.content;
    }

    public final Commerce component2() {
        return this.commerce;
    }

    public final List component3() {
        return this.buttons;
    }

    public final String component4() {
        return this.buttonTitle;
    }

    public final CommerceTemplate copy(Content content0, Commerce commerce0, List list0, String s) {
        A.checkNotNullParameter(content0, "content");
        A.checkNotNullParameter(commerce0, "commerce");
        return new CommerceTemplate(content0, commerce0, list0, s);
    }

    public static CommerceTemplate copy$default(CommerceTemplate commerceTemplate0, Content content0, Commerce commerce0, List list0, String s, int v, Object object0) {
        if((v & 1) != 0) {
            content0 = commerceTemplate0.content;
        }
        if((v & 2) != 0) {
            commerce0 = commerceTemplate0.commerce;
        }
        if((v & 4) != 0) {
            list0 = commerceTemplate0.buttons;
        }
        if((v & 8) != 0) {
            s = commerceTemplate0.buttonTitle;
        }
        return commerceTemplate0.copy(content0, commerce0, list0, s);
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
        if(!(object0 instanceof CommerceTemplate)) {
            return false;
        }
        if(!A.areEqual(this.content, ((CommerceTemplate)object0).content)) {
            return false;
        }
        if(!A.areEqual(this.commerce, ((CommerceTemplate)object0).commerce)) {
            return false;
        }
        return A.areEqual(this.buttons, ((CommerceTemplate)object0).buttons) ? A.areEqual(this.buttonTitle, ((CommerceTemplate)object0).buttonTitle) : false;
    }

    public final String getButtonTitle() {
        return this.buttonTitle;
    }

    public final List getButtons() {
        return this.buttons;
    }

    public final Commerce getCommerce() {
        return this.commerce;
    }

    public final Content getContent() {
        return this.content;
    }

    public final String getObjectType() {
        return this.objectType;
    }

    public static void getObjectType$annotations() {
    }

    @Override
    public int hashCode() {
        int v = this.content.hashCode();
        int v1 = this.commerce.hashCode();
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
        return "CommerceTemplate(content=" + this.content + ", commerce=" + this.commerce + ", buttons=" + this.buttons + ", buttonTitle=" + this.buttonTitle + ')';
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        A.checkNotNullParameter(parcel0, "out");
        this.content.writeToParcel(parcel0, v);
        this.commerce.writeToParcel(parcel0, v);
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

