package androidx.navigation.fragment;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.navigation.A0;
import androidx.navigation.NavDestination;
import androidx.navigation.Navigator;
import kotlin.jvm.internal.A;

public final class l extends NavDestination {
    public String m;

    public l(A0 a00) {
        A.checkNotNullParameter(a00, "navigatorProvider");
        this(a00.getNavigator(FragmentNavigator.class));
    }

    public l(Navigator navigator0) {
        A.checkNotNullParameter(navigator0, "fragmentNavigator");
        super(navigator0);
    }

    // 去混淆评级： 低(40)
    @Override  // androidx.navigation.NavDestination
    public boolean equals(Object object0) {
        return this == object0 ? true : object0 != null && object0 instanceof l && (super.equals(object0) && A.areEqual(this.m, ((l)object0).m));
    }

    public final String getClassName() {
        String s = this.m;
        if(s == null) {
            throw new IllegalStateException("Fragment class was not set");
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
        TypedArray typedArray0 = context0.getResources().obtainAttributes(attributeSet0, t.FragmentNavigator);
        A.checkNotNullExpressionValue(typedArray0, "context.resources.obtain…leable.FragmentNavigator)");
        String s = typedArray0.getString(t.FragmentNavigator_android_name);
        if(s != null) {
            this.setClassName(s);
        }
        typedArray0.recycle();
    }

    public final l setClassName(String s) {
        A.checkNotNullParameter(s, "className");
        this.m = s;
        return this;
    }

    @Override  // androidx.navigation.NavDestination
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append(super.toString());
        stringBuilder0.append(" class=");
        String s = this.m;
        if(s == null) {
            stringBuilder0.append("null");
        }
        else {
            stringBuilder0.append(s);
        }
        String s1 = stringBuilder0.toString();
        A.checkNotNullExpressionValue(s1, "sb.toString()");
        return s1;
    }
}

