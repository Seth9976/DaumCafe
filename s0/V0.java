package s0;

import android.app.Notification.Builder;
import android.app.Notification.CallStyle;
import android.app.PendingIntent;
import android.app.Person;
import android.graphics.Bitmap;
import android.graphics.drawable.Icon;
import android.os.Build.VERSION;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.util.Log;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayList;
import java.util.Objects;
import r0.b;
import r0.d;
import r0.g;
import u0.h;

public final class v0 extends I0 {
    public static final int CALL_TYPE_INCOMING = 1;
    public static final int CALL_TYPE_ONGOING = 2;
    public static final int CALL_TYPE_SCREENING = 3;
    public static final int CALL_TYPE_UNKNOWN;
    public int e;
    public o1 f;
    public PendingIntent g;
    public PendingIntent h;
    public PendingIntent i;
    public boolean j;
    public Integer k;
    public Integer l;
    public IconCompat m;
    public CharSequence n;

    public v0() {
        super();
    }

    public v0(int v, o1 o10, PendingIntent pendingIntent0, PendingIntent pendingIntent1, PendingIntent pendingIntent2) {
        super();
        if(o10 == null || TextUtils.isEmpty(o10.getName())) {
            throw new IllegalArgumentException("person must have a non-empty a name");
        }
        this.e = v;
        this.f = o10;
        this.g = pendingIntent2;
        this.h = pendingIntent1;
        this.i = pendingIntent0;
    }

    public v0(q0 q00) {
        super();
        this.setBuilder(q00);
    }

    @Override  // s0.I0
    public void addCompatExtras(Bundle bundle0) {
        super.addCompatExtras(bundle0);
        bundle0.putInt("android.callType", this.e);
        bundle0.putBoolean("android.callIsVideo", this.j);
        o1 o10 = this.f;
        if(o10 != null) {
            bundle0.putParcelable("android.callPerson", t0.b(o10.toAndroidPerson()));
        }
        IconCompat iconCompat0 = this.m;
        if(iconCompat0 != null) {
            bundle0.putParcelable("android.verificationIcon", s0.a(iconCompat0.toIcon(this.a.mContext)));
        }
        bundle0.putCharSequence("android.verificationText", this.n);
        bundle0.putParcelable("android.answerIntent", this.g);
        bundle0.putParcelable("android.declineIntent", this.h);
        bundle0.putParcelable("android.hangUpIntent", this.i);
        Integer integer0 = this.k;
        if(integer0 != null) {
            bundle0.putInt("android.answerColor", ((int)integer0));
        }
        Integer integer1 = this.l;
        if(integer1 != null) {
            bundle0.putInt("android.declineColor", ((int)integer1));
        }
    }

    @Override  // s0.I0
    public void apply(E e0) {
        Notification.CallStyle notification$CallStyle0 = null;
        if(Build.VERSION.SDK_INT >= 0x1F) {
            switch(this.e) {
                case 1: {
                    notification$CallStyle0 = u0.a(this.f.toAndroidPerson(), this.h, this.g);
                    break;
                }
                case 2: {
                    notification$CallStyle0 = u0.b(this.f.toAndroidPerson(), this.i);
                    break;
                }
                case 3: {
                    notification$CallStyle0 = u0.c(this.f.toAndroidPerson(), this.i, this.g);
                    break;
                }
                default: {
                    if(Log.isLoggable("NotifCompat", 3)) {
                        Log.d("NotifCompat", "Unrecognized call type in CallStyle: " + this.e);
                    }
                }
            }
            if(notification$CallStyle0 != null) {
                notification$CallStyle0.setBuilder(((S0)e0).getBuilder());
                Integer integer0 = this.k;
                if(integer0 != null) {
                    u0.d(notification$CallStyle0, ((int)integer0));
                }
                Integer integer1 = this.l;
                if(integer1 != null) {
                    u0.f(notification$CallStyle0, ((int)integer1));
                }
                u0.i(notification$CallStyle0, this.n);
                IconCompat iconCompat0 = this.m;
                if(iconCompat0 != null) {
                    u0.h(notification$CallStyle0, iconCompat0.toIcon(this.a.mContext));
                }
                u0.g(notification$CallStyle0, this.j);
            }
        }
        else {
            Notification.Builder notification$Builder0 = ((S0)e0).getBuilder();
            notification$Builder0.setContentTitle((this.f == null ? null : this.f.getName()));
            Bundle bundle0 = this.a.B;
            CharSequence charSequence0 = bundle0 == null || !bundle0.containsKey("android.text") ? null : this.a.B.getCharSequence("android.text");
            if(charSequence0 == null) {
                switch(this.e) {
                    case 1: {
                        notification$CallStyle0 = this.a.mContext.getResources().getString(g.call_notification_incoming_text);
                        break;
                    }
                    case 2: {
                        notification$CallStyle0 = this.a.mContext.getResources().getString(g.call_notification_ongoing_text);
                        break;
                    }
                    case 3: {
                        notification$CallStyle0 = this.a.mContext.getResources().getString(g.call_notification_screening_text);
                    }
                }
                charSequence0 = notification$CallStyle0;
            }
            notification$Builder0.setContentText(charSequence0);
            o1 o10 = this.f;
            if(o10 != null) {
                if(o10.getIcon() != null) {
                    s0.c(notification$Builder0, this.f.getIcon().toIcon(this.a.mContext));
                }
                t0.a(notification$Builder0, this.f.toAndroidPerson());
            }
            r0.b(notification$Builder0, "call");
        }
    }

    @Override  // s0.I0
    public final String d() {
        return "androidx.core.app.NotificationCompat$CallStyle";
    }

    @Override  // s0.I0
    public boolean displayCustomViewInline() {
        return true;
    }

    @Override  // s0.I0
    public final void e(Bundle bundle0) {
        super.e(bundle0);
        this.e = bundle0.getInt("android.callType");
        this.j = bundle0.getBoolean("android.callIsVideo");
        if(bundle0.containsKey("android.callPerson")) {
            this.f = o1.fromAndroidPerson(((Person)bundle0.getParcelable("android.callPerson")));
        }
        else if(bundle0.containsKey("android.callPersonCompat")) {
            this.f = o1.fromBundle(bundle0.getBundle("android.callPersonCompat"));
        }
        if(bundle0.containsKey("android.verificationIcon")) {
            this.m = IconCompat.createFromIcon(((Icon)bundle0.getParcelable("android.verificationIcon")));
        }
        else if(bundle0.containsKey("android.verificationIconCompat")) {
            this.m = IconCompat.createFromBundle(bundle0.getBundle("android.verificationIconCompat"));
        }
        this.n = bundle0.getCharSequence("android.verificationText");
        this.g = (PendingIntent)bundle0.getParcelable("android.answerIntent");
        this.h = (PendingIntent)bundle0.getParcelable("android.declineIntent");
        this.i = (PendingIntent)bundle0.getParcelable("android.hangUpIntent");
        Integer integer0 = null;
        this.k = bundle0.containsKey("android.answerColor") ? bundle0.getInt("android.answerColor") : null;
        if(bundle0.containsKey("android.declineColor")) {
            integer0 = bundle0.getInt("android.declineColor");
        }
        this.l = integer0;
    }

    public final X f(int v, int v1, Integer integer0, int v2, PendingIntent pendingIntent0) {
        if(integer0 == null) {
            integer0 = h.getColor(this.a.mContext, v2);
        }
        SpannableStringBuilder spannableStringBuilder0 = new SpannableStringBuilder();
        spannableStringBuilder0.append(this.a.mContext.getResources().getString(v1));
        spannableStringBuilder0.setSpan(new ForegroundColorSpan(((int)integer0)), 0, spannableStringBuilder0.length(), 18);
        X x0 = new V(IconCompat.createWithResource(this.a.mContext, v), spannableStringBuilder0, pendingIntent0).build();
        x0.getExtras().putBoolean("key_action_priority", true);
        return x0;
    }

    public static v0 forIncomingCall(o1 o10, PendingIntent pendingIntent0, PendingIntent pendingIntent1) {
        Objects.requireNonNull(pendingIntent0, "declineIntent is required");
        Objects.requireNonNull(pendingIntent1, "answerIntent is required");
        return new v0(1, o10, null, pendingIntent0, pendingIntent1);
    }

    public static v0 forOngoingCall(o1 o10, PendingIntent pendingIntent0) {
        Objects.requireNonNull(pendingIntent0, "hangUpIntent is required");
        return new v0(2, o10, pendingIntent0, null, null);
    }

    public static v0 forScreeningCall(o1 o10, PendingIntent pendingIntent0, PendingIntent pendingIntent1) {
        Objects.requireNonNull(pendingIntent0, "hangUpIntent is required");
        Objects.requireNonNull(pendingIntent1, "answerIntent is required");
        return new v0(3, o10, pendingIntent0, null, pendingIntent1);
    }

    public ArrayList getActionsListWithSystemActions() {
        int v = d.ic_call_decline;
        X x0 = this.h == null ? this.f(v, g.call_notification_hang_up_action, this.l, b.call_notification_decline_color, this.i) : this.f(v, g.call_notification_decline_action, this.l, b.call_notification_decline_color, this.h);
        int v1 = d.ic_call_answer_video;
        int v2 = d.ic_call_answer;
        PendingIntent pendingIntent0 = this.g;
        Object object0 = pendingIntent0 == null ? null : this.f((this.j ? v1 : v2), (this.j ? g.call_notification_answer_video_action : g.call_notification_answer_action), this.k, b.call_notification_answer_color, pendingIntent0);
        ArrayList arrayList0 = new ArrayList(3);
        arrayList0.add(x0);
        ArrayList arrayList1 = this.a.mActions;
        int v3 = 2;
        if(arrayList1 != null) {
            for(Object object1: arrayList1) {
                X x1 = (X)object1;
                if(x1.isContextual()) {
                    arrayList0.add(x1);
                }
                else if(!x1.getExtras().getBoolean("key_action_priority") && v3 > 1) {
                    arrayList0.add(x1);
                    --v3;
                }
                if(object0 != null && v3 == 1) {
                    arrayList0.add(object0);
                    v3 = 0;
                }
            }
        }
        if(object0 != null && v3 >= 1) {
            arrayList0.add(object0);
        }
        return arrayList0;
    }

    public v0 setAnswerButtonColorHint(int v) {
        this.k = v;
        return this;
    }

    public v0 setDeclineButtonColorHint(int v) {
        this.l = v;
        return this;
    }

    public v0 setIsVideo(boolean z) {
        this.j = z;
        return this;
    }

    public v0 setVerificationIcon(Bitmap bitmap0) {
        this.m = IconCompat.createWithBitmap(bitmap0);
        return this;
    }

    public v0 setVerificationIcon(Icon icon0) {
        this.m = icon0 == null ? null : IconCompat.createFromIcon(icon0);
        return this;
    }

    public v0 setVerificationText(CharSequence charSequence0) {
        this.n = charSequence0;
        return this;
    }
}

