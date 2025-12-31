public enum Genre {
    Action,
    Adventure,
    Animation,
    Biography,
    Comedy,
    Crime,
    Drama,
    Family,
    Fantasy,
    History,
    Horror,
    Music,
    Musical,
    Mystery,
    Romance,
    SciFi,
    Sport,
    Thriller,
    War,
    Western;

    // maybe a little overkill.
    public static Genre fromString(String raw) {
        if (raw == null)
            return null;
        String s = raw.trim().toLowerCase();

        switch (s) {
            case "action":
                return Action;
            case "adventure":
                return Adventure;
            case "animation":
                return Animation;
            case "biography":
                return Biography;
            case "comedy":
                return Comedy;
            case "crime":
                return Crime;
            case "drama":
                return Drama;
            case "family":
                return Family;
            case "fantasy":
                return Fantasy;
            case "history":
                return History;
            case "horror":
                return Horror;
            case "music":
                return Music;
            case "musical":
                return Musical;
            case "mystery":
                return Mystery;
            case "romance":
                return Romance;

            case "sci-fi":
            case "sci fi":
            case "scifi":
                return SciFi;

            case "sport":
                return Sport;
            case "thriller":
                return Thriller;
            case "war":
                return War;
            case "western":
                return Western;

            default:
                throw new IllegalArgumentException("Unknown genre: " + raw);
        }
    }

    @Override
    public String toString() {
        if (this == SciFi) {
            return "Sci-Fi";
        }
        return name();
    }
}
