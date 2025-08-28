package w3;

import j4.Y;
import j4.v;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public abstract class a {
    public static byte[] adjustRequestData(byte[] arr_b) {
        return Y.SDK_INT < 27 ? Y.getUtf8Bytes(Y.fromUtf8Bytes(arr_b).replace('+', '-').replace('/', '_')) : arr_b;
    }

    public static byte[] adjustResponseData(byte[] arr_b) {
        if(Y.SDK_INT >= 27) {
            return arr_b;
        }
        try {
            JSONObject jSONObject0 = new JSONObject(Y.fromUtf8Bytes(arr_b));
            StringBuilder stringBuilder0 = new StringBuilder("{\"keys\":[");
            JSONArray jSONArray0 = jSONObject0.getJSONArray("keys");
            for(int v = 0; v < jSONArray0.length(); ++v) {
                if(v != 0) {
                    stringBuilder0.append(",");
                }
                JSONObject jSONObject1 = jSONArray0.getJSONObject(v);
                stringBuilder0.append("{\"k\":\"");
                stringBuilder0.append(jSONObject1.getString("k").replace('-', '+').replace('_', '/'));
                stringBuilder0.append("\",\"kid\":\"");
                stringBuilder0.append(jSONObject1.getString("kid").replace('-', '+').replace('_', '/'));
                stringBuilder0.append("\",\"kty\":\"");
                stringBuilder0.append(jSONObject1.getString("kty"));
                stringBuilder0.append("\"}");
            }
            stringBuilder0.append("]}");
            return Y.getUtf8Bytes(stringBuilder0.toString());
        }
        catch(JSONException jSONException0) {
        }
        v.e("ClearKeyUtil", "Failed to adjust response data: " + Y.fromUtf8Bytes(arr_b), jSONException0);
        return arr_b;
    }
}

