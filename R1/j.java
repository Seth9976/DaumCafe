package r1;

import android.media.session.MediaSessionManager.RemoteUserInfo;

public final class j {
    public static final String LEGACY_CONTROLLER = "android.media.session.MediaController";
    public static final int UNKNOWN_PID = -1;
    public static final int UNKNOWN_UID = -1;
    public final l a;

    public j(MediaSessionManager.RemoteUserInfo mediaSessionManager$RemoteUserInfo0) {
        super();
        this.a = new l(mediaSessionManager$RemoteUserInfo0.getPackageName(), mediaSessionManager$RemoteUserInfo0.getPid(), mediaSessionManager$RemoteUserInfo0.getUid());  // 初始化器: Lr1/m;-><init>(Ljava/lang/String;II)V
    }

    public j(String s, int v, int v1) {
        super();
        l l0 = new l(s, v, v1);  // 初始化器: Lr1/m;-><init>(Ljava/lang/String;II)V
        new MediaSessionManager.RemoteUserInfo(s, v, v1);
        this.a = l0;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof j ? this.a.equals(((j)object0).a) : false;
    }

    public String getPackageName() {
        return this.a.getPackageName();
    }

    public int getPid() {
        return this.a.getPid();
    }

    public int getUid() {
        return this.a.getUid();
    }

    @Override
    public int hashCode() {
        return this.a.hashCode();
    }
}

