package top.rangming.nrv.module.nrv.executor.utils.ops;

import java.util.Collection;

public class VerifyObject {
    public static boolean verifyString(String s) {
        return s != null && !s.trim().equals("");
    }

    public static <E> boolean verifyCollection(Collection<E> c) {
        return c != null && c.size() > 0;
    }

    public static <E> boolean verifyArray(E[] a) {
        return a != null && a.length > 0;
    }
}