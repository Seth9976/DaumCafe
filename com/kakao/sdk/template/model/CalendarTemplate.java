package com.kakao.sdk.template.model;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import androidx.compose.ui.contentcapture.a;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000E\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000F\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B3\b\u0007\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\u0006\u0010\u0006\u001A\u00020\u0005\u0012\u0006\u0010\b\u001A\u00020\u0007\u0012\u0010\b\u0002\u0010\u000B\u001A\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u00A2\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000E\u001A\u00020\u0003H\u00C6\u0003\u00A2\u0006\u0004\b\u000E\u0010\u000FJ\u0010\u0010\u0010\u001A\u00020\u0005H\u00C6\u0003\u00A2\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001A\u00020\u0007H\u00C6\u0003\u00A2\u0006\u0004\b\u0012\u0010\u0013J\u0018\u0010\u0014\u001A\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tH\u00C6\u0003\u00A2\u0006\u0004\b\u0014\u0010\u0015J@\u0010\u0016\u001A\u00020\u00002\b\b\u0002\u0010\u0004\u001A\u00020\u00032\b\b\u0002\u0010\u0006\u001A\u00020\u00052\b\b\u0002\u0010\b\u001A\u00020\u00072\u0010\b\u0002\u0010\u000B\u001A\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tH\u00C6\u0001\u00A2\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001A\u00020\u0003H\u00D6\u0001\u00A2\u0006\u0004\b\u0018\u0010\u000FJ\u0010\u0010\u001A\u001A\u00020\u0019H\u00D6\u0001\u00A2\u0006\u0004\b\u001A\u0010\u001BJ\u001A\u0010\u001F\u001A\u00020\u001E2\b\u0010\u001D\u001A\u0004\u0018\u00010\u001CH\u00D6\u0003\u00A2\u0006\u0004\b\u001F\u0010 J\u0010\u0010!\u001A\u00020\u0019H\u00D6\u0001\u00A2\u0006\u0004\b!\u0010\u001BJ \u0010&\u001A\u00020%2\u0006\u0010#\u001A\u00020\"2\u0006\u0010$\u001A\u00020\u0019H\u00D6\u0001\u00A2\u0006\u0004\b&\u0010\'R\u0017\u0010\u0004\u001A\u00020\u00038\u0006\u00A2\u0006\f\n\u0004\b\u0004\u0010(\u001A\u0004\b)\u0010\u000FR\u0017\u0010\u0006\u001A\u00020\u00058\u0006\u00A2\u0006\f\n\u0004\b\u0006\u0010*\u001A\u0004\b+\u0010\u0011R\u0017\u0010\b\u001A\u00020\u00078\u0006\u00A2\u0006\f\n\u0004\b\b\u0010,\u001A\u0004\b-\u0010\u0013R\u001F\u0010\u000B\u001A\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t8\u0006\u00A2\u0006\f\n\u0004\b\u000B\u0010.\u001A\u0004\b/\u0010\u0015R \u00100\u001A\u00020\u00038\u0006X\u0086D\u00A2\u0006\u0012\n\u0004\b0\u0010(\u0012\u0004\b2\u00103\u001A\u0004\b1\u0010\u000F\u00A8\u00064"}, d2 = {"Lcom/kakao/sdk/template/model/CalendarTemplate;", "Lcom/kakao/sdk/template/model/DefaultTemplate;", "Landroid/os/Parcelable;", "", "id", "Lcom/kakao/sdk/template/model/IdType;", "idType", "Lcom/kakao/sdk/template/model/Content;", "content", "", "Lcom/kakao/sdk/template/model/Button;", "buttons", "<init>", "(Ljava/lang/String;Lcom/kakao/sdk/template/model/IdType;Lcom/kakao/sdk/template/model/Content;Ljava/util/List;)V", "component1", "()Ljava/lang/String;", "component2", "()Lcom/kakao/sdk/template/model/IdType;", "component3", "()Lcom/kakao/sdk/template/model/Content;", "component4", "()Ljava/util/List;", "copy", "(Ljava/lang/String;Lcom/kakao/sdk/template/model/IdType;Lcom/kakao/sdk/template/model/Content;Ljava/util/List;)Lcom/kakao/sdk/template/model/CalendarTemplate;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "Lkotlin/L;", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getId", "Lcom/kakao/sdk/template/model/IdType;", "getIdType", "Lcom/kakao/sdk/template/model/Content;", "getContent", "Ljava/util/List;", "getButtons", "objectType", "getObjectType", "getObjectType$annotations", "()V", "template_release"}, k = 1, mv = {1, 6, 0}, xi = 0x30)
public final class CalendarTemplate implements Parcelable, DefaultTemplate {
    @Metadata(k = 3, mv = {1, 6, 0}, xi = 0x30)
    public static final class Creator implements Parcelable.Creator {
        public Creator() {
            super();
        }

        public final CalendarTemplate createFromParcel(Parcel parcel0) {
            A.checkNotNullParameter(parcel0, "parcel");
            String s = parcel0.readString();
            IdType idType0 = IdType.valueOf(parcel0.readString());
            Content content0 = (Content)Content.CREATOR.createFromParcel(parcel0);
            if(parcel0.readInt() == 0) {
                return new CalendarTemplate(s, idType0, content0, null);
            }
            int v = parcel0.readInt();
            ArrayList arrayList0 = new ArrayList(v);
            for(int v1 = 0; v1 != v; ++v1) {
                arrayList0.add(Button.CREATOR.createFromParcel(parcel0));
            }
            return new CalendarTemplate(s, idType0, content0, arrayList0);
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
            return this.createFromParcel(parcel0);
        }

        public final CalendarTemplate[] newArray(int v) {
            return new CalendarTemplate[v];
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
            return this.newArray(v);
        }
    }

    public static final Parcelable.Creator CREATOR;
    private final List buttons;
    private final Content content;
    private final String id;
    private final IdType idType;
    private final String objectType;

    static {
        CalendarTemplate.CREATOR = new Creator();
    }

    public CalendarTemplate(String s, IdType idType0, Content content0) {
        A.checkNotNullParameter(s, "id");
        A.checkNotNullParameter(idType0, "idType");
        A.checkNotNullParameter(content0, "content");
        this(s, idType0, content0, null, 8, null);
    }

    public CalendarTemplate(String s, IdType idType0, Content content0, List list0) {
        A.checkNotNullParameter(s, "id");
        A.checkNotNullParameter(idType0, "idType");
        A.checkNotNullParameter(content0, "content");
        super();
        this.id = s;
        this.idType = idType0;
        this.content = content0;
        this.buttons = list0;
        this.objectType = "calendar";
    }

    public CalendarTemplate(String s, IdType idType0, Content content0, List list0, int v, s s1) {
        if((v & 8) != 0) {
            list0 = null;
        }
        this(s, idType0, content0, list0);
    }

    public final String component1() {
        return this.id;
    }

    public final IdType component2() {
        return this.idType;
    }

    public final Content component3() {
        return this.content;
    }

    public final List component4() {
        return this.buttons;
    }

    public final CalendarTemplate copy(String s, IdType idType0, Content content0, List list0) {
        A.checkNotNullParameter(s, "id");
        A.checkNotNullParameter(idType0, "idType");
        A.checkNotNullParameter(content0, "content");
        return new CalendarTemplate(s, idType0, content0, list0);
    }

    public static CalendarTemplate copy$default(CalendarTemplate calendarTemplate0, String s, IdType idType0, Content content0, List list0, int v, Object object0) {
        if((v & 1) != 0) {
            s = calendarTemplate0.id;
        }
        if((v & 2) != 0) {
            idType0 = calendarTemplate0.idType;
        }
        if((v & 4) != 0) {
            content0 = calendarTemplate0.content;
        }
        if((v & 8) != 0) {
            list0 = calendarTemplate0.buttons;
        }
        return calendarTemplate0.copy(s, idType0, content0, list0);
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
        if(!(object0 instanceof CalendarTemplate)) {
            return false;
        }
        if(!A.areEqual(this.id, ((CalendarTemplate)object0).id)) {
            return false;
        }
        if(this.idType != ((CalendarTemplate)object0).idType) {
            return false;
        }
        return A.areEqual(this.content, ((CalendarTemplate)object0).content) ? A.areEqual(this.buttons, ((CalendarTemplate)object0).buttons) : false;
    }

    public final List getButtons() {
        return this.buttons;
    }

    public final Content getContent() {
        return this.content;
    }

    public final String getId() {
        return this.id;
    }

    public final IdType getIdType() {
        return this.idType;
    }

    public final String getObjectType() {
        return this.objectType;
    }

    public static void getObjectType$annotations() {
    }

    @Override
    public int hashCode() {
        int v = this.id.hashCode();
        int v1 = this.idType.hashCode();
        int v2 = this.content.hashCode();
        return this.buttons == null ? (v2 + (v1 + v * 0x1F) * 0x1F) * 0x1F : (v2 + (v1 + v * 0x1F) * 0x1F) * 0x1F + this.buttons.hashCode();
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("CalendarTemplate(id=");
        stringBuilder0.append(this.id);
        stringBuilder0.append(", idType=");
        stringBuilder0.append(this.idType);
        stringBuilder0.append(", content=");
        stringBuilder0.append(this.content);
        stringBuilder0.append(", buttons=");
        return a.u(stringBuilder0, this.buttons, ')');
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        A.checkNotNullParameter(parcel0, "out");
        parcel0.writeString(this.id);
        parcel0.writeString(this.idType.name());
        this.content.writeToParcel(parcel0, v);
        List list0 = this.buttons;
        if(list0 == null) {
            parcel0.writeInt(0);
            return;
        }
        parcel0.writeInt(1);
        parcel0.writeInt(list0.size());
        for(Object object0: list0) {
            ((Button)object0).writeToParcel(parcel0, v);
        }
    }
}

