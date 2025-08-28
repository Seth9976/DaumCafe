package p6;

import V5.a;
import X5.e;
import org.json.JSONObject;

public abstract class g {
    public static final a ROLLOUT_ASSIGNMENT_JSON_ENCODER;

    static {
        g.ROLLOUT_ASSIGNMENT_JSON_ENCODER = new e().configureWith(b.CONFIG).build();
    }

    public g() {
        super();
    }

    public static f builder() {
        return new c();  // 初始化器: Lp6/f;-><init>()V
    }

    public static g create(String s) {
        return g.create(new JSONObject(s));
    }

    public static g create(JSONObject jSONObject0) {
        return g.builder().setRolloutId(jSONObject0.getString("rolloutId")).setVariantId(jSONObject0.getString("variantId")).setParameterKey(jSONObject0.getString("parameterKey")).setParameterValue(jSONObject0.getString("parameterValue")).setTemplateVersion(jSONObject0.getLong("templateVersion")).build();
    }

    public abstract String getParameterKey();

    public abstract String getParameterValue();

    public abstract String getRolloutId();

    public abstract long getTemplateVersion();

    public abstract String getVariantId();
}

