package templete;

import org.jetbrains.annotations.NotNull;

/**
 * Created by fuzhipeng on 16/7/5.
 */
public enum GenerateKtType {

    LazyUnSafe,LazySafe,Hungry,DoubleCheck,StaticInner,Enum;

    public static GenerateKtType valueFrom(@NotNull GenerateType e){
        return GenerateKtType.values()[e.ordinal()] ;
    }

    public byte[] getBinaryContent(String packageString,String name) {
        String result = null;
        switch (this) {
            case LazyUnSafe:
                result=lazyUnSafe(packageString,name);
               break;

            case LazySafe:
                result=lazySafe(packageString,name);
               break;

            case StaticInner:
                result=staticInner(packageString,name);
               break;

            case Hungry:
                result=hungry(packageString,name);
               break;

            case DoubleCheck:
                result=doubleCheck(packageString,name);
               break;

            case Enum:
                result=enumString(packageString,name);
               break;

            default:
                break;
        }
        if(result==null||result.isEmpty())
            return null;
        return (getPackageJoint(packageString)+result).getBytes();
    };
    private String getPackageJoint(String packageName){
        if(packageName==null||packageName.trim().length()==0)
            return "";
        else
            return "package " +packageName+"\n" + "\n" ;
    };

    private String lazyUnSafe(String packageName, String className) {
        return "class " + className + " private constructor() {\n" +
                "    companion object {\n" +
                "        private val singleton by lazy(LazyThreadSafetyMode.NONE) { " + className + "() }\n" +
                "\n" +
                "        @JvmStatic\n" +
                "        fun getInstance(): " + className + " = singleton\n" +
                "    }\n" +
                "}";
    }

    private String lazySafe(String packageName, String className) {
        return "class " + className + " private constructor() {\n" +
                "    companion object {\n" +
                "        private val singleton by lazy(LazyThreadSafetyMode.SYNCHRONIZED) { " + className + "() }\n" +
                "\n" +
                "        @JvmStatic\n" +
                "        fun getInstance(): " + className + " = singleton\n" +
                "    }\n" +
                "}";
    }

    private String staticInner(String packageName, String className) {
        String holder = "Holder".equals(className) ? "SingletonHolder" : "Holder";
        return "class " + className + " private constructor() {\n" +
                "    private object " + holder + " {\n" +
                "        val instance = " + className + "()\n" +
                "    }\n" +
                "\n" +
                "    companion object {\n" +
                "        @JvmStatic\n" +
                "        fun getInstance(): " + className + " = " + holder + ".instance\n" +
                "    }\n" +
                "}";
    }

    private String hungry(String packageName, String className) {
        return "object " + className + " {\n" +
                "}";
    }

    private String enumString(String packageName, String className) {
        return "enum class " + className + " {\n" +
                "    INSTANCE\n" +
                "}";
    }

    private String doubleCheck(String packageName, String className) {
        return "class " + className + " private constructor() {\n" +
                "    companion object {\n" +
                "        @Volatile\n" +
                "        private var singleton: " + className + "? = null\n" +
                "\n" +
                "        @JvmStatic\n" +
                "        fun getInstance(): " + className + " {\n" +
                "            return singleton ?: synchronized(this) {\n" +
                "                singleton ?: " + className + "().also { singleton = it }\n" +
                "            }\n" +
                "        }\n" +
                "    }\n" +
                "}";
    }

}
