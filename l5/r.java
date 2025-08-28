package L5;

import M5.v1;
import M5.w1;
import V5.a;
import X5.e;

public abstract class r {
    public static final a ROLLOUT_ASSIGNMENT_JSON_ENCODER;

    static {
        r.ROLLOUT_ASSIGNMENT_JSON_ENCODER = new e().configureWith(b.CONFIG).build();
    }

    public r() {
        super();
    }

    public static r create(String s, String s1, String s2, String s3, long v) {
        if(s2.length() > 0x100) {
            s2 = s2.substring(0, 0x100);
        }
        return new c(s, s1, s2, s3, v);
    }

    public abstract String getParameterKey();

    public abstract String getParameterValue();

    public abstract String getRolloutId();

    public abstract long getTemplateVersion();

    public abstract String getVariantId();

    public w1 toReportProto() {
        return w1.builder().setRolloutVariant(v1.builder().setVariantId(this.getVariantId()).setRolloutId(this.getRolloutId()).build()).setParameterKey(this.getParameterKey()).setParameterValue(this.getParameterValue()).setTemplateVersion(this.getTemplateVersion()).build();
    }
}

