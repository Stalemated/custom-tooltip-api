package com.stalemated.customtooltips.compat;

public final class ModClasses {
    private ModClasses() {
    }

    public static boolean isPresent(String className) {
        return ModClasses.class.getClassLoader().getResource(className.replace('.', '/') + ".class") != null;
    }
}
