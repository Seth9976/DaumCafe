package androidx.compose.runtime.snapshots;

import U7.a;
import androidx.compose.runtime.collection.e;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/L;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class SnapshotStateObserver.sendNotifications.1 extends Lambda implements a {
    public SnapshotStateObserver.sendNotifications.1(SnapshotStateObserver snapshotStateObserver0) {
        SnapshotStateObserver.this = snapshotStateObserver0;
        super(0);
    }

    @Override  // U7.a
    public Object invoke() {
        this.invoke();
        return L.INSTANCE;
    }

    public final void invoke() {
        do {
            e e0 = SnapshotStateObserver.access$getObservedScopeMaps$p(SnapshotStateObserver.this);
            SnapshotStateObserver snapshotStateObserver0 = SnapshotStateObserver.this;
            __monitor_enter(e0);
            try {
                if(!SnapshotStateObserver.access$getSendingNotifications$p(snapshotStateObserver0)) {
                    SnapshotStateObserver.access$setSendingNotifications$p(snapshotStateObserver0, true);
                    goto label_5;
                }
                goto label_22;
            }
            catch(Throwable throwable0) {
                __monitor_exit(e0);
                throw throwable0;
            }
            try {
            label_5:
                e e1 = SnapshotStateObserver.access$getObservedScopeMaps$p(snapshotStateObserver0);
                int v = e1.getSize();
                if(v > 0) {
                    Object[] arr_object = e1.getContent();
                    for(int v1 = 0; true; ++v1) {
                        ((E)arr_object[v1]).notifyInvalidatedScopes();
                        if(v1 + 1 >= v) {
                            break;
                        }
                    }
                }
                goto label_17;
            }
            catch(Throwable throwable1) {
                try {
                    SnapshotStateObserver.access$setSendingNotifications$p(snapshotStateObserver0, false);
                    throw throwable1;
                label_17:
                    SnapshotStateObserver.access$setSendingNotifications$p(snapshotStateObserver0, false);
                    goto label_22;
                }
                catch(Throwable throwable0) {
                }
            }
            __monitor_exit(e0);
            throw throwable0;
        label_22:
            __monitor_exit(e0);
        }
        while(SnapshotStateObserver.access$drainChanges(SnapshotStateObserver.this));
    }
}

