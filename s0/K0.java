package s0;

import android.app.Notification.BubbleMetadata.Builder;
import android.app.Notification.BubbleMetadata;
import androidx.core.graphics.drawable.IconCompat;

public abstract class k0 {
    public static m0 a(Notification.BubbleMetadata notification$BubbleMetadata0) {
        if(notification$BubbleMetadata0 == null) {
            return null;
        }
        l0 l00 = notification$BubbleMetadata0.getShortcutId() == null ? new l0(notification$BubbleMetadata0.getIntent(), IconCompat.createFromIcon(notification$BubbleMetadata0.getIcon())) : new l0(notification$BubbleMetadata0.getShortcutId());
        l00.setAutoExpandBubble(notification$BubbleMetadata0.getAutoExpandBubble()).setDeleteIntent(notification$BubbleMetadata0.getDeleteIntent()).setSuppressNotification(notification$BubbleMetadata0.isNotificationSuppressed());
        if(notification$BubbleMetadata0.getDesiredHeight() != 0) {
            l00.setDesiredHeight(notification$BubbleMetadata0.getDesiredHeight());
        }
        if(notification$BubbleMetadata0.getDesiredHeightResId() != 0) {
            l00.setDesiredHeightResId(notification$BubbleMetadata0.getDesiredHeightResId());
        }
        return l00.build();
    }

    public static Notification.BubbleMetadata b(m0 m00) {
        if(m00 == null) {
            return null;
        }
        Notification.BubbleMetadata.Builder notification$BubbleMetadata$Builder0 = m00.getShortcutId() == null ? new Notification.BubbleMetadata.Builder(m00.getIntent(), m00.getIcon().toIcon()) : new Notification.BubbleMetadata.Builder(m00.getShortcutId());
        notification$BubbleMetadata$Builder0.setDeleteIntent(m00.getDeleteIntent()).setAutoExpandBubble(m00.getAutoExpandBubble()).setSuppressNotification(m00.isNotificationSuppressed());
        if(m00.getDesiredHeight() != 0) {
            notification$BubbleMetadata$Builder0.setDesiredHeight(m00.getDesiredHeight());
        }
        if(m00.getDesiredHeightResId() != 0) {
            notification$BubbleMetadata$Builder0.setDesiredHeightResId(m00.getDesiredHeightResId());
        }
        return notification$BubbleMetadata$Builder0.build();
    }
}

