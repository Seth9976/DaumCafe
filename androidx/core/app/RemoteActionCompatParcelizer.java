package androidx.core.app;

import J1.d;
import android.app.PendingIntent;
import androidx.core.graphics.drawable.IconCompat;

public class RemoteActionCompatParcelizer {
    public RemoteActionCompatParcelizer() {
        super();
    }

    public static RemoteActionCompat read(d d0) {
        RemoteActionCompat remoteActionCompat0 = new RemoteActionCompat();
        remoteActionCompat0.mIcon = (IconCompat)d0.readVersionedParcelable(remoteActionCompat0.mIcon, 1);
        remoteActionCompat0.mTitle = d0.readCharSequence(remoteActionCompat0.mTitle, 2);
        remoteActionCompat0.mContentDescription = d0.readCharSequence(remoteActionCompat0.mContentDescription, 3);
        remoteActionCompat0.mActionIntent = (PendingIntent)d0.readParcelable(remoteActionCompat0.mActionIntent, 4);
        remoteActionCompat0.mEnabled = d0.readBoolean(remoteActionCompat0.mEnabled, 5);
        remoteActionCompat0.mShouldShowIcon = d0.readBoolean(remoteActionCompat0.mShouldShowIcon, 6);
        return remoteActionCompat0;
    }

    public static void write(RemoteActionCompat remoteActionCompat0, d d0) {
        d0.setSerializationFlags(false, false);
        d0.writeVersionedParcelable(remoteActionCompat0.mIcon, 1);
        d0.writeCharSequence(remoteActionCompat0.mTitle, 2);
        d0.writeCharSequence(remoteActionCompat0.mContentDescription, 3);
        d0.writeParcelable(remoteActionCompat0.mActionIntent, 4);
        d0.writeBoolean(remoteActionCompat0.mEnabled, 5);
        d0.writeBoolean(remoteActionCompat0.mShouldShowIcon, 6);
    }
}

