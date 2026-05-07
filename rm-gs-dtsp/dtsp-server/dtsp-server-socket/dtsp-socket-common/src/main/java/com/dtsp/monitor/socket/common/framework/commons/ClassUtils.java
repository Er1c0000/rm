package com.dtsp.monitor.socket.common.framework.commons;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.File;
import java.lang.annotation.Annotation;
import java.net.JarURLConnection;
import java.net.URL;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;

/**
 * @Description TODO
 * @Author mlx99
 * @Date 2024/6/27 下午4:56
 * @Version 1.0
 */

public class ClassUtils {
    private static final Logger log = LoggerFactory.getLogger(ClassUtils.class.getSimpleName());

    public ClassUtils() {
    }

    public static List<Class<?>> getClassList(String packageName, Class<? extends Annotation> annotationClass) {
        List<Class<?>> classList = getClassList(packageName);
        Iterator<Class<?>> iterator = classList.iterator();

        while(iterator.hasNext()) {
            Class<?> next = (Class)iterator.next();
            if (!next.isAnnotationPresent(annotationClass)) {
                iterator.remove();
            }
        }

        return classList;
    }

    public static List<Class<?>> getClassList(String packageName) {
        List<Class<?>> classList = new LinkedList();
        String path = packageName.replace(".", "/");

        try {
            Enumeration<URL> urls = getClassLoader().getResources(path);

            while(true) {
                while(true) {
                    URL url;
                    do {
                        if (!urls.hasMoreElements()) {
                            return classList;
                        }

                        url = (URL)urls.nextElement();
                    } while(url == null);

                    String protocol = url.getProtocol();
                    if (protocol.equals("file")) {
                        addClass(classList, url.toURI().getPath(), packageName);
                    } else if (protocol.equals("jar")) {
                        JarURLConnection jarURLConnection = (JarURLConnection)url.openConnection();
                        JarFile jarFile = jarURLConnection.getJarFile();
                        Enumeration<JarEntry> jarEntries = jarFile.entries();

                        while(jarEntries.hasMoreElements()) {
                            JarEntry jarEntry = (JarEntry)jarEntries.nextElement();
                            String entryName = jarEntry.getName();
                            if (entryName.startsWith(path) && entryName.endsWith(".class")) {
                                String className = entryName.substring(0, entryName.lastIndexOf(".")).replaceAll("/", ".");
                                addClass(classList, className);
                            }
                        }
                    }
                }
            }
        } catch (Exception var12) {
            Exception e = var12;
            log.error("获取类出错！", e);
            return classList;
        }
    }

    private static void addClass(List<Class<?>> classList, String packagePath, String packageName) {
        try {
            File[] files = (new File(packagePath)).listFiles((filex) -> {
                return filex.isDirectory() || filex.getName().endsWith(".class");
            });
            if (files != null) {
                File[] var4 = files;
                int var5 = files.length;

                for(int var6 = 0; var6 < var5; ++var6) {
                    File file = var4[var6];
                    String fileName = file.getName();
                    String subPackagePath;
                    if (file.isFile()) {
                        subPackagePath = fileName.substring(0, fileName.lastIndexOf("."));
                        if (packageName != null) {
                            subPackagePath = packageName + "." + subPackagePath;
                        }

                        addClass(classList, subPackagePath);
                    } else {
                        subPackagePath = fileName;
                        if (packageName != null) {
                            subPackagePath = packagePath + "/" + subPackagePath;
                        }

                        String subPackageName = fileName;
                        if (packageName != null) {
                            subPackageName = packageName + "." + subPackageName;
                        }

                        addClass(classList, subPackagePath, subPackageName);
                    }
                }
            }

        } catch (Exception var11) {
            Exception e = var11;
            throw new RuntimeException(e);
        }
    }

    private static void addClass(List<Class<?>> classList, String className) {
        classList.add(loadClass(className, false));
    }

    public static Class<?> loadClass(String className, boolean isInitialized) {
        try {
            return Class.forName(className, isInitialized, getClassLoader());
        } catch (ClassNotFoundException var3) {
            ClassNotFoundException e = var3;
            throw new RuntimeException(e);
        }
    }

    public static ClassLoader getClassLoader() {
        return Thread.currentThread().getContextClassLoader();
    }
}
