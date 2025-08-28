package com.kakao.sdk.template.model;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002BG\b\u0007\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001A\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001A\u0004\u0018\u00010\u0007\u0012\u0010\b\u0002\u0010\u000B\u001A\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\n\b\u0002\u0010\r\u001A\u0004\u0018\u00010\f\u00A2\u0006\u0004\b\u000E\u0010\u000FJ\u0010\u0010\u0010\u001A\u00020\u0003H\u00C6\u0003\u00A2\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0012\u001A\u0004\u0018\u00010\u0005H\u00C6\u0003\u00A2\u0006\u0004\b\u0012\u0010\u0013J\u0012\u0010\u0014\u001A\u0004\u0018\u00010\u0007H\u00C6\u0003\u00A2\u0006\u0004\b\u0014\u0010\u0015J\u0018\u0010\u0016\u001A\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tH\u00C6\u0003\u00A2\u0006\u0004\b\u0016\u0010\u0017J\u0012\u0010\u0018\u001A\u0004\u0018\u00010\fH\u00C6\u0003\u00A2\u0006\u0004\b\u0018\u0010\u0019JP\u0010\u001A\u001A\u00020\u00002\b\b\u0002\u0010\u0004\u001A\u00020\u00032\n\b\u0002\u0010\u0006\u001A\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001A\u0004\u0018\u00010\u00072\u0010\b\u0002\u0010\u000B\u001A\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\n\b\u0002\u0010\r\u001A\u0004\u0018\u00010\fH\u00C6\u0001\u00A2\u0006\u0004\b\u001A\u0010\u001BJ\u0010\u0010\u001C\u001A\u00020\fH\u00D6\u0001\u00A2\u0006\u0004\b\u001C\u0010\u0019J\u0010\u0010\u001E\u001A\u00020\u001DH\u00D6\u0001\u00A2\u0006\u0004\b\u001E\u0010\u001FJ\u001A\u0010#\u001A\u00020\"2\b\u0010!\u001A\u0004\u0018\u00010 H\u00D6\u0003\u00A2\u0006\u0004\b#\u0010$J\u0010\u0010%\u001A\u00020\u001DH\u00D6\u0001\u00A2\u0006\u0004\b%\u0010\u001FJ \u0010*\u001A\u00020)2\u0006\u0010\'\u001A\u00020&2\u0006\u0010(\u001A\u00020\u001DH\u00D6\u0001\u00A2\u0006\u0004\b*\u0010+R\u0017\u0010\u0004\u001A\u00020\u00038\u0006\u00A2\u0006\f\n\u0004\b\u0004\u0010,\u001A\u0004\b-\u0010\u0011R\u0019\u0010\u0006\u001A\u0004\u0018\u00010\u00058\u0006\u00A2\u0006\f\n\u0004\b\u0006\u0010.\u001A\u0004\b/\u0010\u0013R\u0019\u0010\b\u001A\u0004\u0018\u00010\u00078\u0006\u00A2\u0006\f\n\u0004\b\b\u00100\u001A\u0004\b1\u0010\u0015R\u001F\u0010\u000B\u001A\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t8\u0006\u00A2\u0006\f\n\u0004\b\u000B\u00102\u001A\u0004\b3\u0010\u0017R\u0019\u0010\r\u001A\u0004\u0018\u00010\f8\u0006\u00A2\u0006\f\n\u0004\b\r\u00104\u001A\u0004\b5\u0010\u0019R \u00106\u001A\u00020\f8\u0006X\u0086D\u00A2\u0006\u0012\n\u0004\b6\u00104\u0012\u0004\b8\u00109\u001A\u0004\b7\u0010\u0019\u00A8\u0006:"}, d2 = {"Lcom/kakao/sdk/template/model/FeedTemplate;", "Lcom/kakao/sdk/template/model/DefaultTemplate;", "Landroid/os/Parcelable;", "Lcom/kakao/sdk/template/model/Content;", "content", "Lcom/kakao/sdk/template/model/ItemContent;", "itemContent", "Lcom/kakao/sdk/template/model/Social;", "social", "", "Lcom/kakao/sdk/template/model/Button;", "buttons", "", "buttonTitle", "<init>", "(Lcom/kakao/sdk/template/model/Content;Lcom/kakao/sdk/template/model/ItemContent;Lcom/kakao/sdk/template/model/Social;Ljava/util/List;Ljava/lang/String;)V", "component1", "()Lcom/kakao/sdk/template/model/Content;", "component2", "()Lcom/kakao/sdk/template/model/ItemContent;", "component3", "()Lcom/kakao/sdk/template/model/Social;", "component4", "()Ljava/util/List;", "component5", "()Ljava/lang/String;", "copy", "(Lcom/kakao/sdk/template/model/Content;Lcom/kakao/sdk/template/model/ItemContent;Lcom/kakao/sdk/template/model/Social;Ljava/util/List;Ljava/lang/String;)Lcom/kakao/sdk/template/model/FeedTemplate;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "Lkotlin/L;", "writeToParcel", "(Landroid/os/Parcel;I)V", "Lcom/kakao/sdk/template/model/Content;", "getContent", "Lcom/kakao/sdk/template/model/ItemContent;", "getItemContent", "Lcom/kakao/sdk/template/model/Social;", "getSocial", "Ljava/util/List;", "getButtons", "Ljava/lang/String;", "getButtonTitle", "objectType", "getObjectType", "getObjectType$annotations", "()V", "template_release"}, k = 1, mv = {1, 6, 0}, xi = 0x30)
public final class FeedTemplate implements Parcelable, DefaultTemplate {
    @Metadata(k = 3, mv = {1, 6, 0}, xi = 0x30)
    public static final class Creator implements Parcelable.Creator {
        public Creator() {
            super();
        }

        public final FeedTemplate createFromParcel(Parcel parcel0) {
            A.checkNotNullParameter(parcel0, "parcel");
            Object object0 = Content.CREATOR.createFromParcel(parcel0);
            ArrayList arrayList0 = null;
            Object object1 = parcel0.readInt() == 0 ? null : ItemContent.CREATOR.createFromParcel(parcel0);
            Object object2 = parcel0.readInt() == 0 ? null : Social.CREATOR.createFromParcel(parcel0);
            if(parcel0.readInt() != 0) {
                int v = parcel0.readInt();
                arrayList0 = new ArrayList(v);
                for(int v1 = 0; v1 != v; ++v1) {
                    arrayList0.add(Button.CREATOR.createFromParcel(parcel0));
                }
            }
            return new FeedTemplate(((Content)object0), ((ItemContent)object1), ((Social)object2), arrayList0, parcel0.readString());
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
            return this.createFromParcel(parcel0);
        }

        public final FeedTemplate[] newArray(int v) {
            return new FeedTemplate[v];
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
            return this.newArray(v);
        }
    }

    public static final Parcelable.Creator CREATOR;
    private final String buttonTitle;
    private final List buttons;
    private final Content content;
    private final ItemContent itemContent;
    private final String objectType;
    private final Social social;

    static {
        FeedTemplate.CREATOR = new Creator();
    }

    public FeedTemplate(Content content0) {
        A.checkNotNullParameter(content0, "content");
        this(content0, null, null, null, null, 30, null);
    }

    public FeedTemplate(Content content0, ItemContent itemContent0) {
        A.checkNotNullParameter(content0, "content");
        this(content0, itemContent0, null, null, null, 28, null);
    }

    public FeedTemplate(Content content0, ItemContent itemContent0, Social social0) {
        A.checkNotNullParameter(content0, "content");
        this(content0, itemContent0, social0, null, null, 24, null);
    }

    public FeedTemplate(Content content0, ItemContent itemContent0, Social social0, List list0) {
        A.checkNotNullParameter(content0, "content");
        this(content0, itemContent0, social0, list0, null, 16, null);
    }

    public FeedTemplate(Content content0, ItemContent itemContent0, Social social0, List list0, String s) {
        A.checkNotNullParameter(content0, "content");
        super();
        this.content = content0;
        this.itemContent = itemContent0;
        this.social = social0;
        this.buttons = list0;
        this.buttonTitle = s;
        this.objectType = "feed";
    }

    public FeedTemplate(Content content0, ItemContent itemContent0, Social social0, List list0, String s, int v, s s1) {
        this(content0, ((v & 2) == 0 ? itemContent0 : null), ((v & 4) == 0 ? social0 : null), ((v & 8) == 0 ? list0 : null), ((v & 16) == 0 ? s : null));
    }

    public final Content component1() {
        return this.content;
    }

    public final ItemContent component2() {
        return this.itemContent;
    }

    public final Social component3() {
        return this.social;
    }

    public final List component4() {
        return this.buttons;
    }

    public final String component5() {
        return this.buttonTitle;
    }

    public final FeedTemplate copy(Content content0, ItemContent itemContent0, Social social0, List list0, String s) {
        A.checkNotNullParameter(content0, "content");
        return new FeedTemplate(content0, itemContent0, social0, list0, s);
    }

    public static FeedTemplate copy$default(FeedTemplate feedTemplate0, Content content0, ItemContent itemContent0, Social social0, List list0, String s, int v, Object object0) {
        if((v & 1) != 0) {
            content0 = feedTemplate0.content;
        }
        if((v & 2) != 0) {
            itemContent0 = feedTemplate0.itemContent;
        }
        if((v & 4) != 0) {
            social0 = feedTemplate0.social;
        }
        if((v & 8) != 0) {
            list0 = feedTemplate0.buttons;
        }
        if((v & 16) != 0) {
            s = feedTemplate0.buttonTitle;
        }
        return feedTemplate0.copy(content0, itemContent0, social0, list0, s);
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
        if(!(object0 instanceof FeedTemplate)) {
            return false;
        }
        if(!A.areEqual(this.content, ((FeedTemplate)object0).content)) {
            return false;
        }
        if(!A.areEqual(this.itemContent, ((FeedTemplate)object0).itemContent)) {
            return false;
        }
        if(!A.areEqual(this.social, ((FeedTemplate)object0).social)) {
            return false;
        }
        return A.areEqual(this.buttons, ((FeedTemplate)object0).buttons) ? A.areEqual(this.buttonTitle, ((FeedTemplate)object0).buttonTitle) : false;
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

    public final ItemContent getItemContent() {
        return this.itemContent;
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
        int v = this.content.hashCode();
        int v1 = 0;
        int v2 = this.itemContent == null ? 0 : this.itemContent.hashCode();
        int v3 = this.social == null ? 0 : this.social.hashCode();
        int v4 = this.buttons == null ? 0 : this.buttons.hashCode();
        String s = this.buttonTitle;
        if(s != null) {
            v1 = s.hashCode();
        }
        return (((v * 0x1F + v2) * 0x1F + v3) * 0x1F + v4) * 0x1F + v1;
    }

    @Override
    public String toString() {
        return "FeedTemplate(content=" + this.content + ", itemContent=" + this.itemContent + ", social=" + this.social + ", buttons=" + this.buttons + ", buttonTitle=" + this.buttonTitle + ')';
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        A.checkNotNullParameter(parcel0, "out");
        this.content.writeToParcel(parcel0, v);
        ItemContent itemContent0 = this.itemContent;
        if(itemContent0 == null) {
            parcel0.writeInt(0);
        }
        else {
            parcel0.writeInt(1);
            itemContent0.writeToParcel(parcel0, v);
        }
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

