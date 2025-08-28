package androidx.core.app;

import J1.h;
import android.annotation.SuppressLint;
import android.app.PendingIntent;
import android.app.RemoteAction;
import androidx.core.graphics.drawable.IconCompat;
import androidx.core.util.l;
import s0.q1;
import s0.r1;

public final class RemoteActionCompat implements h {
    public PendingIntent mActionIntent;
    public CharSequence mContentDescription;
    public boolean mEnabled;
    public IconCompat mIcon;
    public boolean mShouldShowIcon;
    public CharSequence mTitle;

    public RemoteActionCompat() {
        super();
    }

    public RemoteActionCompat(RemoteActionCompat remoteActionCompat0) {
        super();
        l.checkNotNull(remoteActionCompat0);
        this.mIcon = remoteActionCompat0.mIcon;
        this.mTitle = remoteActionCompat0.mTitle;
        this.mContentDescription = remoteActionCompat0.mContentDescription;
        this.mActionIntent = remoteActionCompat0.mActionIntent;
        this.mEnabled = remoteActionCompat0.mEnabled;
        this.mShouldShowIcon = remoteActionCompat0.mShouldShowIcon;
    }

    public RemoteActionCompat(IconCompat iconCompat0, CharSequence charSequence0, CharSequence charSequence1, PendingIntent pendingIntent0) {
        super();
        this.mIcon = (IconCompat)l.checkNotNull(iconCompat0);
        this.mTitle = (CharSequence)l.checkNotNull(charSequence0);
        this.mContentDescription = (CharSequence)l.checkNotNull(charSequence1);
        this.mActionIntent = (PendingIntent)l.checkNotNull(pendingIntent0);
        this.mEnabled = true;
        this.mShouldShowIcon = true;
    }

    public static RemoteActionCompat createFromRemoteAction(RemoteAction remoteAction0) {
        l.checkNotNull(remoteAction0);
        RemoteActionCompat remoteActionCompat0 = new RemoteActionCompat(IconCompat.createFromIcon(q1.d(remoteAction0)), q1.e(remoteAction0), q1.c(remoteAction0), q1.b(remoteAction0));
        remoteActionCompat0.setEnabled(q1.f(remoteAction0));
        remoteActionCompat0.setShouldShowIcon(r1.b(remoteAction0));
        return remoteActionCompat0;
    }

    public PendingIntent getActionIntent() {
        return this.mActionIntent;
    }

    public CharSequence getContentDescription() {
        return this.mContentDescription;
    }

    public IconCompat getIcon() {
        return this.mIcon;
    }

    public CharSequence getTitle() {
        return this.mTitle;
    }

    public boolean isEnabled() {
        return this.mEnabled;
    }

    public void setEnabled(boolean z) {
        this.mEnabled = z;
    }

    public void setShouldShowIcon(boolean z) {
        this.mShouldShowIcon = z;
    }

    @SuppressLint({"KotlinPropertyAccess"})
    public boolean shouldShowIcon() {
        return this.mShouldShowIcon;
    }

    public RemoteAction toRemoteAction() {
        RemoteAction remoteAction0 = q1.a(this.mIcon.toIcon(), this.mTitle, this.mContentDescription, this.mActionIntent);
        q1.g(remoteAction0, this.isEnabled());
        r1.a(remoteAction0, this.shouldShowIcon());
        return remoteAction0;
    }
}

