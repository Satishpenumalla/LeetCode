class Solution {
    public String dayOfTheWeek(int day, int month, int year) {
        java.time.LocalDate date = java.time.LocalDate.of(year, month, day);
        return date.getDayOfWeek().getDisplayName(java.time.format.TextStyle.FULL, java.util.Locale.ENGLISH);
    }
}