package com.kakao.emoticon.model;

import B.e;
import T6.c;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import com.kakao.emoticon.net.response.ItemSubType;
import java.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;

public class EmoticonViewParam implements Parcelable {
    public static final Parcelable.Creator CREATOR = null;
    public static final String ITEM_ID = "item_id";
    public static final String ITEM_TYPE = "item_sub_type";
    public static final String ITEM_VERSION = "item_ver";
    public static final String RESOURCE_ID = "resource_id";
    public String b;
    public ItemSubType c;
    public int d;
    public int e;

    static {
        EmoticonViewParam.CREATOR = new c();  // 初始化器: Ljava/lang/Object;-><init>()V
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
        if(!(object0 instanceof EmoticonViewParam)) {
            return false;
        }
        if(this.d != ((EmoticonViewParam)object0).d) {
            return false;
        }
        if(this.e != ((EmoticonViewParam)object0).e) {
            return false;
        }
        return Objects.equals(this.b, ((EmoticonViewParam)object0).b) ? this.c == ((EmoticonViewParam)object0).c : false;
    }

    public static EmoticonViewParam get(String s) {
        try {
            EmoticonViewParam emoticonViewParam0 = new EmoticonViewParam();  // 初始化器: Ljava/lang/Object;-><init>()V
            JSONObject jSONObject0 = new JSONObject(s);
            emoticonViewParam0.b = jSONObject0.optString("item_id");
            int v = jSONObject0.optInt("item_sub_type");
            emoticonViewParam0.c = ItemSubType.Companion.valueOfInt(v);
            emoticonViewParam0.e = jSONObject0.optInt("item_ver");
            emoticonViewParam0.d = jSONObject0.optInt("resource_id");
            return emoticonViewParam0;
        }
        catch(Exception unused_ex) {
            return null;
        }
    }

    public String getEmoticonId() {
        return this.b;
    }

    public ItemSubType getEmoticonType() {
        return this.c;
    }

    public int getEmoticonVersion() {
        return this.e;
    }

    public int getResourceId() {
        return this.d;
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = this.b == null ? 0 : this.b.hashCode();
        ItemSubType itemSubType0 = this.c;
        if(itemSubType0 != null) {
            v = itemSubType0.hashCode();
        }
        return ((v1 * 0x1F + v) * 0x1F + this.d) * 0x1F + this.e;
    }

    public JSONObject toJsonObject() {
        try {
            JSONObject jSONObject0 = new JSONObject();
            jSONObject0.put("item_id", this.b);
            jSONObject0.put("item_sub_type", this.c.getType());
            jSONObject0.put("item_ver", this.e);
            jSONObject0.put("resource_id", this.d);
            return jSONObject0;
        }
        catch(JSONException unused_ex) {
            return null;
        }
    }

    public String toJsonString() {
        try {
            JSONObject jSONObject0 = new JSONObject();
            jSONObject0.put("item_id", this.b);
            jSONObject0.put("item_sub_type", this.c.getType());
            jSONObject0.put("item_ver", this.e);
            jSONObject0.put("resource_id", this.d);
            return jSONObject0.toString();
        }
        catch(JSONException unused_ex) {
            return "";
        }
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("EmoticonViewParam{emoticonId=\'");
        stringBuilder0.append(this.b);
        stringBuilder0.append("\', emoticonType=");
        stringBuilder0.append(this.c);
        stringBuilder0.append(", resourceId=");
        stringBuilder0.append(this.d);
        stringBuilder0.append(", emoticonVersion=");
        return e.r(stringBuilder0, this.e, '}');
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        parcel0.writeString(this.b);
        parcel0.writeInt((this.c == null ? -1 : this.c.ordinal()));
        parcel0.writeInt(this.d);
        parcel0.writeInt(this.e);
    }
}

