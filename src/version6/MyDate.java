package version6;

import java.util.Objects;

public final class MyDate implements Cloneable {
    private int day;
    private int month;
    private int year;

    private static final String[] MONTH_NAMES = {
            "", "Jan", "Feb", "Mar", "Apr", "May", "Jun",
            "Jul", "Aug", "Sep", "Oct", "Nov", "Dec"
    };

    public MyDate() {
        this(1, 1, 2000);
    }

    public MyDate(int day, int month, int year) {
        setDate(day, month, year);
    }

    public int getDay() { return day; }
    public void setDay(int day) {
        validateDate(day, this.month, this.year);
        this.day = day;
    }

    public int getMonth() { return month; }
    public void setMonth(int month) {
        validateDate(this.day, month, this.year);
        this.month = month;
    }

    public int getYear() { return year; }
    public void setYear(int year) {
        validateDate(this.day, this.month, year);
        this.year = year;
    }

    public void setDate(int day, int month, int year) {
        validateDate(day, month, year);
        this.year = year;
        this.month = month;
        this.day = day;
    }

    private static void validateDate(int day, int month, int year) {
        if (year <= 1900) {
            throw new IllegalArgumentException("Invalid calendar date: year must be > 1900.");
        }
        if (month < 1 || month > 12) {
            throw new IllegalArgumentException("Invalid calendar date: month must be between 1 and 12.");
        }
        int maxDays = getDaysInMonth(month, year);
        if (day < 1 || day > maxDays) {
            throw new IllegalArgumentException("Invalid day for the specified month.");
        }
    }

    private static int getDaysInMonth(int month, int year) {
        switch (month) {
            case 2:
                boolean isLeap = (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
                return isLeap ? 29 : 28;
            case 4:
            case 6:
            case 9:
            case 11:
                return 30;
            default:
                return 31;
        }
    }

    @Override
    public String toString() {
        String mStr = (month >= 1 && month <= 12) ? MONTH_NAMES[month] : "Invalid";
        return String.format("%02d %s %d", day, mStr, year);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        MyDate other = (MyDate) obj;
        return day == other.day && month == other.month && year == other.year;
    }

    @Override
    public int hashCode() {
        return Objects.hash(day, month, year);
    }

    @Override
    public MyDate clone() {
        try {
            return (MyDate) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new AssertionError();
        }
    }
}
