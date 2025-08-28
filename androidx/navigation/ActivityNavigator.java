package androidx.navigation;

import U7.l;
import Z7.B;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.sequences.SequencesKt__SequencesKt;
import s0.r;
import u0.h;

@y0("activity")
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000B\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0017\u0018\u0000 \u001A2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003\u001B\u0002\u001CB\u000F\u0012\u0006\u0010\u0004\u001A\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000F\u0010\u0007\u001A\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000F\u0010\n\u001A\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000BJ7\u0010\u0014\u001A\u0004\u0018\u00010\u00132\u0006\u0010\f\u001A\u00020\u00022\b\u0010\u000E\u001A\u0004\u0018\u00010\r2\b\u0010\u0010\u001A\u0004\u0018\u00010\u000F2\b\u0010\u0012\u001A\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0004\u001A\u00020\u00038\u0007¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001A\u0004\b\u0018\u0010\u0019¨\u0006\u001D"}, d2 = {"Landroidx/navigation/ActivityNavigator;", "Landroidx/navigation/Navigator;", "Landroidx/navigation/c;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "createDestination", "()Landroidx/navigation/c;", "", "popBackStack", "()Z", "destination", "Landroid/os/Bundle;", "args", "Landroidx/navigation/V;", "navOptions", "Landroidx/navigation/x0;", "navigatorExtras", "Landroidx/navigation/NavDestination;", "navigate", "(Landroidx/navigation/c;Landroid/os/Bundle;Landroidx/navigation/V;Landroidx/navigation/x0;)Landroidx/navigation/NavDestination;", "c", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Companion", "androidx/navigation/b", "androidx/navigation/d", "navigation-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
public class ActivityNavigator extends Navigator {
    public static final b Companion;
    public final Context c;
    public final Activity d;

    static {
        ActivityNavigator.Companion = new b(null);
    }

    public ActivityNavigator(Context context0) {
        Object object0 = null;
        A.checkNotNullParameter(context0, "context");
        super();
        this.c = context0;
        for(Object object1: SequencesKt__SequencesKt.generateSequence(context0, androidx.navigation.ActivityNavigator.hostActivity.1.INSTANCE)) {
            if(((Context)object1) instanceof Activity) {
                object0 = object1;
                break;
            }
        }
        this.d = (Activity)object0;

        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001A\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001A\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Landroid/content/Context;", "it", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class androidx.navigation.ActivityNavigator.hostActivity.1 extends Lambda implements l {
            public static final androidx.navigation.ActivityNavigator.hostActivity.1 INSTANCE;

            static {
                androidx.navigation.ActivityNavigator.hostActivity.1.INSTANCE = new androidx.navigation.ActivityNavigator.hostActivity.1();
            }

            public androidx.navigation.ActivityNavigator.hostActivity.1() {
                super(1);
            }

            public final Context invoke(Context context0) {
                A.checkNotNullParameter(context0, "it");
                return context0 instanceof ContextWrapper ? ((ContextWrapper)context0).getBaseContext() : null;
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((Context)object0));
            }
        }

    }

    public static final void applyPopAnimationsToPendingTransition(Activity activity0) {
        ActivityNavigator.Companion.applyPopAnimationsToPendingTransition(activity0);
    }

    @Override  // androidx.navigation.Navigator
    public NavDestination createDestination() {
        return this.createDestination();
    }

    public c createDestination() {
        return new c(this);
    }

    public final Context getContext() {
        return this.c;
    }

    @Override  // androidx.navigation.Navigator
    public NavDestination navigate(NavDestination navDestination0, Bundle bundle0, V v0, x0 x00) {
        return this.navigate(((c)navDestination0), bundle0, v0, x00);
    }

    public NavDestination navigate(c c0, Bundle bundle0, V v0, x0 x00) {
        String s3;
        A.checkNotNullParameter(c0, "destination");
        if(c0.getIntent() == null) {
            throw new IllegalStateException(("Destination " + c0.getId() + " does not have an Intent set.").toString());
        }
        Intent intent0 = new Intent(c0.getIntent());
        if(bundle0 != null) {
            intent0.putExtras(bundle0);
            String s = c0.getDataPattern();
            if(s != null && s.length() != 0) {
                StringBuffer stringBuffer0 = new StringBuffer();
                Matcher matcher0 = Pattern.compile("\\{(.+?)\\}").matcher(s);
                while(matcher0.find()) {
                    String s1 = matcher0.group(1);
                    if(!bundle0.containsKey(s1)) {
                        throw new IllegalArgumentException(("Could not find " + s1 + " in " + bundle0 + " to fill data pattern " + s).toString());
                    }
                    matcher0.appendReplacement(stringBuffer0, "");
                    Map map0 = c0.getArguments();
                    A.checkNotNull(s1);
                    m m0 = (m)map0.get(s1);
                    t0 t00 = m0 == null ? null : m0.getType();
                    if(t00 == null) {
                        s3 = Uri.encode(String.valueOf(bundle0.get(s1)));
                    }
                    else {
                        String s2 = t00.serializeAsValue(t00.get(bundle0, s1));
                        if(s2 != null) {
                            s3 = s2;
                        }
                    }
                    stringBuffer0.append(s3);
                }
                matcher0.appendTail(stringBuffer0);
                intent0.setData(Uri.parse(stringBuffer0.toString()));
            }
        }
        if(x00 instanceof d) {
            intent0.addFlags(((d)x00).getFlags());
        }
        Activity activity0 = this.d;
        if(activity0 == null) {
            intent0.addFlags(0x10000000);
        }
        if(v0 != null && v0.shouldLaunchSingleTop()) {
            intent0.addFlags(0x20000000);
        }
        if(activity0 != null) {
            Intent intent1 = activity0.getIntent();
            if(intent1 != null) {
                int v1 = intent1.getIntExtra("android-support-navigation:ActivityNavigator:current", 0);
                if(v1 != 0) {
                    intent0.putExtra("android-support-navigation:ActivityNavigator:source", v1);
                }
            }
        }
        intent0.putExtra("android-support-navigation:ActivityNavigator:current", c0.getId());
        Context context0 = this.c;
        Resources resources0 = context0.getResources();
        if(v0 != null) {
            int v2 = v0.getPopEnterAnim();
            int v3 = v0.getPopExitAnim();
            if((v2 <= 0 || !A.areEqual(resources0.getResourceTypeName(v2), "animator")) && (v3 <= 0 || !A.areEqual(resources0.getResourceTypeName(v3), "animator"))) {
                intent0.putExtra("android-support-navigation:ActivityNavigator:popEnterAnim", v2);
                intent0.putExtra("android-support-navigation:ActivityNavigator:popExitAnim", v3);
            }
            else {
                Log.w("ActivityNavigator", "Activity destinations do not support Animator resource. Ignoring popEnter resource " + resources0.getResourceName(v2) + " and popExit resource " + resources0.getResourceName(v3) + " when launching " + c0);
            }
        }
        if(x00 instanceof d) {
            r r0 = ((d)x00).getActivityOptions();
            if(r0 == null) {
                context0.startActivity(intent0);
            }
            else {
                h.startActivity(context0, intent0, r0.toBundle());
            }
        }
        else {
            context0.startActivity(intent0);
        }
        if(v0 != null && activity0 != null) {
            int v4 = v0.getEnterAnim();
            int v5 = v0.getExitAnim();
            if(v4 > 0 && A.areEqual(resources0.getResourceTypeName(v4), "animator") || v5 > 0 && A.areEqual(resources0.getResourceTypeName(v5), "animator")) {
                Log.w("ActivityNavigator", "Activity destinations do not support Animator resource. Ignoring enter resource " + resources0.getResourceName(v4) + " and exit resource " + resources0.getResourceName(v5) + "when launching " + c0);
                return null;
            }
            if(v4 >= 0 || v5 >= 0) {
                activity0.overridePendingTransition(B.coerceAtLeast(v4, 0), B.coerceAtLeast(v5, 0));
            }
        }
        return null;
    }

    @Override  // androidx.navigation.Navigator
    public boolean popBackStack() {
        Activity activity0 = this.d;
        if(activity0 != null) {
            activity0.finish();
            return true;
        }
        return false;
    }
}

