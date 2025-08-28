package androidx.activity;

import U7.l;
import android.content.res.Resources;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.s;

public final class SystemBarStyle.Companion {
    public SystemBarStyle.Companion(s s0) {
        super();
    }

    public final W auto(int v, int v1) {
        return SystemBarStyle.Companion.auto$default(this, v, v1, null, 4, null);
    }

    public final W auto(int v, int v1, l l0) {
        A.checkNotNullParameter(l0, "detectDarkMode");
        return new W(v, v1, 0, l0, null);
    }

    public static W auto$default(SystemBarStyle.Companion systemBarStyle$Companion0, int v, int v1, l l0, int v2, Object object0) {
        if((v2 & 4) != 0) {
            l0 = androidx.activity.SystemBarStyle.Companion.auto.1.INSTANCE;
        }
        return systemBarStyle$Companion0.auto(v, v1, l0);

        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "resources", "Landroid/content/res/Resources;", "invoke", "(Landroid/content/res/Resources;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class androidx.activity.SystemBarStyle.Companion.auto.1 extends Lambda implements l {
            public static final androidx.activity.SystemBarStyle.Companion.auto.1 INSTANCE;

            static {
                androidx.activity.SystemBarStyle.Companion.auto.1.INSTANCE = new androidx.activity.SystemBarStyle.Companion.auto.1();
            }

            public androidx.activity.SystemBarStyle.Companion.auto.1() {
                super(1);
            }

            public final Boolean invoke(Resources resources0) {
                A.checkNotNullParameter(resources0, "resources");
                return (resources0.getConfiguration().uiMode & 0x30) == 0x20;
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((Resources)object0));
            }
        }

    }

    public final W dark(int v) {
        return new W(v, v, 2, androidx.activity.SystemBarStyle.Companion.dark.1.INSTANCE, null);

        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "<anonymous parameter 0>", "Landroid/content/res/Resources;", "invoke", "(Landroid/content/res/Resources;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class androidx.activity.SystemBarStyle.Companion.dark.1 extends Lambda implements l {
            public static final androidx.activity.SystemBarStyle.Companion.dark.1 INSTANCE;

            static {
                androidx.activity.SystemBarStyle.Companion.dark.1.INSTANCE = new androidx.activity.SystemBarStyle.Companion.dark.1();
            }

            public androidx.activity.SystemBarStyle.Companion.dark.1() {
                super(1);
            }

            public final Boolean invoke(Resources resources0) {
                A.checkNotNullParameter(resources0, "<anonymous parameter 0>");
                return true;
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((Resources)object0));
            }
        }

    }

    public final W light(int v, int v1) {
        return new W(v, v1, 1, androidx.activity.SystemBarStyle.Companion.light.1.INSTANCE, null);

        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "<anonymous parameter 0>", "Landroid/content/res/Resources;", "invoke", "(Landroid/content/res/Resources;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class androidx.activity.SystemBarStyle.Companion.light.1 extends Lambda implements l {
            public static final androidx.activity.SystemBarStyle.Companion.light.1 INSTANCE;

            static {
                androidx.activity.SystemBarStyle.Companion.light.1.INSTANCE = new androidx.activity.SystemBarStyle.Companion.light.1();
            }

            public androidx.activity.SystemBarStyle.Companion.light.1() {
                super(1);
            }

            public final Boolean invoke(Resources resources0) {
                A.checkNotNullParameter(resources0, "<anonymous parameter 0>");
                return false;
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((Resources)object0));
            }
        }

    }
}

