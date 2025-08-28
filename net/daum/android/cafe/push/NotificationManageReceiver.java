package net.daum.android.cafe.push;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.Z0;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u000EB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001A\u00020\u00052\u0006\u0010\u0006\u001A\u00020\u00072\u0006\u0010\b\u001A\u00020\tH\u0016J\u0010\u0010\n\u001A\u00020\u000B2\u0006\u0010\b\u001A\u00020\tH\u0002J\u0018\u0010\f\u001A\u00020\r2\u0006\u0010\b\u001A\u00020\t2\u0006\u0010\u0006\u001A\u00020\u0007H\u0002¨\u0006\u000F"}, d2 = {"Lnet/daum/android/cafe/push/NotificationManageReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "onReceive", "", "context", "Landroid/content/Context;", "intent", "Landroid/content/Intent;", "getNotificationId", "", "isCancelAction", "", "IntentBuilder", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class NotificationManageReceiver extends BroadcastReceiver {
    public static final int $stable = 8;

    public NotificationManageReceiver() {
        super();
    }

    @Override  // android.content.BroadcastReceiver
    public void onReceive(Context context0, Intent intent0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(intent0, "intent");
        if(A.areEqual(context0.getString(Z0.action_notification_cancel), intent0.getAction())) {
            NotificationController notificationController0 = NotificationController.INSTANCE;
            notificationController0.cancel(intent0.getIntExtra("NOTIFICATION_ID", -1));
            if(notificationController0.getChildNotificationCount() == 0) {
                notificationController0.cancelSummary();
            }
        }
    }
}

