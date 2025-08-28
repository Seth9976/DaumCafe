package androidx.navigation;

import B.e;
import android.content.Context;
import android.content.res.TypedArray;
import android.net.Uri;
import android.os.Bundle;
import android.util.AttributeSet;
import androidx.collection.A0;
import androidx.collection.E0;
import androidx.compose.animation.j0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map.Entry;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.collections.G0;
import kotlin.collections.I0;
import kotlin.collections.i0;
import kotlin.collections.s0;
import kotlin.collections.v;
import kotlin.jvm.internal.A;
import kotlin.l;
import kotlin.n;
import kotlin.reflect.d;
import kotlin.sequences.SequencesKt__SequencesKt;
import kotlin.sequences.t;
import kotlin.text.T;
import t1.a;

public class NavDestination {
    public static final NavDestination.Companion Companion;
    public final String b;
    public NavGraph c;
    public String d;
    public CharSequence e;
    public final ArrayList f;
    public final A0 g;
    public final LinkedHashMap h;
    public int i;
    public String j;
    public l k;
    public static final LinkedHashMap l;

    static {
        NavDestination.Companion = new NavDestination.Companion(null);
        NavDestination.l = new LinkedHashMap();
    }

    public NavDestination(Navigator navigator0) {
        A.checkNotNullParameter(navigator0, "navigator");
        Class class0 = navigator0.getClass();
        this(androidx.navigation.A0.Companion.getNameForNavigator$navigation_common_release(class0));
    }

    public NavDestination(String s) {
        A.checkNotNullParameter(s, "navigatorName");
        super();
        this.b = s;
        this.f = new ArrayList();
        this.g = new A0(0, 1, null);
        this.h = new LinkedHashMap();
    }

    public static final Map access$getClasses$cp() {
        return NavDestination.l;
    }

    public static final Map access$get_arguments$p(NavDestination navDestination0) {
        return navDestination0.h;
    }

    public final void addArgument(String s, m m0) {
        A.checkNotNullParameter(s, "argumentName");
        A.checkNotNullParameter(m0, "argument");
        this.h.put(s, m0);
    }

    public final void addDeepLink(NavDeepLink navDeepLink0) {
        A.checkNotNullParameter(navDeepLink0, "navDeepLink");
        androidx.navigation.NavDestination.addDeepLink.missingRequiredArguments.1 navDestination$addDeepLink$missingRequiredArguments$10 = new U7.l() {
            final NavDeepLink $navDeepLink;

            {
                this.$navDeepLink = navDeepLink0;
                super(1);
            }

            public final Boolean invoke(String s) {
                A.checkNotNullParameter(s, "key");
                return Boolean.valueOf(!this.$navDeepLink.getArgumentsNames$navigation_common_release().contains(s));
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((String)object0));
            }
        };
        List list0 = o.missingRequiredArguments(this.h, navDestination$addDeepLink$missingRequiredArguments$10);
        if(!list0.isEmpty()) {
            throw new IllegalArgumentException(("Deep link " + navDeepLink0.getUriPattern() + " can\'t be used to open destination " + this + ".\nFollowing required arguments are missing: " + list0).toString());
        }
        this.f.add(navDeepLink0);
    }

    public final void addDeepLink(String s) {
        A.checkNotNullParameter(s, "uriPattern");
        this.addDeepLink(new D().setUriPattern(s).build());
    }

    public final Bundle addInDefaultArgs(Bundle bundle0) {
        LinkedHashMap linkedHashMap0 = this.h;
        if(bundle0 == null && linkedHashMap0.isEmpty()) {
            return null;
        }
        Bundle bundle1 = new Bundle();
        for(Object object0: linkedHashMap0.entrySet()) {
            String s = (String)((Map.Entry)object0).getKey();
            ((m)((Map.Entry)object0).getValue()).putDefaultValue(s, bundle1);
        }
        if(bundle0 != null) {
            bundle1.putAll(bundle0);
            for(Object object1: linkedHashMap0.entrySet()) {
                String s1 = (String)((Map.Entry)object1).getKey();
                m m0 = (m)((Map.Entry)object1).getValue();
                if(!m0.isDefaultValueUnknown$navigation_common_release() && !m0.verify(s1, bundle1)) {
                    StringBuilder stringBuilder0 = e.y("Wrong argument type for \'", s1, "\' in argument bundle. ");
                    stringBuilder0.append(m0.getType().getName());
                    stringBuilder0.append(" expected.");
                    throw new IllegalArgumentException(stringBuilder0.toString().toString());
                }
                if(false) {
                    break;
                }
            }
        }
        return bundle1;
    }

    public final int[] buildDeepLinkIds() {
        return NavDestination.buildDeepLinkIds$default(this, null, 1, null);
    }

    public final int[] buildDeepLinkIds(NavDestination navDestination0) {
        v v0 = new v();
        for(NavDestination navDestination1 = this; true; navDestination1 = navGraph0) {
            A.checkNotNull(navDestination1);
            NavGraph navGraph0 = navDestination1.c;
            if((navDestination0 == null ? null : navDestination0.c) != null) {
                NavGraph navGraph1 = navDestination0.c;
                A.checkNotNull(navGraph1);
                if(navGraph1.findNode(navDestination1.i) == navDestination1) {
                    v0.addFirst(navDestination1);
                    break;
                }
            }
            if(navGraph0 == null || navGraph0.getStartDestinationId() != navDestination1.i) {
                v0.addFirst(navDestination1);
            }
            if(A.areEqual(navGraph0, navDestination0) || navGraph0 == null) {
                break;
            }
        }
        Iterable iterable0 = s0.toList(v0);
        ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
        for(Object object0: iterable0) {
            arrayList0.add(((NavDestination)object0).i);
        }
        return s0.toIntArray(arrayList0);
    }

    public static int[] buildDeepLinkIds$default(NavDestination navDestination0, NavDestination navDestination1, int v, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: buildDeepLinkIds");
        }
        if((v & 1) != 0) {
            navDestination1 = null;
        }
        return navDestination0.buildDeepLinkIds(navDestination1);
    }

    @Override
    public boolean equals(Object object0) {
        boolean z1;
        if(this == object0) {
            return true;
        }
        if(object0 != null && object0 instanceof NavDestination) {
            boolean z = A.areEqual(this.f, ((NavDestination)object0).f);
            A0 a00 = this.g;
            A0 a01 = ((NavDestination)object0).g;
            if(a00.size() == a01.size()) {
                z1 = true;
                Iterator iterator0 = SequencesKt__SequencesKt.asSequence(E0.keyIterator(a00)).iterator();
                while(true) {
                    if(!iterator0.hasNext()) {
                        goto label_14;
                    }
                    Object object1 = iterator0.next();
                    int v = ((Number)object1).intValue();
                    if(!A.areEqual(a00.get(v), a01.get(v))) {
                        break;
                    }
                }
            }
            z1 = false;
        label_14:
            LinkedHashMap linkedHashMap0 = this.h;
            LinkedHashMap linkedHashMap1 = ((NavDestination)object0).h;
            if(linkedHashMap0.size() == linkedHashMap1.size()) {
                for(Object object2: I0.asSequence(linkedHashMap0)) {
                    if(!linkedHashMap1.containsKey(((Map.Entry)object2).getKey()) || !A.areEqual(linkedHashMap1.get(((Map.Entry)object2).getKey()), ((Map.Entry)object2).getValue())) {
                        return this.i == ((NavDestination)object0).i && A.areEqual(this.j, ((NavDestination)object0).j) && z && z1 && false;
                    }
                }
                return this.i == ((NavDestination)object0).i && A.areEqual(this.j, ((NavDestination)object0).j) && z && z1;
            }
            return this.i == ((NavDestination)object0).i && A.areEqual(this.j, ((NavDestination)object0).j) && z && z1 && false;
        }
        return false;
    }

    public final String fillInLabel(Context context0, Bundle bundle0) {
        t0 t00;
        A.checkNotNullParameter(context0, "context");
        CharSequence charSequence0 = this.e;
        if(charSequence0 == null) {
            return null;
        }
        Matcher matcher0 = Pattern.compile("\\{(.+?)\\}").matcher(charSequence0);
        StringBuffer stringBuffer0 = new StringBuffer();
        while(matcher0.find()) {
            String s = matcher0.group(1);
            if(bundle0 == null || !bundle0.containsKey(s)) {
                throw new IllegalArgumentException("Could not find \"" + s + "\" in " + bundle0 + " to fill label \"" + charSequence0 + '\"');
            }
            matcher0.appendReplacement(stringBuffer0, "");
            if(s == null) {
                t00 = null;
            }
            else {
                m m0 = (m)this.h.get(s);
                if(m0 != null) {
                    t00 = m0.getType();
                }
            }
            t0 t01 = t0.ReferenceType;
            if(A.areEqual(t00, t01)) {
                A.checkNotNullExpressionValue(s, "argName");
                Object object0 = t01.get(bundle0, s);
                A.checkNotNull(object0, "null cannot be cast to non-null type kotlin.Int");
                String s1 = context0.getString(((int)(((Integer)object0))));
                A.checkNotNullExpressionValue(s1, "context.getString(\n     …                        )");
                stringBuffer0.append(s1);
            }
            else {
                A.checkNotNull(t00);
                A.checkNotNullExpressionValue(s, "argName");
                stringBuffer0.append(String.valueOf(t00.get(bundle0, s)));
            }
        }
        matcher0.appendTail(stringBuffer0);
        return stringBuffer0.toString();
    }

    public final j getAction(int v) {
        j j0 = this.g.getIsEmpty() ? null : ((j)this.g.get(v));
        if(j0 == null) {
            return this.c == null ? null : this.c.getAction(v);
        }
        return j0;
    }

    public final Map getArguments() {
        return G0.toMap(this.h);
    }

    public static final String getDisplayName(Context context0, int v) {
        return NavDestination.Companion.getDisplayName(context0, v);
    }

    public String getDisplayName() {
        return this.d == null ? String.valueOf(this.i) : this.d;
    }

    public static final t getHierarchy(NavDestination navDestination0) {
        return NavDestination.Companion.getHierarchy(navDestination0);
    }

    public final int getId() {
        return this.i;
    }

    public final CharSequence getLabel() {
        return this.e;
    }

    public final String getNavigatorName() {
        return this.b;
    }

    public final NavGraph getParent() {
        return this.c;
    }

    public final String getRoute() {
        return this.j;
    }

    public boolean hasDeepLink(Uri uri0) {
        A.checkNotNullParameter(uri0, "deepLink");
        return this.hasDeepLink(new K(uri0, null, null));
    }

    public boolean hasDeepLink(K k0) {
        A.checkNotNullParameter(k0, "deepLinkRequest");
        return this.matchDeepLink(k0) != null;
    }

    public static final boolean hasRoute(NavDestination navDestination0, d d0) {
        return NavDestination.Companion.hasRoute(navDestination0, d0);
    }

    public final boolean hasRoute(String s, Bundle bundle0) {
        A.checkNotNullParameter(s, "route");
        if(A.areEqual(this.j, s)) {
            return true;
        }
        L l0 = this.matchRoute(s);
        return A.areEqual(this, (l0 == null ? null : l0.getDestination())) ? l0.hasMatchingArgs(bundle0) : false;
    }

    @Override
    public int hashCode() {
        int v = this.i * 0x1F + (this.j == null ? 0 : this.j.hashCode());
        for(Object object0: this.f) {
            String s = ((NavDeepLink)object0).getUriPattern();
            String s1 = ((NavDeepLink)object0).getAction();
            String s2 = ((NavDeepLink)object0).getMimeType();
            v = ((v * 0x1F + (s == null ? 0 : s.hashCode())) * 0x1F + (s1 == null ? 0 : s1.hashCode())) * 0x1F + (s2 == null ? 0 : s2.hashCode());
        }
        Iterator iterator1 = E0.valueIterator(this.g);
        while(iterator1.hasNext()) {
            Object object1 = iterator1.next();
            j j0 = (j)object1;
            V v1 = j0.getNavOptions();
            int v2 = (j0.getDestinationId() + v * 0x1F) * 0x1F + (v1 == null ? 0 : v1.hashCode());
            Bundle bundle0 = j0.getDefaultArguments();
            if(bundle0 != null) {
                Set set0 = bundle0.keySet();
                if(set0 != null) {
                    A.checkNotNullExpressionValue(set0, "keySet()");
                    for(Object object2: set0) {
                        Bundle bundle1 = j0.getDefaultArguments();
                        A.checkNotNull(bundle1);
                        Object object3 = bundle1.get(((String)object2));
                        v2 = v2 * 0x1F + (object3 == null ? 0 : object3.hashCode());
                    }
                }
            }
            v = v2;
        }
        LinkedHashMap linkedHashMap0 = this.h;
        for(Object object4: linkedHashMap0.keySet()) {
            Object object5 = linkedHashMap0.get(((String)object4));
            v = j0.e(v * 0x1F, 0x1F, ((String)object4)) + (object5 == null ? 0 : object5.hashCode());
        }
        return v;
    }

    public L matchDeepLink(K k0) {
        A.checkNotNullParameter(k0, "navDeepLinkRequest");
        ArrayList arrayList0 = this.f;
        if(arrayList0.isEmpty()) {
            return null;
        }
        L l0 = null;
        for(Object object0: arrayList0) {
            NavDeepLink navDeepLink0 = (NavDeepLink)object0;
            Uri uri0 = k0.getUri();
            Bundle bundle0 = uri0 == null ? null : navDeepLink0.getMatchingArguments(uri0, this.h);
            int v = navDeepLink0.calculateMatchingPathSegments$navigation_common_release(uri0);
            String s = k0.getAction();
            boolean z = s != null && A.areEqual(s, navDeepLink0.getAction());
            String s1 = k0.getMimeType();
            int v1 = s1 == null ? -1 : navDeepLink0.getMimeTypeMatchRating(s1);
            if(bundle0 != null || (z || v1 > -1) && o.missingRequiredArguments(this.h, new NavDestination.hasRequiredArguments.missingRequiredArguments.1(navDeepLink0.getMatchingPathAndQueryArgs$navigation_common_release(uri0, this.h))).isEmpty()) {
                L l1 = new L(this, bundle0, navDeepLink0.isExactDeepLink(), v, z, v1);
                if(l0 == null || l1.compareTo(l0) > 0) {
                    l0 = l1;
                }
            }
        }
        return l0;
    }

    public final L matchRoute(String s) {
        A.checkNotNullParameter(s, "route");
        l l0 = this.k;
        if(l0 != null) {
            NavDeepLink navDeepLink0 = (NavDeepLink)l0.getValue();
            if(navDeepLink0 != null) {
                Uri uri0 = Uri.parse(NavDestination.Companion.createRoute(s));
                A.checkExpressionValueIsNotNull(uri0, "Uri.parse(this)");
                Bundle bundle0 = navDeepLink0.getMatchingArguments(uri0, this.h);
                return bundle0 == null ? null : new L(this, bundle0, navDeepLink0.isExactDeepLink(), navDeepLink0.calculateMatchingPathSegments$navigation_common_release(uri0), false, -1);
            }
        }
        return null;
    }

    public void onInflate(Context context0, AttributeSet attributeSet0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(attributeSet0, "attrs");
        TypedArray typedArray0 = context0.getResources().obtainAttributes(attributeSet0, a.Navigator);
        A.checkNotNullExpressionValue(typedArray0, "context.resources.obtain…s, R.styleable.Navigator)");
        this.setRoute(typedArray0.getString(a.Navigator_route));
        if(typedArray0.hasValue(a.Navigator_android_id)) {
            this.setId(typedArray0.getResourceId(a.Navigator_android_id, 0));
            this.d = NavDestination.Companion.getDisplayName(context0, this.i);
        }
        this.e = typedArray0.getText(a.Navigator_android_label);
        typedArray0.recycle();
    }

    public static final Class parseClassFromNameInternal(Context context0, String s, Class class0) {
        return NavDestination.Companion.parseClassFromNameInternal(context0, s, class0);
    }

    public final void putAction(int v, int v1) {
        this.putAction(v, new j(v1, null, null, 6, null));
    }

    public final void putAction(int v, j j0) {
        A.checkNotNullParameter(j0, "action");
        if(!this.supportsActions()) {
            throw new UnsupportedOperationException("Cannot add action " + v + " to " + this + " as it does not support actions, indicating that it is a terminal destination in your navigation graph and will never trigger actions.");
        }
        if(v == 0) {
            throw new IllegalArgumentException("Cannot have an action with actionId 0");
        }
        this.g.put(v, j0);
    }

    public final void removeAction(int v) {
        this.g.remove(v);
    }

    public final void removeArgument(String s) {
        A.checkNotNullParameter(s, "argumentName");
        this.h.remove(s);
    }

    public final void setId(int v) {
        this.i = v;
        this.d = null;
    }

    public final void setLabel(CharSequence charSequence0) {
        this.e = charSequence0;
    }

    public final void setParent(NavGraph navGraph0) {
        this.c = navGraph0;
    }

    public final void setRoute(String s) {
        if(s == null) {
            this.setId(0);
        }
        else {
            if(T.isBlank(s)) {
                throw new IllegalArgumentException("Cannot have an empty route");
            }
            String s1 = NavDestination.Companion.createRoute(s);
            androidx.navigation.NavDestination.route.missingRequiredArguments.1 navDestination$route$missingRequiredArguments$10 = new U7.l() {
                final NavDeepLink $tempDeepLink;

                {
                    this.$tempDeepLink = navDeepLink0;
                    super(1);
                }

                public final Boolean invoke(String s) {
                    A.checkNotNullParameter(s, "key");
                    return Boolean.valueOf(!this.$tempDeepLink.getArgumentsNames$navigation_common_release().contains(s));
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    return this.invoke(((String)object0));
                }
            };
            List list0 = o.missingRequiredArguments(this.h, navDestination$route$missingRequiredArguments$10);
            if(!list0.isEmpty()) {
                throw new IllegalArgumentException(("Cannot set route \"" + s + "\" for destination " + this + ". Following required arguments are missing: " + list0).toString());
            }
            this.k = n.lazy(new U7.a() {
                final String $tempRoute;

                {
                    this.$tempRoute = s;
                    super(0);
                }

                public final NavDeepLink invoke() {
                    return new D().setUriPattern(this.$tempRoute).build();
                }

                @Override  // U7.a
                public Object invoke() {
                    return this.invoke();
                }
            });
            this.setId(s1.hashCode());
        }
        this.j = s;
    }

    public boolean supportsActions() {
        return true;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append(this.getClass().getSimpleName());
        stringBuilder0.append("(");
        String s = this.d;
        if(s == null) {
            stringBuilder0.append("0x");
            stringBuilder0.append(Integer.toHexString(this.i));
        }
        else {
            stringBuilder0.append(s);
        }
        stringBuilder0.append(")");
        if(this.j != null && !T.isBlank(this.j)) {
            stringBuilder0.append(" route=");
            stringBuilder0.append(this.j);
        }
        if(this.e != null) {
            stringBuilder0.append(" label=");
            stringBuilder0.append(this.e);
        }
        String s1 = stringBuilder0.toString();
        A.checkNotNullExpressionValue(s1, "sb.toString()");
        return s1;
    }
}

