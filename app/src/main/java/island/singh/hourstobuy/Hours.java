package island.singh.hourstobuy;

final class Hours {
    static final double WEEKLY_HOURS = 40;

    private Hours() {}

    static double hourly() {
        return BuildConfig.MONTHLY_TAKE_HOME * 12.0 / (WEEKLY_HOURS * 52.0);
    }

    static String label(double price, double hourly) {
        if (hourly <= 0) {
            return "Set the after-tax hourly first";
        }
        if (price < 0) {
            return "Enter a price";
        }
        long minutes = Math.round((price / hourly) * 60.0);
        if (minutes < 0) {
            minutes = 0;
        }
        long hours = minutes / 60;
        long mins = minutes % 60;
        if (hours == 0) {
            return mins == 1 ? "1 minute" : mins + " minutes";
        }
        if (mins == 0) {
            return hours == 1 ? "1 hour" : hours + " hours";
        }
        String hourWord = hours == 1 ? "hour" : "hours";
        String minWord = mins == 1 ? "minute" : "minutes";
        return hours + " " + hourWord + " " + mins + " " + minWord;
    }

    static Double parse(String raw) {
        if (raw == null) {
            return null;
        }
        String cleaned = raw.trim().replace("$", "").replace(",", "");
        if (cleaned.isEmpty()) {
            return null;
        }
        try {
            return Double.parseDouble(cleaned);
        } catch (NumberFormatException ignored) {
            return null;
        }
    }
}
