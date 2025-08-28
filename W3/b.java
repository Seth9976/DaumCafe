package w3;

import com.google.android.exoplayer2.drm.a;

public interface b {
    void onProvisionCompleted();

    void onProvisionError(Exception arg1);

    void provisionRequired(a arg1);
}

