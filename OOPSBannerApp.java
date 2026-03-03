public class OOPSBannerApp {

    public static class CharacterPatternMap {

        private final char character;
        private final String[] pattern;

        public CharacterPatternMap(char character, String[] pattern) {
            this.character = character;
            this.pattern = pattern;
        }

        public char getCharacter() {
            return character;
        }
    
        public String[] getPattern() {
            return pattern;
        }
    }

    public static void main(String[] args) {

        CharacterPatternMap oPattern = new CharacterPatternMap('O', new String[]{
                "  *****  ",
                " *     * ",
                " *     * ",
                " *     * ",
                " *     * ",
                " *     * ",
                "  *****  "
        });

        CharacterPatternMap pPattern = new CharacterPatternMap('P', new String[]{
                "  ****** ",
                "  *     *",
                "  *     *",
                "  ****** ",
                "  *      ",
                "  *      ",
                "  *      "
        });

        CharacterPatternMap sPattern = new CharacterPatternMap('S', new String[]{
                "  ****** ",
                " *       ",
                " *       ",
                "  *****  ",
                "       * ",
                "       * ",
                " ******  "
        });

        CharacterPatternMap[] patterns = {oPattern, pPattern, sPattern};

        String word = "OOPS";

        for (int row = 0; row < 7; row++) {
            StringBuilder lineBuilder = new StringBuilder();

            for (char ch : word.toCharArray()) {
                for (CharacterPatternMap cp : patterns) {
                    if (cp.getCharacter() == ch) {
                        lineBuilder.append(cp.getPattern()[row]);
                        break;
                    }
                }
            }

            System.out.println(lineBuilder.toString());
        }
    }
}