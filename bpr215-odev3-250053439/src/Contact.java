import java.util.Objects;

public class Contact {
    private final String name;
    private final String phone;
    private final String city;

    public Contact(String name, String phone, String city) {
        if (name == null || name.trim().isBlank()) {
            throw new IllegalArgumentException("Kişi adı boş olamaz.");
        }
        validatePhone(phone);
        if (city == null || city.trim().isBlank()) {
            throw new IllegalArgumentException("Şehir adı boş olamaz.");
        }
        this.name = name.trim();
        this.phone = phone;
        this.city = city.trim();
    }

    private void validatePhone(String phone) {
        if (phone == null || phone.length() != 10 || !phone.startsWith("5")) {
            throw new IllegalArgumentException("Telefon 10 rakamdan oluşmalı ve '5' ile başlamalıdır: " + phone);
        }
        for (int i = 0; i < phone.length(); i++) {
            if (!Character.isDigit(phone.charAt(i))) {
                throw new IllegalArgumentException("Telefon numarası yalnızca rakamlardan oluşmalıdır: " + phone);
            }
        }
    }

    public String getName() {
        return name;
    }

    public String getPhone() {
        return phone;
    }

    public String getCity() {
        return city;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Contact)) {
            return false;
        }
        Contact otherContact = (Contact) other;
        return this.phone.equals(otherContact.phone);
    }

    @Override
    public int hashCode() {
        return Objects.hash(phone);
    }

    @Override
    public String toString() {
        return name + " " + phone + " (" + city + ")";
    }
}