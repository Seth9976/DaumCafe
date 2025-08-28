package androidx.navigation;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.res.TypedArray;
import android.net.Uri;
import android.util.AttributeSet;
import kotlin.jvm.internal.A;
import kotlin.text.N;

public final class c extends NavDestination {
    public Intent m;
    public String n;

    public c(A0 a00) {
        A.checkNotNullParameter(a00, "navigatorProvider");
        this(a00.getNavigator(ActivityNavigator.class));
    }

    public c(Navigator navigator0) {
        A.checkNotNullParameter(navigator0, "activityNavigator");
        super(navigator0);
    }

    public static String a(Context context0, String s) {
        if(s != null) {
            String s1 = context0.getPackageName();
            A.checkNotNullExpressionValue(s1, "context.packageName");
            return N.replace$default(s, "${applicationId}", s1, false, 4, null);
        }
        return null;
    }

    @Override  // androidx.navigation.NavDestination
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(object0 != null && object0 instanceof c && super.equals(object0)) {
            Intent intent0 = this.m;
            return intent0 == null ? ((c)object0).m == null && A.areEqual(this.n, ((c)object0).n) : intent0.filterEquals(((c)object0).m) && A.areEqual(this.n, ((c)object0).n);
        }
        return false;
    }

    public final String getAction() {
        return this.m == null ? null : this.m.getAction();
    }

    public final ComponentName getComponent() {
        return this.m == null ? null : this.m.getComponent();
    }

    public final Uri getData() {
        return this.m == null ? null : this.m.getData();
    }

    public final String getDataPattern() {
        return this.n;
    }

    public final Intent getIntent() {
        return this.m;
    }

    public final String getTargetPackage() {
        return this.m == null ? null : this.m.getPackage();
    }

    @Override  // androidx.navigation.NavDestination
    public int hashCode() {
        int v = super.hashCode();
        int v1 = 0;
        int v2 = this.m == null ? 0 : this.m.filterHashCode();
        String s = this.n;
        if(s != null) {
            v1 = s.hashCode();
        }
        return (v * 0x1F + v2) * 0x1F + v1;
    }

    @Override  // androidx.navigation.NavDestination
    public void onInflate(Context context0, AttributeSet attributeSet0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(attributeSet0, "attrs");
        super.onInflate(context0, attributeSet0);
        TypedArray typedArray0 = context0.getResources().obtainAttributes(attributeSet0, E0.ActivityNavigator);
        A.checkNotNullExpressionValue(typedArray0, "context.resources.obtain…leable.ActivityNavigator)");
        this.setTargetPackage(c.a(context0, typedArray0.getString(E0.ActivityNavigator_targetPackage)));
        String s = typedArray0.getString(E0.ActivityNavigator_android_name);
        if(s != null) {
            if(s.charAt(0) == 46) {
                s = context0.getPackageName() + s;
            }
            this.setComponentName(new ComponentName(context0, s));
        }
        this.setAction(typedArray0.getString(E0.ActivityNavigator_action));
        String s1 = c.a(context0, typedArray0.getString(E0.ActivityNavigator_data));
        if(s1 != null) {
            this.setData(Uri.parse(s1));
        }
        this.setDataPattern(c.a(context0, typedArray0.getString(E0.ActivityNavigator_dataPattern)));
        typedArray0.recycle();
    }

    public final c setAction(String s) {
        if(this.m == null) {
            this.m = new Intent();
        }
        Intent intent0 = this.m;
        A.checkNotNull(intent0);
        intent0.setAction(s);
        return this;
    }

    public final c setComponentName(ComponentName componentName0) {
        if(this.m == null) {
            this.m = new Intent();
        }
        Intent intent0 = this.m;
        A.checkNotNull(intent0);
        intent0.setComponent(componentName0);
        return this;
    }

    public final c setData(Uri uri0) {
        if(this.m == null) {
            this.m = new Intent();
        }
        Intent intent0 = this.m;
        A.checkNotNull(intent0);
        intent0.setData(uri0);
        return this;
    }

    public final c setDataPattern(String s) {
        this.n = s;
        return this;
    }

    public final c setIntent(Intent intent0) {
        this.m = intent0;
        return this;
    }

    public final c setTargetPackage(String s) {
        if(this.m == null) {
            this.m = new Intent();
        }
        Intent intent0 = this.m;
        A.checkNotNull(intent0);
        intent0.setPackage(s);
        return this;
    }

    @Override  // androidx.navigation.NavDestination
    public boolean supportsActions() {
        return false;
    }

    @Override  // androidx.navigation.NavDestination
    public String toString() {
        ComponentName componentName0 = this.getComponent();
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append(super.toString());
        if(componentName0 == null) {
            String s = this.getAction();
            if(s != null) {
                stringBuilder0.append(" action=");
                stringBuilder0.append(s);
            }
        }
        else {
            stringBuilder0.append(" class=");
            stringBuilder0.append(componentName0.getClassName());
        }
        String s1 = stringBuilder0.toString();
        A.checkNotNullExpressionValue(s1, "sb.toString()");
        return s1;
    }
}

