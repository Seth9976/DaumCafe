package androidx.fragment.app;

import Y0.c;
import Z0.d;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater.Factory2;
import android.view.View;
import android.view.ViewGroup;

public final class a0 implements LayoutInflater.Factory2 {
    public final A0 b;

    public a0(A0 a00) {
        super();
        this.b = a00;
    }

    @Override  // android.view.LayoutInflater$Factory2
    public View onCreateView(View view0, String s, Context context0, AttributeSet attributeSet0) {
        N0 n00;
        J j0 = null;
        A0 a00 = this.b;
        if(FragmentContainerView.class.getName().equals(s)) {
            return new FragmentContainerView(context0, attributeSet0, a00);
        }
        if(!"fragment".equals(s)) {
            return null;
        }
        String s1 = attributeSet0.getAttributeValue(null, "class");
        TypedArray typedArray0 = context0.obtainStyledAttributes(attributeSet0, c.Fragment);
        if(s1 == null) {
            s1 = typedArray0.getString(c.Fragment_android_name);
        }
        int v = typedArray0.getResourceId(c.Fragment_android_id, -1);
        String s2 = typedArray0.getString(c.Fragment_android_tag);
        typedArray0.recycle();
        if(s1 != null) {
            ClassLoader classLoader0 = context0.getClassLoader();
            int v1 = 0;
            try {
                Class class0 = V.a(classLoader0, s1);
                boolean z = J.class.isAssignableFrom(class0);
            }
            catch(ClassNotFoundException unused_ex) {
            }
            if(z) {
                if(view0 != null) {
                    v1 = view0.getId();
                }
                if(v1 == -1 && v == -1 && s2 == null) {
                    throw new IllegalArgumentException(attributeSet0.getPositionDescription() + ": Must specify unique android:id, android:tag, or have a parent with an id for " + s1);
                }
                if(v != -1) {
                    j0 = a00.findFragmentById(v);
                }
                if(j0 == null && s2 != null) {
                    j0 = a00.findFragmentByTag(s2);
                }
                if(j0 == null && v1 != -1) {
                    j0 = a00.findFragmentById(v1);
                }
                if(j0 == null) {
                    j0 = a00.getFragmentFactory().instantiate(context0.getClassLoader(), s1);
                    j0.mFromLayout = true;
                    j0.mFragmentId = v == 0 ? v1 : v;
                    j0.mContainerId = v1;
                    j0.mTag = s2;
                    j0.mInLayout = true;
                    j0.mFragmentManager = a00;
                    j0.mHost = a00.getHost();
                    j0.onInflate(a00.getHost().getContext(), attributeSet0, j0.mSavedFragmentState);
                    n00 = a00.a(j0);
                    if(!A0.isLoggingEnabled(2)) {
                        goto label_51;
                    }
                    Log.v("FragmentManager", "Fragment " + j0 + " has been inflated via the <fragment> tag: id=0x" + Integer.toHexString(v));
                }
                else if(!j0.mInLayout) {
                    j0.mInLayout = true;
                    j0.mFragmentManager = a00;
                    j0.mHost = a00.getHost();
                    j0.onInflate(a00.getHost().getContext(), attributeSet0, j0.mSavedFragmentState);
                    n00 = a00.g(j0);
                    if(A0.isLoggingEnabled(2)) {
                        Log.v("FragmentManager", "Retained Fragment " + j0 + " has been re-attached via the <fragment> tag: id=0x" + Integer.toHexString(v));
                    }
                }
                else {
                    throw new IllegalArgumentException(attributeSet0.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(v) + ", tag " + s2 + ", or parent id 0x" + Integer.toHexString(v1) + " with another fragment for " + s1);
                }
            label_51:
                d.onFragmentTagUsage(j0, ((ViewGroup)view0));
                j0.mContainer = (ViewGroup)view0;
                n00.k();
                n00.j();
                View view1 = j0.mView;
                if(view1 == null) {
                    throw new IllegalStateException("Fragment " + s1 + " did not create a view.");
                }
                if(v != 0) {
                    view1.setId(v);
                }
                if(j0.mView.getTag() == null) {
                    j0.mView.setTag(s2);
                }
                j0.mView.addOnAttachStateChangeListener(new Z(this, n00));
                return j0.mView;
            }
        }
        return null;
    }

    @Override  // android.view.LayoutInflater$Factory
    public View onCreateView(String s, Context context0, AttributeSet attributeSet0) {
        return this.onCreateView(null, s, context0, attributeSet0);
    }
}

