package O0;

import android.graphics.Rect;
import java.util.ArrayList;
import java.util.Collections;

public abstract class h {
    public static boolean a(int v, Rect rect0, Rect rect1, Rect rect2) {
        boolean z = h.b(v, rect0, rect1);
        if(!h.b(v, rect0, rect2) && z) {
            switch(v) {
                case 17: {
                    if(rect0.left >= rect2.right) {
                        goto label_11;
                    }
                    break;
                }
                case 33: {
                    if(rect0.top >= rect2.bottom) {
                        goto label_11;
                    }
                    break;
                }
                case 66: {
                    if(rect0.right <= rect2.left) {
                        goto label_11;
                    }
                    break;
                }
                case 130: {
                    if(rect0.bottom <= rect2.top) {
                    label_11:
                        if(v != 17 && v != 66) {
                            int v1 = h.d(v, rect0, rect1);
                            switch(v) {
                                case 33: {
                                    return v1 < Math.max(1, rect0.top - rect2.top);
                                }
                                case 130: {
                                    return v1 < Math.max(1, rect2.bottom - rect0.bottom);
                                }
                                default: {
                                    throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                                }
                            }
                        }
                    }
                    break;
                }
                default: {
                    throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                }
            }
            return true;
        }
        return false;
    }

    public static boolean b(int v, Rect rect0, Rect rect1) {
        switch(v) {
            case 17: 
            case 66: {
                return rect1.bottom >= rect0.top && rect1.top <= rect0.bottom;
            }
            case 33: 
            case 130: {
                return rect1.right >= rect0.left && rect1.left <= rect0.right;
            }
            default: {
                throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
            }
        }
    }

    public static boolean c(int v, Rect rect0, Rect rect1) {
        switch(v) {
            case 17: {
                return (rect0.right > rect1.right || rect0.left >= rect1.right) && rect0.left > rect1.left;
            }
            case 33: {
                return (rect0.bottom > rect1.bottom || rect0.top >= rect1.bottom) && rect0.top > rect1.top;
            }
            case 66: {
                return (rect0.left < rect1.left || rect0.right <= rect1.left) && rect0.right < rect1.right;
            }
            case 130: {
                return (rect0.top < rect1.top || rect0.bottom <= rect1.top) && rect0.bottom < rect1.bottom;
            }
            default: {
                throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
            }
        }
    }

    public static int d(int v, Rect rect0, Rect rect1) {
        switch(v) {
            case 17: {
                return Math.max(0, rect0.left - rect1.right);
            }
            case 33: {
                return Math.max(0, rect0.top - rect1.bottom);
            }
            case 66: {
                return Math.max(0, rect1.left - rect0.right);
            }
            case 130: {
                return Math.max(0, rect1.top - rect0.bottom);
            }
            default: {
                throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
            }
        }
    }

    public static int e(int v, Rect rect0, Rect rect1) {
        switch(v) {
            case 17: 
            case 66: {
                int v1 = rect0.top;
                int v2 = rect0.height();
                int v3 = rect1.top;
                return Math.abs(v2 / 2 + v1 - (rect1.height() / 2 + v3));
            }
            case 33: 
            case 130: {
                int v4 = rect0.left;
                int v5 = rect0.width();
                int v6 = rect1.left;
                return Math.abs(v5 / 2 + v4 - (rect1.width() / 2 + v6));
            }
            default: {
                throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
            }
        }
    }

    public static Object findNextFocusInAbsoluteDirection(Object object0, f f0, e e0, Object object1, Rect rect0, int v) {
        Rect rect1 = new Rect(rect0);
        switch(v) {
            case 17: {
                rect1.offset(rect0.width() + 1, 0);
                break;
            }
            case 33: {
                rect1.offset(0, rect0.height() + 1);
                break;
            }
            case 66: {
                rect1.offset(-(rect0.width() + 1), 0);
                break;
            }
            case 130: {
                rect1.offset(0, -(rect0.height() + 1));
                break;
            }
            default: {
                throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
            }
        }
        int v2 = ((b)f0).size(object0);
        Rect rect2 = new Rect();
        Object object2 = null;
        for(int v1 = 0; v1 < v2; ++v1) {
            Object object3 = ((b)f0).get(object0, v1);
            if(object3 != object1) {
                ((a)e0).obtainBounds(object3, rect2);
                if(h.c(v, rect0, rect2)) {
                    if(!h.c(v, rect0, rect1) || h.a(v, rect0, rect2, rect1)) {
                        rect1.set(rect2);
                        object2 = object3;
                    }
                    else if(!h.a(v, rect0, rect1, rect2)) {
                        int v3 = h.d(v, rect0, rect2);
                        int v4 = h.e(v, rect0, rect2);
                        int v5 = h.d(v, rect0, rect1);
                        int v6 = h.e(v, rect0, rect1);
                        if(v4 * v4 + v3 * 13 * v3 < v6 * v6 + v5 * 13 * v5) {
                            rect1.set(rect2);
                            object2 = object3;
                        }
                    }
                }
            }
        }
        return object2;
    }

    public static Object findNextFocusInRelativeDirection(Object object0, f f0, e e0, Object object1, int v, boolean z, boolean z1) {
        int v1 = ((b)f0).size(object0);
        ArrayList arrayList0 = new ArrayList(v1);
        for(int v2 = 0; v2 < v1; ++v2) {
            arrayList0.add(((b)f0).get(object0, v2));
        }
        Collections.sort(arrayList0, new g(z, e0));
        switch(v) {
            case 1: {
                int v3 = arrayList0.size();
                int v4 = object1 == null ? v3 : arrayList0.indexOf(object1);
                if(v4 - 1 >= 0) {
                    return arrayList0.get(v4 - 1);
                }
                return !z1 || v3 <= 0 ? null : arrayList0.get(v3 - 1);
            }
            case 2: {
                int v5 = arrayList0.size();
                int v6 = object1 == null ? -1 : arrayList0.lastIndexOf(object1);
                if(v6 + 1 < v5) {
                    return arrayList0.get(v6 + 1);
                }
                return !z1 || v5 <= 0 ? null : arrayList0.get(0);
            }
            default: {
                throw new IllegalArgumentException("direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD}.");
            }
        }
    }
}

