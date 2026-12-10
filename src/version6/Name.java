package version6;

import java.util.Objects;

public final class Name implements Cloneable {
    private String firstName;
    private String middleName;
    private String lastName;
    private String suffix;

    public Name() {
        this("N/A", "", "N/A", "");
    }

    public Name(String firstName, String lastName) {
        this(firstName, "", lastName, "");
    }

    public Name(String firstName, String middleName, String lastName, String suffix) {
        setFirstName(firstName);
        setMiddleName(middleName);
        setLastName(lastName);
        setSuffix(suffix);
    }

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) {
        if (firstName == null || firstName.trim().isEmpty()) {
            throw new IllegalArgumentException("Name fields cannot be empty");
        }
        this.firstName = firstName.trim();
    }

    public String getMiddleName() { return middleName; }
    public void setMiddleName(String middleName) {
        this.middleName = (middleName != null) ? middleName.trim() : "";
    }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) {
        if (lastName == null || lastName.trim().isEmpty()) {
            throw new IllegalArgumentException("Name fields cannot be empty");
        }
        this.lastName = lastName.trim();
    }

    public String getSuffix() { return suffix; }
    public void setSuffix(String suffix) {
        this.suffix = (suffix != null) ? suffix.trim() : "";
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(lastName);
        if (!lastName.isEmpty() && !firstName.isEmpty()) {
            sb.append(", ");
        }
        sb.append(firstName);
        if (!middleName.isEmpty()) {
            sb.append(" ").append(middleName.charAt(0)).append(".");
        }
        if (!suffix.isEmpty()) {
            sb.append(" ").append(suffix);
        }
        return sb.toString().trim();
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Name other = (Name) obj;
        return firstName.equalsIgnoreCase(other.firstName) &&
                middleName.equalsIgnoreCase(other.middleName) &&
                lastName.equalsIgnoreCase(other.lastName) &&
                suffix.equalsIgnoreCase(other.suffix);
    }

    @Override
    public int hashCode() {
        return Objects.hash(firstName.toLowerCase(), middleName.toLowerCase(), lastName.toLowerCase(), suffix.toLowerCase());
    }

    @Override
    public Name clone() {
        try {
            return (Name) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new AssertionError();
        }
    }
}
