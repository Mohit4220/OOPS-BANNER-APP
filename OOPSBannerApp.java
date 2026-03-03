public class OOPSBannerApp {

    public static void main(String[] args) {

        String[] oPattern = getOPattern();
        String[] pPattern = getPPattern();
        String[] sPattern = getSPattern();

        String[] banner = {
                String.join("", oPattern[0], oPattern[0], pPattern[0], sPattern[0]),
                String.join("", oPattern[1], oPattern[1], pPattern[1], sPattern[1]),
                String.join("", oPattern[2], oPattern[2], pPattern[2], sPattern[2]),
                String.join("", oPattern[3], oPattern[3], pPattern[3], sPattern[3]),
                String.join("", oPattern[4], oPattern[4], pPattern[4], sPattern[4]),
                String.join("", oPattern[5], oPattern[5], pPattern[5], sPattern[5]),
                String.join("", oPattern[6], oPattern[6], pPattern[6], sPattern[6])
        };

        for (String line : banner) {
            System.out.println(line);
        }
    }

    public static String[] getOPattern() {
        return new String[]{
                "  *****  ",
                " *     * ",
                " *     * ",
                " *     * ",
                " *     * ",
                " *     * ",
                "  *****  "
        };
    }

    public static String[] getPPattern() {
        return new String[]{
                "  ****** ",
                "  *     *",
                "  *     *",
                "  ****** ",
                "  *      ",
                "  *      ",
                "  *      "
        };
    }

    public static String[] getSPattern() {
        return new String[]{
                "  ****** ",
                " *       ",
                " *       ",
                "  *****  ",
                "       * ",
                "       * ",
                " ******  "
        };
    }
}