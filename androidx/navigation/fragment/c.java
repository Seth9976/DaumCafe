package androidx.navigation.fragment;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.navigation.A0;
import androidx.navigation.NavDestination;
import androidx.navigation.Navigator;
import androidx.navigation.g;
import kotlin.jvm.internal.A;

public final class c extends NavDestination implements g {
    public String m;

    public c(A0 a00) {
        A.checkNotNullParameter(a00, "navigatorProvider");
        this(a00.getNavigator(f.class));
    }

    public c(Navigator navigator0) {
        A.checkNotNullParameter(navigator0, "fragmentNavigator");
        super(navigator0);
    }

    // 去混淆评级： 低(40)
    @Override  // androidx.navigation.NavDestination
    public boolean equals(Object object0) {
        return this == object0 ? true : object0 != null && object0 instanceof c && (super.equals(object0) && A.areEqual(this.m, ((c)object0).m));
    }

    public final String getClassName() {
        String s = this.m;
        if(s == null) {
            throw new IllegalStateException("DialogFragment class was not set");
        }
        A.checkNotNull(s, "null cannot be cast to non-null type kotlin.String");
        return s;
    }

    @Override  // androidx.navigation.NavDestination
    public int hashCode() {
        int v = super.hashCode();
        return this.m == null ? v * 0x1F : v * 0x1F + this.m.hashCode();
    }

    @Override  // androidx.navigation.NavDestination
    public void onInflate(Context context0, AttributeSet attributeSet0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(attributeSet0, "attrs");
        super.onInflate(context0, attributeSet0);
        TypedArray typedArray0 = context0.getResources().obtainAttributes(attributeSet0, t.DialogFragmentNavigator);
        A.checkNotNullExpressionValue(typedArray0, "context.resources.obtain….DialogFragmentNavigator)");
        String s = typedArray0.getString(t.DialogFragmentNavigator_android_name);
        if(s != null) {
            this.setClassName(s);
        }
        typedArray0.recycle();
    }

    public final c setClassName(String s) {
        A.checkNotNullParameter(s, "className");
        this.m = s;
        return this;
    }
}

