package Q6;

import P6.f;
import com.kakao.emoticon.model.EmoticonViewParam;
import com.kakao.emoticon.net.response.ItemSubType;
import org.json.JSONException;
import org.json.JSONObject;

public final class d {
    public final String a;
    public final int b;
    public final int c;
    public final ItemSubType d;
    public final f e;

    public d(String s, int v) {
        super();
        this.e = new f("v");
        this.a = s;
        this.b = v;
    }

    public d(String s, int v, int v1, ItemSubType itemSubType0) {
        super();
        this.e = new f("v");
        this.a = s;
        this.b = v;
        this.c = v1;
        this.d = itemSubType0;
    }

    public static EmoticonViewParam convertToEmoticonParam(d d0, int v, ItemSubType itemSubType0) {
        try {
            JSONObject jSONObject0 = new JSONObject();
            jSONObject0.put("item_id", d0.a);
            jSONObject0.put("item_sub_type", itemSubType0.getType());
            jSONObject0.put("item_ver", v);
            jSONObject0.put("resource_id", d0.b);
            return EmoticonViewParam.get(jSONObject0.toString());
        }
        catch(JSONException unused_ex) {
            return null;
        }
    }

    public ItemSubType getEmoticonType() {
        return this.d;
    }

    public String getItemId() {
        return this.a;
    }

    public int getResourceId() {
        return this.b;
    }

    public String getV() {
        return this.e.getV();
    }

    public int getVersion() {
        return this.c;
    }

    @Override
    public String toString() {
        new StringBuilder(", v=").append(this.e.getV());
        return super.toString();
    }
}

