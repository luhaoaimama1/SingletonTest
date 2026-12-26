package templete;

import com.intellij.ide.util.PropertiesComponent;

public final class Sp {
    private static final String KEY_IS_KOTLIN = "com.zone.unique.plugin.singleton.isKotlin";

    private Sp() {
    }

    public static boolean isKotlin() {
        return PropertiesComponent.getInstance().getBoolean(KEY_IS_KOTLIN, false);
    }

    public static void setKotlin(boolean isKotlin) {
        PropertiesComponent.getInstance().setValue(KEY_IS_KOTLIN, Boolean.toString(isKotlin));
    }
}
