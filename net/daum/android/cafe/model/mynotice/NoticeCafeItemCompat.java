package net.daum.android.cafe.model.mynotice;

import android.content.Context;
import java.text.ParseException;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.util.K;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000E\n\u0002\b\u000F\n\u0002\u0010\u000B\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0017\u0018\u0000 \u001B2\u00020\u0001:\u0001\u001BB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0019\u001A\u00020\u001AR\u0013\u0010\u0004\u001A\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001A\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001A\u0004\b\t\u0010\u0007R\u0014\u0010\n\u001A\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\u0007R\u0014\u0010\f\u001A\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001A\u0004\b\r\u0010\u0007R\u0014\u0010\u000E\u001A\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001A\u0004\b\u000F\u0010\u0007R\u0014\u0010\u0010\u001A\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001A\u0004\b\u0011\u0010\u0007R\u0014\u0010\u0012\u001A\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0007R\u001A\u0010\u0014\u001A\u00020\u0015X\u0096\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u0014\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\u001C"}, d2 = {"Lnet/daum/android/cafe/model/mynotice/NoticeCafeItemCompat;", "", "<init>", "()V", "category", "", "getCategory", "()Ljava/lang/String;", "grpid", "getGrpid", "fldid", "getFldid", "dataid", "getDataid", "regdttm", "getRegdttm", "grpcode", "getGrpcode", "grpname", "getGrpname", "isChecked", "", "()Z", "setChecked", "(Z)V", "toggle", "", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public class NoticeCafeItemCompat {
    @Metadata(d1 = {"\u0000\u001A\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001A\u00020\u00052\u0006\u0010\u0006\u001A\u00020\u00072\u0006\u0010\b\u001A\u00020\u0005¨\u0006\t"}, d2 = {"Lnet/daum/android/cafe/model/mynotice/NoticeCafeItemCompat$Companion;", "", "<init>", "()V", "getTimelineDate", "", "context", "Landroid/content/Context;", "regdttm", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        public final String getTimelineDate(Context context0, String s) {
            A.checkNotNullParameter(context0, "context");
            A.checkNotNullParameter(s, "regdttm");
            try {
                String s1 = K.formatTimeline(context0, s);
                A.checkNotNull(s1);
                return s1;
            }
            catch(ParseException unused_ex) {
                return s;
            }
        }
    }

    public static final int $stable;
    public static final Companion Companion;
    private final String category;
    private final String dataid;
    private final String fldid;
    private final String grpcode;
    private final String grpid;
    private final String grpname;
    private transient boolean isChecked;
    private final String regdttm;

    static {
        NoticeCafeItemCompat.Companion = new Companion(null);
        NoticeCafeItemCompat.$stable = 8;
    }

    public NoticeCafeItemCompat() {
        super();
        this.grpid = "";
        this.fldid = "";
        this.dataid = "";
        this.regdttm = "";
        this.grpcode = "";
        this.grpname = "";
    }

    public final String getCategory() {
        return this.category;
    }

    public final String getDataid() {
        return this.dataid;
    }

    public final String getFldid() {
        return this.fldid;
    }

    public final String getGrpcode() {
        return this.grpcode;
    }

    public final String getGrpid() {
        return this.grpid;
    }

    public final String getGrpname() {
        return this.grpname;
    }

    public final String getRegdttm() {
        return this.regdttm;
    }

    public boolean isChecked() {
        return this.isChecked;
    }

    public void setChecked(boolean z) {
        this.isChecked = z;
    }

    public final void toggle() {
        this.setChecked(!this.isChecked());
    }
}

