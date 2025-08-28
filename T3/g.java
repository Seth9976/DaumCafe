package t3;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.provider.Settings.Global;
import j4.Y;
import java.util.Arrays;

public final class g {
    public static final g DEFAULT_AUDIO_CAPABILITIES;
    public final int[] a;
    public final int b;
    public static final g c;

    static {
        g.DEFAULT_AUDIO_CAPABILITIES = new g(new int[]{2}, 8);
        g.c = new g(new int[]{2, 5, 6}, 8);
    }

    public g(int[] arr_v, int v) {
        super();
        if(arr_v == null) {
            this.a = new int[0];
        }
        else {
            int[] arr_v1 = Arrays.copyOf(arr_v, arr_v.length);
            this.a = arr_v1;
            Arrays.sort(arr_v1);
        }
        this.b = v;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof g ? Arrays.equals(this.a, ((g)object0).a) && this.b == ((g)object0).b : false;
    }

    public static g getCapabilities(Context context0) {
        Intent intent0 = context0.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG"));
        if(Y.SDK_INT >= 17 && "Amazon".equals(Y.MANUFACTURER) && Settings.Global.getInt(context0.getContentResolver(), "external_surround_sound_enabled", 0) == 1) {
            return g.c;
        }
        return intent0 == null || intent0.getIntExtra("android.media.extra.AUDIO_PLUG_STATE", 0) == 0 ? g.DEFAULT_AUDIO_CAPABILITIES : new g(intent0.getIntArrayExtra("android.media.extra.ENCODINGS"), intent0.getIntExtra("android.media.extra.MAX_CHANNEL_COUNT", 8));
    }

    public int getMaxChannelCount() {
        return this.b;
    }

    @Override
    public int hashCode() {
        return Arrays.hashCode(this.a) * 0x1F + this.b;
    }

    public boolean supportsEncoding(int v) {
        return Arrays.binarySearch(this.a, v) >= 0;
    }

    @Override
    public String toString() {
        return "AudioCapabilities[maxChannelCount=" + this.b + ", supportedEncodings=" + Arrays.toString(this.a) + "]";
    }
}

