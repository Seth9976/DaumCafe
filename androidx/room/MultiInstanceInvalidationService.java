package androidx.room;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.os.RemoteCallbackList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010%\n\u0002\u0010\u000E\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001A\u00020\u00062\u0006\u0010\u0005\u001A\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bR\"\u0010\u0010\u001A\u00020\t8\u0000@\u0000X\u0080\u000E¢\u0006\u0012\n\u0004\b\n\u0010\u000B\u001A\u0004\b\f\u0010\r\"\u0004\b\u000E\u0010\u000FR&\u0010\u0017\u001A\u000E\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00120\u00118\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001A\u0004\b\u0015\u0010\u0016R \u0010\u001E\u001A\b\u0012\u0004\u0012\u00020\u00190\u00188\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001A\u0010\u001B\u001A\u0004\b\u001C\u0010\u001D¨\u0006\u001F"}, d2 = {"Landroidx/room/MultiInstanceInvalidationService;", "Landroid/app/Service;", "<init>", "()V", "Landroid/content/Intent;", "intent", "Landroid/os/IBinder;", "onBind", "(Landroid/content/Intent;)Landroid/os/IBinder;", "", "b", "I", "getMaxClientId$room_runtime_release", "()I", "setMaxClientId$room_runtime_release", "(I)V", "maxClientId", "", "", "c", "Ljava/util/Map;", "getClientNames$room_runtime_release", "()Ljava/util/Map;", "clientNames", "Landroid/os/RemoteCallbackList;", "Landroidx/room/q;", "d", "Landroid/os/RemoteCallbackList;", "getCallbackList$room_runtime_release", "()Landroid/os/RemoteCallbackList;", "callbackList", "room-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = 0x30)
public final class MultiInstanceInvalidationService extends Service {
    public int b;
    public final LinkedHashMap c;
    public final D d;
    public final C e;

    public MultiInstanceInvalidationService() {
        super();
        this.c = new LinkedHashMap();
        this.d = new D(this);
        this.e = new C(this);
    }

    public final RemoteCallbackList getCallbackList$room_runtime_release() {
        return this.d;
    }

    public final Map getClientNames$room_runtime_release() {
        return this.c;
    }

    public final int getMaxClientId$room_runtime_release() {
        return this.b;
    }

    @Override  // android.app.Service
    public IBinder onBind(Intent intent0) {
        A.checkNotNullParameter(intent0, "intent");
        return this.e;
    }

    public final void setMaxClientId$room_runtime_release(int v) {
        this.b = v;
    }
}

