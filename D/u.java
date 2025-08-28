package d;

import com.kakao.kandinsky.home.contract.HomeMenu;
import kotlin.enums.a;
import kotlin.enums.b;

public abstract class u {
    public static final a a;

    static {
        u.a = b.enumEntries(HomeMenu.values());
    }
}

