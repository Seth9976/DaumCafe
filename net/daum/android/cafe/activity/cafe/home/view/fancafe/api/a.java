package net.daum.android.cafe.activity.cafe.home.view.fancafe.api;

import re.c;
import re.e;
import re.k;
import re.o;
import re.s;
import v7.N;

public interface a {
    @k({"Referer: https://api.m.cafe.daum.net"})
    @o("v1/fancafe/cheer/charge/{grpid}")
    N charge(@s("grpid") String arg1);

    @e
    @k({"Referer: https://api.m.cafe.daum.net"})
    @o("v1/fancafe/cheer/{grpid}/{widgetId}")
    N cheerup(@s("grpid") String arg1, @s("widgetId") int arg2, @c("count") int arg3);
}

